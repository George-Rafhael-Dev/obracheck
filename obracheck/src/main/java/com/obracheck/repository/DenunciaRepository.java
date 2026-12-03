package com.obracheck.repository;

import com.obracheck.config.model.Denuncia;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface DenunciaRepository extends JpaRepository<Denuncia, Long> {

    @Query("""
        SELECT d FROM Denuncia d
        WHERE (:bairro IS NULL OR LOWER(d.bairro) LIKE LOWER(CONCAT('%', :bairro, '%')))
        AND (:status IS NULL OR d.status = :status)
        AND (:tipoProblema IS NULL OR d.tipoProblema = :tipoProblema)
        AND (:usuarioId IS NULL OR d.usuario.id = :usuarioId)
        AND (:obraId IS NULL OR d.obra.id = :obraId)
    """)
    List<Denuncia> filtrarDenuncias(
        @Param("bairro") String bairro,
        @Param("status") String status,
        @Param("tipoProblema") String tipoProblema,
        @Param("usuarioId") Long usuarioId,
        @Param("obraId") Long obraId
    );
}
