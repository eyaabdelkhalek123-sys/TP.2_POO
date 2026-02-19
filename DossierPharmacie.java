import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;

public class DossierPharmacie {
    private String nom;
    private HashMap<String , Patient>patients;
    
    public DossierPharmacie(String n) {
        nom=n;
        patients=new HashMap<String , Patient>();
    }

    public void nouveauPatient(String nom , String [] ord) {

        if(!patients.containsKey(nom)) {
            Patient p=new Patient(nom);

            for (String m : ord) 
                p.ajoutMedicament(m);

            patients.put(nom,p);
        }
    }

    public boolean ajoutMedicament(String nom , String m) {

        if (!patients.containsKey(nom)) 
            return false;

        patients.get(nom).ajoutMedicament(m);
        return true;
    }

    public void affichePatient (String nom) {
        if (patients.containsKey(nom))
            patients.get(nom).affiche() ;
        else
            System.out.println("********Le patient "+nom+" n'existe pas*********");
    }

    public void affiche() {
        for (Patient p:patients.values()) {
            p.affiche();
        }
    }

    public Collection<String> affichePatientAvecMedicament(String m) {
        Collection<String> pharlist=new ArrayList<>();

        for (Patient p:patients.values()) {
            if(p.contientMedicament(m)) 
                pharlist.add(p.getNom());;
        }
        return pharlist;
    }
}