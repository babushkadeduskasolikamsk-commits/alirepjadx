package io.appmetrica.analytics.internal.p306js;

import android.webkit.JavascriptInterface;
import androidx.annotation.NonNull;
import io.appmetrica.analytics.impl.C16444n1;

/* loaded from: classes6.dex */
public class AppMetricaInitializerJsInterface {

    /* renamed from: a */
    private final C16444n1 f48951a;

    public AppMetricaInitializerJsInterface(@NonNull C16444n1 c16444n1) {
        this.f48951a = c16444n1;
    }

    @JavascriptInterface
    public void init(String str) {
        this.f48951a.m55146c(str);
    }
}
