package Design;

public class samsunFactory implements ElectronicsFactory{
    public phone createPhone(){
        return new SamsungPhone();
    }
    public Tv createTv(){
        return new SamsungTV();
    }
    public Earphones createEarphone(){
        return new SamsungEarphones();
    }
}
