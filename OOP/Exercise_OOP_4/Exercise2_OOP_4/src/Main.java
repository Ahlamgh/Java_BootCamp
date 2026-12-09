import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int option;

        int x,y,xSpeed,ySpeed;

        System.out.println("please enter x: ");
        x= input.nextInt();
        System.out.println("please enter y: ");
        y= input.nextInt();
        System.out.println("please enter xSpeed: ");
        xSpeed= input.nextInt();
        System.out.println("please enter ySpeed: ");
        ySpeed= input.nextInt();

        MovablePoint move = new MovablePoint(x,y,xSpeed,ySpeed);
        do {
            System.out.println("\nenter move you want:");
            System.out.println("1- moveUp ");
            System.out.println("2- MoveDown");
            System.out.println("3- MoveRight");
            System.out.println("4- MoveLeft");
            System.out.println("5- Exit");
            System.out.print("enter your option: ");
            option = input.nextInt();

            switch (option) {
                case 1:
                    move.moveUp();
                    System.out.println("new pointes after move up:");
                    System.out.println("x:"+move.getX()+" , y: "+move.getY()
                            +" , xSpeed: "+move.getxSpeed()+" ,ySpeed: "+move.getySpeed());
                    break;
                case 2:
                    move.moveDown();
                    System.out.println("new pointes after move Down:");
                    System.out.println("x:"+move.getX()+" , y: "+move.getY()
                            +" , xSpeed: "+move.getxSpeed()+" ,ySpeed: "+move.getySpeed());
                    break;
                case 3:
                    move.moveRight();
                    System.out.println("new pointes after move Right:");
                    System.out.println("x:"+move.getX()+" , y: "+move.getY()
                            +" , xSpeed: "+move.getxSpeed()+" ,ySpeed: "+move.getySpeed());
                    break;
                case 4:
                    move.moveLeft();
                    System.out.println("new pointes after move Left:");
                    System.out.println("x:"+move.getX()+" , y: "+move.getY()
                            +" , xSpeed: "+move.getxSpeed()+" ,ySpeed: "+move.getySpeed());
                    break;
                case 5:
                    System.out.println("goodBye");
                    break;
                default:
                    System.out.println("invalid option");
            }
        }while(option != 5);


    }//main
}