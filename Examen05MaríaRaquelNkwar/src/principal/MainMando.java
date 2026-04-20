package principal;

import java.util.Arrays;

import mandos.*;
import mandos.MandoAire.modos;

public class MainMando {

	public static void main(String[] args) throws NullStringException, NegativeNumberException, TurnedOffException {
		//1. Crear un Array Mando
		Mando[] tablaMandos = new Mando[] {
				new Mando("LG", 10, false),
				new MandoTv("Samsung", 15, false, "AtresMedia", 10),
				new MandoMinicadena("Oppo", 7, false, 20),
				new MandoAspiradora("Dyson", 80, false, 1),
				new MandoAire("Midea", 100, false, modos.FRIO, 20, 2)
		};
		
		//2. Ordenar Array
		Arrays.sort(tablaMandos);
		System.out.println(Arrays.deepToString(tablaMandos));
		
		/*
		 *  MandoTV -> Cambiar canal, subir y bajar volumen
		 *  MandoMinicadena -> subir y bajar volumen
		 *  MandoAspiradora -> subir y bajar velocidad
		 *  MandoAire -> Cambiar modo y temperatura, subir y bajar velocidad
		 */
		for (Mando m: tablaMandos) {
			if (m instanceof MandoTv) {
				try {
					((MandoTv) m).setEstadoMando(true);
					((MandoTv) m).setCanal("Nova");
					((MandoTv) m).subirVolumen();
					((MandoTv) m).bajarVolumen();
				} catch (TurnedOffException e) {
					System.out.println(e.toString());
				}
			} else if (m instanceof MandoMinicadena) {
				try {
					((MandoMinicadena) m).setEstadoMando(true);
					((MandoMinicadena) m).subirVolumen();
					((MandoMinicadena) m).bajarVolumen();
				} catch (TurnedOffException e) {
					System.out.println(e.toString());
				}
			} else if (m instanceof MandoAspiradora) {
				try {
					m.setEstadoMando(true);
					((MandoAspiradora) m).subirVelocidad();
					((MandoAspiradora) m).bajarVelocidad();
				} catch (TurnedOffException e) {
					System.out.println(e.toString());
				}
			} else if (m instanceof MandoAire){
				try {
					((MandoAire) m).setEstadoMando(true);
					((MandoAire) m).setModo(modos.CALOR);
					((MandoAire) m).setTemperatura(30);
					((MandoAire) m).subirVelocidad();
					((MandoAire) m).bajarVelocidad();
				} catch (TurnedOffException e) {
					System.out.println(e.toString());
				}
			}
			
			System.out.println(m);
		}
	}

}
