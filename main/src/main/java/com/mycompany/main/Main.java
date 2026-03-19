/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.main;
import java.util.Scanner;
public class Main {

    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        
        playlist p=new playlist("Rock");
        System.out.println("Ingresa titulo de la cancion");
        String Titulo=sc.nextLine();
        System.out.println("Ingresa el artista");
        String Artista=sc.nextLine();
        System.out.println("Ingresa la duracion");
        int duracion=sc.nextInt();
        sc.nextLine();
        p.agregarCancion(Titulo,Artista,duracion);
        p.agregarCancion("numb","linkin park",200);
        p.agregarCancion("Bohemian Rhapsody","Queen",350);
        p.agregarCancion("Enter Sandnman","Metallica",330);
                System.out.println("Escribe cancion a buscar:");
        String titulo= sc.nextLine();
        boolean existe= p.BuscarCancion(titulo);
        System.out.println("Existe"+ existe );
        p.mostrarPlaylist();
        System.out.println("Duracion total:"+p.duracionTotal());
       
        System.out.println("Existe"+ existe );
        cancion larga=(cancion) p.CancionMasLarga();
        System.out.println("Cancion mas larga:"
                +larga.Titulo);
    }
}
