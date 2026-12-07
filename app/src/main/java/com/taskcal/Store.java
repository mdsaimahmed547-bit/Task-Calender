package com.taskcal;

import android.content.Context;
import android.content.SharedPreferences;
import org.json.JSONArray;
import java.util.Calendar;
import java.util.Locale;

public class Store {
  static SharedPreferences p(Context c){ return c.getSharedPreferences("tc", 0); }
  static boolean bn(Context c){ return p(c).getBoolean("bn", false); }
  static void setBn(Context c, boolean v){ p(c).edit().putBoolean("bn", v).apply(); }
  static String tr(Context c, String en, String bangla){ return bn(c) ? bangla : en; }
  static String key(Calendar c){
    return String.format(Locale.US, "d%04d%02d%02d", c.get(Calendar.YEAR), c.get(Calendar.MONTH) + 1, c.get(Calendar.DAY_OF_MONTH));
  }
  static JSONArray get(Context c, String k){
    try { return new JSONArray(p(c).getString(k, "[]")); } catch (Exception e) { return new JSONArray(); }
  }
  static void put(Context c, String k, JSONArray a){ p(c).edit().putString(k, a.toString()).apply(); }
  static String num(Context c, int n){
    String s = String.valueOf(n);
    if (!bn(c)) return s;
    String d = "০১২৩৪৫৬৭৮৯";
    StringBuilder b = new StringBuilder();
    for (char ch : s.toCharArray()) b.append(d.charAt(ch - '0'));
    return b.toString();
  }
}
