import java.util.List;
import java.util.Scanner;
import java.util.InputMismatchException;
public class Prestamo {
    public Usuario usuario;
    public Libro[] libros=new Libro[2];
    public String estado;
    private String id;
    Scanner sc = new Scanner(System.in);
    public Prestamo(Usuario u, String id){
        this.usuario=u;
        this.estado="No devuelto";
        this.id=id;
    }
    public String getID(){
        return id;
    }
    public void setEstado(String e){
         this.estado=e;
    }
    public void solicitarLibro(List<Libro> biblioteca){
        System.out.println("¿Cuantos libros desea solicitar?");
        int num=0;
        try {
            num = sc.nextInt();
            sc.nextLine();
        } catch (InputMismatchException e) {
            System.out.println("Ingrese un numero entero");
            sc.next(); 
            return;
        }
        if(num<=2){
            for(int i=0 ;i<num;i++){
                System.out.println("ID del libro que se solicita:");
                String soli = sc.nextLine();
                boolean encontrado=false;
                for(int j=0;j<biblioteca.size();j++){
                    if(biblioteca.get(j).getID().equals(soli.toUpperCase())){
                        Libro l=biblioteca.get(j);
                        encontrado=true;
                        if(l.disponible==true){
                            libros[i]=l;
                            l.prestar();
                            break;
                        } else{
                            System.out.println("El libro no esta disponible");
                            libros[i]=null;
                            break;
                        }
                    }else{
                        encontrado=false;
                    }
                }
                if (!encontrado){
                    System.out.println("El libro no se encuentra en la biblioteca");
                    libros[i]=null;
                }
            }
        } else {
            System.out.println("Solo se puede pedir un maximo de 2 libros");
        }
    }
    public void infoPrestamo(){
        System.out.println("Propietario: "+usuario.nombre+" | Estado: "+estado+" | ID: "+id);
    }
}
