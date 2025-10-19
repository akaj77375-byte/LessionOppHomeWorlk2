public class Cours {
    String coursname;
    String teachername;
    Student[] studenti;
    public Cours (String coursname,String teachername,Student[] studenti){

        if (coursname.length()<=2){
            System.out.println("IMY NEPRAVILNOE IMY DOLJNO BITE BOLSHE 2 BUKV");
            this.coursname="NEPRAVILNOE NAZVANIE";
        }else {
            this.coursname=coursname;
        }

        this.teachername=teachername;
        this.studenti=studenti;
    }
}
