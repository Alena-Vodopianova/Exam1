package at.fhj.msd;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;

import org.junit.jupiter.api.Test;

public class MathServiceTest { 
    @Test 
 void Math(){
    MathService math = new MathService();
    double result = math.average(List.of(10,20,30));
    assertEquals(20.0, result);
 }
}
