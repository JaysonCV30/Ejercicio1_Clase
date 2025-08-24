package com.mycompany.saludmental;

import java.io.*;
import java.util.*;

public class Control {

    private ArrayList<Instrumento> instrumentos;
    private int contadorClave = 1; // contador interno

    public Control() {
        instrumentos = new ArrayList();
    }

    public ArrayList<Instrumento> getIntrumentos() {
        return instrumentos;
    }

    public void setIntrumentos(ArrayList<Instrumento> intrumentos) {
        this.instrumentos = intrumentos;
    }

    public void agregarAlta() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nombre del instrumento: ");
        String nombre = sc.nextLine();

        // Generar clave: código ASCII de la primera letra + contador incremental
        int ascii;
        if (nombre.isEmpty()) {
            ascii = 0;
        } else {
            ascii = (int) nombre.charAt(0);
        }
        int clave = ascii * 1000 + contadorClave++;
        // Ejemplo: A=65 - 65001

        System.out.print("Ingrese el autor: ");
        ArrayList<String> autores = new ArrayList<>();
        String autor = sc.nextLine();
        autores.add(autor);

        System.out.print("Padecimiento (1=ansiedad,2=estres,3=ambos): ");
        int padecimiento = sc.nextInt();
        sc.nextLine();

        System.out.print("Tipo (1=test,2=escala,3=cuestionario): ");
        int tipo = sc.nextInt();
        sc.nextLine();

        System.out.print("fue evaluado? (1=Si, 2=No): ");
        int opEvaluacion = sc.nextInt();
        sc.nextLine();
        boolean evaluacion;
        if (opEvaluacion == 1) {
            evaluacion = true;
        } else {
            evaluacion = false;
        }
        System.out.print("Cita (ano numerico): ");
        int cita = sc.nextInt();
        sc.nextLine();
        System.out.print("Descripcion del instrumento: ");
        String instrumento = sc.nextLine();

        Instrumento nuevo = new Instrumento(padecimiento, nombre, tipo, evaluacion, cita, instrumento, autor);
        nuevo.setClave(clave);
        instrumentos.add(nuevo);
        System.out.println("Instrumento agregado correctamente.\n");
    }

    public void agregarInstrumento(String nombre, String autor, int padecimiento, int tipo, boolean evaluacion, int cita, String descripcion) {
        Instrumento nuevo = new Instrumento(padecimiento, nombre, tipo, evaluacion, cita, descripcion, autor);

        // Generar clave aquí
        int ascii = nombre.isEmpty() ? 0 : (int) nombre.charAt(0);
        int clave = ascii * 1000 + contadorClave++;
        nuevo.setClave(clave);

        instrumentos.add(nuevo);
    }

    public void mostrarTodos() {
        if (instrumentos.isEmpty()) {
            System.out.println("No hay instrumentos registrados.");
        }

        Scanner sc = new Scanner(System.in);
        System.out.println("En que orden quieres mostrarlos? (1=Ordenar por clave, 2=Ordenar por autor)");
        int opcion = sc.nextInt();
        sc.nextLine();

        //se crea copia de la lista original
        ArrayList<Instrumento> copia = new ArrayList<>(instrumentos);

        switch (opcion) {
            case 1:
                copia.sort(Comparator.comparingInt(Instrumento::getClave));
                break;
            case 2:
                copia.sort((i1, i2) -> {
                    String autor1 = i1.getAutores().isEmpty() ? "" : i1.getAutores().get(0);
                    String autor2 = i2.getAutores().isEmpty() ? "" : i2.getAutores().get(0);
                    return autor1.compareToIgnoreCase(autor2);
                });
                break;
            default:
                System.out.println("Opcion invalida. Se mostraran sin ordenar.");
        }

        for (Instrumento instrumento : copia) {
            System.out.println(instrumento);
        }
    }

    public void consultaPorTipo(int tipo) {
        for (Instrumento instrumento : instrumentos) {
            if (instrumento.getTipo() == tipo) {
                System.out.println(instrumento);
            }
        }
    }

    public void consultaPorEvaluacion(boolean seleccion) {
        for (Instrumento instrumento : instrumentos) {
            if (instrumento.getEvaluacion() == seleccion) {
                System.out.println(instrumento);
            }
        }
    }

    public void consultaPorAutor(String autorBuscado) {
        boolean encontrado = false;
        for (Instrumento instrumento : instrumentos) {
            for (String autor : instrumento.getAutores()) {
                if (autor.equals(autorBuscado)) {
                    System.out.println(instrumento);
                    encontrado = true;
                }
            }
        }

        if (!encontrado) {
            System.out.println("No se encontraron instrumentos del autor: " + autorBuscado);
        }
    }

    public void consultaPadecimeinto(int padecimiento) {
        for (Instrumento instrumento : instrumentos) {
            if (instrumento.getPadecimiento() == padecimiento) {
                System.out.println(instrumento);
            }
        }
    }

    public void eliminarPorClave(int clave) {
        instrumentos.removeIf(i -> i.getClave() == clave);
    }

    public void guardar(String rutaArchivo) throws IOException {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(rutaArchivo))) {
            for (Instrumento i : instrumentos) {
                bw.write(i.toTXT());
                bw.newLine();
            }
        }
    }

    public void cargar(String rutaArchivo) throws IOException {
        instrumentos.clear();
        try (BufferedReader br = new BufferedReader(new FileReader(rutaArchivo))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                instrumentos.add(Instrumento.fromTXT(linea));
            }
        }
    }

    public ArrayList<Instrumento> consultaPorTipoGUI(int tipo) {
        ArrayList<Instrumento> resultado = new ArrayList<>();
        for (Instrumento i : instrumentos) {
            if (i.getTipo() == tipo) {
                resultado.add(i);
            }
        }
        return resultado;
    }

    public ArrayList<Instrumento> consultaPorPadecimientoGUI(int padecimiento) {
        ArrayList<Instrumento> resultado = new ArrayList<>();
        for (Instrumento i : instrumentos) {
            if (i.getPadecimiento() == padecimiento) {
                resultado.add(i);
            }
        }
        return resultado;
    }

    public ArrayList<Instrumento> consultaPorEvaluacionGUI(boolean evaluacion) {
        ArrayList<Instrumento> resultado = new ArrayList<>();
        for (Instrumento i : instrumentos) {
            if (i.getEvaluacion() == evaluacion) {
                resultado.add(i);
            }
        }
        return resultado;
    }

    public ArrayList<Instrumento> consultaPorAutorGUI(String autorBuscado) {
        ArrayList<Instrumento> resultado = new ArrayList<>();
        for (Instrumento i : instrumentos) {
            for (String autor : i.getAutores()) {
                if (autor.equalsIgnoreCase(autorBuscado)) {
                    resultado.add(i);
                }
            }
        }
        return resultado;
    }

    public ArrayList<Instrumento> obtenerTodosOrdenClave() {
        ArrayList<Instrumento> copia = new ArrayList<>(instrumentos);
        copia.sort(Comparator.comparingInt(Instrumento::getClave));
        return copia;
    }

    public ArrayList<Instrumento> obtenerTodosOrdenAutor() {
        ArrayList<Instrumento> copia = new ArrayList<>(instrumentos);
        copia.sort((i1, i2) -> {
            String autor1 = i1.getAutores().isEmpty() ? "" : i1.getAutores().get(0);
            String autor2 = i2.getAutores().isEmpty() ? "" : i2.getAutores().get(0);
            return autor1.compareToIgnoreCase(autor2);
        });
        return copia;
    }
}
