package com.bechir.system;
public class SnapshotRulesTest {
 static void check(boolean result){if(!result)throw new AssertionError();}
 public static void main(String[] args){
  check(SnapshotRules.valid("theme",14));
  check(!SnapshotRules.valid("theme","14"));
  check(!SnapshotRules.valid("showDate",1));
  check(!SnapshotRules.valid("heroRadius",Integer.MAX_VALUE));
  check(SnapshotRules.valid("visualBg",0xff151515));
  check(SnapshotRules.valid("fav:com.example",true));
  check(!SnapshotRules.valid("fav:com.example","true"));
  check(SnapshotRules.valid("card:tablet:height",280));
  check(!SnapshotRules.valid("card:tablet:height",300000));
  check(SnapshotRules.valid("free:com.example:ink",0xffaaaaaa));
  check(SnapshotRules.valid("size",-1));
  check(SnapshotRules.valid("hijriOffset",-2));
  check(!SnapshotRules.valid("unrelated",true));
  for(int n=0;n<=6;n++)check(SnapshotRules.nextPage(0,-1,6,n)==0);
  check(SnapshotRules.nextPage(0,-1,6,13)==12);
  check(SnapshotRules.nextPage(12,1,6,13)==0);
  check(SnapshotRules.nextPage(0,1,6,13)==6);
  System.out.println("Snapshot types, ranges and orbit pagination checks passed");
 }
}
