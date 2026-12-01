package com.example.testwyboru;

public class Pytanie {
    private String trescPytania;
    private String[] odpowiedzi;
    private int poprawna;
    private boolean czyPoprawdnieOdp;

    public Pytanie(String trescPytania, String odpA, String odpB, String odpC, String odpD, int poprawna) {
        this.trescPytania = trescPytania;
        odpowiedzi = new String[]{
            odpA,
            odpB,
            odpC,
            odpD
        };
        this.poprawna = poprawna;
    }

    public String getTrescPytania() {
        return trescPytania;
    }

    public String[] getOdpowiedzi() {
        return odpowiedzi;
    }

    public int getPoprawna() {
        return poprawna;
    }

    public boolean isCzyPoprawdnieOdp() {
        return czyPoprawdnieOdp;
    }
}
