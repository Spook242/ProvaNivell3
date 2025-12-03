package provaNivell3;

public abstract class Cerveza {

    private final String nombre;
    private final int porcentajeAlcohol;
    private final String tipoEnvase;
    private final int fechaFabricacion;

    public Cerveza(String nombre, int porcentajeAlcohol, String tipoEnvase, int fechaFabricacion) {
        this.nombre = nombre;
        this.porcentajeAlcohol = porcentajeAlcohol;
        this.tipoEnvase = tipoEnvase;
        this.fechaFabricacion = fechaFabricacion;
    }


    public String getNombre() {
        return nombre;
    }
    public int getPorcentajeAlcohol() {

        return porcentajeAlcohol;
    }
    public String getTipoEnvase() {

        return tipoEnvase;
    }
    public int getFechaFabricacion() {

        return fechaFabricacion;
    }


    public String procesoFabricacion() {
        return null;
    }

    public String getProcesoFabricacion() {
        return "";
    }

}



