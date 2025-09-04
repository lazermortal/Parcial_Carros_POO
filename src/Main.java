import accidentes.*;
import com.sun.security.jgss.GSSUtil;

import java.util.ArrayList;
import java.util.Scanner;
public class Main {

    public static void menu(){
        System.out.println("Bienvenido al menu, elija una opcion:\n1 encuentre la marca mas vendida\n2 encuentre la marca con mas incidentes\n" +
                "3 cual es el pais de origen mas comun y cuantos carros tiene\n4 Mostrar los incidentes de cada dueño\n5 salir del menu\n6 crear carro\n7 ingresar un Conductor\n8 crear comentario\n9 crear Marca\n10 reportar Incidente");

    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        //todo menu y las consultas
        ArrayList<Marca> marcas = new ArrayList<Marca>();
        ArrayList<Comentario> comentarios = new ArrayList<Comentario>();
        ArrayList<Carro> carros = new ArrayList<Carro>();
        ArrayList<Dueno> duenos = new ArrayList<Dueno>();
        ArrayList<Incidente> incidentes = new ArrayList<Incidente>();

        Marca marca0 = new Marca(0L,"nissan","colombia");
        marcas.add(marca0);
        Marca marca = new Marca(1L,"ford","colombia");
        marcas.add(marca);
        Marca marca1 = new Marca(2L,"ferrari","peru");
        marcas.add(marca1);
        Marca marca2 = new Marca(3L,"mazda","argentina");
        marcas.add(marca2);
        Dueno dueno = new Dueno(1028L,"pepe","caberga","123");
        duenos.add(dueno);
        Dueno dueno1 = new Dueno(1027L,"juan","genitales","456");
        duenos.add(dueno1);
        Dueno dueno2 = new Dueno(1026L,"sara","naranjo","789");
        duenos.add(dueno2);
        Carro carro = new Carro("123abc","buenisimo",2024);
        carros.add(carro);
        marca.agregarCarro(carro);
        dueno1.vincularCarro(carro);
        Carro carro1 = new Carro("321cba","fake",2023);
        carros.add(carro1);
        marca1.agregarCarro(carro1);
        dueno2.vincularCarro(carro1);
        Carro carro2 = new Carro("000zzz","god",2026);
        carros.add(carro2);
        marca2.agregarCarro(carro2);
        dueno.vincularCarro(carro2);
        Carro carro3 = new Carro("999GGG","ultimate",2025);
        carros.add(carro3);
        marca.agregarCarro(carro3);
        dueno1.vincularCarro(carro3);
        Incidente incidente = new Incidente(10L,"mortal","10 de marzo","123");
        dueno.agregarIncidente(incidente);
        incidentes.add(incidente);
        Incidente incidente1 = new Incidente(20L,"Leve","7 de diciembre","789");
        incidentes.add(incidente1);
        dueno2.agregarIncidente(incidente1);
        carro.vincularDueno(dueno);
        carro1.vincularDueno(dueno1);
        carro2.vincularDueno(dueno2);
        Incidente incidente2 = new Incidente(30L,"medio","15 de marzo","333");
        incidentes.add(incidente2);
        dueno2.agregarIncidente(incidente2);
        boolean sali = false;
        while(!sali) {
            menu();
            int opcion = Integer.parseInt(sc.nextLine());
            switch (opcion) {
                case 1:
                    int max = 0;
                    String mark = "";
                    for (int i = 0; i < marcas.size(); i++) {
                        if (marcas.get(i).getCarros().size() > max) {
                            max = marcas.get(i).getCarros().size();
                            mark = marcas.get(i).getNombre();
                        }

                    }
                    System.out.println("la marca " + mark + " es la que tiene mas carros con una cantidad de " + max);
                    break;
                case 2:
                    int maxz = 0;
                    String markz = "";

                    for (int i = 0; i < marcas.size(); i++) {
                        int total=0;
                        for (int j = 0; j < marcas.get(i).getCarros().size(); j++) {

                            for (int z = 0; z < marcas.get(i).getCarros().get(j).getDuenos().size(); z++) {
                                    if(!marcas.get(i).getCarros().get(j).getDuenos().get(z).getIncidente().isEmpty()) {
                                        total = marcas.get(i).getCarros().get(j).getDuenos().get(z).getIncidentes().size();
                                    }
                                }

                            }
                        if(total>maxz){
                            maxz = total;
                            markz = marcas.get(i).getNombre();

                        }

                    }
                    System.out.println("la marca con mas incidentes es " + markz);

                    break;
                case 3:
                    int max3 = 0;
                    String mark3 = "";
                    for (int i = 0; i < marcas.size(); i++) {
                        int piedra = 0;
                        for (int j = 0; j < marcas.size(); j++) {
                            if (marcas.get(i).getPais().equalsIgnoreCase(marcas.get(j).getPais())) {
                                piedra++;
                            }

                        }
                        if (piedra > max3) {
                            max3 = piedra;
                            mark3 = marcas.get(i).getPais();
                        }
                    }
                    int cont = 0;
                    for (int i = 0; i < marcas.size(); i++) {
                        if (marcas.get(i).getPais().equalsIgnoreCase(mark3)) {
                            cont+=marcas.get(i).getCarros().size();
                        }
                    }
                    System.out.println("el pais con mas marcas es " + mark3 + " con " + max3 + " marcas y " + cont + " carros");
                    break;
                case 4:

                    for (int i = 0; i < duenos.size(); i++) {
                        if (!duenos.get(i).getIncidente().isEmpty()) {
                            System.out.println("el conductor " + duenos.get(i).getNombre() + " se ha chocado " + duenos.get(i).getIncidente().size() + " veces y los datos de los accidentes fueron:");
                            for (int j = 0; j < duenos.get(i).getIncidente().size(); j++) {
                                System.out.println(duenos.get(i).getIncidente().get(j));
                            }
                        }
                    }
                    break;
                case 5:
                    sali=true;
                    break;
                case 6:
                    System.out.println("ingrese la placa del carro");
                    String placa = sc.nextLine();
                    System.out.println("ingrese el modelo del carro");
                    String modelo = sc.nextLine();
                    System.out.println("ingrese el anio de lanzamiento del carro");
                    int anioLanzamiento = Integer.parseInt(sc.nextLine());
                    Carro carrox = new Carro(placa, modelo, anioLanzamiento);
                    carros.add(carrox);
                    boolean salir = false;
                    while (!salir) {
                        System.out.println("de que marca es el carro?");
                        String marcaz = sc.nextLine();
                        for (int i = 0; i < marcas.size(); i++) {
                            if (marcas.get(i).getNombre().equalsIgnoreCase(marcaz)) {
                                marcas.get(i).agregarCarro(carrox);
                                salir = true;
                                break;
                            }
                        }
                        if (!salir) {
                            System.out.println("esta marca no existe");
                        }
                    }
                    break;
                case 7:
                    System.out.println("ingrese la cedula del conductor");
                    Long cedula = Long.parseLong(sc.nextLine());
                    System.out.println("ingrese el nombre del conductor");
                    String nombre = sc.nextLine();
                    System.out.println("ingrese el apellido del conductor");
                    String apellido = sc.nextLine();
                    System.out.println("ingrese el telefono del conductor");
                    String telefono = sc.nextLine();
                    Dueno duenox = new Dueno(cedula, nombre, apellido, telefono);
                    duenos.add(duenox);
                    boolean salir2 = false;
                    while (!salir2) {
                        System.out.println("como se llama la placa del carro que maneja el conductor");
                        String carroz = sc.nextLine();
                        for (int i = 0; i < carros.size(); i++) {
                            if (carros.get(i).getPlaca().equalsIgnoreCase(carroz)) {
                                salir2 = true;
                                carros.get(i).vincularDueno(duenox);
                                break;
                            }
                        }
                        if (!salir2) {
                            System.out.println("esta placa no existe, introduzca su placa de nuevo");
                        }
                    }
                    break;
                case 8:
                    System.out.println("ingrese la id del comentario");
                    long id = Long.parseLong(sc.nextLine());
                    System.out.println("ingrese el mensaje dentro del comentario");
                    String mensaje = sc.nextLine();
                    System.out.println("ingrese la fecha del comentario");
                    String fecha = sc.nextLine();
                    boolean salir3 = false;
                    while (!salir3) {
                        System.out.println("ingrese la placa del carro al cual le pertenece el comentario");
                        String comentario = sc.nextLine();
                        for(int i = 0; i < carros.size(); i++) {
                            if(carros.get(i).getPlaca().equalsIgnoreCase(comentario)) {
                                salir3 = true;
                                Comentario comentariox = new Comentario(id,mensaje,fecha,carros.get(i));
                                comentarios.add(comentariox);
                                carros.get(i).agregarComentario(comentariox);
                            }
                        }
                        if (!salir3) {
                            System.out.println("esta placa no existe, vuelva a intentarlo");
                        }
                    }
                    break;
                case 9:
                    System.out.println("ingrese la id de la marca");
                    long idMarca = Long.parseLong(sc.nextLine());
                    System.out.println("ingrese el nombre de la marca");
                    String nombreMarca = sc.nextLine();
                    System.out.println("ingrese el pais de la marca");
                    String paisMarca = sc.nextLine();
                    Marca marcax = new Marca(idMarca,nombreMarca,paisMarca);
                    marcas.add(marcax);
                    break;
                case 10:
                    System.out.println("ingrese el codigo del incidente");
                    long codigo = Long.parseLong(sc.nextLine());
                    System.out.println("ingrese el tipo de incidente");
                    String tipoIncidente = sc.nextLine();
                    System.out.println("ingrese el fecha del incidente");
                    String fechaIncidente = sc.nextLine();
                    System.out.println("ingrese el telefono del incidente");
                    String telefonoIncidente = sc.nextLine();
                    boolean salir4 = false;
                    while (!salir4) {
                        System.out.println("ingrese el nombre del conductor que provoco el incidente");
                        String conductor = sc.nextLine();
                        for(int i=0; i < duenos.size(); i++) {
                            if(duenos.get(i).getNombre().equalsIgnoreCase(conductor)) {
                                salir4 = true;
                                Incidente incidentex= new Incidente(codigo,tipoIncidente,fechaIncidente,telefonoIncidente);
                                duenos.get(i).agregarIncidente(incidentex);
                            }
                        }
                        if (!salir4) {
                            System.out.println("esta conductor no existe, vuelva a intentarlo");
                        }
                    }
                break;
                default:
                    System.out.println("ingrese una opcion valida del menu.");
                    break;
            }
        }

    }
}
