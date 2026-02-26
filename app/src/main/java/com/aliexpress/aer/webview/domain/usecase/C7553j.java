package com.aliexpress.aer.webview.domain.usecase;

import android.net.Uri;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* renamed from: com.aliexpress.aer.webview.domain.usecase.j */
/* loaded from: classes4.dex */
public final class C7553j {

    /* renamed from: a */
    public static final a f23424a = new a(null);

    /* renamed from: com.aliexpress.aer.webview.domain.usecase.j$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    /* renamed from: a */
    public final boolean m28609a(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        String host = uri.getHost();
        return host != null && StringsKt.contains$default((CharSequence) host, (CharSequence) "aliexpress", false, 2, (Object) null);
    }
}
