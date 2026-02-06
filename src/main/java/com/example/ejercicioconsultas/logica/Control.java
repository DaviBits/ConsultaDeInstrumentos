package com.example.ejercicioconsultas.logica;

import java.util.ArrayList;
import java.util.Scanner;

public class Control {

    private Coleccion coleccion;
    private Scanner scan;

    public Control(){
        coleccion=new Coleccion();
        scan=new Scanner(System.in);
    }

    //GETTERS
    public Coleccion getColeccion() {return coleccion;}
    //SETTERS
    public void setColeccion(Coleccion coleccion) {this.coleccion = coleccion;}
    //OTROS METODOS
    public void mostrarMenu(){
        int seleccion=10;
        while (seleccion!=0){
            System.out.println("\n--- SISTEMA DE CONSULTAS ---");
            System.out.println("[1] Mostrar toda la colección");
            System.out.println("[2] Consultar por Autor");
            System.out.println("[3] Consultar por Tipo");
            System.out.println("[4] Consultar por Forma");
            System.out.println("[5] Consultar por condicion");
            System.out.println("[6] Ordenar por clave");
            System.out.println("[7] Ordenar por autor");
            System.out.println("[8] Agregar instrumento");
            System.out.println("[9] Eliminar instrumento");
            System.out.println("[0] salir");
            System.out.print("Seleccione: ");
            seleccion= scan.nextInt();
            scan.nextLine();
            seleccionarOpcion(seleccion);
        }

    }
    public void seleccionarOpcion(int seleccion){
        switch (seleccion){
            case 1-> mostrarInstrumentos();
            case 2-> consultarPorAutor();
            case 3-> consultarPorTipo();
            case 4-> consultarPorForma();
            case 5-> consultarPorCondicion();
            case 6-> ordenarPorClave();
            case 7-> ordenarPorAutor();
            case 8-> agregarInstrumento();
            case 9-> eliminarInstrumento();
        }
    }
    public void mostrarInstrumentos(){//PROBADO
        coleccion.getColeccion().stream()
                .forEach(System.out::println);
    }
    public void consultarPorAutor(){//PROBADO
        System.out.println("QUE AUTOR DESEA CONSULTAR?");
        String autor=scan.nextLine();
        ArrayList<Instrumento> autores=coleccion.consultarPorAutor(autor);
        imprimirLista(autores);
    }
    public void consultarPorTipo(){//PROBADO
        ArrayList<Instrumento> arrayTipo;
        System.out.println("QUE TIPO DESEA CONSULTAR?");
        System.out.println("[1] IDENTIFICAR");
        System.out.println("[2] TRATAR");
        int seleccion= scan.nextInt();
        scan.nextLine();
        switch (seleccion){
            case 1-> arrayTipo=coleccion.identificarPorTipo(Instrumento.Tipo.IDENTIFICAR);
            case 2-> arrayTipo=coleccion.identificarPorTipo(Instrumento.Tipo.TRATAR);
            default -> {
                System.out.println("ENTRADA INVALIDA");
                return;
            }
        }
        imprimirLista(arrayTipo);
    }
    public void consultarPorForma(){//PROBADO
        ArrayList<Instrumento> arrayForma;
        System.out.println("QUE FORMA DESEA CONSULTAR?");
        System.out.println("[1] TEST");
        System.out.println("[2] ESCALA");
        System.out.println("[3] CUESTIONARIO");
        int seleccion= scan.nextInt();
        scan.nextLine();
        switch(seleccion){
            case 1-> arrayForma=coleccion.identificarForma(Instrumento.Forma.TEST);
            case 2-> arrayForma=coleccion.identificarForma(Instrumento.Forma.ESCALA);
            case 3-> arrayForma=coleccion.identificarForma(Instrumento.Forma.CUESTIONARIO);
            default -> {
                System.out.println("ENTRADA INVALIDA");
                return;
            }
        }
        imprimirLista(arrayForma);
    }
    public void consultarPorCondicion(){//PROBADO
        ArrayList<Instrumento> arrayCondicion;
        System.out.println("QUE FORMA DESEA CONSULTAR?");
        System.out.println("[1] ESTRES");
        System.out.println("[2] ANSIEDAD");
        System.out.println("[3] AMBAS");
        int seleccion= scan.nextInt();
        scan.nextLine();
        switch(seleccion){
            case 1-> arrayCondicion=coleccion.identificarCondicion(Instrumento.Condicion.ESTRES);
            case 2-> arrayCondicion=coleccion.identificarCondicion(Instrumento.Condicion.ANSIEDAD);
            case 3-> arrayCondicion=coleccion.identificarCondicion(Instrumento.Condicion.AMBAS);
            default -> {
                System.out.println("ENTRADA INVALIDA");
                return;
            }
        }
        imprimirLista(arrayCondicion);
    }
    public void ordenarPorClave(){//PROBADO
        imprimirLista(coleccion.ordenarPorClave());
    }
    public void ordenarPorAutor(){//PROBADO
        imprimirLista(coleccion.ordenarPorPrimerAutor());
    }
    public void agregarInstrumento() {
        try {
            System.out.print("Clave: ");
            int clave = Integer.parseInt(scan.nextLine());

            System.out.print("Nombre del instrumento: ");
            String nombre = scan.nextLine();

            System.out.println("Condicipn \n[1] ESTRES \n[2] ANSIEDAD \n[3] AMBAS ");
            int cSel = Integer.parseInt(scan.nextLine());
            Instrumento.Condicion cond = (cSel == 1) ? Instrumento.Condicion.ESTRES :
                    (cSel == 2) ? Instrumento.Condicion.ANSIEDAD :
                            Instrumento.Condicion.AMBAS;

            System.out.println("Forma:\n[1] TEST \n[2] ESCALA \n[3] CUESTIONARIO");
            int fSel = Integer.parseInt(scan.nextLine());
            Instrumento.Forma forma = (fSel == 1) ? Instrumento.Forma.TEST :
                    (fSel == 2) ? Instrumento.Forma.ESCALA :
                            Instrumento.Forma.CUESTIONARIO;

            System.out.println("Tipo \n[1] IDENTIFICAR \n[2] TRATAR ");
            int tSel = Integer.parseInt(scan.nextLine());
            Instrumento.Tipo tipo = (tSel == 1) ? Instrumento.Tipo.IDENTIFICAR : Instrumento.Tipo.TRATAR;

            System.out.print("Autor: ");
            String autores = scan.nextLine();

            System.out.print("Cuenta con evaluacion de confianza? (true/false): ");
            boolean confianza = Boolean.parseBoolean(scan.nextLine());

            System.out.print("Cuenta con evaluacion de validez? (true/false): ");
            boolean validez = Boolean.parseBoolean(scan.nextLine());

            System.out.print("Cita de evaluacion: ");
            String cita = scan.nextLine();

            Instrumento nuevo = new Instrumento(clave, nombre, cond, forma, tipo, autores, confianza, validez, cita);
            coleccion.agregarInstrumento(nuevo);

            coleccion.actualizarArchivo();

        } catch (Exception e) {
            System.out.println("error en el ingreso de datos");
        }
    }
    public void eliminarInstrumento() {
        System.out.print("Ingrese la clave (ID) del instrumento que desea eliminar: ");
        try {
            int idEliminar = Integer.parseInt(scan.nextLine());
            boolean removido = coleccion.getColeccion().removeIf(ins -> ins.getClave() == idEliminar);

            if (removido) {
                coleccion.actualizarArchivo();
                System.out.println("Instrumento con clave " + idEliminar + " eliminado exitosamente.");
            } else {
                System.out.println("No se encontro instrumento con esa clave.");
            }
        } catch (NumberFormatException e) {
            System.out.println("clave invalida.");
        }
    }
    public void imprimirLista(ArrayList<Instrumento>lista){
        lista.stream()
                .forEach(System.out::println);
    }
}
