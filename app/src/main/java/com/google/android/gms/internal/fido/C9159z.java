package com.google.android.gms.internal.fido;

import java.util.Arrays;

/* renamed from: com.google.android.gms.internal.fido.z */
/* loaded from: classes5.dex */
public final class C9159z extends AbstractC9133a0 {

    /* renamed from: a */
    public final String f28858a;

    public C9159z(String str) {
        this.f28858a = str;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        AbstractC9133a0 abstractC9133a0 = (AbstractC9133a0) obj;
        abstractC9133a0.zza();
        String str = this.f28858a;
        int length = str.length();
        String str2 = ((C9159z) abstractC9133a0).f28858a;
        return length != str2.length() ? str.length() - str2.length() : str.compareTo(str2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C9159z.class == obj.getClass()) {
            return this.f28858a.equals(((C9159z) obj).f28858a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{3, this.f28858a});
    }

    public final String toString() {
        return "\"" + this.f28858a + "\"";
    }

    @Override // com.google.android.gms.internal.fido.AbstractC9133a0
    public final int zza() {
        return 3;
    }
}
