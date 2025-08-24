package com.mycompany.saludmental;

import java.io.IOException;
import java.util.Scanner;

public class Sistema {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Control control = new Control();
        int opcion;

        do {
            System.out.println("===== MENU PRINCIPAL =====");
            System.out.println("1. Agregar instrumento");
            System.out.println("2. Mostrar instrumentos");
            System.out.println("3. Consultar");
            System.out.println("4. Eliminar por clave");
            System.out.println("5. Guardar en TXT");
            System.out.println("6. Cargar desde TXT");
            System.out.println("7. Salir");
            System.out.print("Elige opcion: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:
                    control.agregarAlta();
                    break;
                case 2:
                    control.mostrarTodos();
                    break;
                case 3:
                    int seleccion;
                    do {
                        System.out.println("===== CONSULTAS =====");
                        System.out.println("1. Consultar por tipo");
                        System.out.println("2. Consultar por padecimiento");
                        System.out.println("3. Consultar por evaluacion");
                        System.out.println("4. Consultar por autor");
                        System.out.println("5. Volver al menu principal");
                        System.out.print("Elige una opcion: ");
                        seleccion = sc.nextInt();
                        sc.nextLine();

                        switch (seleccion) {
                            case 1:
                                System.out.print("Tipo (1=test, 2=escala, 3=cuestionario): ");
                                int tipo = sc.nextInt();
                                sc.nextLine();
                                control.consultaPorTipo(tipo);
                                break;
                            case 2:
                                System.out.print("Padecimiento (1=ansiedad, 2=estres, 3=ambos): ");
                                int padecimiento = sc.nextInt();
                                sc.nextLine();
                                control.consultaPadecimeinto(padecimiento);
                                break;
                            case 3:
                                System.out.print("Consultar por (1=Evaluado, 2=No evaluado): ");
                                int evaluacion = sc.nextInt();
                                sc.nextLine();
                                if(evaluacion == 1){
                                    control.consultaPorEvaluacion(true);
                                } else {
                                    control.consultaPorEvaluacion(false);
                                }
                                break;
                            case 4:
                                System.out.print("Ingrese un autor: ");
                                String autor = sc.nextLine();
                                control.consultaPorAutor(autor);
                                break;
                            case 5:
                                System.out.println("Voliendo al menu principal"); 
                                break;
                            default:
                                System.out.println("Opcion invalida");    
                        }
                    }while (seleccion != 5);
                    break;
                case 4:
                    System.out.print("Clave a eliminar: ");
                    int clave = sc.nextInt();
                    sc.nextLine();
                    control.eliminarPorClave(clave);
                    break;
                case 5:
                    try {
                        String ruta = "D:\\UABC\\Semestre 2025-2\\Algoritmos y Estructuras de datos\\Clase\\EjercicioTarea_Sistema\\Archivo de instrumentos.txt";
                        control.guardar(ruta);
                        System.out.println("Guardado en instrumentos.txt");
                    } catch (IOException e) {
                        System.out.println("Error al guardar: " + e.getMessage());
                    }
                    break;
                case 6:
                    try {
                        String ruta = "D:\\UABC\\Semestre 2025-2\\Algoritmos y Estructuras de datos\\Clase\\EjercicioTarea_Sistema\\Archivo de instrumentos.txt";
                        control.cargar(ruta);
                        System.out.println("Datos cargados " + ruta);
                    } catch (IOException e) {
                        System.out.println("Error al cargar: " + e.getMessage());
                    }
                    break;
                case 7:
                    System.out.println("Salio del programa");
                    break;
                default:
                    System.out.println("Opcion invalida");
            }
        } while (opcion != 7);
    }
}
