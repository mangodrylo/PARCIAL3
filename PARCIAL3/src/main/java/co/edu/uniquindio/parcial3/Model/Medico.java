package co.edu.uniquindio.parcial3.Model;

public class Medico extends Persona {
    private String Id;


    public Medico(String nombre, String documento, String telefono, String correo, String Id) {
        super(nombre, documento, telefono, correo);
        this.Id = Id;
    }

    public String getId() {
        return Id;
    }


    public void setId(String id) {
        this.Id = id;
    }
}
