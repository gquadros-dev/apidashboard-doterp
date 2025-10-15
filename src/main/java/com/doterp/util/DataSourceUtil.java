package com.doterp.util;

import javax.sql.DataSource;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.doterp.bean.database.Locatario;
import com.zaxxer.hikari.HikariDataSource;


public final class DataSourceUtil {

    private static final Logger LOG = LoggerFactory.getLogger(DataSourceUtil.class);

    public static DataSource createAndConfigureDataSource(Locatario masterTenant) {
        HikariDataSource ds = new HikariDataSource();
        ds.setUsername(masterTenant.getUserBase());
        ds.setPassword(masterTenant.getSenhaBase());
        ds.setJdbcUrl(masterTenant.getUrl());
        ds.setDriverClassName(masterTenant.getDriverClass());
        // Configurações do HikariCP - podem vir da tabela master_tenant, mas
        // codificado aqui para brevidade
        // Tempo máximo de espera para uma conexão do pool
        ds.setConnectionTimeout(20000);
        // Número mínimo de conexões inativas no pool
        ds.setMinimumIdle(3);
        // Número máximo de conexão real no pool
        ds.setMaximumPoolSize(50);
        // Tempo máximo que uma conexão pode ficar ociosa no pool
        ds.setIdleTimeout(300000);
        ds.setConnectionTimeout(20000);
        // Configurando um nome de pool para cada fonte de dados de locatário
        String tenantConnectionPoolName = masterTenant.getNomeBase() + "-connection-pool";
        ds.setPoolName(tenantConnectionPoolName);
        LOG.info("Fonte de dados configurada:" + masterTenant.getNomeBase() + "Nome do pool de conexões:" + tenantConnectionPoolName);
        return ds;
    }
}
