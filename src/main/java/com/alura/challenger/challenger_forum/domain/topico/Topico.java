package com.alura.challenger.challenger_forum.domain.topico;


import com.alura.challenger.challenger_forum.domain.curso.Curso;
import com.alura.challenger.challenger_forum.domain.usuario.Usuario;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Table(name = "topicos")
@Entity(name = "Topico")
@Getter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(of = "id")
public class Topico {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String titulo;

    private String mensagem;

    @Column(name = "data_criacao")
    private LocalDateTime dataCriacao;

    @Enumerated(EnumType.STRING) //
    private StatusTopico status;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "autor_id")
    private Usuario autor;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "curso_id")
    private Curso curso;

    private Boolean ativo;

    public Topico(String titulo, String mensagem, Usuario autor, Curso curso) {
        this.titulo = titulo;
        this.mensagem = mensagem;
        this.autor = autor;
        this.curso = curso;
        this.dataCriacao = LocalDateTime.now();
        this.status = StatusTopico.NAO_RESOLVIDO;
        this.ativo = true;
    }

    public void atualizarInformacoes(AtualizacaoDadosTopico atualizacaoDadosTopico) {
        if (atualizacaoDadosTopico.titulo() != null && !atualizacaoDadosTopico.titulo().isBlank()) {
            this.titulo = atualizacaoDadosTopico.titulo();
        }
        if (atualizacaoDadosTopico.mensagem() != null && !atualizacaoDadosTopico.mensagem().isBlank()) {
            this.mensagem = atualizacaoDadosTopico.mensagem();
        }
        if (atualizacaoDadosTopico.status() != null) {
            this.status = atualizacaoDadosTopico.status();
        }
    }
    public void Inativar(){
        this.ativo = false;
    }

}