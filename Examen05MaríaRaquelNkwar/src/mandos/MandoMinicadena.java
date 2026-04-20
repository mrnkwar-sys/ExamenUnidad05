package mandos;

public class MandoMinicadena extends Mando implements SubirBajarVolumen {
	private int volumen;

	public MandoMinicadena(String modelo, double precio, boolean estadoMando, int volumen)
			throws NullStringException, NegativeNumberException {
		super(modelo, precio, estadoMando);
		setVolumen(volumen);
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
	 * Sube el volumen de la minicadena
	 */
	@Override
	public void subirVolumen() throws TurnedOffException {
		if (!(estadoMando)) {
			throw new TurnedOffException();
		} else{
			volumen += 10;
		}
	}

	/**
	 * Baja el volumen de la minicadena
	 */
	@Override
	public void bajarVolumen() throws TurnedOffException {
		if (!(estadoMando)) {
			throw new TurnedOffException();
		} else{
			volumen -= 10;
		}
	}
	
	/**
	 * Devuelve, además de los datos de la clase Mando, los especificos de esta clase
	 */
	@Override
	public String toString() {
		return super.toString() + " Volumen: " + volumen + "\n";
	}
}
