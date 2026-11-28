package com.novosiga.novosiga.dto;

//Ao invés de utilizar com o entidade inteira, com todos os seus atributos e métodos, criamos o DTO (Data Transfer Object) para
// trabalhar com os atributos/métodos específicos. Usamos o Objeto e não a entidade interia.

import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
public class AlunoCursoDTO {

    private String nomeAluno;
    private String nomeCurso;
}
