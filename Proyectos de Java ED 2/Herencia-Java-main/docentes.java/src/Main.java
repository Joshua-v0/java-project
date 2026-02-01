import organizacion.docentes;
import organizacion.estudiantes;
import organizacion.administrativos;

import java.util.ArrayList;

public class Main {

    public static ArrayList<docentes> trabajadores = new ArrayList<docentes>();
    public static ArrayList<estudiantes> aprendiz = new ArrayList<estudiantes>();
    public static ArrayList<administrativos> dirige = new ArrayList<administrativos>();
    public static void main(String[] args) {

        docentes docentes1 = new docentes("Leonardo", "Esquedas", "8983322", "28", "Ingeniero en sistemas computacionales", "Programacion de computadoras II", "2.000", 12 - 3);
        estudiantes estu1 = new estudiantes("Javier", "Gonzalez", "8897345", "20", "Licenciatura en ingenieria en sistemas computacionales", 12 - 2);
        administrativos admini1 = new administrativos("Marcel", "Gutierrez", "8890132", "34", "Gerente", "Admisiones", "3.000");

        trabajadores.add(docentes1);
        aprendiz.add(estu1);
        dirige.add(admini1);


        //Docentes
        System.out.print("\nDenle la bienvenida al docente de: programacion de computadoras :)");
        for (docentes trabajadores : trabajadores) {
            System.out.print("\nHola mucho gusto mi nombre es " + docentes1.getnombre() + ", tengo " + docentes1.getedad() + " años de edad y soy " + docentes1.getprofesion());
        }

        //Estudiantes
        System.out.print("\n\n¡Bienvenidos estudiantes! exito a todos");
        for (estudiantes aprendiz : aprendiz) {
            System.out.print("\nHola! yo soy " + estu1.getnombre() + ", y actualmente estoy estudiando " + estu1.getcarrera() + ", y tengo " + estu1.getedad() + " años de edad!");
            aprendiz.estudents();
        }


        //administrativos
        System.out.print("\n\nArea administrativa Uip");
        for (administrativos dirige : dirige) {
            System.out.print("\nUn placer conocerlos soy " + admini1.getnombre() + ", y sere su personal administrativo, trabajo en el departamento de " + admini1.getdepartamento() + ", cualquiera duda que tengan me avisan!");
            dirige.admin();
        }

    }

}