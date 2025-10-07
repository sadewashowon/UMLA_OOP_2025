import java.util.Scanner;

public class MyInput {

    public Scanner input(String title){
        System.out.println(title);
        return new java.util.Scanner(System.in);
    }

}
