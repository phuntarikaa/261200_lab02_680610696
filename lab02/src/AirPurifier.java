class AirPurifier {
    //Instance variables
    String model;
    String serialNo;
    boolean power;
    int mode;

    //Class variables
    static int modelCount;
    static int auto = 1;
    static int eco = 2;
    static int sleep = 3;

    //Instance methods
    void turnOn() {
        power = true;
        IO.println("Power of "+model+serialNo+" is on");
    }
    void turnOff() {
        power = false;
        IO.println("Power of "+model+serialNo+" is off");
    }

    void setMode(int mode) {
        if(!power){
            IO.println("Please make sure the " + model + serialNo + " is powered on.");
        }else {
            String m;
            if (mode == auto) m = "Auto";
            else if (mode == eco) m = "Eco";
            else if (mode == sleep) m = "Sleep";
            else {
                IO.println("Invalid mode (use auto, eco or sleep).");
                return;
            }
            this.mode = mode;
            IO.println("Mode of " + model + serialNo + " is set to " + m);
        }
    }

    //Class methods
    static int TotalAirpurifier(){
        IO.println("We have "+modelCount+" Airpurifier");
        return modelCount;
    }

    //Constructor
    AirPurifier(String model, String serialNo){
        if(!model.equals("Pro_max") && !model.equals("Pro") && !model.equals("Air")){
            IO.println("We only have 3 model -> Pro_max , Pro , Air");
            return;
        }
        this.model = model;
        this.serialNo = serialNo;
        power = false;
        modelCount++;
        IO.println("Model : "+model);
        IO.println("Serial number :"+serialNo);
        IO.println();

    }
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





