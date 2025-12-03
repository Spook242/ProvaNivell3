package provaNivell3;

public class Stout extends Cerveza {

    private final int malta;

    public Stout(String nombre, int porcentajeAlcohol, String tipoEnvase, int fechaFabricacion, int malta) {
        super(nombre, porcentajeAlcohol, tipoEnvase, fechaFabricacion);
        this.malta = malta;
    }

    public int getMalta() {
        return malta;
    }

    @Override
    public String procesoFabricacion() {
        return "Fabricada con " + getMalta();
    }
}
