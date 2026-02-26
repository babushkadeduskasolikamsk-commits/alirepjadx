package p497pq;

import android.webkit.WebView;
import com.aliexpress.service.utils.AbstractC8190i;

/* renamed from: pq.o */
/* loaded from: classes4.dex */
public abstract class AbstractC20278o {
    /* renamed from: a */
    public static void m64886a(WebView webView) {
        try {
            webView.stopLoading();
            webView.clearFormData();
            webView.clearAnimation();
            webView.clearDisappearingChildren();
            webView.clearView();
            webView.clearHistory();
            webView.destroyDrawingCache();
            webView.freeMemory();
            webView.destroy();
        } catch (Exception e11) {
            AbstractC8190i.m30866d("", e11, new Object[0]);
        }
    }
}
