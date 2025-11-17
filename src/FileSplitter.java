//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.InputMismatchException;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;


public class FileSplitter {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String fileName = "sample_text.txt";

        System.out.println("==========================================");
        System.out.println(" PROGRAM PEMOTONG FILE MENGGUNAKAN QUEUE ");
        System.out.println("==========================================");

        System.out.print("Masukkan nama file teks (default: " + fileName + "): ");
        String inputFileName = scanner.nextLine().trim();
        if (!inputFileName.isEmpty()) {
            fileName = inputFileName;
        }

        int chunkSize = 0;
        try {
            System.out.print("Masukkan ukuran potongan teks (jumlah karakter per bagian): ");
            chunkSize = scanner.nextInt();
            scanner.nextLine();
            if (chunkSize <= 0) {
                System.out.println("! Ukuran potongan harus lebih besar dari 0.");
                scanner.close();
                return;
            }
        } catch (InputMismatchException e) {
            System.out.println("! Input tidak valid. Ukuran potongan harus berupa angka.");
            scanner.close();
            return;
        }

        Path filePath = Path.of(fileName);
        String fileContent = "";

        try {

            fileContent = Files.readString(filePath);
            System.out.println("\n-> File '" + fileName + "' berhasil dibaca. Total " + fileContent.length() + " karakter.");
        } catch (IOException e) {
            System.out.println("\n! ERROR: Gagal membaca file '" + fileName + "'.");
            System.out.println("! Pastikan file berada di direktori yang sama dengan program ini.");
            scanner.close();
            return;
        }


        Queue<String> fileChunks = new LinkedList<>();
        int length = fileContent.length();
        int startIndex = 0;

        while (startIndex < length) {

            int endIndex = Math.min(startIndex + chunkSize, length);

            
            String chunk = fileContent.substring(startIndex, endIndex);


            fileChunks.offer(chunk);


            startIndex = endIndex;
        }


        System.out.println("\n------------------------------------------");
        System.out.println(" HASIL PEMOTONGAN FILE (" + fileChunks.size() + " Bagian):");
        System.out.println("------------------------------------------");


        int partNumber = 1;
        while (!fileChunks.isEmpty()) {
            String chunk = fileChunks.poll();
            System.out.println("Bagian " + partNumber + " (Panjang: " + chunk.length() + "): \"" + chunk + "\"");
            partNumber++;
        }
        System.out.println("------------------------------------------");

        scanner.close();
    }
}
