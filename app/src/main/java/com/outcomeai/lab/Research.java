package com.outcomeai.lab;
import java.util.*;import java.util.regex.*;
public final class Research {
 private static final Pattern MULT=Pattern.compile("(?<![\\d.])([0-9]{1,6}(?:[.,][0-9]{1,3})?)\\s*[xX×](?![a-zA-Z])");
 public static List<Double> candidates(String s){List<Double> a=new ArrayList<>(); Matcher m=MULT.matcher(s); while(m.find() && a.size()<60){double v=Double.parseDouble(m.group(1).replace(',','.'));if(v>=1&&v<=100000)a.add(v);}return a;}
 public static final class Score {public final int n;public final double model,baseline;Score(int n,double m,double b){this.n=n;model=m;baseline=b;}}
 public static Score evaluate(List<Double> data){
  if(data==null)throw new IllegalArgumentException("Outcome history is required.");
  for(Double value:data){if(value==null||!Double.isFinite(value)||value<1||value>100000)throw new IllegalArgumentException("Outcomes must be finite values from 1 to 100000.");}
  double[] w={0,0,0};int seen=0,ones=0,n=0;double m=0,b=0;for(int i=0;i<data.size();i++){int y=data.get(i)>=2?1:0;double base=(ones+1.0)/(seen+2.0);if(i>0){double prev=data.get(i-1);double[] f={1,Math.min(6,Math.log(prev))/6,prev>=2?1:0};double z=0;for(int j=0;j<3;j++)z+=w[j]*f[j];double p=1/(1+Math.exp(-z));if(i>=50){m+=(p-y)*(p-y);b+=(base-y)*(base-y);n++;}for(int j=0;j<3;j++)w[j]+=.035*((y-p)*f[j]-(j==0?0:.001*w[j]));}ones+=y;seen++;}return new Score(n,n==0?Double.NaN:m/n,n==0?Double.NaN:b/n);}
 public static double median(List<Double> a){if(a.isEmpty())return Double.NaN;List<Double>b=new ArrayList<>(a);Collections.sort(b);int i=b.size()/2;return b.size()%2==0?(b.get(i-1)+b.get(i))/2:b.get(i);}
 public static List<Double> parse(String s){List<Double>a=new ArrayList<>();if(s.trim().isEmpty())throw new IllegalArgumentException("Enter completed outcomes.");for(String t:s.trim().split("[\\s,;]+")){double x=Double.parseDouble(t.replaceAll("[xX×]$",""));if(!Double.isFinite(x)||x<1||x>100000)throw new IllegalArgumentException("Use values from 1 to 100000.");a.add(x);}return a;}
}
