package com.ejemplo.HungerGames.dao;

public class PersistenciaException extends RuntimeException {
    public static final long serialVersionUID = 1L;


    public PersistenciaException(String mensaje) {super(mensaje);
    }

    public PersistenciaException(String mensaje, Throwable causa) {super(mensaje, causa);
    }
}
