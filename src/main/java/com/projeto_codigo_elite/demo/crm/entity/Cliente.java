package com.projeto_codigo_elite.demo.crm.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "cliente", uniqueConstraints = {
        @UniqueConstraint(columnNames = "email"),
        @UniqueConstraint(columnNames = "cpf")
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class Cliente {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Nome é obrigatório")
    @Size( min = 3, message = "Nome deve ter pelo menos 3 caracteres")
    private String nome;


    @Email(message = "Email inválido")
    @NotBlank(message = "Email é obrigatório")
    private String email;

    private String telefone;

    @NotBlank( message = "CPF obrigatório")
    private String cpf;

    @Enumerated(EnumType.STRING)
    private StatusCliente status;

    private LocalDateTime criadoEm;
    private LocalDateTime atualizadoEm;

    @PrePersist
    public void prePersist(){
        this.criadoEm = LocalDateTime.now();
        this.atualizadoEm = LocalDateTime.now();
        if(this.status == null) this.status = StatusCliente.PROSPECT;
    }

    @PreUpdate
    public void preUpdate(){
        this.atualizadoEm = LocalDateTime.now();
    }


}
