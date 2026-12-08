import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

public class UpperCaseFile {
    public static void transformFileToUpperCase(File source, File destination) throws IOException {
        StringBuilder content = new StringBuilder();
        try (BufferedReader br = new BufferedReader(new FileReader(source))) {
            String line;
            while ((line = br.readLine()) != null) {
                content.append(line.toUpperCase()).append(System.lineSeparator());
            }
        }
        try (FileWriter fw = new FileWriter(destination, false)) {
            fw.write(content.toString());
        }
    }

    public static void main(String[] args) {
        File file = new File(args.length > 0 ? args[0] : "notes.txt");
        try {
            if (!file.exists()) {
                try (PrintWriter pw = new PrintWriter(new FileWriter(file))) {
                    pw.println("java is an object oriented language.");
                    pw.println("file handling uses streams cleanly.");
                }
            }
            transformFileToUpperCase(file, file);
            System.out.println("Converted " + file.getName() + " to uppercase.");
        } catch (IOException e) {
            System.out.println("File error: " + e.getMessage());
        }
    }
}
