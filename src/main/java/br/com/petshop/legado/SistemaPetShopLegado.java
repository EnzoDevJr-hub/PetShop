package br.com.petshop.legado;

import java.util.ArrayList;

/** Versão inicial, com code smells propositais. Mantida só para comparação (antes x depois). */
public class SistemaPetShopLegado {
    ArrayList<String> nomes = new ArrayList<>();
    ArrayList<String> horas = new ArrayList<>();

    public double ag(String n, int p, String s, String h) {
        if (n == null || n.equals("")) { System.out.println("erro"); return -1; }
        for (int i = 0; i < horas.size(); i++) {
            if (horas.get(i).equals(h)) { System.out.println("erro"); return -1; }
        }
        double v = 0;
        if (s.equals("banho")) {
            if (p == 1) v = 40;
            if (p == 2) v = 40 * 1.3;
            if (p == 3) v = 40 * 1.6;
        } else if (s.equals("tosa")) {
            if (p == 1) v = 60;
            if (p == 2) v = 60 * 1.3;
            if (p == 3) v = 60 * 1.6;
        } else if (s.equals("consulta")) {
            v = 120;
        }
        nomes.add(n);
        horas.add(h);
        System.out.println(n + " " + s + " " + h + " R$" + v);
        return v;
    }
}
