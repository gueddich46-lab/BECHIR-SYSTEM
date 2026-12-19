package com.bechir.system;
import java.util.*;
/** Validate every setting before modifying preferences or media. */
final class SnapshotRules {
 static final Set<String> FLAGS=new HashSet<>(Arrays.asList("frenchUI","autoNight","black","visualBold","eco","custom","clockRecoveryV1","wideClock","showFrequent","showFolders","layoutLock","notificationDots","wallpaper","hideNavigation","smartSuggestions","worldNames","clock12","clockSeconds","showClock","showDate","showBattery","showNames","showShortcuts"));
 static final Set<String> NUMBERS=new HashSet<>(Arrays.asList("theme","fontSizeIndex","fontType","visualMargin","badgeSize","visualSearchRadius","visualGap","columns","layoutMode","visualIconSize","size","visualRadius","cardShape","heroRadius","clockSize","heroDateSize","hijriOffset","heroHijriSize","heroBatterySize","dockIconSize","iconGap","visualNameSize","iconTint","iconMode","iconShape","visualOpacity","visualBorder","visualNavRadius","menuRadius","menuFont","worldMode","worldSize","worldGap","orbitCount","clockStyleV2","clockStyle","clockInk","heroBatteryStroke","iconSkin"));
 static final Set<String> COLORS=new HashSet<>(Arrays.asList("visualBg","visualDark","visualPale","customAccent","visualHeading","visualSearchText","visualSearch","heroColor","heroDateColor","heroHijriColor","dockIconColor","nameColor","visualBorderColor","visualNavActive","visualNavText","menuColor","heroBatteryColor","heroBatteryText"));
 static boolean reserved(String k){return k.startsWith("design:")||k.startsWith("usage:")||k.equals("notificationDots")||k.equals("themeUndo");}
 static boolean valid(String k,Object v){
  if(k==null||k.length()>512||reserved(k))return false;
  if(FLAGS.contains(k)||k.matches("(fav|hidden):.+")||k.matches("folder:.+:.+"))return v instanceof Boolean;
  if(k.matches("(alias|shortcut|customIcon):.+")||k.equals("externalPack"))return v instanceof String&&((String)v).length()<=4096;
  if(!(v instanceof Integer))return false;
  int n=(Integer)v;
  if(COLORS.contains(k)||k.matches("free:.+:(bg|edge|ink)"))return true;
  if(k.startsWith("order:"))return n>=0&&n<=100000;
  if(k.equals("hijriOffset"))return n>=-2&&n<=2;
  if(k.equals("size"))return n>=-1&&n<=1;
  if(k.equals("clockSize")||k.equals("fontSizeIndex"))return n>=0&&n<=2;
  if(k.equals("clockInk"))return n>=0&&n<=6;
  if(k.equals("clockStyleV2")||k.equals("clockStyle"))return n>=0&&n<=23;
  if(k.matches("card:(phone|tablet):.+")){
   String field=k.substring(k.lastIndexOf(':')+1);
   switch(field){case "width":return n>=40&&n<=100;case "gap":return n>=0&&n<=16;case "columns":return n>=0&&n<=6;case "position":return n>=0&&n<=2;case "icon":return n>=24&&n<=144;case "height":return n>=54&&n<=280;case "radius":return n>=0&&n<=60;default:return false;}
  }
  if(k.startsWith("individualTint:"))return n>=0&&n<=64;
  if(k.matches("free:.+:(radius|opacity|border|iconAlpha|iconRadius|size|font)")){
   String field=k.substring(k.lastIndexOf(':')+1);
   switch(field){case "radius":return n>=0&&n<=60;case "opacity":case "iconAlpha":return n>=0&&n<=100;case "border":return n>=0&&n<=5;case "iconRadius":return n>=0&&n<=38;case "size":return n>=24&&n<=144;case "font":return n>=9&&n<=20;default:return false;}
  }
  if(k.equals("visualMargin"))return n>=0&&n<=24;
  if(k.equals("worldSize"))return n>=24&&n<=144;
  if(k.equals("heroRadius")||k.equals("visualRadius"))return n>=0&&n<=60;
  if(k.equals("visualOpacity"))return n>=0&&n<=100;
  if(k.equals("heroBatterySize"))return n>=30&&n<=60;
  if(k.equals("theme"))return n>=0&&n<=14;
  return NUMBERS.contains(k)&&n>=0&&n<=256;
 }
 static int nextPage(int offset,int direction,int pageSize,int count){
  if(count<=pageSize||count<=0)return 0;
  int last=((count-1)/pageSize)*pageSize;
  int next=offset+direction*pageSize;
  return next<0?last:next>last?0:next;
 }
}
