public class Teacher extends Person {
    private int numCourses = 0;
    private String[] courses = new String[10];

    public Teacher(String name, String address) {
        super(name, address);
    }

    // Menambahkan mata kuliah yang diampu, return false jika sudah ada
    public boolean addCourse(String course) {
        // Cek apakah course sudah ada
        for (int i = 0; i < numCourses; i++) {
            if (courses[i].equalsIgnoreCase(course)) {
                return false; // sudah ada, gagal tambah
            }
        }
        if (numCourses < courses.length) {
            courses[numCourses] = course;
            numCourses++;
            return true;
        }
        return false;
    }

    // Menghapus mata kuliah, return false jika tidak ditemukan
    public boolean removeCourse(String course) {
        for (int i = 0; i < numCourses; i++) {
            if (courses[i].equalsIgnoreCase(course)) {
                // geser semua elemen setelahnya ke kiri
                for (int j = i; j < numCourses - 1; j++) {
                    courses[j] = courses[j + 1];
                }
                numCourses--;
                return true;
            }
        }
        return false; // tidak ditemukan
    }

    public void printCourses() {
        System.out.println("Mata Kuliah yang Diampu " + getName() + ":");
        for (int i = 0; i < numCourses; i++) {
            System.out.println("- " + courses[i]);
        }
    }

    @Override
    public String toString() {
        return "Teacher: " + getName() + "(" + getAddress() + ")";
    }
}