package uz.elmir.collection;
import android.app.Activity;import android.os.Bundle;import android.webkit.*;import android.content.*;import android.net.Uri;import android.speech.tts.TextToSpeech;import java.util.Locale;
public class MainActivity extends Activity {
 WebView web; ValueCallback<Uri[]> picker; TextToSpeech speech;
 @Override public void onCreate(Bundle b){super.onCreate(b);web=new WebView(this);setContentView(web);web.getSettings().setJavaScriptEnabled(true);web.getSettings().setDomStorageEnabled(true);web.getSettings().setAllowFileAccessFromFileURLs(false);web.getSettings().setAllowUniversalAccessFromFileURLs(false);speech=new TextToSpeech(this,s->{if(s==TextToSpeech.SUCCESS)speech.setLanguage(new Locale("ru"));});
 web.addJavascriptInterface(new Object(){@JavascriptInterface public void speak(String text){runOnUiThread(()->speech.speak(text,TextToSpeech.QUEUE_FLUSH,null,"reminder"));}@JavascriptInterface public void releases(){runOnUiThread(()->startActivity(new Intent(Intent.ACTION_VIEW,Uri.parse("https://github.com/Elmir323/my-collection/releases/latest"))));}},"Native");
 web.setWebViewClient(new WebViewClient(){@Override public boolean shouldOverrideUrlLoading(WebView v,WebResourceRequest r){return true;}});
 web.setWebChromeClient(new WebChromeClient(){@Override public boolean onShowFileChooser(WebView v,ValueCallback<Uri[]> c,FileChooserParams p){if(picker!=null)picker.onReceiveValue(null);picker=c;try{startActivityForResult(p.createIntent(),7);}catch(Exception e){picker.onReceiveValue(null);picker=null;}return true;}});
 web.loadUrl("file:///android_asset/index.html"); }
 @Override protected void onActivityResult(int r,int c,Intent i){super.onActivityResult(r,c,i);if(r==7&&picker!=null){picker.onReceiveValue(WebChromeClient.FileChooserParams.parseResult(c,i));picker=null;}}
 @Override protected void onDestroy(){if(speech!=null)speech.shutdown();super.onDestroy();}
}
