package parte2_excepciones;

import parte2_excepciones.excepciones.EdadInvalidaException;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;

public class MainExcepciones {
    
    // ========== EJERCICIO 1: División segura ==========
    public static double divisionSegura(int a, int b) {
        try {
            return a / (double) b;
        } catch (ArithmeticException e) {
            System.out.println("Error: división por cero.");
            return Double.NaN;
        }
    }
    
    // ========== EJERCICIO 2: Conversión de cadena a número ==========
    public static void convertirYSumar(String texto) {
        try {
            int valor = Integer.parseInt(texto);
            System.out.println("El número es " + valor + ", su doble es " + (valor * 2));
        } catch (NumberFormatException e) {
            System.out.println("Error: la cadena no es un entero válido.");
        }
    }
    
    // ========== EJERCICIO 3: Lectura de archivo ==========
    public static void leerArchivoSimple(String ruta) {
        try {
            Scanner sc = new Scanner(new File(ruta));
            while (sc.hasNextLine()) {
                System.out.println(sc.nextLine());
            }
            sc.close();
        } catch (FileNotFoundException e) {
            System.out.println("Error: archivo no encontrado -> " + ruta);
        }
    }
    
    // ========== EJERCICIO 4: Excepción personalizada ==========
    public static void validarEdad(int edad) throws EdadInvalidaException {
        if (edad < 0 || edad > 120) {
            throw new EdadInvalidaException("Edad inválida: " + edad + ". Debe estar entre 0 y 120.");
        }
        System.out.println("Edad válida: " + edad);
    }
    
    // ========== EJERCICIO 5: try-with-resources ==========
    public static void leerConTryWithResources(String ruta) {
        try (BufferedReader br = new BufferedReader(new FileReader(ruta))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                System.out.println(linea);
            }
        } catch (IOException e) {
            System.out.println("Error de E/S al leer el archivo: " + e.getMessage());
        }
    }
    
    // ========== MAIN - Probar todos los ejercicios ==========
    public static void main(String[] args) {
        System.out.println("===== EJERCICIO 1: División Segura =====");
        System.out.println("10 / 2 = " + divisionSegura(10, 2));
        System.out.println("10 / 0 = " + divisionSegura(10, 0));
        
        System.out.println("\n===== EJERCICIO 2: Conversión de Cadena =====");
        convertirYSumar("123");
        convertirYSumar("abc");
        
        System.out.println("\n===== EJERCICIO 3: Lectura de Archivo (Scanner) =====");
        leerArchivoSimple("archivo_inexistente.txt");
        
        System.out.println("\n===== EJERCICIO 4: Excepción Personalizada =====");
        try {
            validarEdad(25);
            validarEdad(-5);
        } catch (EdadInvalidaException e) {
            System.out.println("Capturada: " + e.getMessage());
        }
        
        System.out.println("\n===== EJERCICIO 5: try-with-resources =====");
        leerConTryWithResources("otro_archivo_inexistente.txt");
    }
}