import java.util.HashMap;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        HashMap<String, Integer> map = new HashMap<>();

        Scanner scanner = new Scanner(System.in);

        System.out.println("Введите количество слов");
        int n = scanner.nextInt();
        scanner.nextLine();

        for (int i = 0; i < n; i++) {
            System.out.println("Введите слово");
            String word = scanner.nextLine();
            if (map.containsKey(word)) {
                map.put(word, map.get(word) + 1);
            } else {
                map.put(word, 1);
            }
        }

        String mostFrequentWord = "";
        int max = 0;

        for (HashMap.Entry<String, Integer> entry : map.entrySet()) {
            if (entry.getValue() > max) {
                max = entry.getValue();
                mostFrequentWord = entry.getKey();
            }
        }

        System.out.println(mostFrequentWord);
    }
}