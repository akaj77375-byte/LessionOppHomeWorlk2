public class Student {
    String name;
    int age;
    int shetbukv;
    public Student (){

    }
    public Student (String name,int age,int shetbukv){
        this.name=name;
        this.age=age;
        if(age<16){
            System.out.println("UTEBY SHANSOV NET: " + name);
            this.shetbukv=0;

        }else {
            this.shetbukv=shetbukv;
        }

    }
}
