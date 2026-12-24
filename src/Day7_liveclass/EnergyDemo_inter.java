package Day7_liveclass;
interface EnergySource{
    boolean recharge(String vehicle);
}
class ElectricCharging implements EnergySource{

    @Override
    public boolean recharge(String vehicle){
        System.out.println(vehicle + " connected to fast charger");
        System.out.println("Battery charged to 100%");
        return true;
    }
}

class HydrogenFuel implements EnergySource{

    @Override
    public boolean recharge(String vehicle){
        System.out.println(vehicle + " connected to hydrogen pump");
        System.out.println("Hydrogen tank filled successfully");
        return true;
    }
}
class SolarCharging implements EnergySource{

    @Override
    public boolean recharge(String vehicle){
        System.out.println(vehicle + " activated solar panels");
        System.out.println("Battery charged using solar energy");
        return true;
    }
}

class EnergyStation{
    void charge(String vehicle,EnergySource source){
        if(source.recharge(vehicle)){
            System.out.println("Vehicle is ready to drive");
        }
        System.out.println("");
    }
}

public class EnergyDemo_inter {
    public  static  void  main(String[] args){
        EnergyStation station=new EnergyStation();
        station.charge("tesla",new ElectricCharging());
        station.charge("Toyota",new HydrogenFuel());
        station.charge("solar car",new SolarCharging());
    }
}
