package domain.model;

import domain.enums.Repetidor;
import domain.enums.TipoHabitacion;
import domain.util.interfaces.EncenderAC;

public class Ejecutiva extends Habitacion implements EncenderAC
{
    private final int tamanoEscritorioCm;
    private final Repetidor repetidor;
    
    public Ejecutiva(int numeroHabitacion, int numeroOcupantes,
    		int tamanoEscritorioCm, Repetidor repetidor){
        super(numeroHabitacion, numeroOcupantes, TipoHabitacion.EJECUTIVA);
        this.tamanoEscritorioCm = tamanoEscritorioCm;
        this.repetidor = Repetidor.SWITCH;
    }

    public int getTamanoEscritorioCm() {
        return tamanoEscritorioCm;
    }
    
    public Repetidor getRepetidor() {
    	return repetidor;
    }

    @Override
    public void realizarInspeccionSanitaria() {
        System.out.println("Realizando inspeccion sanitaria.....");
    }

// Llamada del metodo encenderAC
    @Override
    public void encenderAC() {
        System.out.println("Encendiendo Aire Acondicionado......");
    }
}
