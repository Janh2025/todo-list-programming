import tasks.Task; //estamos importando el contenido de la clase "Task" desde el paquete tasks

public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("Hello, World!");
        // instancioar la clase Task//
        // instanciar es crear un objeto//
        // un objeto es un tipo de dato personalizado
        Task task = new Task();
        // llamar el metodo o accion//
        task.Init();
        task.AgeValidate();
    }
}