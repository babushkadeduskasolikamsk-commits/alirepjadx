package com.aliexpress.aer.webview.presentation.webview;

import android.webkit.ValueCallback;
import android.webkit.WebView;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* renamed from: com.aliexpress.aer.webview.presentation.webview.i */
/* loaded from: classes4.dex */
public abstract class AbstractC7623i {
    /* renamed from: e */
    public static final void m28942e(WebView webView, String script, final Function1 callback) {
        Intrinsics.checkNotNullParameter(webView, "<this>");
        Intrinsics.checkNotNullParameter(script, "script");
        Intrinsics.checkNotNullParameter(callback, "callback");
        webView.evaluateJavascript("javascript:(function(){" + script + "})()", new ValueCallback() { // from class: com.aliexpress.aer.webview.presentation.webview.g
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(Object obj) {
                AbstractC7623i.m28945h(callback, (String) obj);
            }
        });
    }

    /* renamed from: f */
    public static /* synthetic */ void m28943f(WebView webView, String str, Function1 function1, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            function1 = new Function1() { // from class: com.aliexpress.aer.webview.presentation.webview.e
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return AbstractC7623i.m28944g((String) obj2);
                }
            };
        }
        m28942e(webView, str, function1);
    }

    /* renamed from: g */
    public static final Unit m28944g(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* renamed from: h */
    public static final void m28945h(Function1 function1, String str) {
        Intrinsics.checkNotNull(str);
        function1.invoke(str);
    }

    /* renamed from: i */
    public static final void m28946i(WebView webView, final Function1 callback) {
        Intrinsics.checkNotNullParameter(webView, "<this>");
        Intrinsics.checkNotNullParameter(callback, "callback");
        m28942e(webView, "return document.getElementsByTagName('body')[0].children.length;", new Function1() { // from class: com.aliexpress.aer.webview.presentation.webview.h
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AbstractC7623i.m28947j(callback, (String) obj);
            }
        });
    }

    /* renamed from: j */
    public static final Unit m28947j(Function1 function1, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Integer intOrNull = StringsKt.toIntOrNull(it);
        function1.invoke(Boolean.valueOf((intOrNull != null ? intOrNull.intValue() : 0) > 0));
        return Unit.INSTANCE;
    }

    /* renamed from: k */
    public static final boolean m28948k(final WebView webView, final String json, final String str) {
        Intrinsics.checkNotNullParameter(webView, "<this>");
        Intrinsics.checkNotNullParameter(json, "json");
        return webView.post(new Runnable() { // from class: com.aliexpress.aer.webview.presentation.webview.f
            @Override // java.lang.Runnable
            public final void run() {
                AbstractC7623i.m28949l(str, webView, json);
            }
        });
    }

    /* renamed from: l */
    public static final void m28949l(String str, WebView webView, String str2) {
        if (str == null) {
            str = "*";
        }
        webView.evaluateJavascript("window.postMessage('" + str2 + "', '" + str + "')", null);
    }
}
