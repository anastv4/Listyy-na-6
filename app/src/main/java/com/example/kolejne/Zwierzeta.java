package com.example.kolejne;

public class Zwierzeta {
    private String imie;
    private int wiek;
    private boolean czyZaadoptowany;
    private String gatunek;


    public Zwierzeta(String imie, int wiek, String gatunek) {
        this.imie = imie;
        this.wiek = wiek;
        this.gatunek = gatunek;
    }

    @Override
    public String toString() {
        if(czyZaadoptowany)
        return "Zwierzeta oddane do Adopcji{" +
                "imie='" + imie +
                ", wiek=" + wiek +
                ", gatunek='" + gatunek +
                '}';
        else
            return "Zwierzeta czeka na  Adopcji{" +
                    "imie='" + imie +
                    ", wiek=" + wiek +
                    ", gatunek='" + gatunek +
                    '}';

    }

    public String getImie() {
        return imie;
    }

    public void setImie(String imie) {
        this.imie = imie;
    }

    public int getWiek() {
        return wiek;
    }

    public void setWiek(int wiek) {
        this.wiek = wiek;
    }

    public boolean isCzyZaadoptowany() {
        return czyZaadoptowany;
    }

    public void setCzyZaadoptowany(boolean czyZaadoptowany) {
        this.czyZaadoptowany = czyZaadoptowany;
    }

    public String getGatunek() {
        return gatunek;
    }

    public void setGatunek(String gatunek) {
        this.gatunek = gatunek;
    }
}
