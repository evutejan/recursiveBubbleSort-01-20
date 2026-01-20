import java.util.Arrays;

public class Main {
    public static String[] valid (String[] start) {
        boolean isValid = true;
        String valid[]= new String[100];

        for (int i = 0; i < start.length; i++) {
            for (int j= 0; j < start[i].length(); j++) {
                if (start[i].charAt(j) == '*') {
                    isValid = false;
                }
            }
            if (isValid) {
                valid[i] = start[i];
            }
        }
        return valid;
    }
    public static String[] sorted (String[] valid) {
        String temp;
        boolean isSwap = false;

        for (int i = 0; i < valid.length - 1; i++) {
            for (int j = 0; j < valid.length - i - 1; j++) {
                if (valid[j].compareTo(valid[j + 1]) > 0) {
                    temp = valid[j];
                    valid[j] = valid[j + 1];
                    valid[j+1] = temp;
                    isSwap = true;
                }
            }
            if (!isSwap) {
                break;
            }
        }
        return valid;
    }
    public static void main(String[] args) {
        System.out.println(Arrays.toString(valid(new String[] {"Harry Potter", "L*rd of the Rings", "Clean Code","The Gr*at Gatsby", "Atomic Habits", "P*wer of Now", "1984"})));
        //System.out.println(Arrays.toString(sorted(valid(new String[] {"Harry Potter", "L*rd of the Rings", "Clean Code","The Gr*at Gatsby", "Atomic Habits", "P*wer of Now", "1984"}))));

    }
}
