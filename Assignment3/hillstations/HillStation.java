// Parent Class
class HillStations {

    void famousfood() {
        System.out.println("Hill station famous food");
    }

    void famousfor() {
        System.out.println("Hill station famous for tourism");
    }
}

class Manali extends HillStations {
    @Override
    void famousfood() {
        System.out.println("Manali Famous Food: Siddu");
    }
    @Override
    void famousfor() {
        System.out.println("Manali Famous For: Snow and Adventure Sports");
    }
}

class Mussoorie extends HillStations {
    @Override
    void famousfood() {
        System.out.println("Mussoorie Famous Food: Momos");
    }
    @Override
    void famousfor() {
        System.out.println("Mussoorie Famous For: Scenic Beauty");
    }
}

class Gulmarg extends HillStations {
    @Override
    void famousfood() {
        System.out.println("Gulmarg Famous Food: Kashmiri Pulao");
    }
    @Override
    void famousfor() {
        System.out.println("Gulmarg Famous For: Skiing");
    }
}

public class HillStation {
    public static void main(String[] args) {

        HillStations hs;

        hs = new Manali();
        hs.famousfood();
        hs.famousfor();

        System.out.println();

        hs = new Mussoorie();
        hs.famousfood();
        hs.famousfor();

        System.out.println();

        hs = new Gulmarg();
        hs.famousfood();
        hs.famousfor();
    }
}