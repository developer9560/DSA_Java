package Design;

public class xiomiFactory implements  ElectronicsFactory{
    public phone createPhone(){
        return new XiaomiPhone();
    }
    public Tv createTv(){
        return new XiaomiTV();
    }
    public Earphones createEarphone(){
        return new XiaomiEarphones();
    }
}
