package Modelo;

import java.util.ArrayList;
import java.util.List;

// Subclase SerieDeTV que extiende de ContenidoAudiovisual
public class SerieDeTV extends ContenidoAudiovisual {
	private int temporadas; // Cantidad total declarada
	private List<Temporada> listaTemporadas; // Colección para Composición real

	public SerieDeTV(String titulo, int duracionEnMinutos, String genero, int temporadas){
		super(titulo, duracionEnMinutos, genero);
		this.temporadas = temporadas;
		this.listaTemporadas = new ArrayList<>();
	}

	// Constructor nuevo para leer desde el archivo CSV ID fijo
	public SerieDeTV(int id, String titulo, int duracionEnMinutos, String genero, int temporadas){
		super(id, titulo, duracionEnMinutos, genero);
		this.temporadas = temporadas;
		this.listaTemporadas = new ArrayList<>();
	}

	public int getTemporadas() {
		return temporadas;
	}

	public void setTemporadas(int temporadas) {
		this.temporadas = temporadas;
	}

	// Getter para poder exportar o recorrer las temporadas desde el Gestor de Archivos
	public List<Temporada> getListaTemporadas() {
		return listaTemporadas;
	}

	// Metodo para la Composicion (Crea e inserta dinamicamente en la lista)
	public void agregarTemporada(int numero, int episodios) {
		this.listaTemporadas.add(new Temporada(numero, episodios));
	}

	@Override
	public void mostrarDetalles() {
		System.out.println("Detalles de la Serie:");
		System.out.println("ID: " + getId());
		System.out.println("Título: " + getTitulo());
		System.out.println("Duración en minutos: " + getDuracionEnMinutos());
		System.out.println("Género: " + getGenero());
		System.out.println("Total Temporadas Declaradas: " + this.temporadas);

		// Muestra todas las temporadas registradas o avisa si esta vacia
		if (!listaTemporadas.isEmpty()) {
			System.out.println("Temporadas Registradas:");
			for (Temporada temp : listaTemporadas) {
				System.out.println(" - " + temp.getInfo());
			}
		} else {
			System.out.println("No hay nuevas temporadas registradas.");
		}
		System.out.println();
	}
}
