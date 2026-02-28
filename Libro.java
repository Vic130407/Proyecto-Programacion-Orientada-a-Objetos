public class Libro {
    public String titulo;
    public String autor;
    public String genero;
    public boolean disponible=true;
    private String id;
    public Libro(String titulo, String autor, String genero, String id){
        this.titulo=titulo;
        this.autor=autor;
        this.genero=genero;
        this.id=id;
    }
    public String getID(){
        return id;
    }
    public void setDisponible(Boolean d){
        this.disponible=d;
    }
    public void prestar(){
        this.disponible=false;
        System.out.println("El libro "+id+" ha sido agregado al prestamo");
    }
    public void infoLibro(){
        System.out.println("Titulo: "+titulo+" | Autor: "+autor+" | Genero: "+genero+" | ID: "+id);
    }
}
