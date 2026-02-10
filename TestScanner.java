import java.util.Scanner;

class TestScanner {
    //main function
    public static void main(String [] args) {
        // create first instance of a class Scanner
        Scanner obj = new Scanner(System.in);       
        String name;
        int rollno;
        float marks;

        System.out.println("Enter Your Name: ");
        //taking input of name
        name =obj.nextLine();
        System.out.println("Enter Your Roll No: ");
        //taking input of roll number
        rollno = obj.nextInt();
        System.out.println("Enter Your Marks: ");
        //taking input of marks
        marks = obj.nextFloat();

        //printing the details
        System.out.println("Name: " + name);
        System.out.println("Roll No: " + rollno);
        System.out.println("Marks: " + marks);
        
        obj.close();
    }

}
