package com.google.android.gms.internal.measurement;

import android.net.Uri;
import androidx.collection.C1390g0;

/* renamed from: com.google.android.gms.internal.measurement.j8 */
/* loaded from: classes5.dex */
public final class C9371j8 {

    /* renamed from: a */
    public final C1390g0 f29129a;

    public C9371j8(C1390g0 c1390g0) {
        this.f29129a = c1390g0;
    }

    /* renamed from: a */
    public final String m35058a(Uri uri, String str, String str2, String str3) {
        C1390g0 c1390g0 = uri != null ? (C1390g0) this.f29129a.get(uri.toString()) : null;
        if (c1390g0 == null) {
            return null;
        }
        return (String) c1390g0.get("".concat(str3));
    }
}
