package domain.model;

import domain.enums.TipoHabitacion;

public class Sencilla extends Habitacion {


    public Sencilla(int numeroHabitacion, int numeroOcupantes) {
        super(numeroHabitacion, numeroOcupantes, TipoHabitacion.SENCILLA);
    }

    // Prueba sanitaria
    @Override
    public void realizarInspeccionSanitaria(){
        System.out.println("Realizando inspeccion......");
    }
}
