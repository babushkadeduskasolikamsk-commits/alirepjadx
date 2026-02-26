package com.google.android.gms.internal.measurement;

import android.net.Uri;
import androidx.collection.C1377a;

/* renamed from: com.google.android.gms.internal.measurement.t8 */
/* loaded from: classes5.dex */
public abstract class AbstractC9541t8 {

    /* renamed from: a */
    public static final C1377a f29326a = new C1377a();

    /* renamed from: a */
    public static synchronized Uri m35603a(String str) {
        C1377a c1377a = f29326a;
        Uri uri = (Uri) c1377a.get("com.google.android.gms.measurement");
        if (uri != null) {
            return uri;
        }
        Uri uri2 = Uri.parse("content://com.google.android.gms.phenotype/".concat(String.valueOf(Uri.encode("com.google.android.gms.measurement"))));
        c1377a.put("com.google.android.gms.measurement", uri2);
        return uri2;
    }
}
