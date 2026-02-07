package Design;

public class showroom {

    public static void main(String[] args){
        samsunFactory samFactory =  new samsunFactory();

        phone samphone = samFactory.createPhone();
        Tv tv = samFactory.createTv();
        Earphones earphones = samFactory.createEarphone();
        samphone.showStorage();
        tv.displayType();
        earphones.soundQuality();

        System.out.println("\n==========\n");

        ElectronicsFactory factory = new xiomiFactory();
        phone Xiomphone = factory.createPhone();
        Xiomphone.showStorage();
        Tv xiotv  = factory.createTv();
        xiotv.displayType();
        Earphones xiomiEarphones = factory.createEarphone();
        xiomiEarphones.soundQuality();

        System.out.println("\n==========\n");

        ElectronicsFactory sonyfactory = new sonyFactory();
        phone sonyPhone = sonyfactory.createPhone();
        Tv sonyTv = sonyfactory.createTv();
        Earphones sonyEarphones = sonyfactory.createEarphone();
        sonyPhone.showStorage();
        sonyTv.displayType();
        sonyEarphones.soundQuality();




    }
}
