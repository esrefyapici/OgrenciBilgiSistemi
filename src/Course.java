public class Course {
    String name;
    String code;
    String prefix;
    int note;
    Teacher teacher;

    Course(String name, String code, String prefix){
        this.name = name;
        this.code = code;
        this.prefix = prefix;
        int note = 0;
    }

    void addTeacher(Teacher teacher){
        if (teacher.branch.equals(this.prefix)){
            this.teacher = teacher;
            System.out.println(teacher.name+" bu derse atandı : "+this.prefix+this.code+" "+this.name);
        }else {
            System.out.println("Öğretmen ve ders bölümleri uyuşmuyor!!!");
        }
    }

    void printTeacher(){
        this.teacher.print();
    }
}
