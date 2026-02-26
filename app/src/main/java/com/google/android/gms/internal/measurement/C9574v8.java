package com.google.android.gms.internal.measurement;

import android.util.Log;

/* renamed from: com.google.android.gms.internal.measurement.v8 */
/* loaded from: classes5.dex */
public final class C9574v8 extends AbstractC9288e9 {
    public C9574v8(C9622y8 c9622y8, String str, Boolean bool, boolean z11) {
        super(c9622y8, str, bool, true, null);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC9288e9
    /* renamed from: a */
    public final /* synthetic */ Object mo34893a(Object obj) {
        if (obj instanceof Boolean) {
            return (Boolean) obj;
        }
        if (obj instanceof String) {
            String str = (String) obj;
            if (AbstractC9637z7.f29485c.matcher(str).matches()) {
                return Boolean.TRUE;
            }
            if (AbstractC9637z7.f29486d.matcher(str).matches()) {
                return Boolean.FALSE;
            }
        }
        String str2 = this.f29013b;
        String string = obj.toString();
        StringBuilder sb2 = new StringBuilder(str2.length() + 28 + string.length());
        sb2.append("Invalid boolean value for ");
        sb2.append(str2);
        sb2.append(": ");
        sb2.append(string);
        Log.e("PhenotypeFlag", sb2.toString());
        return null;
    }
}
