package ua.duikt.lecture6;

/** Слайд 28: запис байта в консоль через System.out.write(). */
class WriteDemo {
    public static void main(String[] args) {
        int b = 'X'; // Символ 'X'
        System.out.write(b); // Запис байта
        System.out.write('\n'); // Новий рядок
        System.out.flush();
    }
}
