package com.myartacademy.app;

import android.app.Activity;
import android.os.Bundle;
import android.webkit.WebView;
import android.webkit.WebSettings;
import android.webkit.WebChromeClient;
import android.webkit.JavascriptInterface;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.pdf.PdfDocument;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Toast;
import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStream;

public class MainActivity extends Activity {
WebView web;
@Override public void onCreate(Bundle b) {
super.onCreate(b);
web = new WebView(this);
WebSettings s = web.getSettings();
s.setJavaScriptEnabled(true);
s.setDomStorageEnabled(true);
s.setAllowFileAccess(true);
web.setWebChromeClient(new WebChromeClient());
web.addJavascriptInterface(new Bridge(this), "AndroidBridge");
setContentView(web);
web.loadUrl("file:///android_asset/index.html");
}
@Override public void onBackPressed() {
web.evaluateJavascript("goHome()", null);
}
public class Bridge {
Context c;
Bridge(Context c){this.c=c;}
@JavascriptInterface public void saveImage(String dataUrl, String name) {
try {
String base64 = dataUrl.substring(dataUrl.indexOf(",")+1);
byte[] bytes = android.util.Base64.decode(base64, android.util.Base64.DEFAULT);
File dir = new File(c.getExternalFilesDir(null), "MyArtAcademy");
dir.mkdirs();
File out = new File(dir, name.replaceAll("[^a-zA-Z0-9_-]","_")+".png");
FileOutputStream fos = new FileOutputStream(out);
fos.write(bytes); fos.close();
runOnUiThread(() -> Toast.makeText(c,"تم حفظ الرسم داخل مجلد MyArtAcademy",Toast.LENGTH_LONG).show());
} catch(Exception e) {
runOnUiThread(() -> Toast.makeText(c,"تعذر حفظ الرسم",Toast.LENGTH_SHORT).show());
}
}
}
}
