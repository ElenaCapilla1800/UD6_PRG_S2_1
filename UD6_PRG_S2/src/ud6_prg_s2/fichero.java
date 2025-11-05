/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ud6_prg_s2;

import java.util.ArrayList;
import java.io.*;

/**
 *
 * @author ecapi
 */
public class fichero {
    
    final private String fch = "coches.dat";
    private ArrayList<coches> datos = new ArrayList<coches>();

    public fichero() {
        rellenar();
    }
    
    public void rellenar(){
        try {
            FileInputStream f = new FileInputStream(fch);
            DataInputStream ios = new DataInputStream(f);
            coches aux = new coches();
            aux.setMarca(ios.readUTF());
            
            while (aux.getMarca() != null) {                
                aux.setMatricula(ios.readUTF());
                datos.add(aux);
                aux = new coches();
                aux.setMarca(ios.readUTF());
            }
            ios.close();
            
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
    //Escribir los coches de mi arrayList en el fichero de registro
    public int guardar(){
    int guardado = 0;
    
        try {
            FileOutputStream os = new FileOutputStream(fch);
            DataOutputStream dos = new DataOutputStream(os);
            
            for (int i = 0; i < datos.size(); i++) {
                dos.writeUTF(datos.get(i).getMarca());
                dos.writeUTF(datos.get(i).getMatricula());
                
            }
            
            dos.close();
            guardado =1;
            
        } catch (IOException e) {
            guardado = 0;
        }
        return guardado;
    }
    //Dar de alta un coche en mi Arraylist
    public int altasCoches(String marca, String matricula){
        coches aux = new coches();
        aux.setMarca(marca);
        aux.setMatricula(matricula);
        datos.add(aux);
        //Llamo al método guardar, para incluir el coche en el fichero.
        
        int guardadoCorrecto = guardar();
        return guardadoCorrecto;
    }
    public String listado(){
        String listadoCoches = "";
        
        for (int i = 0; i < datos.size(); i++) {
            listadoCoches = listadoCoches + "Marca...: " + datos.get(i).getMarca() + System.lineSeparator();
            listadoCoches = listadoCoches + "Matricula...: " + datos.get(i).getMarca() + System.lineSeparator();
        }
        return listadoCoches;
    }
    public coches buscar(String matricula){
        for (int i = 0; i < datos.size(); i++) {
            if(datos.get(i).getMatricula().equals(matricula)){
            return datos.get(i);
            }
        }
        return null;
    }
    
    public int eliminarCoche(String matricula){
        int borrado = 0;
        int cocheABorrar = -1;
        
        for (int i = 0; i < datos.size(); i++) {
            if(datos.get(i).getMatricula() == matricula){
                cocheABorrar = i;
                break;
            }
        }
        if(cocheABorrar >= 0){
            datos.remove(cocheABorrar);
            guardar();
            borrado = 1;
            return borrado;
        }
        return borrado;
    }
    public int modificar(String matricula, String marca){
        int modificado = -1;
        
        for (int i = 0; i < datos.size(); i++) {
            if (datos.get(i).getMatricula()== matricula) {
                modificado = i;
                break;
            }
        }
        if (modificado >= 0) {
            datos.get(modificado).setMarca(marca);
            datos.get(modificado).setMatricula(matricula);
            guardar();
            }
        return modificado;
    }
    
}
