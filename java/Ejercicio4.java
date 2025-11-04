import java.util.Scanner;
class Ejercicio4 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int sumapar = 0;
        int sumaimp = 0;
        int sumapos = 0;
        int sumaneg = 0;
        int contpos = 0; 
        int contneg = 0;
        int contpar = 0;
        int contimp = 0;
        int num;
        int num_ = 0;
        int contmed = 0;
        float med = 0;
        float media=1;
        String respuesta;
        String s;
        String S;
        do {
            System.out.println ("Introduce numero");
            num = teclado.nextInt();
            med += num;
            contmed ++;
            if( num < 0) {
                System.out.println ("El numero es negativo");
                sumaneg += num;
                contneg ++;
            }
            else {
                System.out.println ("El numero es positivo");
                sumapos += num;
                contpos ++;
            }
            if(num%2 == 0) {
                System.out.println ("El numero es e par");
                sumapar += num;
                contpar ++;
            }
            else {
                System.out.println ("El numero es impar");
                sumaimp += num;
                contimp ++;
            }    
            System.out.println ("Quiere intoducir otro numero? s/n");
            respuesta = teclado.next();
        } while(respuesta.equals("s") || respuesta.equals("S"));
        // Se pone float para que coja la parte entera y la decimal.
        med = (float)med / contmed;
        System.out.println ("La suma de los negativos es " + sumaneg);
        System.out.println ("La suma de los positivos es " + sumapos);
        System.out.println ("La suma de los pares es " + sumapar);
        System.out.println ("La suma de los impares es " + sumaimp);
        System.out.println ("La cantidad de negativos es " + contneg);
        System.out.println ("La cantidad de positivos es " + contpos);
        System.out.println ("La cantidad de pares es " + contpar);
        System.out.println ("La cantidad de impares es " + contimp);
        System.out.println ("La media de todos los numeros es " + med);    
    }
}
