package com.aliexpress.module.module_store;

import android.content.Intent;
import android.net.Uri;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.aliexpress.module.module_store.a */
/* loaded from: classes4.dex */
public abstract class AbstractC7983a {
    /* renamed from: a */
    public static final String m30087a(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        String stringExtra = intent.getStringExtra("sellerAdminSeq");
        if (stringExtra == null || stringExtra.length() == 0) {
            stringExtra = intent.getStringExtra("sellerId");
        }
        return stringExtra == null ? "" : stringExtra;
    }

    /* renamed from: b */
    public static final String m30088b(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        Uri data = intent.getData();
        String stringExtra = intent.getStringExtra("storeNo");
        if (stringExtra == null || stringExtra.length() == 0) {
            stringExtra = intent.getStringExtra("shopId");
        }
        return (stringExtra == null || stringExtra.length() == 0) ? data != null ? data.getLastPathSegment() : "" : stringExtra;
    }
}
