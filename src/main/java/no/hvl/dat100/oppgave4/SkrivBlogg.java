package no.hvl.dat100.oppgave4;

import java.io.FileNotFoundException;
import java.io.PrintWriter;
import no.hvl.dat100.oppgave3.Blogg;

public class SkrivBlogg {

    public static boolean skriv(Blogg samling, String mappe, String filnavn) {
        String path;

        if (mappe == null || mappe.equals("")) {
            path = filnavn;
        } else {
            path = mappe + "/" + filnavn;
        }

        try {
            PrintWriter writer = new PrintWriter(path);
            writer.print(samling.toString());
            writer.close();
            return true;
        } catch (FileNotFoundException e) {
            return false;
        }
    }
}
