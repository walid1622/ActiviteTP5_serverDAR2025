package service;
import corbaBanque.*;
import java.util.*;

public class BanqueImpl extends IBanqueRemotePOA {
    private final List<Compte> comptes = new ArrayList<>();
    @Override
    public void creerCompte(Compte cpte) {
        Compte c = new Compte();
        c.code = cpte.code;
        c.solde = cpte.solde;
        comptes.add(c);
        System.out.println("Compte créé: code=" + c.code + " solde=" + c.solde);
    }

    @Override
    public void verser(float mt, int code) {
        Compte c = find(code);
        if (c != null) c.solde += mt;
    }

    @Override
    public void retirer(float mt, int code) {
        Compte c = find(code);
        if (c != null) c.solde -= mt;
    }

    @Override
    public Compte getCompte(int code) {
        Compte c = find(code);
        if (c == null) {
            Compte empty = new Compte();
            empty.code = -1;
            empty.solde = 0.0f;
            return empty;
        }
        return c;
    }

    public Compte[] getComptes() {
        return comptes.toArray(new Compte[comptes.size()]);
    }

    @Override
    public double conversion(float mt) {
        double taux = 3.3;
        return mt * taux;
    }

    private Compte find(int code) {
        for (Compte c : comptes)
            if (c.code == code)
                return c;
        return null;
    }
}

