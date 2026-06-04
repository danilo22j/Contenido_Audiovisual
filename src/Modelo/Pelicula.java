package Modelo;

// Subclase Pelicula que extiende de ContenidoAudiovisual
public class Pelicula extends ContenidoAudiovisual {
    private String estudio;
    private Actor actorPrincipal;

    public Pelicula(String titulo, int duracionEnMinutos, String genero, String estudio) {
        super(titulo, duracionEnMinutos, genero);
        this.estudio = estudio;
    }
    
    // Constructor para Peliculas LEYENDO DEL CSV
    public Pelicula(int id, String titulo, int duracionEnMinutos, String genero, String estudio, Actor actorPrincipal) {
        super(id, titulo, duracionEnMinutos, genero); // Llama al constructor con ID fijo
        this.estudio = estudio;
        this.actorPrincipal = actorPrincipal;
    }

    public String getEstudio() {
        return estudio;
    }
    
    public Actor getActorPrincipal() {
		return actorPrincipal;
	}

	public void setEstudio(String estudio) {
        this.estudio = estudio;
    }
    
    public void setActorPrincipal(Actor actor) {
    	this.actorPrincipal = actor;
    }
    
    @Override
    public void mostrarDetalles() {        
        System.out.println("Detalles de la película:");
        System.out.println("ID: " + getId());
        System.out.println("Título: " + getTitulo());
        
        // Si actorPrincipal no es nulo muestra su nombre de lo contrario muestra "Varios"
        String nombreActor = (actorPrincipal != null) ? actorPrincipal.getNombre() : "Varios";
        System.out.println("Actor Principal: " + nombreActor);
        
        System.out.println("Duración en minutos: " + getDuracionEnMinutos());
        System.out.println("Género: " + getGenero());
        System.out.println("Estudio: " + estudio);
        System.out.println();
    }
}