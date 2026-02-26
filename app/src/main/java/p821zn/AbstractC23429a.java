package p821zn;

import android.webkit.WebViewClient;
import kotlin.jvm.internal.Intrinsics;
import p751xn.C23020b;

/* renamed from: zn.a */
/* loaded from: classes4.dex */
public abstract class AbstractC23429a {
    /* renamed from: a */
    public static final WebViewClient m74147a(WebViewClient webViewClient, String componentName) {
        Intrinsics.checkNotNullParameter(webViewClient, "<this>");
        Intrinsics.checkNotNullParameter(componentName, "componentName");
        return new C23020b(webViewClient, componentName);
    }
}
