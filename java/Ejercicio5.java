import java.util.Scanner;
class Ejercicio5 {
	public int constante() {
		return 100;
	}
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        String nombre;
        int edad;
        float salario;
        float salar;
        float calculo;
        int porcentaje;
        int constante;
        float multiplica;
        System.out.println ("introduce un nombre: ");
        nombre = teclado.nextLine();
        System.out.println();
        System.out.println ("introduce una edad: ");
        edad = teclado.nextInt();
        System.out.println();
        System.out.println ("introduce un salario: ");
        salario = teclado.nextFloat();
        System.out.println();
        if(edad >= 18 && edad <= 19) {
            salar = salario;
            System.out.println(nombre + " con " + edad + " años cobra " + salario + " + 0% = " + salar);
        }
        else if(edad >= 19 && edad <= 50) {
        	porcentaje=5;
        	constante=100;
        	multiplica=salario * porcentaje;
        	calculo=multiplica/constante;
            salar = salario +calculo;
            System.out.println(nombre + " con " + edad + " años cobra " + salario + " + 5% = " + salar);
        }
        else if(edad >= 51 && edad <= 60) {
        	porcentaje=10;
        	constante=100;
         	multiplica=salario * porcentaje;
        	calculo=multiplica/constante;
            salar = salario + calculo;
            System.out.println(nombre + " con " + edad + " años cobra " + salario + " + 10% = " + salar);
        }
        else if(edad > 60) {
        	porcentaje=15;
        	constante=100;
         	multiplica=salario * porcentaje;
        	calculo=multiplica/constante;
            salar = salario +calculo;
            System.out.println(nombre + " con " + edad + " años cobra " + salario + " + 15% = " + salar);
        }
        else if(edad < 18) {
            System.out.println("No tienes edad para trabajar");
        }
    }
}
