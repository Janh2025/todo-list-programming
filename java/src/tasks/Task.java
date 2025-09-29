package tasks; /*esto se llama igual a la carpeta contenedora y el package determina y clasificar 
               y modular nuestro codigo*/

import java.util.Scanner;

/*public significa que es de acceso global
class es la palabra reservada para indicar que es el contenedor del codigo
task es el nombre de la clase
el ";" siempre se usa para finalizar una linea de codigo*/

public class Task {

    /*
     * private significa que solo es posible acceder a el dentro del contenedor o
     * clase, fuera de ella no.
     * la palabra reservada "string" establece que tipo de dato se utilizara
     * name el nombre del dato
     */

    private String name; // variable privada de tipo string
    private String description; // variable privada de tipo description
    private Boolean status; // variable privada de tipo status

    /*
     * esto es el constructor, siempre se llama igual a la clase,
     * sirve para hacer uso de la clase.
     */

    public Task() {
    }

    public void AgeValidate() {// validacion de edad//
        int age = 20;
        if (age >= 18 && age <= 79) {
            System.out.println("tienes permitido el ingreso. ");
        } else if (age >= 80 && age <= 110) {
            System.out.println("puedes entrar pero con acompañante");
        } else {
            System.out.println("no tienes ingreso");
        }
    }

    public void Operator() { // operaciones matematicas//
        int a = 5, b = 10, c = 2;

        boolean resultado = (a + c * b) > (b % a) && (b / c) == 5;

        System.out.println("el resultado es " + resultado);

        int x = 8, y = 4, z = 2;

        boolean r = (x / z) + y > z * y && x != y;

        System.out.println("el resultado es " + r);
    }

    public void Init() { // iniciacion de datos//
        Scanner sc = new Scanner(System.in);

        System.out.print("nombre: ");
        String nombre = sc.nextLine();

        System.out.print("Edad: ");
        int edad = sc.nextInt();

        System.out.println("hola " + nombre + ", tienes " + edad + " años.");

    }

}
