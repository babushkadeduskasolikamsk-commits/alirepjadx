package io.appmetrica.analytics.internal.p306js;

import android.webkit.JavascriptInterface;
import androidx.annotation.NonNull;
import io.appmetrica.analytics.impl.C16444n1;

/* loaded from: classes6.dex */
public class AppMetricaJsInterface {

    /* renamed from: a */
    private final C16444n1 f48952a;

    public AppMetricaJsInterface(@NonNull C16444n1 c16444n1) {
        this.f48952a = c16444n1;
    }

    @JavascriptInterface
    public void reportEvent(String str, String str2) {
        this.f48952a.m55150d(str, str2);
    }
}
