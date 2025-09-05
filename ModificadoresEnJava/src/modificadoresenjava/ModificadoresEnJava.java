package modificadoresenjava;

public class ModificadoresEnJava {

    public static void main(String[] args) {
       Empleado employer=new Empleado();
       
       Empleado employerDatos=new Empleado("Jonesy","García", 5000, "Doggie" );
       
        System.out.println("El nombre del empleado es: "+ employerDatos.getNombre());
        System.out.println("El apellido del empleado es: "+ employerDatos.getApellido());
        
        // instanciando nuevo empleado con datos
        Empleado employer2 = new Empleado("Wilbort", "Encomenderos", 2000, "Firulais");

        // mostrando información de nueva instancia
        System.out.println("El nombre del empleado es: "+ employer2.getNombre());  
        System.out.println("El sueldo del empleado es: "+ employer2.getSueldo());  
        
        // Prueba de pull request en Github
    }
    
    
}
