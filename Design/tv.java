package Design;

 interface TV {
    void on();
    void off();
    void changeChannel(int number);
}

class sonytv implements  TV{
    public void on(){
        System.out.println("Sont TV is ON");
    }
    public  void off(){
        System.out.println("sony tv is OFF");
    }
    public  void changeChannel(int number){
        System.out.println("sony tv channel is  "+number);
    }
}

class samsungtv implements  TV{
    @Override
    public void on() {
        System.out.println("samsung tv is ON");
    }

    @Override
    public void off() {
        System.out.println("samsung tv is off");
    }

    @Override
    public void changeChannel(int number) {
        System.out.println("samsung channel is "+number);
    }
}
