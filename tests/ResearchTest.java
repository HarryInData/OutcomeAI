package com.outcomeai.lab;
import java.util.*;
public class ResearchTest {
 private static void rejects(Runnable action){try{action.run();throw new AssertionError("Expected invalid input to be rejected");}catch(IllegalArgumentException expected){}}
 public static void main(String[] args){
  assert Research.candidates("Aviator 1.23x 2.50× 5X balance 500").equals(Arrays.asList(1.23,2.5,5.0));
  assert Research.candidates("0.5x 100001x").isEmpty();
  assert Research.candidates(null).isEmpty();
  assert Research.parse("1.25, 2.5x\n3").equals(Arrays.asList(1.25,2.5,3.0));
  rejects(()->Research.parse(null));rejects(()->Research.parse("NaN"));
  assert Double.isNaN(Research.evaluate(Collections.emptyList()).model);
  assert Research.median(Arrays.asList(4.,2.,1.,3.))==2.5;
  rejects(()->Research.evaluate(null));
  rejects(()->Research.evaluate(Arrays.asList(1.0,Double.NaN)));
  rejects(()->Research.evaluate(Arrays.asList(1.0,Double.POSITIVE_INFINITY)));
  rejects(()->Research.evaluate(Arrays.asList(1.0,100001.0)));
  rejects(()->Research.median(Arrays.asList(1.0,null)));
  rejects(()->Research.median(Arrays.asList(0.5,2.0)));
  List<Double>a=new ArrayList<>();Random r=new Random(17);for(int i=0;i<1000;i++)a.add(r.nextBoolean()?1.1:3.0);
  Research.Score score=Research.evaluate(a);assert score.n==950;assert score.model>=0&&score.model<=1;assert score.baseline>=0&&score.baseline<=1;
  System.out.printf("PASS: model %.5f, baseline %.5f%n",score.model,score.baseline);
 }
}