package com.google.android.gms.internal.auth;

import android.util.Log;

/* renamed from: com.google.android.gms.internal.auth.j0 */
/* loaded from: classes5.dex */
public final class C9028j0 extends AbstractC9060p0 {
    public C9028j0(C9040l0 c9040l0, String str, Double d11, boolean z11) {
        super(c9040l0, str, d11, true, null);
    }

    @Override // com.google.android.gms.internal.auth.AbstractC9060p0
    /* renamed from: a */
    public final /* bridge */ /* synthetic */ Object mo34432a(Object obj) {
        try {
            return Double.valueOf(Double.parseDouble((String) obj));
        } catch (NumberFormatException unused) {
            Log.e("PhenotypeFlag", "Invalid double value for " + super.m34478c() + ": " + ((String) obj));
            return null;
        }
    }
}
