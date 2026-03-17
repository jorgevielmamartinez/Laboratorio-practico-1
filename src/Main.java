import java.util.Scanner;

class Cafe{
     private String cafe;
     private String tamanio;
     private double precio;
     public Cafe(String cafe,String tamanio,double precio){
         this.cafe=cafe;
         this.tamanio=tamanio;
         this.precio=precio;
     }
     public void MostrarTicket(String cafe,String tamanio,double precio){
         System.out.println("-----TICKET CREADO-----");
         System.out.println("Nombre: "+cafe);
         System.out.println("Tamanio: "+tamanio);
         System.out.println("Precio del cafe: "+precio);
        }
}

public class Main {
    public static void main(String[] args) {
     Scanner sc=new Scanner(System.in);
     String cafee;
     String tamanioo;
     double precioo;
     Cafe cafe=new Cafe("","",0);
     System.out.println("Ingrese el nombre del cafe: ");
      cafee=sc.next();
     System.out.println("Ingrese el tamanio del cafe: ");
      tamanioo=sc.next();
     System.out.println("Ingrese el precio del cafe: ");
      precioo=sc.nextDouble();
      cafe.MostrarTicket(cafee,tamanioo,precioo);
    }
}