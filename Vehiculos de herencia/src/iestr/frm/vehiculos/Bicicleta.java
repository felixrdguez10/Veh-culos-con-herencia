package iestr.frm.vehiculos;

public class Bicicleta extends Vehiculos {
    private int pinones;

    public Bicicleta(int pinones) {
        this.pinones = pinones;
    }

    public void hazCaballito(){
        System.out.println("Cuidado no te vayas a caer");
    }
}
