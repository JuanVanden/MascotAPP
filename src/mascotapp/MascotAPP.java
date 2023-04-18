/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package mascotapp;

import java.util.Scanner;
import mascotapp_entidades.Mascota;

/**
 *
 * @author Juan Vanden
 */
public class MascotAPP {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        
        Mascota m1 = new Mascota();
        
        m1.apodo = "chiquito";
        m1.nombre = scanner.next();
        m1.tipo = "Perro";
        m1.edad = 14;
        m1.raza = "beagle";
        m1.cola = true;
        m1.color = "tricolor";
        
        System.out.println(m1.apodo + " " + m1.edad + " " + m1.tipo + " " );
        

}

}
