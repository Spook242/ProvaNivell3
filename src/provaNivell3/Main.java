package provaNivell3;

public class Main {

    public static void main(String[] args) {

        RegistroCervezas registroCervezas = new RegistroCervezas();

        registroCervezas.registrar(new Ipa("Birra", 6, "lata", 2020, 24));
        registroCervezas.registrar(new Lager("Estrella", 4, "lata", 2018, 26));
        registroCervezas.registrar(new Stout("Moritz", 11, "barril", 2022, 330));

        System.out.println("CERVEZAS");
        registroCervezas.getAll().forEach(cerveza -> System.out.println(cerveza.getProcesoFabricacion()));




    }

}
