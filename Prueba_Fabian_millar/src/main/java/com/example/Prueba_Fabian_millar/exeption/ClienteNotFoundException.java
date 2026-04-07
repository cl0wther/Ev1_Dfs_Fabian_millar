package com.example.Prueba_Fabian_millar.exeption;

public class ClienteNotFoundException extends RuntimeException {

    public ClienteNotFoundException(int id) {
        super("Cliente con id " + id + " no encontrado/a");
    }

}