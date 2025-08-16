public class Student {
    String name;
    int stuNo;
    String classes;
    Course c1;
    Course c2;
    Course c3;
    double avarage;
    boolean isPass;

    Student(String name, int stuNo, String classes, Course c1, Course c2, Course c3){
        this.name = name;
        this.stuNo = stuNo;
        this.classes = classes;
        this.c1 = c1;
        this.c2 = c2;
        this.c3 = c3;
        this.avarage = 0;
        this.isPass = false;
    }

    void addBulkExamNote(int note1, int note2, int note3){
        if (note1>=0 && note1<=100){
            this.c1.note = note1;
        }
        if (note2>=0 && note2<=100){
            this.c2.note = note2;
        }
        if (note3>=0 && note3<=100){
            this.c3.note = note3;
        }
    }

    void isPass(){
        if (this.avarage>=55){
            this.isPass = true;
            System.out.println("Sınıfı geçtiniz...");
        }else{
            this.isPass = false;
            System.out.println("Sınıfta kaldınız...");
        }
    }

    void calcAvarage(){
        this.avarage = (this.c1.note+this.c2.note+this.c3.note)/3.0;
    }

    void printNote(){
        System.out.println(this.name+"'in ders notları");
        System.out.println(c1.name+"notu : "+c1.note);
        System.out.println(c2.name+"notu : "+c2.note);
        System.out.println(c3.name+"notu : "+c3.note);
    }
}
