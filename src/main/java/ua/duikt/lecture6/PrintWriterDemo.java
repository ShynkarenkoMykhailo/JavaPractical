package ua.duikt.lecture6;

import java.io.PrintWriter;

/** Слайд 41: вивід на консоль через PrintWriter. */
public class PrintWriterDemo {
    public static void main(String[] args) {
        PrintWriter pw = new PrintWriter(System.out, true);
        int i = 10;
        double d = 123.65;

        pw.println("Використання PrintWriter.");
        pw.println(i);
        pw.println(d);
        pw.println(i + " + " + d + " дорівнює " + (i + d));
    }
}
