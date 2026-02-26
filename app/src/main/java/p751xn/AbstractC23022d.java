package p751xn;

import android.net.Uri;
import android.os.Build;
import android.webkit.WebResourceRequest;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: xn.d */
/* loaded from: classes4.dex */
public abstract class AbstractC23022d {
    /* renamed from: a */
    public static final C23023e m72921a(WebResourceRequest webResourceRequest, String str) {
        Intrinsics.checkNotNullParameter(webResourceRequest, "<this>");
        Boolean boolValueOf = Build.VERSION.SDK_INT >= 24 ? Boolean.valueOf(webResourceRequest.isRedirect()) : null;
        boolean zIsForMainFrame = webResourceRequest.isForMainFrame();
        Uri url = webResourceRequest.getUrl();
        return new C23023e(zIsForMainFrame, boolValueOf, str, url != null ? url.toString() : null);
    }
}
