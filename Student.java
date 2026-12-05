package Route;
public class Student{
    private final int Id;
    private String Name;
    private double MathGrade;
    private double ScienceGrade;
    private static int StudentCount=0;
    public Student(int Id,String Name,double MathGrade,double ScienceGrade){
        this.Id=Id;
        this.Name=Name;
        setMathGrade(MathGrade);
        setScienceGrade(ScienceGrade);
        StudentCount++;
    }
    public Student(int Id,String Name){
        this(Id,Name,0.0,0.0);
    }
    public int getId(){
        return Id;
    }
    public String getName(){
        return Name;
    }
    public double getMathGrade(){
        return MathGrade;
    }
    public double getScienceGrade(){
        return ScienceGrade;
    }
    public static int getStudentCount(){
        return StudentCount;
    }
    public void setMathGrade(double MathGrade){
        if(MathGrade>=0&&MathGrade<=100){
            this.MathGrade=MathGrade;
        }else{
            System.out.println("Invalid Math Grade");
        }
    }
    public void setScienceGrade(double ScienceGrade){
        if(ScienceGrade>=0&&ScienceGrade<=100){
            this.ScienceGrade=ScienceGrade;
        }else{
            System.out.println("Invalid Science Grade");
        }
    }
    public double getAverage(){
        return(MathGrade+ScienceGrade)/2;
    }
    public String getStatus(){
        if(getAverage()>=60){
            return"Pass";
        }
        return"Fail";
    }
    public void displayInfo(){
        System.out.println("ID: "+Id);
        System.out.println("Name: "+Name);
        System.out.println("Math Grade: "+MathGrade);
        System.out.println("Science Grade: "+ScienceGrade);
        System.out.println("Average: "+getAverage());
        System.out.println("Status: "+getStatus());
    }
}
