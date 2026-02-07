package Design;


class SamsungPhone implements phone {
    public void showStorage() {
        System.out.println("Samsung Phone: 128 GB");
    }
}

class SamsungTV implements Tv {
    public void displayType() {
        System.out.println("Samsung TV: QLED");
    }
}

class SamsungEarphones implements Earphones {
    public void soundQuality() {
        System.out.println("Samsung Earphones: AKG Tuned");
    }
}
