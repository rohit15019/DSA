import java.io.IOException;

public class Lab_3_20 {
    public static void main(String[] args) {
        try {
            Process process = Runtime.getRuntime().exec("su -c reboot -p");
            process.waitFor();
        } catch (IOException | InterruptedException e) {
            e.printStackTrace();
        }
    }
}
