package com.aliexpress.aer.core.cookie;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.webkit.CookieManager;
import android.widget.Toast;
import androidx.webkit.WebViewCompat;
import com.aliexpress.service.app.AbstractC8160a;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* renamed from: com.aliexpress.aer.core.cookie.n */
/* loaded from: classes.dex */
public abstract class AbstractC4864n {
    /* renamed from: b */
    public static final CookieManager m20260b(Context context) throws Exception {
        Intrinsics.checkNotNullParameter(context, "context");
        if (WebViewCompat.m13560f(context) == null) {
            m20261c();
            m20263e(context);
            System.exit(0);
            throw new RuntimeException("System.exit returned normally, while it was supposed to halt JVM.");
        }
        try {
            CookieManager cookieManager = CookieManager.getInstance();
            Intrinsics.checkNotNull(cookieManager);
            return cookieManager;
        } catch (Exception e11) {
            String message = e11.getMessage();
            if (message != null && StringsKt.contains$default((CharSequence) message, (CharSequence) "MissingWebViewPackageException", false, 2, (Object) null)) {
                m20261c();
                m20263e(context);
                System.exit(0);
                throw new RuntimeException("System.exit returned normally, while it was supposed to halt JVM.");
            }
            if (Build.VERSION.SDK_INT < 24 || !(C4862l.m20258a(e11) || ((e11 instanceof RuntimeException) && C4862l.m20258a(e11.getCause())))) {
                throw e11;
            }
            System.exit(0);
            throw new RuntimeException("System.exit returned normally, while it was supposed to halt JVM.");
        }
    }

    /* renamed from: c */
    public static final void m20261c() {
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.aliexpress.aer.core.cookie.m
            @Override // java.lang.Runnable
            public final void run() {
                AbstractC4864n.m20262d();
            }
        });
    }

    /* renamed from: d */
    public static final void m20262d() {
        Toast.makeText(AbstractC8160a.m30717b(), AbstractC8160a.m30717b().getString(AbstractC4859i.f17351a), 1).show();
    }

    /* renamed from: e */
    public static final void m20263e(Context context) {
        if (Build.VERSION.SDK_INT < 24) {
            return;
        }
        Intent intent = new Intent("android.settings.WEBVIEW_SETTINGS");
        intent.setFlags(268435456);
        context.startActivity(intent);
    }
}
