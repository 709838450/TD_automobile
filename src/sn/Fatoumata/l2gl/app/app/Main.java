package sn.Fatoumata.l2gl.app.app;

import java.util.ArrayList;
//import java.util.List;

import sn.Fatoumata.l2gl.app.model.Comparateur;
import sn.Fatoumata.l2gl.app.model.Conducteur;
import sn.Fatoumata.l2gl.app.model.Entretien;
import sn.Fatoumata.l2gl.app.model.Testeur;
import sn.Fatoumata.l2gl.app.model.Transformateur;
import sn.Fatoumata.l2gl.app.model.Vehicule;
import sn.Fatoumata.l2gl.app.service.ParcAutoService;
import java.util.*;
import sn.Fatoumata.l2gl.app.model.*;
import sn.Fatoumata.l2gl.app.service.*;

public class Main {
    
    /*
 ETAPE 1 : LES 14 COMPORTEMENTS 

A — TESTS (boolean)

1. Véhicule disponible ?
 Vérifie si le véhicule n’est pas actuellement loué (loue = false).

2. Véhicule en panne ?
 Vérifie si l’état du véhicule est égal à "PANNE".

3. Kilométrage > seuil ?
 Vérifie si le kilométrage du véhicule dépasse une valeur donnée.

4. Véhicule à réviser ?
 Vérifie si le véhicule doit être révisé selon deux conditions :
   kilométrage trop élevé OU année trop ancienne.

5. Conducteur autorisé ?
 Vérifie si le permis du conducteur respecte un format valide
   (exemple : commence par la lettre 'B').


B — TRANSFORMATIONS (retournent une valeur)

6. Résumé véhicule
 Produit une chaîne de caractères contenant les informations principales
   du véhicule (immatriculation, kilométrage, état).

7. Extraire immatriculation
 Retourne uniquement la plaque d’immatriculation du véhicule.

8. Calculer âge du véhicule
 Calcule l’âge en faisant (année actuelle - année du véhicule).

9. Coût total d’un entretien
 Calcule le coût total en ajoutant une taxe fixe au coût de base.


C — ACTIONS (void)

10. Marquer véhicule en révision
 Modifie l’état du véhicule pour indiquer qu’il est en révision.

11. Augmenter kilométrage d’un véhicule
 Ajoute un nombre de kilomètres au kilométrage actuel.

12. Terminer une location
 Met à jour la date de fin pour indiquer que la location est terminée.


D — COMPARAISONS (int)

13. Comparer deux véhicules par kilométrage
 Compare deux véhicules selon leur kilométrage pour les trier (ordre croissant).

14. Comparer deux véhicules par immatriculation
 Compare deux véhicules selon leur immatriculation
   pour obtenir un ordre alphabétique.


   Etape:2
   
#comportement                        | groupe       | signature pressentie
-------------------------------------|--------------|-------------------
1. Véhicule disponible ?              | Test         | (Vehicule) -> boolean
2. Véhicule en panne ?                | Test         | (Vehicule) -> boolean
3. Kilométrage > seuil ?              | Test         | (Vehicule) -> boolean
4. Véhicule à réviser ?               | Test         | (Vehicule) -> boolean
5. Conducteur autorisé ?              | Test         | (Conducteur) -> boolean
6. Résumé véhicule                     | Transformation | (Vehicule) -> String
7. Extraire immatriculation            | Transformation | (Vehicule) -> String
8. Calculer âge du véhicule            | Transformation | (Vehicule) -> int
9. Coût total d’un entretien           | Transformation | (Entretien) -> int
10. Marquer véhicule en révision       | Action        | (Vehicule) -> void
11. Augmenter km                       | Action        | (Vehicule) -> void
12. Terminer une location              | Action        | (Location) -> void
13. Comparer deux véhicules par km     | Comparaison   | (Vehicule, Vehicule) -> int
14. Comparer deux véhicules par immat  | Comparaison   | (Vehicule, Vehicule) -> int

*/

public static void main(String[] args) {

        Vehicule v1 = new Vehicule("AA123", 50000, 2015, "OK");
        Vehicule v2 = new Vehicule("BB456", 120000, 2010, "PANNE");
        Vehicule v3 = new Vehicule("CC789", 30000, 2020, "OK");

        List<Vehicule> list = new ArrayList<>();
        list.add(v1);
        list.add(v2);
        list.add(v3);

        ParcAutoService service = new ParcAutoService();

        // 1 Test
        Testeur<Vehicule> dispo = v -> !v.isLoue();

        // 2 Test
        Testeur<Vehicule> panne = v -> v.getEtat().equals("PANNE");

        // 3 Test
        Testeur<Vehicule> km = v -> v.getKm() > 100000;

        // 4 Test
        Testeur<Vehicule> revision = v -> v.getKm() > 100000 || v.getAnnee() < 2015;

        // 5 Test
        Testeur<Conducteur> autorise = c -> c.getPermis().startsWith("B");

        // 6 Transformation
        Transformateur<Vehicule,String> resume =
                v -> v.getImmatriculation() + " - " + v.getKm();

        // 7 Transformation
        Transformateur<Vehicule,String> immat = v -> v.getImmatriculation();

        // 8 Transformation
        Transformateur<Vehicule,Integer> age =
                v -> 2026 - v.getAnnee();

        // 9 Transformation
        Transformateur<Entretien,Integer> cout =
                e -> e.getCout() + 5000;

        // 10 Action
        Action<Vehicule> revisionAction =
                v -> v.setEtat("REVISION");

        // 11 Action
        Action<Vehicule> ajouterKm =
                v -> v.setKm(v.getKm() + 1000);

        // 12 Action
        Action<Location> terminer =
                l -> l.setDateFin("FINI");

        // 13 Comparaison
        Comparateur<Vehicule> cmpKm =
                (a,b) -> a.getKm() - b.getKm();

        // 14 Comparaison
        Comparateur<Vehicule> cmpImmat =
                (a,b) -> a.getImmatriculation().compareTo(b.getImmatriculation());

        // TEST
        List<Vehicule> filtres = service.filtrerVehicules(list, km);
        for (Vehicule v : filtres) {
            System.out.println(v.getImmatriculation());
        }
    }
}
