import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.println("Crea tu personaje en este reino epico : ");
            System.out.print("Nombre: ");
            String nombre = sc.nextLine();
            
            System.out.print("Nivel: ");
            int nivel = sc.nextInt();
            sc.nextLine();
            
            System.out.print("Escribe un secreto de tu personaje: ");
            String secreto = sc.nextLine();
            
            System.out.println("Elige el tipo de personaje:");
            System.out.println("1. Guerrero");
            System.out.println("2. Hechicero");
            System.out.println("3. Explorador");
            int opcion = sc.nextInt();
            
            Personaje personaje;
            
            switch (opcion) {
                case 1 -> personaje = new Guerrero(nombre, nivel, secreto);
                case 2 -> personaje = new Hechicero(nombre, nivel, secreto);
                case 3 -> personaje = new Explorador(nombre, nivel, secreto);
                default -> {
                    System.out.println("Opción inválida, se creará un Guerrero aleatorio");
                    personaje = new Guerrero(nombre, nivel, secreto);
                }
            }
            
            System.out.println(" Personaje Creado Exitósamente: ");
            personaje.mostrarInfo();
            personaje.accionEspecial();
            
            System.out.println("Quieres ver el secreto? (s/n) ");
            sc.nextLine();
            String resp = sc.nextLine();
            
            if (resp.equalsIgnoreCase("s")) {
                System.out.println(personaje.revelarSecreto());
            } else {
                System.out.println("El secreto permanece oculto sin tu consentimiento :) ");
            }
        }
    }
}