package com.outcomeai.lab;
import java.util.*;
public class ResearchTest {
 private static void expectInvalid(List<Double> values){try{Research.evaluate(values);throw new AssertionError("Expected invalid outcomes to be rejected: "+values);}catch(IllegalArgumentException expected){}}
 public static void main(String[] args){
  assert Research.candidates("Aviator 1.23x 2.50× 5X balance 500").equals(Arrays.asList(1.23,2.5,5.0));
  assert Research.candidates("0.5x 100001x").isEmpty();
  assert Research.parse("1.25, 2.5x\n3").equals(Arrays.asList(1.25,2.5,3.0));
  try{Research.parse("NaN");throw new AssertionError();}catch(IllegalArgumentException expected){}
  assert Double.isNaN(Research.evaluate(Collections.emptyList()).model);
  expectInvalid(null);
  expectInvalid(Collections.singletonList(null));
  expectInvalid(Arrays.asList(Double.NaN));
  expectInvalid(Arrays.asList(Double.POSITIVE_INFINITY));
  expectInvalid(Arrays.asList(0.99));
  expectInvalid(Arrays.asList(100000.01));
  assert Research.median(Arrays.asList(4.,2.,1.,3.))==2.5;
  List<Double>a=new ArrayList<>();Random r=new Random(17);for(int i=0;i<1000;i++)a.add(r.nextBoolean()?1.1:3.0);
  Research.Score score=Research.evaluate(a);assert score.n==950;assert score.model>=0&&score.model<=1;assert score.baseline>=0&&score.baseline<=1;
  System.out.printf("PASS: model %.5f, baseline %.5f%n",score.model,score.baseline);
 }
}