package com.alura.challenger.challenger_forum.domain.topico;

public record AtualizacaoDadosTopico(Long id,

                                     String titulo,

                                     String mensagem,

                                     String idAutor,

                                     String idCurso,

                                     StatusTopico status){
}
