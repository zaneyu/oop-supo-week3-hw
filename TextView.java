import java.util.Scanner;
public class TextView implements PetView{
    private final Scanner in=new Scanner(System.in);
    @Override
    public void showStatus(Pet p){
        System.out.println(p);
    }
    @Override
    public void showMessage(String msg){
        System.out.println(msg);
    }
    @Override
    public String ask(String prompt){
        System.out.print(prompt);
        return in.hasNextLine()?in.nextLine().trim():"quit";
    }
}
