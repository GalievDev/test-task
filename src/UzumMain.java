import counter.WordCounter;

import java.util.Scanner;

public class UzumMain {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String str = scanner.nextLine();
        System.out.println(WordCounter.wordCounter(str, 2));
    }
}