package provaNivell3;

public class Main {

    public static void main(String[] args) {

        RegistroCervezas registroCervezas = new RegistroCervezas();

        registroCervezas.registrar(new Ipa("Delirium Tremens", 6, "lata", 2020, 24));
        registroCervezas.registrar(new Lager("Estrella", 4, "lata", 2018, 26));
        registroCervezas.registrar(new Stout("Moritz", 11, "barril", 2022, 330));

        System.out.println("TODAS LAS CERVEZAS");
        registroCervezas.getAll().forEach(cerveza -> System.out.println(cerveza.getNombre()));

        System.out.println("CERVEZAS ALCOHOL +5 GRADOS");
        registroCervezas.filtrarAlcohol(5)
                .forEach(cerveza -> System.out.println(cerveza.getNombre()));

        Ipa deliriumTremens = new Ipa("Ipa", 7, "botella", 2021, 26);

        EmbotelladoPrinter printer = new EmbotelladoPrinter();
        printer.printEmbotellado(deliriumTremens);





    }

}
