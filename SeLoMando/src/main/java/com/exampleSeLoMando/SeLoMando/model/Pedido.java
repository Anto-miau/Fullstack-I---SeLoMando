package com.exampleSeLoMando.SeLoMando.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class Pedido {

    @NotNull
    private Integer id;

    @NotBlank(message = "no")
    private String rut_cliente;
    
    @NotNull
    private Integer monto_neto;

    @NotNull
    private Integer monto_final;

}
