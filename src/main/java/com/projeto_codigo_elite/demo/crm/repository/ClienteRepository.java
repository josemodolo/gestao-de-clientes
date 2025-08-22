package com.projeto_codigo_elite.demo.crm.repository;

import com.projeto_codigo_elite.demo.crm.entity.Cliente;
import com.projeto_codigo_elite.demo.crm.entity.StatusCliente;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {
    Optional<Cliente> findByCpd(String cpf);
    Optional<Cliente> findByEmail(String email);
    List<Cliente> findByStatusAndNomeContainingIgnoreCase(StatusCliente status, String nome);
}
