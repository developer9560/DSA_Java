package Design;

class XiaomiPhone implements phone {
    public void showStorage() {
        System.out.println("Xiaomi Phone: 512 GB");
    }
}

class XiaomiTV implements Tv {
    public void displayType() {
        System.out.println("Xiaomi TV: LED Smart TV");
    }
}

class XiaomiEarphones implements Earphones {
    public void soundQuality() {
        System.out.println("Xiaomi Earphones: Budget Good Quality");
    }
}
