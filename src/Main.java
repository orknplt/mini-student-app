import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        List<Student> students = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("1) Öğrenci Ekle");
            System.out.println("2) Öğrencileri Listele");
            System.out.println("3) Çıkış");
            System.out.print("Seçim: ");

            int secim = scanner.nextInt();
            scanner.nextLine(); // dummy for enter


            // ID kontrolu
            if (secim == 1) {
                System.out.print("ID: ");
                String id = scanner.nextLine();

                // ID kontrolü
                boolean exists = false;
                for (Student s : students) {
                    if (s.getId().equals(id)) {
                        exists = true;
                        break;
                    }
                }

                if (exists) {
                    System.out.println("❌ Bu ID zaten kayıtlı!\n");
                    continue;
                }

                System.out.print("İsim: ");
                String name = scanner.nextLine();

                students.add(new Student(id, name));
                System.out.println("Eklendi ✅\n");

            } else if (secim == 2) {
                if (students.isEmpty()) {
                    System.out.println("⚠️ Kayıtlı öğrenci yok\n");
                } else {
                    System.out.println("---- Liste ----");
                    for (Student s : students) {
                        System.out.println(s);
                    }
                    System.out.println();
                }

            } else if (secim == 3) {
                System.out.println("Çıkılıyor...");
                break;

            } else {
                System.out.println("Geçersiz seçim!\n");
            }
        }
    }
}