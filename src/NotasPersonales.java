/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author USUARIO
 */
import java.io.*;

public class NotasPersonales {
    public static int sumar(int a, int b) {
        return a + b;
    }
    public static String saludo(String nombre) {
        return "Hola, " + nombre;
    }
    public static void main(String[] args) {
        try {
            FileWriter archivoEscritura = new FileWriter("mis_notas.txt");
            PrintWriter escritor = new PrintWriter(archivoEscritura);
            escritor.println("Como almacenarias y accederias a la lista de tareas pendientes de un usuario? Una ArrayList<String>.");
            escritor.println("Si estas creando un juego y necesitas llevar un registro de los puntajes de los jugadores, un HashMap<String, Integer> te salvaria la vida.");
            escritor.println("Metodos importantes: sumar(int a, int b) para sumar numeros y saludo(String nombre) para saludar personalizadamente.");
            escritor.println("Gracias al Ing. Edgar Nieto Zambrano aprendi las bases de la programacion.");
            escritor.close();
            System.out.println("Archivo 'mis_notas.txt' creado y escrito con exito.\n");
        } catch (IOException e) {
            System.out.println("Error al escribir en el archivo: " + e.getMessage());
        }
        try {
            FileReader archivoLectura = new FileReader("mis_notas.txt");
            BufferedReader lector = new BufferedReader(archivoLectura);
            String linea;
            System.out.println("Leyendo contenido del archivo:\n");
            while ((linea = lector.readLine()) != null) {
                System.out.println("Nota: " + linea);
            }
            lector.close();
        } catch (IOException e) {
            System.out.println("Error al leer el archivo: " + e.getMessage());
        }
        System.out.println("\nResultado de sumar(6, 6): " + sumar(6, 6));
        System.out.println(saludo("Jefferson Galeas"));
    }
}
