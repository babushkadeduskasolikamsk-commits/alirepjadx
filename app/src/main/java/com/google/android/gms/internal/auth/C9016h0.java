package com.google.android.gms.internal.auth;

import android.util.Log;

/* renamed from: com.google.android.gms.internal.auth.h0 */
/* loaded from: classes5.dex */
public final class C9016h0 extends AbstractC9060p0 {
    public C9016h0(C9040l0 c9040l0, String str, Long l11, boolean z11) {
        super(c9040l0, str, l11, true, null);
    }

    @Override // com.google.android.gms.internal.auth.AbstractC9060p0
    /* renamed from: a */
    public final /* bridge */ /* synthetic */ Object mo34432a(Object obj) {
        try {
            return Long.valueOf(Long.parseLong((String) obj));
        } catch (NumberFormatException unused) {
            Log.e("PhenotypeFlag", "Invalid long value for " + super.m34478c() + ": " + ((String) obj));
            return null;
        }
    }
}
