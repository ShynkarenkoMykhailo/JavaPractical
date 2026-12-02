package ua.duikt.lecture6;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

/** Слайди 33–34: запис і читання двійкових даних через DataOutputStream / DataInputStream. */
class RWData {
    public static void main(String[] args) {
        int i = 10;
        double d = 1023.56;
        boolean b = true;

        try (DataOutputStream dataOut = new DataOutputStream(new FileOutputStream("testdata"))) {
            System.out.println("Записуємо " + i);
            dataOut.writeInt(i);
            System.out.println("Записуємо " + d);
            dataOut.writeDouble(d);
            System.out.println("Записуємо " + b);
            dataOut.writeBoolean(b);
            System.out.println("Записуємо " + 12.2 * 7.4);
            dataOut.writeDouble(12.2 * 7.4);
        } catch (IOException exc) {
            System.out.println("Помилка запису.");
            return;
        }

        System.out.println();

        try (DataInputStream dataIn = new DataInputStream(new FileInputStream("testdata"))) {
            i = dataIn.readInt();
            System.out.println("Прочитано " + i);
            d = dataIn.readDouble();
            System.out.println("Прочитано " + d);
            b = dataIn.readBoolean();
            System.out.println("Прочитано " + b);
            d = dataIn.readDouble();
            System.out.println("Прочитано " + d);
        } catch (IOException exc) {
            System.out.println("Помилка читання.");
        }
    }
}
