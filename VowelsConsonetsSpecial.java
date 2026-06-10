package Day4.Strings;

public class VowelsConsonetsSpecial {
    public static void main(String[] args) {

        String s = "venom9966@";

        String vowels = "aeiou";
        String decimals = "0123456789";
        String special = "!@#$%^&*";

        int vCount = 0;
        int dCount = 0;
        int sCount = 0;
        int cCount = 0;

        for (int i = 0; i < s.length(); i++) {

            char ch = s.charAt(i);

            if (vowels.contains(String.valueOf(ch))) {
                vCount++;
            }
            else if (decimals.contains(String.valueOf(ch))) {
                dCount++;
            }
            else if (special.contains(String.valueOf(ch))) {
                sCount++;
            }
            else {
                cCount++;
            }
        }

        System.out.println("Vowels = " + vCount);
        System.out.println("Consonants = " + cCount);
        System.out.println("Digits = " + dCount);
        System.out.println("Special Characters = " + sCount);
    }
}