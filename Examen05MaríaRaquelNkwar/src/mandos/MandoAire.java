package mandos;

public class MandoAire extends Mando implements SubirBajarVelocidad {
	private modos modo = modos.FRIO;
	private double temperatura;
	private int velocidadVentilador = 0;
	
	public enum modos{
		FRIO, CALOR
	}

	public MandoAire(String modelo, double precio, boolean estadoMando, modos modo, double temperatura,
			int velocidadVentilador) throws NullStringException, NegativeNumberException {
		super(modelo, precio, estadoMando);
		setModo(modo);
		setTemperatura(temperatura);
		setVelocidadVentilador(velocidadVentilador);
	}

	public modos getModo() {
		return modo;
	}

	public void setModo(modos modo) {
		this.modo = modo;
	}

	public double getTemperatura() {
		return temperatura;
	}

	//He considerado que la temperatura máxima del ventilador sea de 35 grados
	public void setTemperatura(double temperatura) throws NegativeNumberException {
		if (temperatura <= 35 && temperatura >= 0) {
			this.temperatura = temperatura;
		} else {
			throw new NegativeNumberException();
		}
	}

	public int getVelocidadVentilador() {
		return velocidadVentilador;
	}

	public void setVelocidadVentilador(int velocidadVentilador) throws NegativeNumberException {
		if (velocidadVentilador >= 0 && velocidadVentilador <= 5) {
			this.velocidadVentilador = velocidadVentilador;
		} else {
			throw new NegativeNumberException();
		}
	}
	
	/**
	 * Sube la velocidad del ventilador
	 */
	@Override
	public void subirVelocidad() throws TurnedOffException {
		if (!(estadoMando)) {
			throw new TurnedOffException();
		} else {
			velocidadVentilador++;
		}
	}

	/**
	 * Disminuye la velocidad del ventilador
	 */
	@Override
	public void bajarVelocidad() throws TurnedOffException {
		if (!(estadoMando)) {
			throw new TurnedOffException();
		} else {
			velocidadVentilador--;
		}
	}
	
	/**
	 * Devuelve, además de los datos de la clase Mando, los especificos de esta clase
	 */
	@Override
	public String toString() {
		String estado;
		
		if (modo == modos.FRIO) {
			estado = modos.FRIO.toString();
		} else {
			estado = modos.CALOR.toString();
		}
		
		return super.toString() + " Modo: " + estado + " Temperatura: " + temperatura + " Velocidad del ventilador: " + velocidadVentilador + "\n"; 
	}
}
