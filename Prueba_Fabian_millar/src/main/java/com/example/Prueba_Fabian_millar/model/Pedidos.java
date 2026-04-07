package com.example.Prueba_Fabian_millar.model;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor

public class Pedidos {


    private int id;

    @NotBlank(message = "NUMERO DE PEDIDO OBLIGATORIO")
    private String numeroPedido;

    @Min(value = 1, message = "CLIENTE DEBE EXISTIR")
    private int clienteId;

    @Min(value = 0, message = "TOTAL NO DEBE SER NEGATIVO")
    private double total;

    @NotBlank(message = "ESTADO ES OBLIGATORIO")
    private String estado;

    @NotBlank(message = "FECHA ES OBLIGATORIA")
    private String fechaPedido;



}
    

