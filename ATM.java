import java.util.Scanner;
public class ATM {
public static void main( String []args){

    Scanner sc = new Scanner(System.in);
    
    System.out.println("enter your card ");
System.out.println("    ");
System.out.println("1. balance");
System.out.println("2. transfer");
System.out.println("3. withdraw");
System.out.println("4. deposit");
System.out.println("5. exit");
System.out.println("choice one number");

int menu =sc.nextInt();
int balance = 50000;

switch( menu ){

    case 1: System.out.println(" enter your pin : ");
    int pin = sc.nextInt();

if( pin==1234){
    System.out.println(" your balance is: " + balance);
}
else{
    System.out.println("wrong pin ");
}
    break;

    case 2: System.out.println(" enter your pin ");

    int pin2 = sc.nextInt();

    if(pin2 ==1234){
        System.out.println(" enter your bank id: ");
        long bank  = sc.nextLong();

        System.out.println("enter your amount=");
        int amount = sc.nextInt();

        if(amount<=balance){
            balance = balance-amount;

            System.out.println(" your trasfer is successful  Thankyou ");

        }
        else{
            System.out.println( " your transection in failed please check your balance ");
        }
    }
    break;

    case 3: System.out.println(" enter your pin ");
    int pin3 = sc.nextInt();

    if(pin3==7894){
        System.out.print("enter your amount =");
int amount = sc.nextInt();
//my project
if(amount<=balance){
    balance = balance-amount;

    System.out.println(" collect your cash");
}
else{                                                      
    System.out.println(" worng pin");
}
  }
 break;

    case 4: System.out.println(" enter your pin ");
    int pin4 = sc.nextInt();

    if(pin4==1234){
        System.out.println(" enter your cash");
        int cash = sc.nextInt();

        System.out.println( " your cash is deposit Thankyou...");
    }else{
        System.out.println(" wrong pin");
    }

    break;
case 5 : System.out.println(" Thank you for visiting");
  
    
    default: System.out.println(" choice correct number ");
}
sc.close();
}

}

