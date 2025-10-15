package com.doterp.tenant.config;

import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import javax.sql.DataSource;

import org.hibernate.engine.jdbc.connections.spi.AbstractDataSourceBasedMultiTenantConnectionProviderImpl;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.core.userdetails.UsernameNotFoundException;

import com.doterp.bean.database.Locatario;
import com.doterp.mastertenant.config.DBContextHolder;
import com.doterp.mastertenant.repository.MasterTenantRepository;
import com.doterp.util.DataSourceUtil;



@Configuration
public class DataSourceBasedMultiTenantConnectionProviderImpl extends AbstractDataSourceBasedMultiTenantConnectionProviderImpl {

    private static final Logger LOG = LoggerFactory.getLogger(DataSourceBasedMultiTenantConnectionProviderImpl.class);

    private static final long serialVersionUID = 1L;

    private Map<String, DataSource> dataSourcesMtApp = new TreeMap<>();
    String base = "";
    
    @Autowired
    private MasterTenantRepository masterTenantRepository;

    @Autowired
    ApplicationContext applicationContext;

    @Override
    protected DataSource selectAnyDataSource() {
    	// Este método é chamado mais de uma vez. Portanto, verifique se o mapa da fonte de dados
        // está vazia. Se for, verifique novamente a tabela master_tenant para todos os inquilinos
    	
        if (dataSourcesMtApp.isEmpty()) {
            List<Locatario> masterTenants = masterTenantRepository.pesquisar();
            base = masterTenants.get(0).getNomeBase();
            LOG.info("selectAnyDataSource() chamada de método...Total tenants:" + masterTenants.size() + " Selecionada: " + base);
            for (Locatario masterTenant : masterTenants) {
                dataSourcesMtApp.put(masterTenant.getNomeBase(), DataSourceUtil.createAndConfigureDataSource(masterTenant));
            }
        }
        
        return this.dataSourcesMtApp.get(base);
    }

    @Override
    protected DataSource selectDataSource(String tenantIdentifier) {
    	// Se o ID do tenant solicitado não estiver presente, verifique-o no mestre
        // tabela 'master_tenant' do banco de dados
        tenantIdentifier = initializeTenantIfLost(tenantIdentifier.toString());
        if (!this.dataSourcesMtApp.containsKey(tenantIdentifier)) {
            List<Locatario> masterTenants = masterTenantRepository.findAll();
            LOG.info("selectDataSource() chamada de método...Tenant:" + tenantIdentifier + " Total tenants:" + masterTenants.size());
            for (Locatario masterTenant : masterTenants) {
                dataSourcesMtApp.put(masterTenant.getNomeBase(), DataSourceUtil.createAndConfigureDataSource(masterTenant));
            }
        }
        //verifica novamente se o tenant existe no mapa após rescan master_db, se não, lança UsernameNotFoundException
        if (!this.dataSourcesMtApp.containsKey(tenantIdentifier)) {
            LOG.warn("Tentando conseguir tenant:" + tenantIdentifier + "que não foi encontrado no banco de dados mestre após nova varredura");
            throw new UsernameNotFoundException(String.format("Tenant não encontrado após nova verificação, " + " tenant=%s", tenantIdentifier));
        }
        return this.dataSourcesMtApp.get(tenantIdentifier);
    }

    private String initializeTenantIfLost(String tenantIdentifier) {
        if (tenantIdentifier != DBContextHolder.getCurrentDb()) {
            tenantIdentifier = DBContextHolder.getCurrentDb();
        }
        return tenantIdentifier;
    }

}
