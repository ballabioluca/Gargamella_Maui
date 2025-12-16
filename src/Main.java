public class Main {

    public static void main(String[] args) {

        int size = 26;

        String MAUI = "MAUI";
        String GARGAMELLA = "   GARGAMELLA   ";
        String SPACE = " "; // solo uno spazio

        String[][] matrix = new String[size][size];

        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {

                boolean diagonale1 = i == j;
                boolean diagonale2 = i + j == size - 1;

                boolean spazio =
                        (diagonale1 && (j == i - 1 || j == i + 1)) ||
                                (diagonale2 && (j == size - i - 2 || j == size - i));

                if (diagonale1 || diagonale2) {
                    matrix[i][j] = GARGAMELLA;
                } else if (spazio) {
                    matrix[i][j] = SPACE;
                } else {
                    matrix[i][j] = MAUI;
                }
            }
        }

        try {
            for (int repeat = 0; repeat <= 10; repeat++) {
                for (int i = 0; i < size; i++) {
                    for (int j = 0; j < size; j++) {
                        System.out.print(matrix[i][j] + " ");
                    }
                    System.out.println();
                    Thread.sleep(220);
                }
            }
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
