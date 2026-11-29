package com.masjid.tv;
import android.app.Activity; import android.os.Bundle; import android.view.*; import android.webkit.*;
public class MainActivity extends Activity {
 WebView w;
 public void onCreate(Bundle b){ super.onCreate(b); getWindow().addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON); immersive(); w=new WebView(this); w.getSettings().setJavaScriptEnabled(true); w.getSettings().setDomStorageEnabled(true); w.getSettings().setMediaPlaybackRequiresUserGesture(false); w.getSettings().setAllowFileAccessFromFileURLs(false); w.getSettings().setAllowUniversalAccessFromFileURLs(true); setContentView(w); w.loadUrl("file:///android_asset/index.html"); }
 void immersive(){getWindow().getDecorView().setSystemUiVisibility(5894);}
 public void onWindowFocusChanged(boolean f){super.onWindowFocusChanged(f);if(f)immersive();}
 public boolean onKeyDown(int k,KeyEvent e){if(k==KeyEvent.KEYCODE_MENU||k==KeyEvent.KEYCODE_BACK){w.evaluateJavascript("toggleSettings()",null);return true;}return super.onKeyDown(k,e);}
}
