public class Ac {
    boolean isOn = false;
    final int MAXIMUMTEMPERATURE = 30;
    final int MINIMUMTEMPERATURE = 16;
    int temperature = 16;


    public boolean turnOn(){
    this.isOn = true;
    return true;


}
    public boolean turnOff(){
    this.isOn = false;
    return false;

}

    
    public void increaseTemperature(){
        if(isOn == true && temperature  >= MINIMUMTEMPERATURE && temperature < MAXIMUMTEMPERATURE){
            
           temperature++;
       
    }
   }            

      public void decreaseTemperature(){
        if(isOn == true &&  temperature <= MAXIMUMTEMPERATURE  && temperature > MINIMUMTEMPERATURE){
             
           temperature--;
        }

    }
               
    public int getTemperature(){
    
        return this.temperature;
}

}
