//Assume that a text file named “ONE.TXT” contains a 
//paragraph of text. Write a program to copy the word
//that starts with vowel from “ONE.TXT” to another file “TWO.TXT”.

import java.io.*;

public class VowelCopy {
    public static void main(String[] args) {

        try {
            FileReader fr = new FileReader("ONE.TXT");
            BufferedReader br = new BufferedReader(fr);

            FileWriter fw = new FileWriter("TWO.TXT");

            String line;

            while ((line = br.readLine()) != null) {

                String words[] = line.split(" ");

                for (String word : words) {

                    char ch = Character.toLowerCase(word.charAt(0));

                    if (ch == 'a' || ch == 'e' || ch == 'i'
                            || ch == 'o' || ch == 'u') {

                        fw.write(word + " ");
                    }
                }
            }

            br.close();
            fw.close();

            System.out.println("Copied successfully");

        } catch (Exception e) {
            System.out.println("Error");
        }
    }
}