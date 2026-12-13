import java.util.Scanner;

public class Main {
    public static void main(String[] args)  {
        Scanner sc = new Scanner(System.in);

        // Bienvenido a la agenda, selecciona una opción.//
        System.out.println("1. Crea un usuario nuevo");
        System.out.println("2. Busca contactos existentes");
        System.out.println("3. Actualiza contactos existentes");
        System.out.println("4. Elimina contactos existentes");
        System.out.println("5. Sal de la agenda");

        int opcion = sc.nextInt();
        sc.nextLine();
        String[] nombres = new String[]{sc.nextLine()};
        int[] IDguardado = new int[0];

        while (opcion != 5) {
            System.out.println();

            if (opcion == 1) {
                System.out.println("Escriba su nombre");
                String nombre = sc.nextLine();

                int[] ID = new int[IDguardado.length + 1];
                String[] nombresGuardados = new String[nombres.length + 1];
                for (int i = 0; i < IDguardado.length; i++) {
                    ID[i] = IDguardado[i];
                    nombresGuardados[i] = nombres[i];
                }
                IDguardado = ID;
                nombres = nombresGuardados;


                int nuevoID = 1;
                for (int i = 0; i < IDguardado.length; i++) {
                    if (IDguardado[i] == nuevoID) {
                        nuevoID++;
                        i = -1;
                    }
                }

                int posicion = IDguardado.length - 1;
                IDguardado[posicion] = nuevoID;
                nombres[posicion] = nombre;


                System.out.println();
                System.out.println("Contacto creado");
                System.out.println("ID: " + nuevoID);
                System.out.println(" Nombre: " + nombre);
            }else if (opcion == 2) {
                System.out.println("Buscador de contactos: ¿Cómo quieres hacer la búsqueda?");
                System.out.println();
                System.out.println("1. Mostrar todos los contactos");
                System.out.println("2. Mostrar por ID");
                int buscador = sc.nextInt();
                if (buscador == 1) {
                    for (int i = 0; i < IDguardado.length; i++) {
                        System.out.println("ID: " + IDguardado[i]);
                        System.out.println("Nombre:" + nombres[i]);
                    }
                } else if (buscador == 2) {
                    System.out.println("Introduce el ID:");
                    int IDabuscar = sc.nextInt();
                    sc.nextLine();

                    boolean IDexiste = false;
                    for (int i = 0; i < IDguardado.length; i++) {
                        if (IDguardado[i] == IDabuscar) {
                            System.out.println("ID: " + IDguardado[i]);
                            System.out.println("Nombre:" + nombres[i]);
                            IDexiste = true;
                        }
                    }
                    if (!IDexiste) {
                        System.out.println("Contacto no existente");
                    }
                }

            }else if (opcion == 3) {
                System.out.println("Has seleccionado el actualizador de contactos");
                System.out.println();
            }else if (opcion == 4){
                System.out.println("Has seleccionado la opción de eliminar contactos");
                System.out.println();
            } else {
                System.out.println("Seleccione un número del 1 al 5.");
                System.out.println();
            }

            System.out.println();
            System.out.println("1. Crea un usuario nuevo");
            System.out.println("2. Busca contactos existentes");
            System.out.println("3. Actualiza contactos existentes");
            System.out.println("4. Elimina contactos existentes");
            System.out.println("5. Sal de la agenda");

            opcion = sc.nextInt();
            sc.nextLine();
        }



    }
}
// comentario para poder hacer un commit.