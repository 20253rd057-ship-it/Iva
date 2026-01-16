import java.util.Scanner;
public class Iva{
    public static void main(String[] args){
        Scanner scanner=new Scanner(System.in);
        final double IVA =.16;
        double produc1;
        double produc2;
        double produc3;
        double respuesta;
        double precio_final;
        System.out.println("Ingrese el producto1:");
        produc1 = scanner.nextDouble();
        System.out.println("Ingrese el producto2:");
        produc2 = scanner.nextDouble();
        System.out.println("Ingrese el producto3:");
        produc3 = scanner.nextDouble();
        respuesta = (produc1 + produc2 + produc3) * IVA;
        precio_final = produc1 + produc2 + produc3 + respuesta;
        System.out.println("El precio fnal es:" + precio_final);
    }
}