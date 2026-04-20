package mandos;

public class MandoTv extends Mando implements SubirBajarVolumen {
	private String canal;
	private int volumen;
	
	public MandoTv(String modelo, double precio, boolean estadoMando, String canal, int volumen)
			throws NullStringException, NegativeNumberException {
		super(modelo, precio, estadoMando);
		setCanal(canal);
		setVolumen(volumen);
	}

	public String getCanal() {
		return canal;
	}

	public void setCanal(String canal) throws NullStringException{
		if (canal != null && canal != " ") {
			this.canal = canal;
		} else {
			throw new NullStringException();
		}
	}

	public int getVolumen() {
		return volumen;
	}

	public void setVolumen(int volumen) throws NegativeNumberException {
		if (volumen >= 0) {
			this.volumen = volumen;
		} else {
			throw new NegativeNumberException();
		}
	}

	/**
	 * Sube el volumen de la TV
	 */
	@Override
	public void subirVolumen() throws TurnedOffException {
		if (!(estadoMando)) {
			throw new TurnedOffException();
		} else {
			volumen += 5;
		}
	}

	/**
	 * Baja el volumen de la TV
	 */
	@Override
	public void bajarVolumen() throws TurnedOffException {
		if (!(estadoMando)) {
			throw new TurnedOffException();
		} else {
			volumen -= 5;
		}
	}
	
	/**
	 * Añade a los datos de la superclase mando los de esta clase MandoTV
	 */
	@Override
	public String toString() {
		return super.toString() + " Canal: " + canal + " Volumen: " + volumen + "\n";
	}
}
