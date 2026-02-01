package organizacion;

public class administrativos extends persona{

    String puesto,departamento;
    float salario;
    public administrativos(String nombre, String apellido, String id, String edad,String puesto,String departamento,String salario) {
        super(nombre, apellido, id, edad);
        this.nombre = nombre;
        this.apellido = apellido;
        this.id = Integer.parseInt(id);
        this.edad = Integer.parseInt(edad);
        this.puesto = puesto;
        this.departamento = departamento;
        this.salario = Float.parseFloat(salario);
    }

    public String getpuesto(){
        return puesto;
    }
    public void setpueesto(String puesto){
        this.puesto = puesto;
    }

    public String getdepartamento(){
        return departamento;
    }
    public void setdepartamento(String departamento){
        this.departamento = departamento;
    }

    public float getsalario(){
        return salario;
    }
    public void setsalario(float salario){
        this.salario = salario;
    }

    public void admin(){
        System.out.print("\nMuchas gracias");
    }
}
