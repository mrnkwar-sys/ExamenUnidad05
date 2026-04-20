package mandos;

public class MandoAspiradora extends Mando implements SubirBajarVelocidad {
	private int velocidadAspiracion = 0;

	public MandoAspiradora(String modelo, double precio, boolean estadoMando, int velocidadAspiracion)
			throws NullStringException, NegativeNumberException {
		super(modelo, precio, estadoMando);
		setVelocidadAspiracion(velocidadAspiracion);
	}

	public int getVelocidadAspiracion() {
		return velocidadAspiracion;
	}

	public void setVelocidadAspiracion(int velocidadAspiracion) throws NegativeNumberException {
		if (velocidadAspiracion >= 0 && velocidadAspiracion <= 3) {
			this.velocidadAspiracion = velocidadAspiracion;
		} else {
			throw new NegativeNumberException();
		}
	}
	
	/**
	 * Sube la velocidad de aspiración
	 */
	@Override
	public void subirVelocidad() throws TurnedOffException {
		if (!(estadoMando)) {
			throw new TurnedOffException();
		} else {
			velocidadAspiracion++;
		}
	}

	/**
	 * Disminuye la velocidad de aspiración
	 */
	@Override
	public void bajarVelocidad() throws TurnedOffException {
		if (!(estadoMando)) {
			throw new TurnedOffException();
		} else {
			velocidadAspiracion--;
		}
	}
	
	 /**
	  * Devuelve, además de los datos de la clase Mando, los especificos de esta clase
	  */
	@Override
	public String toString() {
		return super.toString() + " Velocidad de aspiración: " + velocidadAspiracion + "\n";
	}
}
