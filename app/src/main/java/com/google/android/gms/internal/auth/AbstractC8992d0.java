package com.google.android.gms.internal.auth;

import android.net.Uri;
import androidx.collection.C1377a;

/* renamed from: com.google.android.gms.internal.auth.d0 */
/* loaded from: classes5.dex */
public abstract class AbstractC8992d0 {

    /* renamed from: a */
    public static final C1377a f28622a = new C1377a();

    /* renamed from: a */
    public static synchronized Uri m34401a(String str) {
        C1377a c1377a = f28622a;
        Uri uri = (Uri) c1377a.get("com.google.android.gms.auth_account");
        if (uri != null) {
            return uri;
        }
        Uri uri2 = Uri.parse("content://com.google.android.gms.phenotype/".concat(String.valueOf(Uri.encode("com.google.android.gms.auth_account"))));
        c1377a.put("com.google.android.gms.auth_account", uri2);
        return uri2;
    }
}
