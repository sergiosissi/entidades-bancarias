package com.banco.microservicio.repository;

import com.banco.microservicio.model.Banco;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface BancoRepository extends JpaRepository<Banco, Long> {

    Optional<Banco> findByCodigoSwift(String codigoSwift);
}
