package mandos;

public interface SubirBajarVolumen {
	public void subirVolumen() throws TurnedOffException;
	public void bajarVolumen() throws TurnedOffException;
}
