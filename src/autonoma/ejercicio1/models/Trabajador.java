    /*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package autonoma.ejercicio1.models;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

/**
 *
 * @author Asus
 */
public class Trabajador {
    private ArrayList<Product> products;
    
    public void agregarProducto() {
        Scanner teclado = new Scanner(System.in);

        if (products == null) {
            products = new ArrayList<>();
        }
        Product newProd = new Product();

        System.out.println("Agregue el nombre del producto");
        String name = teclado.nextLine();
        newProd.setName(name);

        System.out.println("Agregue la categoria del producto (Home/Electronics)");
        String category = teclado.nextLine();
        newProd.setCategory(category);
        System.out.println("Agregue el precio del producto");
        double price = teclado.nextDouble();
        newProd.setPrice(price);
        System.out.println("Agregue la cantidad del producto");
        int stock = teclado.nextInt();
        newProd.setStock(stock);
        System.out.println("Agregue las unidades vendidas");
        int vendidas = teclado.nextInt();
        newProd.setUnitsSold(vendidas);
        products.add(newProd);
        for (Product p : products) {
            if (p.getStock() < 5 && p.getStock() > 0 && p.getCategory().equalsIgnoreCase("Home")) {
                double precioTemp = p.getPrice();
                p.setPrice(precioTemp * 0.90); 
            }
        }
    }
    public void mostrarProductos(){
        for(int i=0;i<products.size();i++){
            if (products.get(i).getCategory().equals("Electronics") && products.get(i).getStock()>0){
                System.out.println( i+1 +" " +  products.get(i).getName());
            }
            if (products.get(i).getCategory().equals("Home") && products.get(i).getStock()>0){
                System.out.println( i+1 + " " + products.get(i).getName());
            }
        }
    }
    public void removerProducto(String nombreRemover){
        Scanner teclado=new Scanner(System.in);
        teclado.nextLine();
        for(int i=0;i<products.size();i++){
            if(nombreRemover.equalsIgnoreCase(products.get(i).getName())){
                System.out.println("Desea eliminar el producto "+products.get(i).getName()+ " ?");
                String respuesta=teclado.nextLine();
                if(respuesta.equalsIgnoreCase("Si")){
                    products.remove(i);
                    System.out.println("Se elimino el producto con exito");
                }
                else{
                    System.out.println("No se elimino el producto");
                }
            }
        }
        for(int j=0;j<products.size();j++){
            if(products.get(j).getStock()<5 && products.get(j).getStock()>0 && products.get(j).getCategory().equalsIgnoreCase("Home")){
                    double precioTemp=products.get(j).getPrice();
                    products.get(j).setPrice(precioTemp*0.10);
            }
        }
    }
    public void comprarProducto(String nombreProducto) {
        Scanner teclado = new Scanner(System.in);

        for (int i = 0; i < products.size(); i++) {
            Product producto = products.get(i);
            if (nombreProducto.equalsIgnoreCase(producto.getName())) {               
                if (producto.getStock() > 0) {
                    System.out.println("Desea adquirir el producto " + producto.getName() + "? (Si/No)");
                    String respuesta = teclado.nextLine();

                    if (respuesta.equalsIgnoreCase("Si")) {
                        int nuevoStock = producto.getStock() - 1;
                        producto.setStock(nuevoStock);
                        int nuevasUnidadesVendidas = producto.getUnitsSold() + 1;
                        producto.setUnitsSold(nuevasUnidadesVendidas);
                        
                        double revenueVenta = producto.getPrice() * 1; 
                        System.out.println("El producto fue adquirido!");
                        System.out.println("Ingreso generado: " + revenueVenta);

                        if (producto.getStock() < 5 && producto.getStock() > 0
                                && producto.getCategory().equalsIgnoreCase("Home")) {
                            double nuevoPrecio = producto.getPrice() * 0.90; 
                            producto.setPrice(nuevoPrecio);
                            System.out.println("Se aplico 10 porciento de descuento al producto Home por stock bajo");
                        }
                    } else {
                        System.out.println("Compra cancelada");
                    }
                } else {
                    System.out.println("El producto " + producto.getName() + " no tiene stock disponible");
                }
                return;
            }
        }
        System.out.println("Producto no encontrado: " + nombreProducto);
    }
    public void calcularIngresosPorCategoria() {
        double ingresosHome = 0;
        double ingresosElectronics = 0;

        for (Product product : products) {
            double ingresosProducto = product.getPrice() * product.getUnitsSold();

            if (product.getCategory().equalsIgnoreCase("Home")) {
                ingresosHome += ingresosProducto;
            } else if (product.getCategory().equalsIgnoreCase("Electronics")) {
                ingresosElectronics += ingresosProducto;
            }
        }
        System.out.println("Ingresos totales por categoria:");
        System.out.println("Home: " + ingresosHome);
        System.out.println("Electronics: " + ingresosElectronics);

        if (ingresosHome > ingresosElectronics) {
            System.out.println("La categoria con mayores ingresos es: Home");
        } else if (ingresosElectronics > ingresosHome) {
            System.out.println("La categoria con mayores ingresos es: Electronics");
        } else {
            System.out.println("Ambas categorias tienen los mismos ingresos");
        }
    }
    public List<String> getProductsSortedByPriceAndStock() {
        List<Product> sortedProducts = new ArrayList<>(products);

        Collections.sort(sortedProducts, new Comparator<Product>() {
            @Override
            public int compare(Product p1, Product p2) {
                int priceComparison = Double.compare(p2.getPrice(), p1.getPrice());
                if (priceComparison != 0) {
                    return priceComparison;
                }
                return Integer.compare(p1.getStock(), p2.getStock());
            }
        });

        List<String> productNames = new ArrayList<>();
        for (Product product : sortedProducts) {
            productNames.add(product.getName());
        }

        return productNames;
    }
}
