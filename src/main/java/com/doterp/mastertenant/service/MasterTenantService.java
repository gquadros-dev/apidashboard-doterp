package com.doterp.mastertenant.service;

import com.doterp.bean.database.Locatario;

public interface MasterTenantService {
	Locatario findBySerialAtivacaoRetaguarda(String codigo);
}
