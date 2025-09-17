public class saludar {
public static void saludar(String nombre){
 System.out.println("¡Hola, " + nombre + "!");
}
public static int multiplicador(int a, int b) {
 return a * b;
}
public static void main(String[] args) 
{ saludar("Juan");
int resultado = multiplicador(4, 5);
 System.out.println("El resultado de la multiplicacion es: " + resultado);
}
}