package Factory;




interface toyota{
    void showName();
    void start();
    void stop();
    void Acclator();
}
interface  fortunar{
    void run();
}


class Car implements toyota,fortunar{
    int number ;//instance variable
    String name;//instance variable
    String brand;//instance variable
    String color;//instance variable


    public Car(String name , int number){//constructon
       this.name = name;
       this.number = number;

    }


    public  void showName(){
        System.out.println("car name is : "+name);
    }
    public void start(){
        System.out.println("car is running");
    }
    public void showDetail(){
        System.out.println("car name: "+ name);
        System.out.println("car Number :"+ number);
        System.out.println("car brand :"+ brand);
        System.out.println("car color : "+color );
    }
    public  void stop(){

    }
    public  void Acclator(){

    }
    public  void run(){

    }
}




class BankAccount{
 private   int accountNumber;
 private   int balance;
 private   int pass;

    public BankAccount(int balance){
        this.balance = balance;
    }

    public void deposit(int rupya){
        balance = balance+rupya;
        System.out.println("total balance : "+ balance);
    }

    public void withdraw(int bal){
        balance = balance-bal;
        System.out.println("total balance :"+balance);
    }
    public void checkBalance(){
        System.out.println("total balance : "+ balance);
    }

    public  void setPassword(int pas){
        this.pass = pas;
    }
    public void getPassword(){
        System.out.println(pass);
    }

}



class Mobile{
    double displaySize;
    String ram;
    String Rom;
    String Processor;


   public void aboutPhone(){
       System.out.println("parent detail " +displaySize+ " "+  ram + " "+ Rom);
   }

}

class SamsungMobile extends  Mobile  {
    String camera;
    String version;
    String battery;


    SamsungMobile(String version){
        this.version = version;
    }
    SamsungMobile(String version , String Camera){
        this.version = version ;
        this.camera = Camera;
    }

    @Override
    public void aboutPhone(){
        System.out.println("displaysize: "+displaySize );
        System.out.println("ram :" +ram);
        System.out.println("Rom: "+Rom);
        System.out.println("Processior: "+ Processor);
        System.out.println("Battery: "+ battery);
        System.out.println("Camera :"+camera);
    }
}








public class test {

    public static void main(String[] args) {

        SamsungMobile sm1 = new SamsungMobile("1.32.42","hd camera");
        sm1.battery= "5000MH";
        sm1.Processor = "snapdragon";
        sm1.ram = "8gb";
        sm1.Rom = "64GB";
        sm1.displaySize= 6.6;

        sm1.aboutPhone();




//        BankAccount sbi = new BankAccount(1000);
//        sbi.checkBalance();
//        sbi.deposit(1000);
//        sbi.deposit(3000);
//        sbi.withdraw(5000);
//        sbi.setPassword(12342);
//        sbi.getPassword();






//        Car car1 = new Car("suraj",30);

//        Car car2 = new Car("roshan",50);
//        car2.showDetail();
//        Car car3 = new Car("rahul",99);
//        car3.showDetail();


//        car1.name = "toyota";
//        car1.number =1232;
//        car1.brand = "fortunar";
//        car1.color = "red";
//
//        car1.showName();
//        car1.showDetail();
//        car1.start();


    }
}
