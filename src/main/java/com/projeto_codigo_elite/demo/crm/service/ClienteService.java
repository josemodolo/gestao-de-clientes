package com.projeto_codigo_elite.demo.crm.service;

import com.projeto_codigo_elite.demo.crm.entity.Cliente;
import com.projeto_codigo_elite.demo.crm.entity.StatusCliente;
import com.projeto_codigo_elite.demo.crm.exception.BusinessException;
import com.projeto_codigo_elite.demo.crm.exception.ResourceNotFoundException;
import com.projeto_codigo_elite.demo.crm.repository.ClienteRepository;
import jakarta.transaction.Transactional;

public class ClienteService {

    private final ClienteRepository repository;

    public ClienteService(ClienteRepository repository){
        this.repository = repository;
    }

    @Transactional

    public Cliente criar(Cliente cliente){
        validarCpf(cliente.getCpf());
        validarDuplicidade(cliente.getEmail(), cliente.getCpf());
        cliente.setStatus(StatusCliente.PROSPECT);
        return repository.save(cliente);
    }

    public Cliente buscarPorId(Long id){
        return repository.findById(id)
                .orElseThrow(()-> new ResourceNotFoundException("Cliente não encontrado"));
    }

    @Transactional
    public Cliente atualizar(Long id, Cliente, clienteAtualizado) {
        Cliente existente = buscarPorId(id);

        if (!existente.getCpf().equals(clienteAtualizado.getCpf())){
            throw new BusinessException("CPF não pode ser alterado");
        }

        validarDuplicidade(clienteAtualizado.getEmail(), clienteAtualizado.getCpf(), id);

        existente.setNome(clienteAtualizado.getNome());
    }
}
