package com.aliexpress.aer.login.p077ui.loginByEmail;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.aliexpress.aer.login.ui.loginByEmail.a */
/* loaded from: classes4.dex */
public final class C5881a {

    /* renamed from: a */
    public final String f20073a;

    public C5881a(String str) {
        this.f20073a = str;
    }

    /* renamed from: a */
    public final String m23740a() {
        return this.f20073a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C5881a) && Intrinsics.areEqual(this.f20073a, ((C5881a) obj).f20073a);
    }

    public int hashCode() {
        String str = this.f20073a;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public String toString() {
        return "AccountBusinessError(message=" + this.f20073a + ")";
    }
}
