package com.prueba4.examen;

public class Libro {
	
	//1.-Un atributo privado de tipo entero para el id
	//Un atributo privado de tipo cadena de texto para el titulo
	//Un atributo protegido de tipo Double (Wrapper) para el precio
	//Un atributo público de tipo booleano llamado estaDisponible (inicialízalo como true
	private int id;
	private String titulo;
	protected Double precio;
	public boolean estaDisponible=true;
	
	//2.-Crea un constructor por defecto (vacío).
	//Crea un constructor completo que reciba todos los parámetros para inicializar los atributos.
	public Libro() {};
	
	public Libro(int id, String titulo, Double precio, boolean estaDisponible) {
		this.id=id;
		this.titulo=titulo;
		this.precio=precio;
		this.estaDisponible=estaDisponible;	
	}
	//3.-scribe los métodos Getter y Setter únicamente para el atributo id y titulo
	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}
	
	public String getTitulo() {
		return titulo;
	}
	public void setTitulo(String titulo) {
		this.titulo=titulo;
	}
	
	//4.- Crea un método público llamado aplicarDescuento que reciba un parámetro
	//Double porcentaje.
	//Dentro del método, crea una variable local que calcule el descuento.
	//Actualiza el atributo precio de la clase restándole ese descuento.
	//Muestra por consola un mensaje que diga: "Nuevo precio calculado".
	public void aplicarDescuento(Double porcentaje){
		
		Double cantidadARestar=this.precio*(porcentaje/100);
		this.precio=this.precio - cantidadARestar;
		System.out.println("Nuevo precio calculado");
		
	}
	//5.-Implementa el método toString() para que devuelva una cadena con el título y el precio del libro.
	@Override
	public String toString() {
		return "Libro [titulo=" + titulo + ", precio=" + precio + "]";
	}
	
	//6.-instancia (crea) un objeto de la clase Libro usando el constructor completo.
	//Llama al método aplicarDescuento pasando el valor 10.0.
	//Imprime el resultado del toString() de ese objeto.
	
	
	public static void main(String[] args) {
		Libro miLibro=new Libro(1,"Java para principiantes", 50.0, true);
		
		miLibro.aplicarDescuento(10.0);
		
		System.out.println(miLibro.toString());
	}

}
