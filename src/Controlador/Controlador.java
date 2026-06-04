package Controlador;

import Modelo.*;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class Controlador {

	public static List<ContenidoAudiovisual> leerArchivo(String rutaArchivo) {
		List<ContenidoAudiovisual> listaContenidos = new ArrayList<>();

		try (BufferedReader br = new BufferedReader(new FileReader(rutaArchivo))) {
			String linea;
			while ((linea = br.readLine()) != null) {
				if (linea.trim().isEmpty())
					continue;

				// Llamamos al metodo de separar por comas los datos ingresados
				String[] campos = limpiarCamposCSV(linea);

				// Extraer el tipo en mayúsculas sin espacios remanentes
				String tipo = campos[0].toUpperCase();

				switch (tipo) {
				case "PELICULA":
					listaContenidos.add(crearPeliculaDesdeCSV(campos));
					break;

				case "SERIEDETV":
					listaContenidos.add(crearSerieDesdeCSV(campos));
					break;

				case "DOCUMENTAL":
					listaContenidos.add(crearDocumentalDesdeCSV(campos));
					break;

				default:
					System.out.println("Tipo de contenido no reconocido en el CSV: '" + tipo + "'");
				}
			}
		} catch (FileNotFoundException e) {
			System.out.println("Archivo no encontrado. Se creara uno nuevo al guardar.");
		} catch (IOException e) {
			System.err.println("Error al leer el archivo: " + e.getMessage());
		} catch (Exception e) {
			System.err.println("Error de casteo o formato en el CSV: " + e.getMessage());
		}
		return listaContenidos;
	}
	
	//Metodo de separar por comas los datos ingresados y limpia las cacillas vacias
	private static String[] limpiarCamposCSV(String linea) {
		String[] camposRaw = linea.split(",");
		String[] camposLimpios = new String[camposRaw.length];
		for (int i = 0; i < camposRaw.length; i++) {
			camposLimpios[i] = camposRaw[i].trim();
		}
		return camposLimpios;
	}
	
	//Metodo de Ingresar Pelicula
	 private static Pelicula crearPeliculaDesdeCSV(String[] campos) {
	        int id = Integer.parseInt(campos[1]);
	        String titulo = campos[2];
	        int duracion = Integer.parseInt(campos[3]);
	        String genero = campos[4];
	        String estudio = campos[5];
	        String nomActor = campos[6];
	        
	        Actor actor = (nomActor.equalsIgnoreCase("Varios") || nomActor.isEmpty()) ? null : new Actor(nomActor);
	        return new Pelicula(id, titulo, duracion, genero, estudio, actor);
	    }

	//Metodo de Ingresar Serie de TV
	    private static SerieDeTV crearSerieDesdeCSV(String[] campos) {
	        int id = Integer.parseInt(campos[1]);
	        String titulo = campos[2];
	        int duracion = Integer.parseInt(campos[3]);
	        String genero = campos[4];
	        int temporadas = Integer.parseInt(campos[5]);
	        
	        SerieDeTV serie = new SerieDeTV(id, titulo, duracion, genero, temporadas);
	        
	        if (campos.length > 6 && !campos[6].isEmpty()) {
	            procesarTemporadasSerie(serie, campos[6]);
	        }
	        return serie;
	    }

	  //Metodo de Ingresar los detalles de las temporadas en las Series de TV
	    private static void procesarTemporadasSerie(SerieDeTV serie, String datosTemporadas) {
	        String[] tRaw = datosTemporadas.split(";");
	        for (String t : tRaw) {
	            String[] datos = t.split("-");
	            if (datos.length == 2) {
	                int num = Integer.parseInt(datos[0].trim());
	                int eps = Integer.parseInt(datos[1].trim());
	                serie.agregarTemporada(num, eps);
	            }
	        }
	    }
	    
	  //Metodo de Ingresar Documental
	    private static Documental crearDocumentalDesdeCSV(String[] campos) {
	        int id = Integer.parseInt(campos[1]);
	        String titulo = campos[2];
	        int duracion = Integer.parseInt(campos[3]);
	        String genero = campos[4];
	        String tema = campos[5];
	        String nomInv = campos[6];
	        
	        Investigador inv = (nomInv.equalsIgnoreCase("Anonimo") || nomInv.isEmpty()) ? null : new Investigador(nomInv);
	        return new Documental(id, titulo, duracion, genero, tema, inv);
	    }

	//Guarda la lista actual de los datos en el archivo CSV.
	public static void guardarArchivo(String rutaArchivo, List<ContenidoAudiovisual> listaContenidos) {
		try (BufferedWriter bw = new BufferedWriter(new FileWriter(rutaArchivo))) {
			for (ContenidoAudiovisual contenido : listaContenidos) {

				if (contenido instanceof Pelicula) {
					Pelicula p = (Pelicula) contenido;
					// Extraer nombre del actor de forma segura
					String actorNom = (p.getActorPrincipal() != null) ? p.getActorPrincipal().getNombre() : "Varios";

					// Construir la línea CSV
					String linea = String.format("PELICULA,%d,%s,%d,%s,%s,%s", p.getId(), p.getTitulo(),
							p.getDuracionEnMinutos(), p.getGenero(), p.getEstudio(), actorNom);

					bw.write(linea);
					bw.newLine();
				} else if (contenido instanceof SerieDeTV) {
					SerieDeTV s = (SerieDeTV) contenido;

					// Serializar la lista de temporadas a formato "num-ep;num-ep"
					StringBuilder sb = new StringBuilder();
					for (int i = 0; i < s.getListaTemporadas().size(); i++) {
						Temporada t = s.getListaTemporadas().get(i);
						sb.append(t.getNumero()).append("-").append(t.getEpisodios());
						if (i < s.getListaTemporadas().size() - 1)
							sb.append(";");
					}

					String linea = String.format("SERIEDETV,%d,%s,%d,%s,%d,%s", s.getId(), s.getTitulo(),
							s.getDuracionEnMinutos(), s.getGenero(), s.getTemporadas(), sb.toString());

					bw.write(linea);
					bw.newLine();
				} else if (contenido instanceof Documental) {
					Documental d = (Documental) contenido;
					String nombreInv = (d.getDetective() != null) ? d.getDetective().getNombre() : "Anonimo";

					String linea = String.format("DOCUMENTAL,%d,%s,%d,%s,%s,%s", d.getId(), d.getTitulo(),
							d.getDuracionEnMinutos(), d.getGenero(), d.getTema(), nombreInv);

					bw.write(linea);
					bw.newLine();
				}
			}
			System.out.println("Datos sincronizados y guardados en " + rutaArchivo);
		} catch (IOException e) {
			System.err.println("Error al guardar el archivo: " + e.getMessage());
		}
	}
}
