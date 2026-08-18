package com.guilhermemoreno.gestao_vagas.exceptions;

import lombok.Data;
import lombok.AllArgsConstructor;

@Data
@AllArgsConstructor
public class ErrorMessageDTO {
   private String message;
   private String field;

}