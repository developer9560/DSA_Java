package Design;

abstract class RemoteControl {
    protected TV tv;

    RemoteControl(TV tv){
        this.tv = tv;
    }

    abstract  void turnOn();
    abstract  void turnOff();
}
class BasicRemote extends RemoteControl {

    BasicRemote(TV tv) {
        super(tv);
    }

    void turnOn() {
        tv.on();
    }

    void turnOff() {
        tv.off();
    }
}


class AdvancedRemote extends RemoteControl {

    AdvancedRemote(TV tv) {
        super(tv);
    }

    void turnOn() {
        tv.on();
        System.out.println("Advanced Features Activated");
    }

    void turnOff() {
        System.out.println("Sleep Mode Activated");
        tv.off();
    }

    void setChannel(int number) {
        tv.changeChannel(number);
    }
}
