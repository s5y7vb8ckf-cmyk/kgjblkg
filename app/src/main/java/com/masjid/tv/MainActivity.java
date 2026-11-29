package com.masjid.tv;
import android.app.Activity;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.WindowManager;
import android.webkit.WebView;
import android.webkit.JavascriptInterface;
import android.view.inputmethod.InputMethodManager;
import android.content.Context;

public class MainActivity extends Activity {
    WebView w;

    @Override
    public void onCreate(Bundle b){
        super.onCreate(b);
        getWindow().addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);
        immersive();
        w = new WebView(this);
        w.getSettings().setJavaScriptEnabled(true);
        w.getSettings().setDomStorageEnabled(true);
        w.getSettings().setMediaPlaybackRequiresUserGesture(false);
        w.getSettings().setAllowFileAccessFromFileURLs(false);
        w.getSettings().setAllowUniversalAccessFromFileURLs(true);
        w.addJavascriptInterface(new KeyboardBridge(), "TVKeyboard");
        w.setFocusable(true);
        w.setFocusableInTouchMode(true);
        setContentView(w);
        w.requestFocus();
        w.loadUrl("file:///android_asset/index.html");
    }

    class KeyboardBridge {
        @JavascriptInterface public void show(){runOnUiThread(()->{w.requestFocus(); ((InputMethodManager)getSystemService(Context.INPUT_METHOD_SERVICE)).showSoftInput(w, InputMethodManager.SHOW_IMPLICIT);});}
        @JavascriptInterface public void hide(){runOnUiThread(()->((InputMethodManager)getSystemService(Context.INPUT_METHOD_SERVICE)).hideSoftInputFromWindow(w.getWindowToken(),0));}
    }
    void immersive(){
        getWindow().getDecorView().setSystemUiVisibility(5894);
    }

    @Override
    public void onWindowFocusChanged(boolean f){
        super.onWindowFocusChanged(f);
        if(f) immersive();
    }

    private boolean sendRemoteKey(String key){
        if(w!=null){
            w.evaluateJavascript("remoteKey('"+key+"')", null);
            return true;
        }
        return false;
    }

    @Override
    public boolean dispatchKeyEvent(KeyEvent e){
        int k=e.getKeyCode();
        if(e.getAction()==KeyEvent.ACTION_DOWN){
            switch(k){
                case KeyEvent.KEYCODE_MENU:
                    return sendRemoteKey("Menu");
                case KeyEvent.KEYCODE_BACK:
                    return sendRemoteKey("Back");
                case KeyEvent.KEYCODE_DPAD_UP:
                    return sendRemoteKey("ArrowUp");
                case KeyEvent.KEYCODE_DPAD_DOWN:
                    return sendRemoteKey("ArrowDown");
                case KeyEvent.KEYCODE_DPAD_LEFT:
                    return sendRemoteKey("ArrowLeft");
                case KeyEvent.KEYCODE_DPAD_RIGHT:
                    return sendRemoteKey("ArrowRight");
                case KeyEvent.KEYCODE_DPAD_CENTER:
                case KeyEvent.KEYCODE_ENTER:
                case KeyEvent.KEYCODE_NUMPAD_ENTER:
                    return sendRemoteKey("Enter");
            }
        }
        return super.dispatchKeyEvent(e);
    }
}
