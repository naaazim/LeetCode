class Solution {
    public boolean isPalindrome(int x) {
        String s = Integer.toString(x);         // convertir l'entier en chaîne
        String reversed = new StringBuilder(s)  // utiliser StringBuilder
                             .reverse()
                             .toString();       // renvoyer une chaîne
        return s.equals(reversed);              // comparer les deux chaînes
    }
}
