package com.mycompany.saludmental;

import java.util.ArrayList;

public class Instrumento {

    private ArrayList<String> autores = new ArrayList<>();
    private int padecimiento;
    private String nombre;
    int tipo;
    private boolean evaluacion;
    private int cita;
    private int clave;
    private String instrumento;

    public Instrumento(int padecimiento, String nombre, int tipo, boolean evaluacion, int cita, String instrumento, String autor) {
        this.padecimiento = padecimiento;
        this.cita = cita;
        this.instrumento = instrumento;
        this.nombre = nombre;
        this.tipo = tipo;
        this.evaluacion = evaluacion;
        this.autores = new ArrayList<>();
        if (autor != null && !autor.isEmpty()) {
            this.autores.add(autor);
        }
    }

    public ArrayList<String> getAutores() {
        return autores;
    }

    public void setAutores(ArrayList<String> autores) {
        this.autores = autores;
    }

    public int getPadecimiento() {
        return padecimiento;
    }

    public void setPadecimiento(int padecimiento) {
        this.padecimiento = padecimiento;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getTipo() {
        return tipo;
    }

    public void setTipo(int tipo) {
        this.tipo = tipo;
    }

    public boolean getEvaluacion() {
        return evaluacion;
    }

    public void setEvaluacion(boolean evaluacion) {
        this.evaluacion = evaluacion;
    }

    public int getCita() {
        return cita;
    }

    public void setCita(int cita) {
        this.cita = cita;
    }

    public int getClave() {
        return clave;
    }

    public void setClave(int clave) {
        this.clave = clave;
    }

    public String getInstrumento() {
        return instrumento;
    }

    public void setInstrumento(String instrumento) {
        this.instrumento = instrumento;
    }

    private static String tipoTxt(int t) {
        return switch (t) {
            case 1 ->
                "test";
            case 2 ->
                "escala";
            case 3 ->
                "cuestionario";
            default ->
                String.valueOf(t);
        };
    }

    private static String padecimientoTxt(int c) {
        return switch (c) {
            case 1 ->
                "ansiedad";
            case 2 ->
                "estres";
            case 3 ->
                "ambos";
            default ->
                String.valueOf(c);
        };
    }

    public String toTXT() {
        String autorTXT = autores.isEmpty() ? "" : autores.get(0);
        return clave + "," + sanitize(nombre) + "," + tipo + "," + padecimiento + "," + evaluacion + "," + cita + "," + sanitize(instrumento) + "," + sanitize(autorTXT);
    }

    @Override
    public String toString() {
        String autorTXT = autores.isEmpty() ? "N/A" : autores.get(0);
        return "[Clave: " + clave + ", Nombre: " + nombre + ", Tipo: " + tipoTxt(tipo)
                + ", Padecimiento: " + padecimientoTxt(padecimiento) + ", Evaluacion: " + (evaluacion ? "Si" : "No")
                + ", Cita: " + cita + ", Autor: " + autorTXT + ", Descripcion: " + instrumento + "]";
    }

    // --- Persistencia en TXT ---
    private static String sanitize(String s) {
        if (s == null) {
            return "";
        }
        return s.replace('\n', ' ').replace('\r', ' ').replace(',', ' ').trim();
    }

    /**
     * Crea un Instrumento a partir de una línea de texto.
     */
    public static Instrumento fromTXT(String linea) {
        // Limitar a 8 columnas esperadas para evitar splits extra
        String[] datos = linea.split(",", 8);
        if (datos.length < 8) {
            throw new IllegalArgumentException("Formato invalido en linea: " + linea);
        }
        int clave = Integer.parseInt(datos[0].trim());
        String nombre = datos[1].trim();
        int tipo = Integer.parseInt(datos[2].trim());
        int condicion = Integer.parseInt(datos[3].trim());
        boolean validez = Boolean.parseBoolean(datos[4].trim());
        int cita = Integer.parseInt(datos[5].trim());
        String instrumento = datos[6].trim();
        String autor = datos[7].trim();

        ArrayList<String> autores = new ArrayList<>();
        if (!autor.isEmpty()) {
            autores.add(autor);
        }

        Instrumento nuevo = new Instrumento(condicion, nombre, tipo, validez, cita, instrumento, autor);
        nuevo.setAutores(autores);
        nuevo.setClave(clave);
        return nuevo;
    }
}
