package Design;

public class sonyFactory implements  ElectronicsFactory{
    public phone createPhone(){
        return new sonyPhone();
    }
    public Tv createTv(){
        return new sonyTv();
    }
    public  Earphones createEarphone(){
        return new SonyEarphones();
    }
}
