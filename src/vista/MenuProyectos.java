/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vista;

/**
 *
 * @author carlos
 */
import controlador.ProyectoController;
import java.util.List;
import java.util.Scanner;
import modelo.Proyecto;

public class MenuProyectos {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ProyectoController controller = new ProyectoController();
        int opcion;

        do {
            System.out.println("\n=== GESTION DE PROYECTOS (PRACTICA 9) ===");
            System.out.println("1. Insertar proyecto");
            System.out.println("2. Listar proyectos");
            System.out.println("3. Actualizar proyecto");
            System.out.println("4. Eliminar proyecto");
            System.out.println("0. Salir");
            System.out.print("Elige una opcion: ");
            opcion = Integer.parseInt(sc.nextLine().trim());

            switch (opcion) {
                case 1 -> {
                    System.out.print("Nombre del proyecto: ");
                    String nombre = sc.nextLine().trim();
                    System.out.print("Estado: ");
                    String estado = sc.nextLine().trim();
                    System.out.print("ID del director: ");
                    int idDirector = Integer.parseInt(sc.nextLine().trim());

                    Proyecto nuevo = new Proyecto(nombre, estado, idDirector);
                    if (controller.insertar(nuevo)) {
                        System.out.println("Proyecto insertado correctamente.");
                    } else {
                        System.out.println("No se pudo insertar el proyecto.");
                    }
                }
                case 2 -> {
                    List<Proyecto> lista = controller.listar();
                    System.out.println("\n--- Lista de proyectos ---");
                    if (lista.isEmpty()) {
                        System.out.println("Sin registros.");
                    } else {
                        for (Proyecto p : lista) {
                            System.out.println(p);
                        }
                    }
                }
                case 3 -> {
                    System.out.print("ID del proyecto a actualizar: ");
                    int id = Integer.parseInt(sc.nextLine().trim());
                    System.out.print("Nuevo nombre del proyecto: ");
                    String nombre = sc.nextLine().trim();
                    System.out.print("Nuevo estado: ");
                    String estado = sc.nextLine().trim();
                    System.out.print("Nuevo ID del director: ");
                    int idDirector = Integer.parseInt(sc.nextLine().trim());

                    Proyecto actualizado = new Proyecto(id, nombre, estado, idDirector);
                    if (controller.actualizar(actualizado)) {
                        System.out.println("Proyecto actualizado correctamente.");
                    } else {
                        System.out.println("No se pudo actualizar el proyecto.");
                    }
                }
                case 4 -> {
                    System.out.print("ID del proyecto a eliminar: ");
                    int id = Integer.parseInt(sc.nextLine().trim());
                    if (controller.eliminar(id)) {
                        System.out.println("Proyecto eliminado correctamente.");
                    } else {
                        System.out.println("No se pudo eliminar el proyecto.");
                    }
                }
                case 0 -> System.out.println("Saliendo...");
                default -> System.out.println("Opcion no valida.");
            }
        } while (opcion != 0);

        sc.close();
    }
}
