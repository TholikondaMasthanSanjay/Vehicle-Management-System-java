package Encapsulation.INTERFACE;

 interface BankAccount {
   void add_Amount(int amount);
    void withDraw_Amount(int amount);
    void check_balance();    
}
class Sbibank  implements BankAccount{
        int balance =2000;
        public void add_Amount(int amount){
            balance+=amount;
            System.out.println("Total Amount :"+amount);
        }
        public void withDraw_Amount( int amount){
               if(balance<=amount){
            balance-=amount;
            System.out.println("WithDreaw :"+amount);
           }
        }
        public void  check_balance(){
            System.out.println("Avalible balance="+balance);
        }
}
 //HDfc
 class Hdfc  implements BankAccount{
        int balance =3000;
        public void add_Amount(int amount){
            balance+=amount;
            System.out.println("Total Amount :"+amount);
        }
        public void withDraw_Amount( int amount){
               if(balance<=amount){
            balance-=amount;
            System.out.println("WithDreaw :"+amount);
           }
        }
        public void  check_balance(){
            System.out.println("Avalible balance="+balance);
        }
}





public class InterBank {
    public static void main(String[] args) {
        BankAccount sc=new Sbibank();
        
    }
}
