/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package empresa;

import java.util.ArrayList;
import java.util.Date;
import java.util.Scanner;
import model.Cliente;
import model.Empleado;
import model.Persona;

/**
 *
 * @author Natha
 */
public class Empresa {

    /**
     * @param args the command line arguments
     */
    public static ArrayList<Persona> personas = new ArrayList<>();

    public static void main(String[] args) {

        int opc;
        do {
            opc = menu();
            switch (opc) {
                case 1:
                    darAlta();
                    break;
                case 2:
                    darBaja();
                    break;
                case 3:
                    modificar();
                    break;
                case 4:
                    mostrar();
                    break;
                case 5:
                    buscar();
                    break;
                case 6:

                    break;

                default:
                    System.err.println("Opcion Invalida");
            }
        } while (opc != 6);
    }

    public static int menu() {
        Scanner sc = new Scanner(System.in);
        System.out.println("\n");
        System.out.println("===================");
        System.out.println("Menu del Usuario");
        System.out.println("===================");
        System.out.println("1. Dar de alta");
        System.out.println("2. Dar de baja");
        System.out.println("3. Modificar");
        System.out.println("4. Mostrar");
        System.out.println("5. Buscar");
        System.out.println("6. Salir");
        System.out.println("===================");
        System.out.println("Elige una opcion");
        int opcion = sc.nextInt();
        return opcion;
    }

    public static void darAlta() {
        boolean idClienteExiste = false;
        boolean idPersonaExiste = false;
        boolean idEmpleadoExiste = false;
        Scanner sc = new Scanner(System.in);
        System.out.println("Introduce un identificador para la persona");
        int idPersona = sc.nextInt();
        for (Persona persona : personas) {
            if (idPersona == persona.getIdPersona()) {
                System.out.println("El ID ya existe");
                idPersonaExiste = true;
                return;
            }
        }
        if (!idPersonaExiste) {
            System.out.println("Elige una opcion:");
            System.out.println("1. Cliente");
            System.out.println("2. Empleado");
            int opcion = sc.nextInt();
            sc.nextLine();

            System.out.println("Introduce el nombre:");
            String nombre = sc.nextLine();

            System.out.println("Introduce el genero: (M)asculino o (F)emenino");
            String genero = sc.nextLine();

            System.out.println("Introduce la edad:");
            int edad = sc.nextInt();
            sc.nextLine();

            System.out.println("Introduce la direccion:");
            String direccion = sc.nextLine();

            if (opcion == 1) {
                System.out.println("Introduce el id del Cliente");
                int idCliente = sc.nextInt();

                //FOR POLIMORPHISMO PARA VER LA CLASE CLIENTE
                for (Persona persona : personas) {
                    if (persona.getClass().getSimpleName().equals("Cliente")) {
                        Cliente c = (Cliente) persona;
                        if (c.getIdCliente() == idCliente) {
                            System.err.println("El cliente ya existe!");
                            idClienteExiste = true;
                        }
                    }
                }
                if (!idClienteExiste) {
                    System.out.println("Cargando fecha de registro.");
                    sc.nextLine();

                    Date fechaRegistro = new Date();

                    System.out.println("Es miembro Vip? (Si) : (NO)");

                    boolean vip = false;
                    String opcionVip = sc.nextLine();

                    if (opcionVip.equalsIgnoreCase("Si")) {
                        vip = true;
                    } else if (opcionVip.equalsIgnoreCase("No")) {
                        vip = false;
                    }
                    //Array Personas
                    personas.add(new Cliente(idCliente, fechaRegistro, vip, idPersona, nombre, genero, edad, direccion));

                    System.out.println("El cliente se registrado correctamente!");
                }

            } else if (opcion == 2) {
                System.out.println("Introduce el id del Empleado:");
                int idEmpleado = sc.nextInt();
                for (Persona persona : personas) {
                    if (persona.getClass().getSimpleName().equals("Empleado")) {
                        Empleado p = (Empleado) persona;
                        if (p.getIdEmpleado() == idEmpleado) {
                            System.err.println("El empleado ya existe!");
                            idEmpleadoExiste = true;
                        }
                    }
                }
                sc.nextLine();

                if (!idEmpleadoExiste) {
                    System.out.println("Introduce un salario:");
                    double salario = sc.nextDouble();

                    //Array Personas
                    personas.add(new Empleado(idEmpleado, salario, idPersona, nombre, genero, edad, direccion));

                    System.out.println("El Empleado se registrado correctamente!");
                }
            }
        }

    }

    public static void darBaja() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Introduce el idPersona que deseas eliminar:");
        int id = sc.nextInt();
        boolean eliminado = false;

        for (int i = 0; i < personas.size(); i++) {
            if (personas.get(i).getIdPersona() == id) {
                System.out.println("Se ha eliminado a " + personas.get(i).getNombre() + " correctamente.");
                personas.remove(i);
                eliminado = true;
                break;
            }
        }

        if (!eliminado) {
            System.err.println("El ID no existe!");
        }
    }

    public static void mostrar() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Introduce el idPersona que deseas mostrar:");
        int id = sc.nextInt();
        boolean encontrado = false;

        for (Persona p : personas) {
            if (p.getIdPersona() == id) {
                // Se usa el toString() sobrescrito en Cliente o Empleado
                System.out.println(p.toString());
                encontrado = true;
                break;
            }
        }

        if (!encontrado) {
            System.out.println("No se ha encontrado ninguna persona con el ID: " + id);
        }
    }

    public static void buscar() {
        Scanner sc = new Scanner(System.in);

        System.out.println("Introduce el nombre de la persona");
        String nombre = sc.nextLine();
        for (Persona persona : personas) {
            if (persona.getNombre().equalsIgnoreCase(nombre)) {
                System.out.println(persona);
            }
        }
    }

    public static void modificar() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Introduce el idPersona de la persona a modificar:");
        int id = sc.nextInt();
        sc.nextLine(); // Limpiar el buffer del Scanner

        for (Persona p : personas) {
            if (p.getIdPersona() == id) {
                System.out.println("Modificando a: " + p.getNombre());

                // Atributos comunes de Persona
                System.out.println("Nuevo nombre:");
                p.setNombre(sc.nextLine());
                System.out.println("Nueva edad:");
                p.setEdad(sc.nextInt());
                sc.nextLine(); // Limpiar buffer
                System.out.println("Nueva direccion:");
                p.setDireccion(sc.nextLine());

                // Atributos específicos usando Polimorfismo
                if (p instanceof Empleado) {
                    System.out.println("Nuevo sueldo para el empleado:");
                    ((Empleado) p).setSueldo(sc.nextDouble());
                } else if (p instanceof Cliente) {
                    System.out.println("¿Es miembro VIP? (Si/No):");
                    String respuesta = sc.nextLine();
                    ((Cliente) p).setVip(respuesta.equalsIgnoreCase("Si"));
                }

                System.out.println("Persona modificada con éxito.");
                return;
            }
        }
        System.out.println("No se encontró ninguna persona con ese ID.");
    }
}
