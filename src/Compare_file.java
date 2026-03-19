import java.io.*;

public class Compare_file {
    public static void main(String[] args) {
        String file1 = "file1.bin";
        String file2 = "file2.bin";

        try {
            FileInputStream fis1 = new FileInputStream(file1);
            FileInputStream fis2 = new FileInputStream(file2);

            int b1, b2, position = 0;
            boolean equal = true;

            while ((b1 = fis1.read()) != -1 && (b2 = fis2.read()) != -1) {
                position++;
                if (b1 != b2) {
                    System.out.println("Files differ at byte position: " + position);
                    equal = false;
                    break;
                }
            }

            if (equal) {
                if (fis1.read() == -1 && fis2.read() == -1) {
                    System.out.println("Two files are equal");
                } else {
                    System.out.println("Files differ in length");
                }
            }

            fis1.close();
            fis2.close();
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}

