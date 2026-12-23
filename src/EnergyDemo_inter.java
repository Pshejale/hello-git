interface Energysource{
    boolean recharge(String vehicle);
}
class electriccharging implements Energysource{

    @Override
    public boolean recharge(String vehicle){
        System.out.println(vehicle + " connected to fast charger");
        System.out.println("Battery charged to 100%");
        return true;
    }
}

class hydrogenfuel implements Energysource{

    @Override
    public boolean recharge(String vehicle){
        System.out.println(vehicle + " connected to hydrogen pump");
        System.out.println("Hydrogen tank filled successfully");
        return true;
    }
}
class solarcharging implements Energysource{

    @Override
    public boolean recharge(String vehicle){
        System.out.println(vehicle + " activated solar panels");
        System.out.println("Battery charged using solar energy");
        return true;
    }
}

class energystation{
    void charge(String vehicle,Energysource source){
        if(source.recharge(vehicle)){
            System.out.println("Vehicle is ready to drive!");
        }
        System.out.println("");
    }
}

public class EnergyDemo_inter {
    public  static  void  main(String[] args){
        energystation station=new energystation();
        station.charge("tesla",new electriccharging());
        station.charge("Toyata ",new hydrogenfuel());
        station.charge("solar car",new solarcharging());
    }
}
