package dev.wilmargarcia;

import dev.wilmargarcia.basic.banking.demo.BankingSystemDemo;

import java.util.Scanner;

/**
 * Main class for the Learning Java with Wil project.
 *
 * This is the general entry point that allows access to all
 * examples organized by level (basic, intermediate, advanced).
 *
 * @author Wilmar García
 * @website https://www.wilmargarcia.dev
 */
public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean continuar = true;

        while (continuar) {
            mostrarMenuPrincipal();

            System.out.print("Selecciona una opción: ");
            String opcion = scanner.nextLine();

            switch (opcion) {
                case "1":
                    mostrarMenuBasico(scanner);
                    break;
                case "2":
                    System.out.println("\n⚠️  Ejemplos intermedios próximamente...\n");
                    break;
                case "3":
                    System.out.println("\n⚠️  Ejemplos avanzados próximamente...\n");
                    break;
                case "0":
                    System.out.println("\n👋 ¡Hasta pronto! Visita: https://www.wilmargarcia.dev\n");
                    continuar = false;
                    break;
                default:
                    System.out.println("\n❌ Opción inválida. Intenta de nuevo.\n");
            }
        }

        scanner.close();
    }

    private static void mostrarMenuPrincipal() {
        System.out.println("╔═══════════════════════════════════════════════════════════╗");
        System.out.println("║         ☕ LEARNING JAVA WITH WIL ☕                      ║");
        System.out.println("║         Ejemplos prácticos de Java                        ║");
        System.out.println("╚═══════════════════════════════════════════════════════════╝");
        System.out.println();
        System.out.println("📚 Selecciona el nivel de ejemplos:");
        System.out.println();
        System.out.println("   1️⃣  Ejemplos Básicos");
        System.out.println("   2️⃣  Ejemplos Intermedios (próximamente)");
        System.out.println("   3️⃣  Ejemplos Avanzados (próximamente)");
        System.out.println();
        System.out.println("   0️⃣  Salir");
        System.out.println();
    }

    private static void mostrarMenuBasico(Scanner scanner) {
        boolean volver = false;

        while (!volver) {
            System.out.println("\n╔═══════════════════════════════════════════════════════════╗");
            System.out.println("║              📘 EJEMPLOS BÁSICOS 📘                       ║");
            System.out.println("╚═══════════════════════════════════════════════════════════╝");
            System.out.println();
            System.out.println("   1️⃣  Sistema Bancario (POO Completo)");
            System.out.println("       • Clases y Objetos");
            System.out.println("       • Herencia y Polimorfismo");
            System.out.println("       • Interfaces y Enums");
            System.out.println();
            System.out.println("   [Más ejemplos próximamente...]");
            System.out.println();
            System.out.println("   0️⃣  Volver al menú principal");
            System.out.println();

            System.out.print("Selecciona una opción: ");
            String opcion = scanner.nextLine();

            switch (opcion) {
                case "1":
                    System.out.println("\n" + "=".repeat(60));
                    System.out.println("🏦 Ejecutando: Sistema Bancario");
                    System.out.println("=".repeat(60) + "\n");
                    BankingSystemDemo.main(new String[]{});
                    esperarEnter(scanner);
                    break;
                case "0":
                    volver = true;
                    break;
                default:
                    System.out.println("\n❌ Opción inválida. Intenta de nuevo.\n");
            }
        }
    }

    private static void esperarEnter(Scanner scanner) {
        System.out.println("\n" + "=".repeat(60));
        System.out.print("Presiona ENTER para continuar...");
        scanner.nextLine();
        System.out.println();
    }
}
