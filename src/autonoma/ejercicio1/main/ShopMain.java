package autonoma.ejercicio1.main;

import autonoma.ejercicio1.models.Trabajador;
import java.util.Scanner;
import java.util.List;

public class ShopMain {
    public static void main(String args[]) {
        Scanner scanner = new Scanner(System.in);
        Trabajador trabajador = new Trabajador();
        
        boolean salir = false;
        
        while (!salir) {
            System.out.println("MENU ");
            System.out.println("1. Agregar producto");
            System.out.println("2. Mostrar productos disponibles");
            System.out.println("3. Eliminar producto");
            System.out.println("4. Comprar producto");
            System.out.println("5. Calcular ingresos por categoria");
            System.out.println("6. Mostrar productos ordenados por precio y stock");
            System.out.println("7. Salir");
            System.out.print("Seleccione una opcion: ");
            
            int opcion = scanner.nextInt();
            scanner.nextLine(); 
            
            switch (opcion) {
                case 1:
                    System.out.println("AGREGAR PRODUCTO");
                    trabajador.agregarProducto();
                    break;
                    
                case 2:
                    System.out.println("PRODUCTOS DISPONIBLES");
                    trabajador.mostrarProductos();
                    break;
                    
                case 3:
                    System.out.println("ELIMINAR PRODUCTO");
                    System.out.print("Ingrese el nombre del producto a eliminar: ");
                    String nombreEliminar = scanner.nextLine();
                    trabajador.removerProducto(nombreEliminar);
                    break;
                    
                case 4:
                    System.out.println("COMPRAR PRODUCTO");
                    System.out.print("Ingrese el nombre del producto a comprar: ");
                    String nombreComprar = scanner.nextLine();
                    trabajador.comprarProducto(nombreComprar);
                    break;
                    
                case 5:
                    System.out.println("INGRESOS POR CATEGORiA");
                    trabajador.calcularIngresosPorCategoria();
                    break;
                    
                case 6:
                    System.out.println("PRODUCTOS ORDENADOS");
                    List<String> productosOrdenados = trabajador.getProductsSortedByPriceAndStock();
                    System.out.println("Productos ordenados por precio (desc) y stock (asc):");
                    for (String nombre : productosOrdenados) {
                        System.out.println("- " + nombre);
                    }
                    break;
                    
                case 7:
                    salir = true;
                    System.out.println("Saliendo del sistema...");
                    break;
                    
                default:
                    System.out.println("Opcion no valida. Intente nuevamente.");
            }
        }

    }
}    
    
