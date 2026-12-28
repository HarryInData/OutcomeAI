package com.outcomeai.lab;
import java.util.*;
public class ResearchTest {
 public static void main(String[] args) {
  assert Research.candidates("Aviator 1.23x 2.50× 5X balance 500").equals(Arrays.asList(1.23,2.5,5.0));
  assert Research.candidates("0.5x 100001x").isEmpty();
  assert Research.parse("1.25, 2.5x\n3").equals(Arrays.asList(1.25,2.5,3.0));
  try { Research.parse("NaN"); throw new AssertionError(); } catch (IllegalArgumentException expected) {}
  assert Double.isNaN(Research.evaluate(Collections.emptyList()).model);
  expectInvalid(null); expectInvalid(Arrays.asList(1.2, Double.NaN)); expectInvalid(Arrays.asList(1.2, Double.POSITIVE_INFINITY));
  expectInvalid(Arrays.asList(0.9)); expectInvalid(Arrays.asList(100000.1)); expectInvalid(Arrays.asList(1.0, null));
  assert Research.median(Arrays.asList(4.,2.,1.,3.))==2.5;
  List<Double>a=new ArrayList<>();Random r=new Random(17);for(int i=0;i<1000;i++)a.add(r.nextBoolean()?1.1:3.0);Research.Score score=Research.evaluate(a);assert score.n==950;assert score.model>=0&&score.model<=1;assert score.baseline>=0&&score.baseline<=1;
  System.out.printf("PASS: model %.5f, baseline %.5f; invalid histories rejected%n",score.model,score.baseline);
 }
 private static void expectInvalid(List<Double> values) { try { Research.evaluate(values); throw new AssertionError("Expected invalid history to be rejected"); } catch (IllegalArgumentException expected) {} }
}
