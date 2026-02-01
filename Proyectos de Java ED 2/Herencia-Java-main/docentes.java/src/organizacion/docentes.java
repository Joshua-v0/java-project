package organizacion;

public class docentes extends persona {

    String materias,profesion;
    float salario;
    int horario;

    public docentes(String nombre, String apellido, String id, String edad, String profesion, String materias, String salario, int horario) {
        super(nombre, apellido, id, edad);
        this.nombre = nombre;
        this.apellido = apellido;
        this.id = Integer.parseInt(id);
        this.edad = Integer.parseInt(edad);
        this.materias = materias;
        this.profesion = profesion;
        this.salario = Float.parseFloat(salario);
        this.horario = horario;
    }

    public String getmaterias(){
        return materias;
    }
    public void setmaterias(String materias){
        this.materias = materias;
    }

    public String getprofesion(){
        return profesion;
    }
    public void setprofesion(String profesion){
        this.profesion = profesion;
    }

    public float getsalario(){
        return salario;
    }
    public void setsalario(float salario){
        this.salario = salario;
    }

    public int gethorario(){
        return horario;
    }
    public void sethorario(int horario){
        this.horario = horario;
    }

    public void docent(){
        System.out.print("\n¡Mucho gusto profesor!");
    }
}
