package organizacion;

public class persona {

    int id;
    int edad;

    String nombre,apellido;

    public persona(String nombre,String apellido,String id,String edad){
        this.nombre = nombre;
        this.apellido = apellido;
        this.id = Integer.parseInt(id);
        this.edad = Integer.parseInt(edad);
    }

    public String getnombre(){
        return nombre;
    }
    public void setnombre(String nombre){
        this.nombre = nombre;
    }

    public String getapellido(){
        return apellido;
    }
    public void setapellido(String apellido){
        this.apellido = apellido;
    }

    public int getid(){
        return id;
    }
    public void setid(int id){
        this.id = id;
    }

    public int getedad(){
        return edad;
    }
    public void setedad(int edad){
        this.edad = edad;
    }

}
