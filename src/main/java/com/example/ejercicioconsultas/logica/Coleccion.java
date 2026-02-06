package com.example.ejercicioconsultas.logica;

import com.almasb.fxgl.input.Input;

import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;
import java.util.stream.Collectors;

public class Coleccion {
    private ArrayList<Instrumento> coleccion;

    public Coleccion(){
        coleccion=new ArrayList<>();
        cargarDatos();

    }
    public Coleccion(ArrayList<Instrumento> coleccion){
        this.coleccion=coleccion;
        actualizarArchivo();
        cargarDatos();
    }

    //GETTERS
    public ArrayList<Instrumento> getColeccion(){return coleccion;}
    //SETTETS
    public void setColeccion(ArrayList<Instrumento> coleccion){this.coleccion=coleccion;}
    //OTROS METODOS
    public void agregarInstrumento(Instrumento instrumento){
        coleccion.add(instrumento);
    }
    public void eliminarInstrumento(Instrumento ins){
        coleccion.remove(ins);
    }

    public ArrayList<Instrumento> consultarPorAutor(String autor){//PENDIENTE DE PRUEBA
        ArrayList<Instrumento>  instrumentosDeAutor= new ArrayList<>();
        coleccion.stream()
                .filter(ins-> ins.getAutores().toLowerCase().contains(autor.toLowerCase()))
                .forEach(ins-> instrumentosDeAutor.add(ins));
        return instrumentosDeAutor;
    }

    public ArrayList<Instrumento> identificarPorTipo(Instrumento.Tipo tipo){//PENDIENTE DE PRUEBA
        ArrayList<Instrumento> arrayListPorTipo=new ArrayList<>();
        coleccion.stream()
                .filter(ins-> ins.getTipo()==tipo)
                .forEach(arrayListPorTipo::add);
        return arrayListPorTipo;
    }

    public ArrayList<Instrumento> identificarForma(Instrumento.Forma forma){//PENDIENTE DE PRUEBA
        ArrayList<Instrumento> arrayPorForma=new ArrayList<>();
        coleccion.stream()
                .filter(ins-> ins.getForma()==forma)
                .forEach(arrayPorForma::add);
        return arrayPorForma;
    }

    public ArrayList<Instrumento> identificarCondicion(Instrumento.Condicion condicion){
       ArrayList<Instrumento>arrayPorCondicion=new ArrayList<>();
       coleccion.stream()
               .filter(ins-> ins.getCondicion()==condicion)
               .forEach(arrayPorCondicion::add);
       return arrayPorCondicion;
    }

    public ArrayList<Instrumento> ordenarPorClave(){
        coleccion.sort((a1, a2) -> Integer.compare(a1.getClave(), a2.getClave()) );
        return coleccion;
    }

    public ArrayList<Instrumento>  ordenarPorPrimerAutor(){
        coleccion.sort((a1,a2)-> a1.getAutores().compareToIgnoreCase(a2.getAutores()));
        return coleccion;
    }

    public void cargarDatos(){
        try(InputStream is = getClass().getResourceAsStream("/datos.txt");
                BufferedReader br= new BufferedReader(new InputStreamReader(is))){
            String linea;
            while((linea=br.readLine())!=null){
                String[]datos=linea.split(",");
                int clave=Integer.parseInt(datos[0].trim());
                String nombre=datos[1].trim();
                Instrumento.Condicion condicion=Instrumento.Condicion.valueOf(datos[2].trim().toUpperCase());
                Instrumento.Forma forma = Instrumento.Forma.valueOf(datos[3].trim().toUpperCase());
                Instrumento.Tipo tipo= Instrumento.Tipo.valueOf(datos[4].trim().toUpperCase());
                String autores= datos[5].trim();
                boolean confianza= Boolean.parseBoolean(datos[6].trim());
                boolean validez=Boolean.parseBoolean(datos[7].trim());
                String cita=datos[8].trim();

                this.coleccion.add(new Instrumento(clave, nombre, condicion, forma, tipo, autores
                        , confianza, validez, cita));
            }
        }catch (IOException e){
            System.err.println("error al leer el archivo de texto "+e.getMessage());
        }catch(IllegalArgumentException e){
            System.err.println("error con alguno de los datos del archivo"+e.getMessage());
        }
    }
    public void limpiarArchivo() {
        try (PrintWriter writer = new PrintWriter("src/main/resources/datos.txt")) {
            System.out.println("Archivo vaciado.");
        } catch (Exception e) {
            System.err.println("No se pudo limpiar el archivo: " + e.getMessage());
        }
    }

    public void actualizarArchivo(){
        limpiarArchivo();
        try(PrintWriter writer= new PrintWriter("src/main/resources/datos.txt")){
            for (Instrumento ins: coleccion){
                String linea= String.format("%d,%s,%s,%s,%s,%s,%b,%b,%s",
                        ins.getClave(),
                        ins.getNombre(),
                        ins.getCondicion(),
                        ins.getForma(),
                        ins.getTipo(),
                        ins.getAutores(),
                        ins.isConfianza(),
                        ins.isValidez(),
                        ins.getCitaDeEvaluacion()
                );
                writer.println(linea);
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }


}
