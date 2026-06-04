package Modelo;

public abstract class ContenidoAudiovisual {
	private static int contar = 0;
	private int id;
	private String titulo;
	private int duracionEnMinutos;
	private String genero;

	public ContenidoAudiovisual(String titulo, int duracionEnMinutos, String genero) {
		this.id = contar++;
		this.titulo = titulo;
		this.duracionEnMinutos = duracionEnMinutos;
		this.genero = genero;
	}

	public ContenidoAudiovisual(int id, String titulo, int duracionEnMinutos, String genero) {
		this.id = id;
		this.titulo = titulo;
		this.duracionEnMinutos = duracionEnMinutos;
		this.genero = genero;

		// Sincroniza el contador estático para evitar colisiones futuras
		if (id >= contar) {
			contar = id + 1;
		}
	}

	// Getter para el campo 'id' (no se proporciona el Setter ya que 'id' se asigna
	// en el constructor y parece ser inmutable)
	public int getId() {
		return id;
	}

	// Getter y Setters
	public String getTitulo() {
		return titulo;
	}

	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}

	public int getDuracionEnMinutos() {
		return duracionEnMinutos;
	}

	public void setDuracionEnMinutos(int duracionEnMinutos) {
		this.duracionEnMinutos = duracionEnMinutos;
	}

	public String getGenero() {
		return genero;
	}

	public void setGenero(String genero) {
		this.genero = genero;
	}

	public abstract void mostrarDetalles();
}