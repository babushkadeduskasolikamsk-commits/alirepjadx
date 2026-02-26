package com.google.android.gms.internal.auth;

import android.util.Log;

/* renamed from: com.google.android.gms.internal.auth.i0 */
/* loaded from: classes5.dex */
public final class C9022i0 extends AbstractC9060p0 {
    public C9022i0(C9040l0 c9040l0, String str, Boolean bool, boolean z11) {
        super(c9040l0, str, bool, true, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.auth.AbstractC9060p0
    /* renamed from: a */
    public final /* bridge */ /* synthetic */ Object mo34432a(Object obj) {
        if (AbstractC9054o.f28676c.matcher(obj).matches()) {
            return Boolean.TRUE;
        }
        if (AbstractC9054o.f28677d.matcher(obj).matches()) {
            return Boolean.FALSE;
        }
        Log.e("PhenotypeFlag", "Invalid boolean value for " + super.m34478c() + ": " + ((String) obj));
        return null;
    }
}
