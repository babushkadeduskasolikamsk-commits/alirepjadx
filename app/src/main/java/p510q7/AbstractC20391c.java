package p510q7;

import android.view.View;
import com.p125uc.webview.export.DownloadListener;
import com.p125uc.webview.export.WebView;

/* renamed from: q7.c */
/* loaded from: classes3.dex */
public abstract class AbstractC20391c {
    /* renamed from: a */
    public static void m65286a(WebView webView, DownloadListener downloadListener) {
        if (webView == null || downloadListener == null) {
            return;
        }
        webView.setDownloadListener(downloadListener);
    }

    /* renamed from: b */
    public static void m65287b(WebView webView, View.OnKeyListener onKeyListener) {
        if (webView == null || onKeyListener == null) {
            return;
        }
        webView.setOnKeyListener(onKeyListener);
    }
}
