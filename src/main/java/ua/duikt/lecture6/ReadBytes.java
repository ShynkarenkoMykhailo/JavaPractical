package ua.duikt.lecture6;

import java.io.IOException;

/** Слайд 27: читання масиву байтів з консолі через System.in. */
class ReadBytes {
    public static void main(String[] args) throws IOException {
        byte[] data = new byte[10];
        System.out.println("Введіть кілька символів:");
        System.in.read(data); // Читання масиву байтів із клавіатури
        System.out.print("Ви ввели: ");
        for (int i = 0; i < data.length; i++) {
            System.out.print((char) data[i]);
        }
        System.out.println();
    }
}
