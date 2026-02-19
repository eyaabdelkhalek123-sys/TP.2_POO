public class Pharmacie {
    public static void main(String[] args) {
        DossierPharmacie pc=new DossierPharmacie("Pharmacie Centrale");

        pc.nouveauPatient("yesmine",new String[]{"Doliprane","Vitamine C"});
        pc.nouveauPatient("yesmine", new String[] {"Test"});

        String[] medics=new String[]{"Doliprane" , "Panadol" , "Vitamine B12"};
        pc.nouveauPatient("rimeh", medics);

        pc.affiche();
        System.out.println("---------------");

        pc.nouveauPatient("eya",new String[]{});
        pc.ajoutMedicament("eya", "Vitamine D");
        pc.ajoutMedicament("eya", "Vitamine B12");

        pc.affiche();
        System.out.println("---------------");

        pc.affichePatient("yomna");
        System.out.println("---------------");

        System.out.println("Patient avec Vitamine B12: "+pc.affichePatientAvecMedicament("Vitamine B12"));
    }
}
