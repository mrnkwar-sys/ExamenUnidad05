package mandos;

import java.lang.Comparable;

public class Mando implements Comparable<Mando>{
	protected String modelo;
	protected double precio;
	protected boolean estadoMando = false;
	
	public Mando(String modelo, double precio, boolean estadoMando) throws NullStringException, NegativeNumberException {
		setModelo(modelo);
		setPrecio(precio);
		setEstadoMando(estadoMando);
	}

	public String getModelo() {
		return modelo;
	}

	public void setModelo(String modelo) throws NullStringException {
		if (modelo != null && modelo != " ") {
			this.modelo = modelo;
		} else {
			throw new NullStringException();
		}
	}

	public double getPrecio() {
		return precio;
	}

	public void setPrecio(double precio) throws NegativeNumberException {
		if (precio >= 0) {
			this.precio = precio;
		} else {
			throw new NegativeNumberException();
		}
	}

	public boolean isEstadoMando() {
		return estadoMando;
	}

	public void setEstadoMando(boolean estadoMando) {
		this.estadoMando = estadoMando;
	}
	
	/**
	 * Comprueba si dos mandos son iguales en funcion del modelo
	 * @param otroMando El obejto con el que comparamos el mando
	 * @return True si ambos mandos tienen el mismo modelo
	 */
	public boolean equals(Mando otroMando) {
		return this.modelo.equalsIgnoreCase(otroMando.modelo);
	}
	
	/**
	 * Ordena los mandos en función del modelo (alfabéticamente)
	 * @param otroMando El obejto con el que comparamos el mando
	 * @return 1 si el mando es mayor alfabéticamente, -1 si es lo contrario, 0 si son el mismo modelo
	 */
	public int compareTo(Mando otroMando) {
		return this.modelo.compareTo(otroMando.modelo);
	}
	
	/**
	 * Devuelve una cadena con toda la información del mando
	 */
	public String toString() {
		String estado;
		
		if (estadoMando) {
			estado = " El mando está encendido";
		} else {
			estado = " El mando está apagado";
		}
		
		return "Modelo del mando: " + modelo + " Precio del mando: " + precio + estado;
	}
}
