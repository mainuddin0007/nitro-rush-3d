package com.sanmain.nitrorush3d;
import android.app.Activity;import android.os.Bundle;import android.webkit.*;import android.content.Intent;import android.net.Uri;
public class MainActivity extends Activity {
  WebView w;
  @Override protected void onCreate(Bundle b){ super.onCreate(b); w=new WebView(this);
    WebSettings s=w.getSettings(); s.setJavaScriptEnabled(true); s.setDomStorageEnabled(true); s.setMediaPlaybackRequiresUserGesture(false); s.setAllowFileAccess(true);
    w.setWebChromeClient(new WebChromeClient());
    w.setWebViewClient(new WebViewClient(){ @Override public boolean shouldOverrideUrlLoading(WebView v, WebResourceRequest r){ String u=r.getUrl().toString();
      if(u.startsWith("file:")) return false; try{ startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse(u)));}catch(Exception e){} return true; } });
    setContentView(w); w.loadUrl("file:///android_asset/index.html"); }
  @Override public void onBackPressed(){ if(w.canGoBack()) w.goBack(); else super.onBackPressed(); }
}
