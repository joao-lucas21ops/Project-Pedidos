package com.empresa.pedidos.model;


import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;
import java.time.LocalDateTime;
import java.util.List;

@Data
@Entity
@Table(name = "TB_CLIENT")

public class Client {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    @NotBlank(message = "O nome não pode estar vazio")
    @Size(max = 150, message = "O nome deve ter no máximo 150 caracteres")
    @Column(nullable = false, length = 150)
    private String name;
    @Pattern(regexp = "\\d{3}\\.\\d{3}\\.\\d{3}-\\d{2}", message = "O CPF deve estar no formato 000.000.000-00")
    @Column(nullable = false, unique = true, length = 14)
    private String cpf;
    @Email(message = "O email deve ser valido" )
    @Column(nullable = false, unique = true, length = 200)
    private String email;
    @NotBlank(message = "O telefone é obrigatório")
    @Column(nullable = false, unique = true, length = 20)
    private String telefone;
    @Column(nullable = false)
    private boolean ativo = true;
    @Column(nullable = false)
    private LocalDateTime dataCadastro = LocalDateTime.now();
    @OneToMany(mappedBy = "client")
    private List<Request> requests;
}
