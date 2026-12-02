
package com.obracheck.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.obracheck.config.model.Fiscalizacao;

@Repository
public interface FiscalizacaoRepository
        extends JpaRepository<Fiscalizacao, Long> {

    List<Fiscalizacao> findByObra_Id(Long obraId);

    List<Fiscalizacao> findByUsuario_Id(Long usuarioId);
}
