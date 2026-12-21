package com.nexus.toplyrics;
import java.util.*;import java.util.regex.*;
final class LrcParser {
 static final class Line {final long time;final String text;Line(long t,String s){time=t;text=s;}}
 private static final Pattern TIME=Pattern.compile("\\[(\\d{1,2}):(\\d{2})(?:[.:](\\d{1,3}))?\\]");
 static List<Line> parse(String raw){List<Line> out=new ArrayList<>();if(raw==null)return out;
  for(String row:raw.split("\\r?\\n")){Matcher m=TIME.matcher(row);List<Long> ts=new ArrayList<>();while(m.find()){long min=Long.parseLong(m.group(1)),sec=Long.parseLong(m.group(2));String f=m.group(3);long ms=f==null?0:Long.parseLong(f.length()==1?f+"00":f.length()==2?f+"0":f);ts.add((min*60+sec)*1000+ms);}String txt=TIME.matcher(row).replaceAll("").replaceAll("\\[[^]]*\\]","").trim();for(Long t:ts)if(!txt.isEmpty())out.add(new Line(t,txt));}
  if(out.isEmpty()){long t=0;for(String row:raw.split("\\r?\\n")){String s=row.trim();if(!s.isEmpty()&&!s.startsWith("[ar:")&&!s.startsWith("[ti:")&&!s.startsWith("[al:")&&!s.startsWith("[by:")&&!s.startsWith("[length:"))out.add(new Line(t++,s));}}
  Collections.sort(out,Comparator.comparingLong(x->x.time));return out;
 }
}
