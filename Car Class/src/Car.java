/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

/**
 *
 * @author Semeshan
 */
class Vehicle
{
    public Vehicle(float consump, float tank, String brand)
    {
        setFuelConsumption(consump);
        setTankCapacity(tank);
        setBrandName(brand);
    }

    private float fuelConsumption;
    public float getFuelConsumption(){
        return fuelConsumption;
    }
    public void setFuelConsumption(float parm){
        fuelConsumption = parm;
    }

    private float tankCapacity;
    public float getTankCapacity(){
        return tankCapacity;
    }
    public void setTankCapacity(float parm){
        tankCapacity = parm;
    }

    private String brandName;
    public String getBrandName(){
        return brandName;
    }
    public void setBrandName(String parm){
        if(parm != ""){
            brandName = parm;
        }
    }

    public String calculateDistance(){
        return (
            "With a tank capacity of " + Float.toString(tankCapacity)
            + " liters and a fuel consumption rate of " 
            + Float.toString(fuelConsumption)
            + " liters per 100km, this car can travel a distance of "
            + Float.toString((tankCapacity / fuelConsumption) * 100) 
            + " kilometers on one tank. \n"
        );
    } 
}

class Car extends Vehicle
{
    public Car(float consump, float tank, String brand, float reverseSpeed)
    {
        // Pass parent data to Vehicle
        super(consump, tank, brand);
        // Save child data in Car
        setReverseSpeed(reverseSpeed);
    }
    
    private float reverseSpeed;
    public float getReverseSpeed(){
        return reverseSpeed;
    }
    public void setReverseSpeed(float parm){
        reverseSpeed = parm;
    }

}

class JavaCar{
    public static void main(String[] args){
        // FuelConsumption, Tank Capacity, brandName, reverseSpeed
        Car Ferrari = new Car(11, 45, "Farrari", 25);
        Car Bugatti = new Car(13, 58, "Bugatti", 32);

        System.out.println(Ferrari.calculateDistance());
        System.out.println(Bugatti.calculateDistance());
    }
}
