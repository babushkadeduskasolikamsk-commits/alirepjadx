package com.google.android.gms.internal.auth;

import android.net.Uri;
import androidx.collection.C1390g0;

/* renamed from: com.google.android.gms.internal.auth.u */
/* loaded from: classes5.dex */
public final class C9084u {

    /* renamed from: a */
    public final C1390g0 f28744a;

    public C9084u(C1390g0 c1390g0) {
        this.f28744a = c1390g0;
    }

    /* renamed from: a */
    public final String m34571a(Uri uri, String str, String str2, String str3) {
        if (uri == null) {
            return null;
        }
        C1390g0 c1390g0 = (C1390g0) this.f28744a.get(uri.toString());
        if (c1390g0 == null) {
            return null;
        }
        return (String) c1390g0.get("".concat(String.valueOf(str3)));
    }
}
