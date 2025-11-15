import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Scanner;

public class MainApp {

    public static void main(String[] args) throws FileNotFoundException {
        File root_file = new File("C:\\def\\otus\\basic\\HW\\kz-kaznu-nursultan1");
        File[] files = root_file.listFiles();
        for (File file : files) {
            if (file.isFile() && file.getName().toLowerCase().endsWith(".txt")) {
                System.out.println(file.getName());
            }
        }
        System.out.println();

        Scanner scanner = new Scanner(System.in);
        System.out.println("С каким файлом вы бы хотели поработать?");
        String file = scanner.nextLine();
        FileInputStream file1 = new FileInputStream(file);
        BufferedInputStream file2 = new BufferedInputStream(file1);
        try (InputStreamReader in = new InputStreamReader(file2)) {
            int n = in.read();
            while (n != -1) {
                System.out.print((char) n);
                n = in.read();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        System.out.println("\n" + "Что бы вы хотели дописать в файл?");
        String your_text = scanner.nextLine();
        FileOutputStream out1 = new FileOutputStream(file, true);
        BufferedOutputStream out = new BufferedOutputStream(out1);
        try (out) {
            byte[] buffer = your_text.getBytes(StandardCharsets.UTF_8);
            for (int i = 0; i < buffer.length; i++) {
                out.write(buffer[i]);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

    }

}
