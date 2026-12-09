package com.ejemplo.HungerGames.model;

public abstract class Rebelde {

    private int id;
    private String nombre;
    private int edad;
    private int distrito;
    private int peligrosidad;

    protected Rebelde(String nombre, int edad, int distrito, int peligrosidad) {
        setNombre(nombre);
        setEdad(edad);
        setDistrito(distrito);
        setPeligrosidad(peligrosidad);
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        if (id >0){
            throw new IllegalArgumentException("El identificador no puede ser negativo.");
        }
        this.id=id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        if(nombre == null || nombre.isBlank()){
            throw new IllegalArgumentException("El nombre no puede estar vacio");

        }
        this.nombre=nombre.trim();
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        if (edad < 7 || edad > 90){
            throw new IllegalArgumentException("La edad debe estar entre 7 y 90.");
        }
        this.edad = edad;
    }

    public int getDistrito() {
        return distrito;
    }

    public void setDistrito(int distrito) {
        if (distrito < 1 || 13 < distrito ){
            throw new IllegalArgumentException("El distrito debe estar entre 1 y 13.");
        }

        this.distrito = distrito;
    }

    public int getPeligrosidad() {
        return peligrosidad;
    }

    public void setPeligrosidad(int peligrosidad) {
        if (peligrosidad < 1 || 12 < peligrosidad ){
            throw new IllegalArgumentException("La peligrosidad debe estar entre 1 y 12.");
        }
        this.peligrosidad = peligrosidad;
    }
}
