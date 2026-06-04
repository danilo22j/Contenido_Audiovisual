package Vista;

import Modelo.*;
import Controlador.Controlador;
import java.util.List;
import java.util.Scanner;

public class MenuConsola {
    private List<ContenidoAudiovisual> inventario;
    private String rutaArchivo;
    private Scanner entrada;

    public MenuConsola(String rutaArchivo) {
        this.rutaArchivo = rutaArchivo;
        this.entrada = new Scanner(System.in);
        // Carga los datos del archivo CSV al arrancar el programa
        this.inventario = Controlador.leerArchivo(rutaArchivo);
    }

    public void desplegarMenu() {
        int opcion = 0;
        do {
            System.out.println("====== SISTEMA DE GESTIÓN AUDIOVISUAL ======");
            System.out.println("=============================================");
            System.out.println("1. Mostrar catalogo completo");
            System.out.println("2. Registrar una Pelicula");
            System.out.println("3. Registrar una Serie de TV");
            System.out.println("4. Registrar un Documental");
            System.out.println("5. Agregar Temporada a una Serie existente");
            System.out.println("6. Guardar cambios y Salir");
            System.out.print("Seleccione una opción (1-6): ");
            
            try {
                opcion = Integer.parseInt(entrada.nextLine());
                switch (opcion) {
                    case 1:
                        mostrarCatalogo();
                        break;
                    case 2:
                        registrarPelicula();
                        break;
                    case 3:
                        registrarSerie();
                        break;
                    case 4:
                        registrarDocumental();
                        break;
                    case 5:
                        anexarTemporadaASerie();
                        break;
                    case 6:
                    	finalizarPrograma();
                        break;
                    default:
                        System.out.println("Opcion invalida. Ingrese un numero del 1 al 6.\n");
                }
            } catch (NumberFormatException e) {
                System.out.println("Error: Debe ingresar un numero entero valido.\n");
            }
        } while (opcion != 6);
    }

    private void mostrarCatalogo() {
        System.out.println("\n--- CATÁLOGO AUDIOVISUAL ACTUAL ---");
        if (inventario.isEmpty()) {
            System.out.println("El catálogo está vacío actualmente.\n");
        } else {
            // 
            for (ContenidoAudiovisual contenido : inventario) {
                contenido.mostrarDetalles(); 
            }
        }
    }

    private void registrarPelicula() {
        System.out.println("\n--- Registrar nueva Pelicula ---");
        try {
            System.out.print("Titulo: "); 
            String tituloPelicula = entrada.nextLine();
            System.out.print("Duracion (en minutos): "); 
            int duraccionPelicula = Integer.parseInt(entrada.nextLine());
            System.out.print("Genero: "); 
            String generoPelicula = entrada.nextLine();
            System.out.print("Estudio cinematografico: "); 
            String estudioPelicula = entrada.nextLine();
            System.out.print("Nombre del Actor Principal (Vacio si son varios): "); 
            String nombreActor = entrada.nextLine();

            Pelicula pelicula = new Pelicula(tituloPelicula, duraccionPelicula, generoPelicula, estudioPelicula);
            if (!nombreActor.trim().isEmpty()) {
                pelicula.setActorPrincipal(new Actor(nombreActor));
            }
            
            inventario.add(pelicula);
            System.out.println("Pelicula agregada exitosamente al inventario.\n");
        } catch (NumberFormatException e) {
            System.out.println("Error: La duración debe ser un número entero. Registro cancelado.\n");
        }
    }

    private void registrarSerie() {
        System.out.println("\n--- Regristrar nueva Serie de TV ---");
        try {
            System.out.print("Titulo: "); 
            String tituloSerie = entrada.nextLine();
            System.out.print("Duracion (en minutos): "); 
            int duracionSerie = Integer.parseInt(entrada.nextLine());
            System.out.print("Genero: "); 
            String generoSerie = entrada.nextLine();
            System.out.print("Cantidad total de temporadas estimadas: "); 
            int temporada = Integer.parseInt(entrada.nextLine());

            // Crea la serie sin temporadas iniciales
            SerieDeTV nuevaSerie = new SerieDeTV(tituloSerie, duracionSerie, generoSerie, temporada);
            inventario.add(nuevaSerie);
            System.out.println("Serie de TV agregada. Use la opción 5 para añadir temporadas detalladas.\n");
        } catch (NumberFormatException e) {
            System.out.println("Error: Los valores numéricos son incorrectos. Registro cancelado.\n");
        }
    }

    private void registrarDocumental() {
        System.out.println("\n--- Registrar nuevo Documental ---");
        try {
            System.out.print("Titulo: "); 
            String tituloDocumental = entrada.nextLine();
            System.out.print("Duracion (en minutos): "); 
            int duracionDocumental = Integer.parseInt(entrada.nextLine());
            System.out.print("Genero: "); 
            String generoDocumental = entrada.nextLine();
            System.out.print("Tema central del documental: "); 
            String temaDocumental = entrada.nextLine();
            System.out.print("Nombre del Investigador o Detective (Vacio para Anonimo): "); 
            String investigadorDocumental = entrada.nextLine();

            Documental doc = new Documental(tituloDocumental, duracionDocumental, generoDocumental, temaDocumental);
            if (!investigadorDocumental.trim().isEmpty()) {
                doc.setDetective(new Investigador(investigadorDocumental));
            }
            
            inventario.add(doc);
            System.out.println("Documental agregado exitosamente.\n");
        } catch (NumberFormatException e) {
            System.out.println("Error: La duracion debe ser un numero entero. Registro cancelado.\n");
        }
    }

    private void anexarTemporadaASerie() {
        System.out.println("\n--- Acoplar temporada de SerieTV existente ---");
        try {
            System.out.print("Ingrese el ID de la Serie de TV: ");
            int idBuscado = Integer.parseInt(entrada.nextLine());
            
            SerieDeTV serieEncontrada = buscarSeriePorId(idBuscado);
            
            if (serieEncontrada != null) {
                System.out.print("Numero de temporada que va a agregar: "); 
                int num = Integer.parseInt(entrada.nextLine());
                System.out.print("Cantidad de episodios de esta temporada: "); 
                int eps = Integer.parseInt(entrada.nextLine());
                
                // Aplicamos composición real agregando el objeto a su lista interna
                serieEncontrada.agregarTemporada(num, eps);
                System.out.println("Temporada acoplada con exito a la serie '" + serieEncontrada.getTitulo() + "'.\n");
            } else {
                System.out.println("Error: No se encontro ninguna Serie de TV con el ID " + idBuscado + ".\n");
            }
        } catch (NumberFormatException e) {
            System.out.println("Error: Ingrese valores numericos validos. Operacion cancelada.\n");
        }
    }
    
    private SerieDeTV buscarSeriePorId(int id) {
        for (ContenidoAudiovisual c : inventario) {
            if (c instanceof SerieDeTV && c.getId() == id) {
                return (SerieDeTV) c;
            }
        }
        return null;
    }
    
    private void finalizarPrograma() {
        System.out.println("\nGuardando datos en el archivo CSV...");
        Controlador.guardarArchivo(rutaArchivo, inventario);
        System.out.println("¡Sistema cerrado exitosamente!");
    }
}
