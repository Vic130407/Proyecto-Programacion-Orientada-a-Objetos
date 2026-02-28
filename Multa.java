public class Multa {
    public double cantidad;
    private String id;
    public Usuario usuario;
    //Constructor para multas basicas o comunes como retraso en la devolucion
    public Multa(String id, Usuario usuario){
        this.cantidad=200;//Cantidad asignada a multas basicas
        this.id=id;//ID de las multas basicas
        this.usuario=usuario;
    }
    public Multa(double cantidad, String id, Usuario usuario){ 
        this.cantidad=cantidad;
        this.id=id;
        this.usuario=usuario;
    }
    public void infoMulta(){
        System.out.println("Propietario: "+usuario.nombre+" | Cantidad: "+cantidad+" | ID: "+id);
    }
}
