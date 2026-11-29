package com.masjid.tv;
import android.app.Activity; import android.os.Bundle; import android.view.*; import android.webkit.*;
public class MainActivity extends Activity {
 WebView w;
 public void onCreate(Bundle b){ super.onCreate(b); getWindow().addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON); immersive(); w=new WebView(this); w.getSettings().setJavaScriptEnabled(true); w.getSettings().setDomStorageEnabled(true); w.getSettings().setMediaPlaybackRequiresUserGesture(false); w.getSettings().setAllowFileAccessFromFileURLs(false); w.getSettings().setAllowUniversalAccessFromFileURLs(true); w.setFocusable(true); w.setFocusableInTouchMode(true); setContentView(w); w.requestFocus(); w.loadUrl("file:///android_asset/index.html"); }
 void immersive(){getWindow().getDecorView().setSystemUiVisibility(5894);}
 public void onWindowFocusChanged(boolean f){super.onWindowFocusChanged(f);if(f)immersive();}
 @Override public boolean dispatchKeyEvent(KeyEvent e){
 int k=e.getKeyCode();
 if(k==KeyEvent.KEYCODE_MENU||k==KeyEvent.KEYCODE_BACK||k==KeyEvent.KEYCODE_DPAD_UP||k==KeyEvent.KEYCODE_DPAD_DOWN){
 if(e.getAction()==KeyEvent.ACTION_DOWN && w!=null){String key=k==KeyEvent.KEYCODE_MENU?"Menu":k==KeyEvent.KEYCODE_BACK?"Back":k==KeyEvent.KEYCODE_DPAD_UP?"ArrowUp":"ArrowDown";w.evaluateJavascript("remoteKey('"+key+"')",null);}return true;}
 return super.dispatchKeyEvent(e);
 }
}
