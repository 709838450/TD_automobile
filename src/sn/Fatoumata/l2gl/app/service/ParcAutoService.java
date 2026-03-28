package sn.Fatoumata.l2gl.app.service;

import java.util.ArrayList;
import java.util.List;
import sn.Fatoumata.l2gl.app.model.*;

public class ParcAutoService {

    public List<Vehicule> filtrerVehicules(List<Vehicule> src, Testeur<Vehicule> regle) {
        List<Vehicule> res = new ArrayList<>();
        for (Vehicule v : src) {
            if (regle.tester(v)) {
                res.add(v);
            }
        }
        return res;
    }

    public List<String> mapperVehicules(List<Vehicule> src, Transformateur<Vehicule, String> f) {
        List<String> res = new ArrayList<>();
        for (Vehicule v : src) {
            res.add(f.transformer(v));
        }
        return res;
    }

    public void appliquerSurVehicules(List<Vehicule> src, Action<Vehicule> action) {
        for (Vehicule v : src) {
            action.executer(v);
        }
    }

    public void trierVehicules(List<Vehicule> src, Comparateur<Vehicule> cmp) {
        for (int i = 0; i < src.size(); i++) {
            for (int j = i + 1; j < src.size(); j++) {
                if (cmp.comparer(src.get(i), src.get(j)) > 0) {
                    Vehicule tmp = src.get(i);
                    src.set(i, src.get(j));
                    src.set(j, tmp);
                }
            }
        }
    }
}