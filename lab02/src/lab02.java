public class lab02 {
    public static void main(String[] args){
        AirPurifier x = new AirPurifier("Pro_max", " 01");
        AirPurifier y = new AirPurifier("Pro", " 01");
        AirPurifier z = new AirPurifier("Air", " 02");
        AirPurifier a = new AirPurifier("Mini", " 02");

        x.turnOn();
        y.turnOn();

        AirPurifier.TotalAirpurifier();

        x.setMode(1);
        y.setMode(4);
        z.setMode(3);

        x.turnOff();
        y.turnOff();
    }

}
