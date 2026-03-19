/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.main;

/**
 *
 * @author Alumno
 */
public class playlist {
      String nombre;
  cancion[] Canciones= new cancion[20];
    int TotalCanciones=0;
    public playlist(String nombre){
        this.nombre= nombre;
    }
    public void agregarCancion(cancion c){
        if(TotalCanciones<Canciones.length){
            Canciones[TotalCanciones]=c;
            TotalCanciones++;
        }
        else{
            System.out.println("Playlist llena");
            
        }

    }
      public void mostrarPlaylist() {
   System.out.println("Playlist:"+nombre);
   for(int i=0;i<TotalCanciones;i++){
     System.out.println((i+1)+"-"+Canciones[i].Titulo);
   }
      }
   public boolean BuscarCancion(String Titulo){
     for(int i=0; i<TotalCanciones; i++){
        if(Canciones[i].Titulo.equals(Titulo)){
            return true;
        } 
     }
     return false;
   }
public int duracionTotal(){
    int suma=0;
    for(int i=0;i<TotalCanciones;i++){
        suma+=Canciones[i].duracion;
    }
    return suma;
}
public cancion CancionMasLarga(){
    cancion mayor=Canciones[0];
    for(int i=1;i<TotalCanciones;i++){
    if(Canciones[i].duracion>mayor.duracion){
        mayor=Canciones[i];
    }    
    }
    return mayor;
}
public void agregarCancion(String Titulo,String Artista,int duracion){
    cancion nueva= new cancion(Titulo,Artista,duracion);
    agregarCancion(nueva);
}
        }
    
