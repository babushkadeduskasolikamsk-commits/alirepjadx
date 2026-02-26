package com.google.firebase.crashlytics.internal.common;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.google.firebase.crashlytics.internal.common.h0 */
/* loaded from: classes5.dex */
public final class C11998h0 {

    /* renamed from: a */
    public final String f36253a;

    /* renamed from: b */
    public final String f36254b;

    public C11998h0(String str, String str2) {
        this.f36253a = str;
        this.f36254b = str2;
    }

    /* renamed from: a */
    public final String m43219a() {
        return this.f36254b;
    }

    /* renamed from: b */
    public final String m43220b() {
        return this.f36253a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C11998h0)) {
            return false;
        }
        C11998h0 c11998h0 = (C11998h0) obj;
        return Intrinsics.areEqual(this.f36253a, c11998h0.f36253a) && Intrinsics.areEqual(this.f36254b, c11998h0.f36254b);
    }

    public int hashCode() {
        String str = this.f36253a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f36254b;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "FirebaseInstallationId(fid=" + this.f36253a + ", authToken=" + this.f36254b + ')';
    }
}
