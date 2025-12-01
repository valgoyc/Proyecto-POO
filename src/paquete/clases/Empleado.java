package paquete.clases;

public class Empleado extends Persona {
    protected String rol,usuario,password;
    // como todos los atributos son heredados, los pue protegidos en vez de privados como esta en el uml
    protected String id; 
    protected boolean loggedIn;
    private static int contadorEmpleados=0;

    public Empleado(String rol, String usuario, String password, int dni, String nombres, String apellidos) 
    {
        super(dni, nombres, apellidos);
        this.rol = rol;
        this.usuario = usuario;
        this.password = password;
        this.loggedIn = false; 
        
        contadorEmpleados++; 
        this.id = "E" + contadorEmpleados;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getRol() {
        return rol;
    }

    public void setRol(String rol) {
        this.rol = rol;
    }

    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
    

    public boolean login(String usuario, String password) {
        if (this.usuario.equals(usuario) && this.password.equals(password)) 
        {
            this.loggedIn = true;
            System.out.println("Login exitoso: " + nombres);
            return true;
        }
        else
        {
            System.out.println("Error en login");
            return false; 
        }
        
    }
    
    public void logout() {
        this.loggedIn = false;
        System.out.println("Logout " + nombres );
    }
    
    
    @Override
    public String verInfo() {
        return super.verInfo()+"Rol: "+this.rol
                +"\nUsuario: "+this.usuario
                +"\nPassword: "+this.password
                +"\nSesion: "+(loggedIn? "Activa": "Inactiva"); 
    }
    
    
}
