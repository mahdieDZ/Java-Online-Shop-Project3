package ir.ac.kntu;

import java.util.HashSet;
import java.util.Random;

public class RandomOfficeId {
    //private String officeId;

    public String setOfficeId() {
        HashSet<String> existCodes = new HashSet<>();
        String chart = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
        Random random = new Random();
        String unique = "";

        do {
            unique = "";
            for (int l = 0; l < 6; l++) {
                int index = random.nextInt(chart.length());
                unique = unique + chart.charAt(index);
            }
        } while (existCodes.contains(unique));

        existCodes.add(unique);
        return unique;
    }
}
