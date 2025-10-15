package com.doterp.mastertenant.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.doterp.bean.database.Locatario;
import com.doterp.mastertenant.repository.MasterTenantRepository;



@Service
public class MasterTenantServiceImpl implements MasterTenantService{

    private static final Logger LOG = LoggerFactory.getLogger(MasterTenantServiceImpl.class);

    @Autowired
    MasterTenantRepository masterTenantRepository;


    @Override
    public Locatario findBySerialAtivacaoRetaguarda(String codigo) {
        LOG.info("findByClientId() chamada de método...");
        return masterTenantRepository.findBySerialAtivacaoRetaguarda(codigo);
    }
}
