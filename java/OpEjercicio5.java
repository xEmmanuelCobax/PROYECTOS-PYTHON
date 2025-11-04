import java.util.Scanner;
class OpEjercicio5  {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        System.out.print("Introduce un nombre: ");
        String nombre = teclado.nextLine();
        System.out.print("Introduce una edad: ");
        int edad = teclado.nextInt();
        System.out.print("Introduce un salario: ");
        float salario = teclado.nextFloat();
        if (edad < 18) {
            System.out.println("No tienes edad para trabajar");
            return;
        }
        int porcentaje = 0;
        if (edad >= 19 && edad <= 50) porcentaje = 5;
        else if (edad >= 51 && edad <= 60) porcentaje = 10;
        else if (edad > 60) porcentaje = 15;
        float salar = salario + salario * porcentaje / 100;
        System.out.printf("%s con %d años cobra %.2f + %d%% = %.2f%n",
                          nombre, edad, salario, porcentaje, salar);
    }
}