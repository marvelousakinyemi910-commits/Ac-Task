import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

public class AcTest{
    @Test
    public void testThatAcIsOn(){
       Ac checking = new Ac();
		boolean isOn = checking.turnOn();
		assertTrue(isOn);
}
    @Test
    public void testThatAcIsOff(){
       Ac checking = new Ac();
		boolean isOn = checking.turnOff();
		assertFalse(isOn);
	
}
    @Test
    public void testThatAcCanIncrease(){
     Ac checking = new Ac();
     checking.turnOn();
     int currentTemperature = checking.getTemperature();
     assertEquals(currentTemperature,16);

     checking.increaseTemperature();

     int expectedTemperature = checking.getTemperature();
     int actualTemperature = 17;
     assertEquals(expectedTemperature,actualTemperature);
    
  }
    @Test
    public void testThatAcCanNotIncreaseBeyond30(){
     Ac checking = new Ac();
     checking.turnOn();
   
     int currentTemperature = checking.getTemperature();
     assertEquals(currentTemperature,16);

    for(int count = 0; count < 16; count++){
     checking.increaseTemperature();
    }
     int expectedTemperature = checking.getTemperature();
     int actualTemperature = 30;
     assertEquals(expectedTemperature,actualTemperature);

}

     @Test
    public void testThatAcCantNotDecreaseBeyond16(){
     Ac checking = new Ac();
     checking.turnOn();
     int currentTemperature = checking.getTemperature();
     assertEquals(currentTemperature,16);

     checking.decreaseTemperature();

     int expectedTemperature = checking.getTemperature();
     int actualTemperature = 16;
     assertEquals(expectedTemperature,actualTemperature);
    
  }

 @Test
    public void testThatAcCanDecrease(){
     Ac checking = new Ac();
     checking.turnOn();
   
     int currentTemperature = checking.getTemperature();
     assertEquals(currentTemperature,16);

        for(int count = 0; count < 15; count++){
        checking.increaseTemperature();
     }

        int newCurrentTemperature = checking.getTemperature();
        assertEquals(newCurrentTemperature,30);
        checking.decreaseTemperature();

        int expectedTemperature = checking.getTemperature();
        int actualTemperature = 29;
        assertEquals(expectedTemperature,actualTemperature);

}



}




