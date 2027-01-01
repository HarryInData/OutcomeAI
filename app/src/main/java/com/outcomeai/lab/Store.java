package com.outcomeai.lab;
import android.content.*;import org.json.*;import java.util.*;
final class Store {
 static SharedPreferences prefs(Context c){return c.getSharedPreferences("lab",0);}
 static String historyKey(Context c){return "history_"+target(c);}
 static List<Double> read(Context c){List<Double>a=new ArrayList<>();try{JSONArray j=new JSONArray(prefs(c).getString(historyKey(c),"[]"));for(int i=0;i<j.length();i++){double value=j.optDouble(i,Double.NaN);if(Double.isFinite(value)&&value>=1&&value<=100000)a.add(value);}}catch(JSONException ignored){}return a;}
 static void append(Context c,List<Double> add){List<Double>a=read(c);if(a.size()+add.size()>100000)throw new IllegalArgumentException("History limit: 100,000.");a.addAll(add);JSONArray j=new JSONArray();for(double x:a)try{j.put(x);}catch(JSONException e){throw new IllegalArgumentException(e);}prefs(c).edit().putString(historyKey(c),j.toString()).apply();}
 static String target(Context c){return prefs(c).getString("target","");}
 static String status(Context c){return prefs(c).getString("status","Not monitoring");}
 static void status(Context c,String s){prefs(c).edit().putString("status",s).apply();}
}