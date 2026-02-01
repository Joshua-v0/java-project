package organizacion;

public class estudiantes extends persona {

    String carrera;
    int horario;


    public estudiantes(String nombre, String apellido, String id, String edad,String carrera,int horario) {
        super(nombre, apellido, id, edad);
        this.nombre = nombre;
        this.apellido = apellido;
        this.id = Integer.parseInt(id);
        this.edad = Integer.parseInt(edad);
        this.carrera = carrera;
        this.horario = horario;
    }

    public String getcarrera(){
        return carrera;
    }
    public void setcarrera(String carrera){
        this.carrera = carrera;
    }

    public void estudents(){
        System.out.print("\n¡Que tengas excelente cuatrimestre de clases!");
    }


}
