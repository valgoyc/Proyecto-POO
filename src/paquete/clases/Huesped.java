package paquete.clases;

import java.util.Random;

public class Huesped extends Persona implements Identificador{
    private String telefono,email;
    private String id;   // <- POR VER, CREO Q YA NO ES NECESARIO.

    public Huesped(int dni, String nombres, String apellidos, String telefono, String email) {
        super(dni, nombres, apellidos);
        this.telefono = telefono;
        this.email = email;
        asignarId();
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getId() { return id; }

    public void setId(String id) { this.id = id; }



    @Override
    public void asignarId() {
        Random rand= new Random();
        int num;
        num= rand.nextInt(10000,99999);
        this.id ="HUES-"+num;  
    }

    @Override
    public String verInfo() {
        return super.verInfo()+"===Datos de contacto del huesped=== "+"\nTelefono: "+this.telefono+"\nEmail: "+this.email+"\nID: "+this.id; 
    }
    
    
}
