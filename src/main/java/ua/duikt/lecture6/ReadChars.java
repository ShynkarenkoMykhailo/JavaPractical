package ua.duikt.lecture6;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.Charset;

/** Слайди 38–39: читання символів з консолі через BufferedReader. */
class ReadChars {
    /** System.console() повертає null, якщо програма запущена не з терміналу (напр. в IDE). */
    static Charset consoleCharset() {
        return System.console() != null ? System.console().charset() : Charset.defaultCharset();
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(
                new InputStreamReader(System.in, consoleCharset()));
        char c;
        System.out.println("Вводите символи; для виходу введіть крапку.");
        do {
            c = (char) br.read();
            System.out.println(c);
        } while (c != '.');
    }
}
