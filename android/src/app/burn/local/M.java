package app.burn.local;
import android.app.Activity;import android.content.ContentValues;import android.content.Intent;import android.net.Uri;
import android.os.Build;import android.os.Bundle;import android.os.Environment;import android.provider.MediaStore;
import android.graphics.Color;import android.view.View;import android.webkit.*;import android.widget.Toast;
import java.io.File;import java.io.FileOutputStream;import java.io.OutputStream;
public class M extends Activity{
  WebView w;ValueCallback<Uri[]> cb;
  static final String JS="(function(){if(window.__bn)return;window.__bn=1;var B={},oc=URL.createObjectURL,oa=HTMLAnchorElement.prototype.click;"
   +"URL.createObjectURL=function(b){var u=oc.call(URL,b);B[u]=b;return u};"
   +"HTMLAnchorElement.prototype.click=function(){var a=this,b=a.href&&B[a.href];if(a.download&&b){var r=new FileReader();r.onload=function(){BurnNative.save(a.download,r.result)};r.readAsText(b);return}return oa.call(a)}})();";
  protected void onCreate(Bundle s){super.onCreate(s);
    getWindow().setStatusBarColor(Color.parseColor("#0a0a0a"));getWindow().setNavigationBarColor(Color.parseColor("#0a0a0a"));
    w=new WebView(this);w.setBackgroundColor(Color.parseColor("#0a0a0a"));
    WebSettings t=w.getSettings();t.setJavaScriptEnabled(true);t.setDomStorageEnabled(true);
    t.setSupportZoom(true);t.setBuiltInZoomControls(true);t.setDisplayZoomControls(false);
    t.setMediaPlaybackRequiresUserGesture(false);t.setAllowFileAccess(true);t.setAllowContentAccess(false);
    t.setAllowFileAccessFromFileURLs(false);t.setAllowUniversalAccessFromFileURLs(false);
    w.addJavascriptInterface(new Object(){@JavascriptInterface public void save(String n,String d){doSave(n,d);}},"BurnNative");
    w.setWebViewClient(new WebViewClient(){
      public boolean shouldOverrideUrlLoading(WebView v,WebResourceRequest r){return !r.getUrl().toString().startsWith("file:///android_asset/");}
      public void onPageStarted(WebView v,String u,android.graphics.Bitmap b){v.evaluateJavascript(JS,null);}
      public void onPageFinished(WebView v,String u){v.evaluateJavascript(JS,null);}});
    w.setWebChromeClient(new WebChromeClient(){
      public boolean onShowFileChooser(WebView v,ValueCallback<Uri[]> c,FileChooserParams p){
        if(cb!=null)cb.onReceiveValue(null);cb=c;Intent i=new Intent(Intent.ACTION_GET_CONTENT);i.addCategory(Intent.CATEGORY_OPENABLE);i.setType("*/*");
        try{startActivityForResult(Intent.createChooser(i,"BURN backup file"),7);}catch(Exception e){cb=null;c.onReceiveValue(null);return false;}return true;}});
    setContentView(w);
    if(s==null)w.loadUrl("file:///android_asset/index.html");else w.restoreState(s);
  }
  protected void onSaveInstanceState(Bundle s){super.onSaveInstanceState(s);w.saveState(s);}
  protected void onActivityResult(int q,int r,Intent d){if(q==7&&cb!=null){cb.onReceiveValue(WebChromeClient.FileChooserParams.parseResult(r,d));cb=null;}else super.onActivityResult(q,r,d);}
  public void onBackPressed(){finish();}
  void say(final String m){runOnUiThread(new Runnable(){public void run(){Toast.makeText(M.this,m,Toast.LENGTH_LONG).show();}});}
  void doSave(String n,String d){
    try{n=n.replaceAll("[^A-Za-z0-9._-]","_");byte[] by=d.getBytes("UTF-8");OutputStream o;
      if(Build.VERSION.SDK_INT>=29){ContentValues v=new ContentValues();v.put(MediaStore.Downloads.DISPLAY_NAME,n);v.put(MediaStore.Downloads.MIME_TYPE,"application/json");v.put(MediaStore.Downloads.RELATIVE_PATH,Environment.DIRECTORY_DOWNLOADS);
        Uri u=getContentResolver().insert(MediaStore.Downloads.EXTERNAL_CONTENT_URI,v);o=getContentResolver().openOutputStream(u);}
      else{File f=new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS),n);o=new FileOutputStream(f);}
      o.write(by);o.close();say("Saved "+n+" in Downloads");}catch(Exception e){say("Backup could not be saved: "+e.getMessage());}}
}
