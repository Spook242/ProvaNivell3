package provaNivell3;

    public class Lager extends Cerveza implements Embotellado {

        private final int fermentacion;

        public Lager(String nombre, int porcentajeAlcohol, String tipoEnvase, int fechaFabricacion, int fermentacion) {
            super(nombre, porcentajeAlcohol, tipoEnvase, fechaFabricacion);
            this.fermentacion = fermentacion;
        }

        public int getFermentacion() {
            return fermentacion;
        }

        @Override
        public String procesoFabricacion() {
            return "Fermentada " + getFermentacion();
        }

        @Override
        public String getEmbotelladoInfo() {
            return getNombre() + " " +"Envasada en lata";
        }
    }
