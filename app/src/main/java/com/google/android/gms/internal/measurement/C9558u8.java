package com.google.android.gms.internal.measurement;

import android.util.Log;

/* renamed from: com.google.android.gms.internal.measurement.u8 */
/* loaded from: classes5.dex */
public final class C9558u8 extends AbstractC9288e9 {
    public C9558u8(C9622y8 c9622y8, String str, Long l11, boolean z11) {
        super(c9622y8, str, l11, true, null);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC9288e9
    /* renamed from: a */
    public final /* synthetic */ Object mo34893a(Object obj) {
        if (obj instanceof Long) {
            return (Long) obj;
        }
        if (obj instanceof String) {
            try {
                return Long.valueOf(Long.parseLong((String) obj));
            } catch (NumberFormatException unused) {
            }
        }
        String str = this.f29013b;
        String string = obj.toString();
        StringBuilder sb2 = new StringBuilder(str.length() + 25 + string.length());
        sb2.append("Invalid long value for ");
        sb2.append(str);
        sb2.append(": ");
        sb2.append(string);
        Log.e("PhenotypeFlag", sb2.toString());
        return null;
    }
}
