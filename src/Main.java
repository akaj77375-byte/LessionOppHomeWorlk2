//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Student student=new Student("Muhammat",15,150);
        Student student1=new Student("BEKJAN",16,200);
        Student student2=new Student("Aidana",18,300);
        Cours cours=new Cours("Pe"," AIZAT<(^0^)<",new Student[]{student,student1,student2});

        System.out.println("NASVANIE KURSA: "+cours.coursname+"\nTEACHER: "+cours.teachername);
        System.out.print("STUDENTI: ");
        for (Student s: cours.studenti){
            System.out.println("\nIMY: "+s.name+"\nAGE: "+s.age+"\nTAMGA KANCHA JAZAT: "+s.shetbukv);
            System.out.println();
        }

    }


}