import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
public abstract class Usuario {
    public String nombre;
    public int edad;
    protected String id;
    public Prestamo prestamo=null;
    public Multa multa;
    Scanner sc=new Scanner(System.in);
    List<Multa> multas = new ArrayList<>();
    public Usuario(String id){
        this.nombre="Sin nombre";
        this.edad=1;
        this.id=id;
    }
    public Usuario(String nombre, int edad, String id){
        this.nombre=nombre;
        this.edad=edad;
        this.id=id;
    }
    public String getID(){
        return id;
    }
    public void setMulta(Multa m){
        this.multa=m;
        }
    public void setNombre(String n){
        this.nombre=n;
    }
    public void setEdad(int e){
        this.edad=e;
    }
    public void pedirPrestamo(Usuario u, String id, List b){
        this.prestamo = new Prestamo(u,id);
        prestamo.solicitarLibro(b);
        if(prestamo.libros[0]==null && prestamo.libros[1]==null){
            this.prestamo = null;
            System.out.println("Prestamo rechazado");
        }else{
            System.out.println("Prestamo registrado");
        }
    }
    public void devolverLibro(){
        System.out.println("Desea registrar la devolucion de los libros del prestamo "+prestamo.getID()+"?(y/n)");
        String res = sc.nextLine().toLowerCase();
        if("y".equals(res)){
            for (Libro libro : prestamo.libros) {
                if(libro!=null){
                    libro.setDisponible(true);
                }
            }
            prestamo.setEstado("Devuelto");
            System.out.println("Devolucion registrada");
            this.prestamo=null;
        }else{
         System.out.println("Solicitud cancelada");
        }
    }
    public abstract void agregarMulta(Multa m);
    public abstract void infoUsuario();
}
class UsuarioA extends Usuario{
    public UsuarioA(String nombre, int edad, String id){
        super(nombre, edad, id);
    }
    @Override
    public void agregarMulta(Multa m){
        this.multa=m;
        multas.add(m);
        System.out.println("Multa agregada al usuario: "+nombre);
    }
    @Override
    public void infoUsuario(){
        System.out.println("Nombre: "+nombre+" | Edad: "+edad+" | ID: "+id);
    }
}
class UsuarioM extends Usuario{
    public String telefono;
    public UsuarioM(String nombre, int edad, String id,String telefono){
        super(nombre,edad,id);
        this.telefono=telefono;
    }
    @Override
    public void agregarMulta(Multa m){
        this.multa=m;
        multas.add(m);
        System.out.println("El usuario es menor de edad, comuniquese con el numero: "+telefono+", para el pago de la multa");
    }
    @Override
    public void infoUsuario(){
    System.out.println("Nombre: "+nombre+" | Edad: "+edad+" | ID: "+id+" | Numero del tutor: "+telefono);
    }
}
