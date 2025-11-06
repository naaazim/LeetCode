class Solution {
    public int myAtoi(String s) {
        if (s == null || s.isEmpty()) return 0;

        s = s.trim(); // enlever les espaces en début et fin
        if (s.isEmpty()) return 0;

        int result = 0;
        int sign = 1;
        int i = 0;
        int n = s.length();

        // gérer le signe
        if (s.charAt(0) == '-') {
            sign = -1;
            i++;
        } else if (s.charAt(0) == '+') {
            i++;
        }

        // parcourir les chiffres
        while (i < n) {
            char c = s.charAt(i);
            if (c < '0' || c > '9') break; // arrêter dès qu'on rencontre un caractère non numérique

            int digit = c - '0';

            // vérifier le dépassement des bornes int
            if (result > (Integer.MAX_VALUE - digit) / 10) {
                // dépassement, retourner max ou min selon le signe
                return sign == 1 ? Integer.MAX_VALUE : Integer.MIN_VALUE;
            }

            result = result * 10 + digit;
            i++;
        }

        return result * sign;
    }
}
