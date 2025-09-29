package iestr.frm.vehiculos;

public class Coche extends Vehiculos {
    private int potenciaMotor;

    public Coche(int potenciaMotor) {

        this.potenciaMotor = potenciaMotor;
    }

    public void quemaRueda(){
        System.out.println("Enga ya que asi eres tu");
    }

}
