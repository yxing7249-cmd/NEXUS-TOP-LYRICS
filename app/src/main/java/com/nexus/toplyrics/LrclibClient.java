package com.nexus.toplyrics;
import android.net.Uri;import org.json.*;import java.io.*;import java.net.*;import java.nio.charset.StandardCharsets;
final class LrclibClient {
 static final class Result{final String lyrics;final boolean synced;Result(String l,boolean s){lyrics=l;synced=s;}}
 static Result find(String title,String artist,String album,long durationMs)throws Exception{
  Uri.Builder b=Uri.parse("https://lrclib.net/api/search").buildUpon().appendQueryParameter("track_name",title).appendQueryParameter("artist_name",artist==null?"":artist);if(album!=null&&!album.trim().isEmpty())b.appendQueryParameter("album_name",album);if(durationMs>0)b.appendQueryParameter("duration",String.valueOf(durationMs/1000));
  HttpURLConnection c=(HttpURLConnection)new URL(b.build().toString()).openConnection();c.setRequestMethod("GET");c.setConnectTimeout(9000);c.setReadTimeout(12000);c.setRequestProperty("User-Agent","NEXUS-TOP-LYRICS/1.1 Android");
  try{if(c.getResponseCode()!=200)return null;StringBuilder body=new StringBuilder();BufferedReader r=new BufferedReader(new InputStreamReader(c.getInputStream(),StandardCharsets.UTF_8));String line;while((line=r.readLine())!=null)body.append(line);r.close();JSONArray arr=new JSONArray(body.toString());JSONObject fallback=null;
   for(int i=0;i<arr.length();i++){JSONObject o=arr.getJSONObject(i);if(!o.optString("syncedLyrics","").trim().isEmpty())return new Result(o.getString("syncedLyrics"),true);if(fallback==null&&!o.optString("plainLyrics","").trim().isEmpty())fallback=o;}
   return fallback==null?null:new Result(fallback.getString("plainLyrics"),false);
  }finally{c.disconnect();}
 }
}
