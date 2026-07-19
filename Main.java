import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // ===== INPUT DATA DOSEN (Teacher) =====
        System.out.println("=== Input Data Dosen ===");
        System.out.print("Nama Dosen   : ");
        String namaDosen = input.nextLine();
        System.out.print("Alamat Dosen : ");
        String alamatDosen = input.nextLine();

        Teacher dosen = new Teacher(namaDosen, alamatDosen);

        System.out.print("Jumlah mata kuliah yang diampu: ");
        int jumlahMK = Integer.parseInt(input.nextLine());

        for (int i = 0; i < jumlahMK; i++) {
            System.out.print("Mata Kuliah ke-" + (i + 1) + ": ");
            String mk = input.nextLine();
            boolean berhasil = dosen.addCourse(mk);
            if (!berhasil) {
                System.out.println("Mata kuliah \"" + mk + "\" sudah ada, gagal ditambahkan.");
            }
        }

        System.out.println();
        dosen.printCourses();
        System.out.println(dosen.toString());

        // Contoh penggunaan removeCourse
        System.out.print("\nMasukkan mata kuliah yang ingin dihapus: ");
        String hapusMK = input.nextLine();
        boolean hasilHapus = dosen.removeCourse(hapusMK);
        System.out.println(hasilHapus ? "Berhasil menghapus " + hapusMK
                                       : "Mata kuliah tidak ditemukan!");
        dosen.printCourses();

        // ===== INPUT DATA MAHASISWA (Student) =====
        System.out.println("\n=== Input Data Mahasiswa ===");
        System.out.print("Nama Mahasiswa   : ");
        String namaMhs = input.nextLine();
        System.out.print("Alamat Mahasiswa : ");
        String alamatMhs = input.nextLine();

        Student mahasiswa = new Student(namaMhs, alamatMhs);

        System.out.print("Jumlah mata kuliah yang diambil: ");
        int jumlahMKMhs = Integer.parseInt(input.nextLine());

        for (int i = 0; i < jumlahMKMhs; i++) {
            System.out.print("Nama Mata Kuliah ke-" + (i + 1) + ": ");
            String mk = input.nextLine();
            System.out.print("Nilai Mata Kuliah tersebut: ");
            int nilai = Integer.parseInt(input.nextLine());
            mahasiswa.addCourseGrade(mk, nilai);
        }

        System.out.println();
        mahasiswa.printGrades();
        System.out.println("Rata-rata nilai: " + mahasiswa.getAverageGrade());
        System.out.println(mahasiswa.toString());

        input.close();
    }
}