import java.io.*;

public class MaxAlternatingSequence {
    public static void main(String[] args) throws IOException {
        // Сначала попробуем прочитать файл
        String s = null;
        try {
            BufferedReader reader = new BufferedReader(new FileReader("24_demo.txt"));
            s = reader.readLine();
            reader.close();
        } catch (FileNotFoundException e) {
            // Если файл не найден, создадим тестовую строку
            System.out.println("Файл не найден, используем тестовые данные");
            s = "XYXYZXYXYZX"; // Тестовая строка
        }

        if (s == null || s.isEmpty()) {
            System.out.println(0);
            return;
        }

        int maxLength = 1;
        int currentLength = 1;

        for (int i = 1; i < s.length(); i++) {
            if (s.charAt(i) != s.charAt(i - 1)) {
                currentLength++;
                maxLength = Math.max(maxLength, currentLength);
            } else {
                currentLength = 1;
            }
        }

        System.out.println("Результат: " + maxLength);
        System.out.println("Для строки: " + s);
    }
}