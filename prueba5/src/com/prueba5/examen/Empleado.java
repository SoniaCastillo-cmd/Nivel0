package com.prueba5.examen;


	//1.-Crea una clase llamada Empleado que represente a un trabajador de una empresa.
public class Empleado {
	//2.-Genera los siguientes atributos: privado tipo cadena para el nombre, privado 
	//Double para el salario, privado Integer para la antiguedad y el último será público
	//tipo cadena para el departamento que debes inicializarlo como "General".
	private String nombre;
	private Double salario;
	private Integer antiguedad=0;
	public String departamento="General";
	//3.- Genera el constructor por defecto.
	public Empleado() {};
	//4.- Un constructor que reciba el nombre y el salario(la antiguedad empezará con su valor por defecto)
	public Empleado(String nombre, Double salario) {
		this.nombre=nombre;
		this.salario=salario;
	}
	//5.- Crea Getters y Setters únicamente para el nombre y salario.
	//En el Setter de salario, añade una condicion, solo se actualiza si el nuevo salario es mayor a 0.
	
	public String getNombre() { 
		return nombre; 
	}
	public void setNombre(String nombre) {
		this.nombre=nombre;
	}
	
	public Double getSalario() { 
		return salario;
	}
	public void setSalario(Double nuevoSalario) {
		if(nuevoSalario >0) {
			this.salario=nuevoSalario;
		}else {
			System.out.println("Error: el salario debe ser positivo");
		}
	}

	//6.- Crea un método llamado promocionar.
		//Sumar +1 al atributo antiguedad.
		//Aumentar el salario en un 15% fijo, (multiplicar el salario por 1.15)
		//imprimir por consola "Felicidades [nombre], has ascendido"
		
		public void promocionar() {
			this.antiguedad=this.antiguedad+1;
			this.salario=this.salario*1.15;
			System.out.println("Felicidades " + this.nombre + ", has ascendido.");
		}
		
		
		@Override
		public String toString() {
			return "Empleado [salario=" + salario + ", antiguedad=" + antiguedad + "]";
		}
		
		
		
			//Método Main
	//6.- Crea un empleado llamado "Kimberly" con un salario de 2000.0
		//Llama al método promocionar()
		//Imprime el toString() para ver cómo quedó el salario y los años después del ascenso

		public static void main(String[] args) {
			Empleado e1 = new Empleado("Kimberly", 2000.0) ;
				e1.promocionar();
			System.out.println(e1);
				
		}			
}
