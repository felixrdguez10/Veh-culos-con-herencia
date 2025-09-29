package iestr.frm.vehiculos;

public abstract class Vehiculos {
    public static int vehiculosCreados=0;
    private static int kilometrosTotales=0;
    private int kilometrosRecorridos;

    public Vehiculos() {
        vehiculosCreados++;
    }

    public void recorre(int km){
        kilometrosRecorridos+=km;
        kilometrosTotales+=km;
        System.out.printf("\nHas recorrido %dkm",km);
    }

    public int getKilometrosRecorridos() {
        return kilometrosRecorridos;
    }

    public static int getKilometrosTotales() {
        return kilometrosTotales;
    }
}
