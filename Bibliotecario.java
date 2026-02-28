import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;
import java.util.InputMismatchException;
public class Bibliotecario {
    Scanner sc= new Scanner(System.in);
    //se crean contadores para mas adelante mantener un registro en las IDs
    int conL=0;
    int conM=0;
    int conP=0;
    int conU=0;
    List<Usuario> registroUsuarios = new ArrayList<>();
    List<Libro> Biblioteca = new ArrayList<>();
    List<Prestamo> registroPrestamos = new ArrayList<>();
    List<Multa> registroMultas = new ArrayList<>();
    int opcion;
    public Multa ponerMulta(String id, Usuario u){
        System.out.println("Que tipo de multa desea poner? \n1.-Por defecto \n2.-Perzonalizada");
        Multa m=null;
        try{
            int n=sc.nextInt();    
            switch (n) {
                case 1 -> {
                    m = new Multa(id, u);
                    u.agregarMulta(m);
                }
                case 2 -> {
                    System.out.println("¿Cantidad de la multa? ");
                    try{
                        double cantidad=sc.nextDouble();
                        sc.nextLine();
                        m = new Multa(cantidad, id, u);
                        u.agregarMulta(m);
                    } catch (InputMismatchException e) {
                        System.out.println("Debe ingresar un número");
                        sc.next();
                    }
                }
                default -> {
                    System.out.println("Opcion no valida");
                    m=null;
                }
            }
        }catch (InputMismatchException e) {
            System.out.println("Debe ingresar un número");
            sc.next();
        }
        return m;
    }
    public void menuUsuario(){
        int opc=0;
        do{
            System.out.println("¿Que desea?"
                + "\n1) Agregar Usuario"
                + "\n2) Ver lista de usuarios"
                + "\n3) Solicitar prestamo para un usuario"
                + "\n4) Registrar devolucion de un prestamo"
                + "\n5) Poner una multa"
                + "\n6) Retroceder");
            try {
                opc = sc.nextInt();
                sc.nextLine(); 
            } catch (InputMismatchException e) {
                System.out.println("Ingrese un número entero");
                sc.next();
                continue;
            }
            switch(opc){
                case 1->{
                    try{
                    conU++;
                        System.out.println("Nombre del nuevo usuario: ");
                        String nombre=sc.nextLine(); 
                        System.out.println("Edad del nuevo usuario: ");
                        int edad=sc.nextInt();
                        sc.nextLine();
                        String id="US000"+conU;
                        if(edad<18){
                            System.out.println("Se a registrado a un usuario menor de edad, ingrese el numero del tutor:");
                            String telefono=sc.nextLine();
                            Usuario u = new UsuarioM(nombre, edad, id, telefono);
                            registroUsuarios.add(u);
                            System.out.println("Usuario registrado");
                        } else {
                            Usuario u = new UsuarioA(nombre, edad,id);
                            registroUsuarios.add(u);
                            System.out.println("Usuario registrado");
                        }
                    } catch (InputMismatchException e) {
                        System.out.println("Introduzca una edad valida");
                        sc.next();
                    }
                }
                case 2->{
                    System.out.println("Registro de usuarios: ");
                    for(int i=0;i<registroUsuarios.size();i++){
                        Usuario u=registroUsuarios.get(i);
                        u.infoUsuario();
                    }
                }
                case 3->{
                    System.out.println("Ingrese la ID del que solicita el prestamo (incluya letras y numeros):");
                    String ID= sc.nextLine();
                    boolean encontrado=true;
                    for (Usuario u : registroUsuarios) {
                        if(u.getID().equals(ID.toUpperCase())){
                            if(u.prestamo==null){
                                conP++;
                                String id = "PR000"+conP;
                                u.pedirPrestamo(u, id , Biblioteca);
                                registroPrestamos.add(u.prestamo);
                                encontrado=true;
                                break;
                            } else {
                                encontrado=true;
                                System.out.println("El usuario ya tiene un prestamo");
                                break;
                            }
                        } else{
                            encontrado=false;
                        }
                    }
                    if(encontrado==false){
                        System.out.println("Usuario no encontrado");
                    }
                }
                case 4-> {
                    System.out.println("Ingrese la ID del usuario que realizara la devolucion (incluya letras y numeros):");
                    String ID= sc.nextLine();
                    boolean encontrado=true;
                    for (Usuario u : registroUsuarios) {
                        if(u.getID().equals(ID.toUpperCase())){
                            if(u.prestamo!=null){
                                u.devolverLibro();
                                encontrado=true;
                                break;
                            }else {
                                System.out.println("El usuario no pesee ningun prestamo");
                                encontrado=true;
                                break;
                            }
                        } else {
                            encontrado=false;
                        }
                    }
                    if(encontrado==false){
                        System.out.println("Usuario no encontrado");
                    }                    
                }
                case 5-> {
                    System.out.println("Ingrese la ID del usuario que recibira la multa (incluya letras y numeros):");
                    String ID= sc.nextLine();
                    boolean encontrado=true;
                    for (Usuario u : registroUsuarios) {
                        if(u.getID().equals(ID.toUpperCase())){
                            conM++;
                            String id = "MU000"+conM;
                            Multa m=ponerMulta(id, u);
                            registroMultas.add(m);
                            encontrado=true;
                            break;
                        } else{
                            encontrado=false;
                        }
                    }
                    if(encontrado==false){
                        System.out.println("Usuario no encontrado");
                    }
                }
                case 6-> {
                    System.out.println("Volviendo al menu principal...");
                }
                default-> {
                    System.out.println("Opcion no valida");
                }
            }
        }while(opc!=6);
    }
    public void menuBiblioteca(){
        int opc;
        do {
            opc=0;
            System.out.println("¿Que desea?"
                   + "\n1) Agregar libros"
                   + "\n2) Ver biblioteca"
                   + "\n3) Retroceder");
            try {
                opc = sc.nextInt();
                sc.nextLine(); 
            } catch (InputMismatchException e) {
                System.out.println("Ingrese un numero valido");
                sc.next(); 
            }
            switch(opc){
                case 1->{
                    conL++;
                    System.out.println("Titulo del libro:");
                    String titulo=sc.nextLine();
                    System.out.println("Autor del libro:");
                    String autor=sc.nextLine();
                    System.out.println("Genero literario del libro:");
                    String genero=sc.nextLine();
                    String id="LB000"+conL;
                    Libro l=new Libro(titulo, autor, genero, id);
                    Biblioteca.add(l);
                }
                case 2->{
                     System.out.println("Biblioteca: ");
                    for(int i=0;i<Biblioteca.size();i++){
                        Libro l=Biblioteca.get(i);
                        l.infoLibro();
                    }
                }
                case 3->{
                    System.out.println("Regresando al menu principal...");
                }
                default->{
                    System.out.println("Opcion no valida");
                }
            }
        }while(opc!=3);
    }
    public void menu(){
        do{
           System.out.println("¿Que desea?"
                   + "\n1) Acceder a menu de libros"
                   + "\n2) Acceder a menu de usuarios"
                   + "\n3) Mostrar reporte de prestamos"
                   + "\n4) Mostrar reporte de multas"
                   + "\n5) Salir del programa"); 
           try {
                opcion = sc.nextInt();
                sc.nextLine(); 
            } catch (InputMismatchException e) {
                System.out.println("Ingrese un numero valido");
                sc.next();
            }
           switch(opcion){
               case 1->{
                   menuBiblioteca();
               }
               case 2-> {
                   menuUsuario();
               }
               case 3-> {
                   System.out.println("Reporte de Prestamos: ");
                    for(int i=0;i<registroPrestamos.size();i++){
                        Prestamo p=registroPrestamos.get(i);
                        if(p!=null){
                            p.infoPrestamo();
                        }
                    }
               }
               case 4-> {
                   System.out.println("Reporte de Multas: ");
                    for(int i=0;i<registroMultas.size();i++){
                        Multa m=registroMultas.get(i);
                        if(m!=null){
                            m.infoMulta();
                        }
                    }
               }
               case 5->{
                   System.out.println("cerrando el programa...");
               }
               default->{
                  System.out.println("Opcion no valida");
               }
           }
        }while(opcion!=5);        
    }
    public static void main(String[]args){
        Bibliotecario b=new Bibliotecario();
        b.menu();
    }
}
