package mandos;

public class TurnedOffException extends Exception {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	@Override
	public String toString() {
		return "ERROR: El mando está apagado";
	}
}
