package entity;

public class Alumno {

	private String nombre,apellido,curso,ciclo;
	private Integer ID_MATRICULA;
	
	
	
	
	
	/**
	 * @param nombre
	 * @param apellido
	 * @param curso
	 * @param ciclo
	 * @param iD_MATRICULA
	 */
	public Alumno(String nombre, String apellido, String curso, String ciclo) {
		super();
		this.nombre = nombre;
		this.apellido = apellido;
		this.curso = curso;
		this.ciclo = ciclo;
	}
	/**
	 * @return the nombre
	 */
	public String getNombre() {
		return nombre;
	}
	/**
	 * @param nombre the nombre to set
	 */
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	/**
	 * @return the apellido
	 */
	public String getApellido() {
		return apellido;
	}
	/**
	 * @param apellido the apellido to set
	 */
	public void setApellido(String apellido) {
		this.apellido = apellido;
	}
	/**
	 * @return the curso
	 */
	public String getCurso() {
		return curso;
	}
	/**
	 * @param curso the curso to set
	 */
	public void setCurso(String curso) {
		this.curso = curso;
	}
	/**
	 * @return the ciclo
	 */
	public String getCiclo() {
		return ciclo;
	}
	/**
	 * @param ciclo the ciclo to set
	 */
	public void setCiclo(String ciclo) {
		this.ciclo = ciclo;
	}
	/**
	 * @return the iD_MATRICULA
	 */
	public Integer getID_MATRICULA() {
		return ID_MATRICULA;
	}
	/**
	 * @param iD_MATRICULA the iD_MATRICULA to set
	 */
	public void setID_MATRICULA(Integer iD_MATRICULA) {
		ID_MATRICULA = iD_MATRICULA;
	}
	
	
	
	
	
	
}
