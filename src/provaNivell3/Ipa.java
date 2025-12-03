package provaNivell3;

public class Ipa extends Cerveza {

    private final int lupulo;

    public Ipa(String nombre, int porcentajeAlcohol, String tipoEnvase, int fechaFabricacion, int lupulo) {
        super(nombre, porcentajeAlcohol, tipoEnvase, fechaFabricacion);
        this.lupulo = lupulo;
    }

    public int getLupulo() {
        return lupulo;
    }

    @Override
    public String procesoFabricacion() {
        return "Fabricada con " + getLupulo();
    }
}

