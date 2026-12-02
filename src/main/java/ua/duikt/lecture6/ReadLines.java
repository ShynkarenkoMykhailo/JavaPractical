package ua.duikt.lecture6;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.Charset;

/** Слайд 40: читання рядків з консолі через BufferedReader.readLine(). */
class ReadLines {
    /** System.console() повертає null, якщо програма запущена не з терміналу (напр. в IDE). */
    static Charset consoleCharset() {
        return System.console() != null ? System.console().charset() : Charset.defaultCharset();
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(
                new InputStreamReader(System.in, consoleCharset()));
        String str;
        System.out.println("Вводите строки текста.");
        System.out.println("Для завершення введіть 'stop'.");
        do {
            str = br.readLine();
            System.out.println(str);
        } while (str != null && !str.equals("stop"));
    }
}
