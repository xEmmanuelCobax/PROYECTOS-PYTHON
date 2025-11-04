import java.util.Scanner;
class OpEjercicio4  {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int sumapar = 0, sumaimp = 0, sumapos = 0, sumaneg = 0;
        int contpos = 0, contneg = 0, contpar = 0, contimp = 0, contmed = 0;
        float med = 0;
        String respuesta;
        do {
            System.out.print("Introduce número: ");
            int num = teclado.nextInt();
            med += num;
            contmed++;
            if (num < 0) {
                sumaneg += num; contneg++;
                System.out.println("El número es negativo");
            } else {
                sumapos += num; contpos++;
                System.out.println("El número es positivo");
            }
            if (num % 2 == 0) {
                sumapar += num; contpar++;
                System.out.println("El número es par");
            } else {
                sumaimp += num; contimp++;
                System.out.println("El número es impar");
            }
            System.out.print("¿Quiere introducir otro número? (s/n): ");
            respuesta = teclado.next();
        } while (respuesta.equalsIgnoreCase("s"));
        med /= contmed;
        System.out.println("Suma negativos: " + sumaneg);
        System.out.println("Suma positivos: " + sumapos);
        System.out.println("Suma pares: " + sumapar);
        System.out.println("Suma impares: " + sumaimp);
        System.out.println("Cant. negativos: " + contneg);
        System.out.println("Cant. positivos: " + contpos);
        System.out.println("Cant. pares: " + contpar);
        System.out.println("Cant. impares: " + contimp);
        System.out.println("Media: " + med);
    }
}
