/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

import java.text.DecimalFormat;
import javax.swing.JOptionPane;

/**
 *
 * @author KEVIN
 */
public class Main {
    public static void main(String[] args) {
      
//1.Haga que el usuario ingrese un numero y compruebe si ese numero se encuentra en la lista de números primos e imprima
//si es n umero primo o no es primo
//        int[] listaPrimos = {2, 3, 5, 7, 11, 13, 17, 19, 23, 29, 31, 37, 41, 43, 47, 53, 59, 61, 67, 71, 73, 79, 83, 89, 97};
//        String entrada = JOptionPane.showInputDialog("Ingrese un número para comprobar si es primo:");
//        
//        int numeroUsuario = Integer.parseInt(entrada.trim());
//
//        boolean esPrimo = false;
//
//       
//        for (int i = 0; i < listaPrimos.length; i++) {
//            if (listaPrimos[i] == numeroUsuario) {
//                esPrimo = true;
//                break; // Si lo encuentra, rompe el ciclo inmediatamente
//            }
//        }
//
//     
//        if (esPrimo) {
//            JOptionPane.showMessageDialog(null, "Es un número primo.");
//        } else {
//            JOptionPane.showMessageDialog(null, "No es primo.");
//        }
//    }
//}
//   

//2. Ingresar dos listas con numero decimales y los multiplica de la siguiente manera:
//* Primera posición de la lista 1 con la ultima posición de la lista 2

//
//double[] lista1 = new double[5];
//        double[] lista2 = new double[5];
//        double[] listaResultados = new double[5];
//
//       
//        String[] numerosString1 = JOptionPane.showInputDialog("Lista 1 (5 números separados por comas):").split(",");
//        String[] numerosString2 = JOptionPane.showInputDialog("Lista 2 (5 números separados por comas):").split(",");
//
// 
//        for (int i = 0; i < 5; i++) {
//            lista1[i] = Double.parseDouble(numerosString1[i].trim());
//            lista2[i] = Double.parseDouble(numerosString2[i].trim());
//        }
//
//       
//        for (int i = 0; i < 5; i++) {
//            listaResultados[i] = lista1[i] * lista2[4 - i];
//        }
//        String resultadoFinal = "Resultados:\n\n";
//        
//        for (int i = 0; i < 5; i++) {
//            double n1 = lista1[i];
//            double n2 = lista2[4 - i];
//            double res = listaResultados[i];
//
//            // Pasamos los números a texto
//            String txt1 = "" + n1;
//            String txt2 = "" + n2;
//            String txtRes = "" + res;
//
//            // Si el número es entero (residuo 0), lo recortamos usando (int)
//            if (n1 % 1 == 0) txt1 = "" + (int) n1;
//            if (n2 % 1 == 0) txt2 = "" + (int) n2;
//            if (res % 1 == 0) txtRes = "" + (int) res;
//
//            resultadoFinal = resultadoFinal + txt1 + " x " + txt2 + " = " + txtRes + "\n";
//        }
//        JOptionPane.showMessageDialog(null, resultadoFinal);
//    }
//}
//
//4. Crear una lista de personas y una lista de libros (codificar las clases) relacionar cada persona con al menos 3 libros:
//* Se requiere saber que persona lee que libro.

Libro[] listaLibros = new Libro[6];
        listaLibros[0] = new Libro("Cien años de soledad");
        listaLibros[1] = new Libro("1984");
        listaLibros[2] = new Libro("El Principito");
        listaLibros[3] = new Libro("Don Quijote");
        listaLibros[4] = new Libro("Ficciones");
        listaLibros[5] = new Libro("Rayuela");

        // --- ARREGLO DE PERSONAS (Tamaño fijo de 2) ---
        Persona[] listaPersonas = new Persona[2];
        listaPersonas[0] = new Persona("Carlos");
        listaPersonas[1] = new Persona("María");

        // --- MOSTRAR QUÉ PERSONA LEE QUÉ LIBRO ---
        System.out.println("=== CONTROL DE LECTURAS CON ARREGLOS ===");

        // REQUERIMIENTO: Carlos (posición 0) lee los libros 0, 1 y 2
        System.out.println("\n " + listaPersonas[0].nombre + " está leyendo:");
        System.out.println("  - " + listaLibros[0].titulo);
        System.out.println("  - " + listaLibros[1].titulo);
        System.out.println("  - " + listaLibros[2].titulo);

        // REQUERIMIENTO: María (posición 1) lee los libros 3, 4 y 5
        System.out.println("\n " + listaPersonas[1].nombre + " está leyendo:");
        System.out.println("  - " + listaLibros[3].titulo);
        System.out.println("  - " + listaLibros[4].titulo);
        System.out.println("  - " + listaLibros[5].titulo);
    }
}







//5.Ingresar una oración y cada carácter de la oración ocupara una posición de la lista, contabilizar
//cuantas vocales tiene la oración , cuantas consonante tiene la oración , y cuantos espacios en blanco tiene la oración

//String oracion = JOptionPane.showInputDialog("Ingrese una oración:");
//
//        // Convertimos a minúsculas para que las comparaciones sean simples
//        String oracionMinuscula = oracion.toLowerCase();
//
//        // 2. Definimos el arreglo con el tamaño exacto de la oración
//        // Cada carácter ocupará una posición aquí, igual que en tu ejemplo
//        char[] list1 = new char[oracionMinuscula.length()];
//
//        // Pasamos los caracteres al arreglo 'list1' usando un ciclo tradicional
//        for (int i = 0; i < oracionMinuscula.length(); i++) {
//            list1[i] = oracionMinuscula.charAt(i);
//        }
//
//        // Variables para los conteos
//        int vocales = 0;
//        int consonantes = 0;
//        int espacios = 0;
//
//        // 3. Recorremos tu 'list1' posición por posición para evaluar
//        for (int i = 0; i < list1.length; i++) {
//            char letra = list1[i];
//
//            // Comprobar espacios en blanco
//            if (letra == ' ') {
//                espacios = espacios + 1;
//            } 
//            // Comprobar vocales
//            else if (letra == 'a' || letra == 'e' || letra == 'i' || letra == 'o' || letra == 'u') {
//                vocales = vocales + 1;
//            } 
//            // Comprobar consonantes (letras entre la 'a' y la 'z')
//            else if (letra >= 'a' && letra <= 'z') {
//                consonantes = consonantes + 1;
//            }
//        }
//
//        // 4. Construir el mensaje uniendo los textos de forma tradicional (Sin usar +=)
//        String resultadoFinal = "Análisis de la oración:\n\n";
//        resultadoFinal = resultadoFinal + "Vocales: " + vocales + "\n";
//        resultadoFinal = resultadoFinal + "Consonantes: " + consonantes + "\n";
//        resultadoFinal = resultadoFinal + "Espacios en blanco: " + espacios;
//
//        // 5. Mostrar la pantallita limpia
//        JOptionPane.showMessageDialog(null, resultadoFinal);
//    }
//}