package Route;
import java.util.Scanner;
public class Main{
    public static void main(String[]args){
        Scanner Scan=new Scanner(System.in);
        int Size;
        do{
            System.out.print("Enter Number Of Students: ");
            Size=Scan.nextInt();
            if(Size<=0){
                System.out.println("Number Must Be Positive!");
            }
        }while(Size<=0);
        Student[]Students=new Student[Size];
        for(int i=0;i<Students.length;i++){
            int StudentId;
            while(true){
                System.out.print("Enter Student ID: ");
                StudentId=Scan.nextInt();
                boolean Exists=false;
                for(int j=0;j<i;j++){
                    if(Students[j].getId()==StudentId){
                        Exists=true;
                        break;
                    }
                }
                if(!Exists){
                    break;
                }
                System.out.println("ID Already Exists!");
            }
            Scan.nextLine();
            System.out.print("Enter Student Name: ");
            String StudentName=Scan.nextLine();
            double MathGrade;
            do{
                System.out.print("Enter Math Grade: ");
                MathGrade=Scan.nextDouble();
            }while(MathGrade<0||MathGrade>100);
            double ScienceGrade;
            do{
                System.out.print("Enter Science Grade: ");
                ScienceGrade=Scan.nextDouble();
            }while(ScienceGrade<0||ScienceGrade>100);
            Students[i]=new Student(StudentId,StudentName,MathGrade,ScienceGrade);
        }
        int Choice;
        do{
            System.out.println("Choose from list :");
            System.out.println("1. Display All Students");
            System.out.println("2. Search By ID");
            System.out.println("3. Update Grades");
            System.out.println("4. Highest Average");
            System.out.println("5. Display Passed Students");
            System.out.println("6. Pass/Fail Totals");
            System.out.println("0. Exit");
            System.out.print("Enter Choice: ");
            Choice=Scan.nextInt();
            switch(Choice){
                case 1:
                    System.out.println("Students Count = "+Student.getStudentCount());
                    for(Student S:Students){
                        S.displayInfo();
                    }
                    break;
                case 2:
                    System.out.print("Enter Student ID: ");
                    int SearchId=Scan.nextInt();
                    boolean Found=false;
                    for(Student S:Students){
                        if(S.getId()==SearchId){
                            S.displayInfo();
                            Found=true;
                            break;
                        }
                    }
                    if(!Found){
                        System.out.println("Student Not Found.");
                    }
                    break;
                case 3:
                    System.out.print("Enter Student ID: ");
                    int UpdateId=Scan.nextInt();
                    Student TargetStudent=null;
                    for(Student S:Students){
                        if(S.getId()==UpdateId){
                            TargetStudent=S;
                            break;
                        }
                    }
                    if(TargetStudent==null){
                        System.out.println("Student Not Found.");
                    }else{
                        double NewMathGrade;
                        do{
                            System.out.print("Enter New Math Grade: ");
                            NewMathGrade=Scan.nextDouble();
                        }while(NewMathGrade<0||NewMathGrade>100);
                        double NewScienceGrade;
                        do{
                            System.out.print("Enter New Science Grade: ");
                            NewScienceGrade=Scan.nextDouble();
                        }while(NewScienceGrade<0||NewScienceGrade>100);
                        TargetStudent.setMathGrade(NewMathGrade);
                        TargetStudent.setScienceGrade(NewScienceGrade);
                        System.out.println("Grades Updated Successfully.");
                    }
                    break;
                case 4:
                    Student HighestStudent=Students[0];
                    for(Student S:Students){
                        if(S.getAverage()>HighestStudent.getAverage()){
                            HighestStudent=S;
                        }
                    }
                    System.out.println("Highest Average Student:");
                    HighestStudent.displayInfo();
                    break;
                case 5:
                    boolean PassedFound=false;
                    for(Student S:Students){
                        if(S.getAverage()>=60){
                            S.displayInfo();
                            PassedFound=true;
                        }
                    }
                    if(PassedFound==false){
                        System.out.println("No Students Passed.");
                    }
                    break;
                case 6:
                    int PassedCount=0;
                    int FailedCount=0;
                    for(Student S:Students){
                        if(S.getStatus().equals("Pass")){
                            PassedCount++;
                        }else{
                            FailedCount++;
                        }
                    }
                    System.out.println("Passed Students = "+PassedCount);
                    System.out.println("Failed Students = "+FailedCount);
                    break;
                case 0:
                    System.out.println("Program Ended.");
                    break;
                default:
                    System.out.println("Invalid Choice.");
            }
        }while(Choice!=0);
    }
}
