package io.appmetrica.analytics.impl;

import androidx.annotation.Nullable;

/* renamed from: io.appmetrica.analytics.impl.c5 */
/* loaded from: classes6.dex */
public class C16173c5 {

    /* renamed from: a */
    public final String f47412a;

    /* renamed from: b */
    public final String f47413b;

    public C16173c5(String str, String str2) {
        this.f47412a = str;
        this.f47413b = str2;
    }

    @Nullable
    /* renamed from: a */
    public final String m54652a() {
        return this.f47413b;
    }

    /* renamed from: b */
    public final String m54653b() {
        return this.f47412a;
    }

    /* renamed from: c */
    public boolean mo54654c() {
        return false;
    }

    /* renamed from: d */
    public String mo54655d() {
        return this.f47412a + "_" + AbstractC16391kn.m55068a(this.f47413b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            C16173c5 c16173c5 = (C16173c5) obj;
            String str = this.f47412a;
            if (str == null ? c16173c5.f47412a != null : !str.equals(c16173c5.f47412a)) {
                return false;
            }
            String str2 = this.f47413b;
            String str3 = c16173c5.f47413b;
            if (str2 != null) {
                return str2.equals(str3);
            }
            if (str3 == null) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.f47412a;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.f47413b;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return this.f47412a + "_" + this.f47413b;
    }
}
