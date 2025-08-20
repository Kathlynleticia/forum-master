package com.alura.challenger.challenger_forum.domain.topico;

import com.alura.challenger.challenger_forum.domain.curso.DadosCurso;
import com.alura.challenger.challenger_forum.domain.usuario.DadosUsuario;
import java.time.LocalDateTime;

public record DetalhamentoDadosTopico(
        Long id,
        String titulo,
        String mensagem,
        LocalDateTime dataCriacao,
        StatusTopico status,
        DadosUsuario autor,
        DadosCurso curso
) {
    public DetalhamentoDadosTopico(Topico topico) {
        this(
                topico.getId(),

                topico.getTitulo(),

                topico.getMensagem(),

                topico.getDataCriacao(),

                topico.getStatus(),

                new DadosUsuario(topico.getAutor()),

                new DadosCurso(topico.getCurso())
        );
    }
}
