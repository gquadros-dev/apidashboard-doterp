package com.doterp.repository.dot;

import org.springframework.data.jpa.repository.JpaRepository;

import com.doterp.bean.ordem_servico.Foto;

public interface OrdemServicoFotoRepository extends JpaRepository<Foto, Integer> {

}
