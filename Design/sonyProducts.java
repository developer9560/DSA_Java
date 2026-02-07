package Design;
class sonyPhone implements phone{
    public void showStorage(){
        System.out.println("Sony Phone : 64gb");
    }
}

class sonyTv implements Tv{
    public void displayType(){
        System.out.println("Sony Tv: Bravia Oled");
    }
}

class SonyEarphones implements Earphones{
    public void soundQuality()
    {
        System.out.println("Sony Earphones : Etra base");
    }
}
