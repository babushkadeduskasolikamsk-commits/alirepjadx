package com.aliexpress.aer.login.p077ui.tools.p079ui.confirmCode;

import com.aliexpress.aer.login.tools.dto.VerificationChannel;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.aliexpress.aer.login.ui.tools.ui.confirmCode.g0 */
/* loaded from: classes4.dex */
public final class C6805g0 {

    /* renamed from: a */
    public final VerificationChannel f21660a;

    /* renamed from: b */
    public final List f21661b;

    /* renamed from: c */
    public final String f21662c;

    /* renamed from: d */
    public final int f21663d;

    public C6805g0(VerificationChannel channel, List list, String credential, int i11) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(credential, "credential");
        this.f21660a = channel;
        this.f21661b = list;
        this.f21662c = credential;
        this.f21663d = i11;
    }

    /* renamed from: a */
    public final VerificationChannel m26134a() {
        return this.f21660a;
    }

    /* renamed from: b */
    public final int m26135b() {
        return this.f21663d;
    }

    /* renamed from: c */
    public final String m26136c() {
        return this.f21662c;
    }

    /* renamed from: d */
    public final List m26137d() {
        return this.f21661b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6805g0)) {
            return false;
        }
        C6805g0 c6805g0 = (C6805g0) obj;
        return this.f21660a == c6805g0.f21660a && Intrinsics.areEqual(this.f21661b, c6805g0.f21661b) && Intrinsics.areEqual(this.f21662c, c6805g0.f21662c) && this.f21663d == c6805g0.f21663d;
    }

    public int hashCode() {
        int iHashCode = this.f21660a.hashCode() * 31;
        List list = this.f21661b;
        return ((((iHashCode + (list == null ? 0 : list.hashCode())) * 31) + this.f21662c.hashCode()) * 31) + this.f21663d;
    }

    public String toString() {
        return "ViewConfig(channel=" + this.f21660a + ", requestCodeChannels=" + this.f21661b + ", credential=" + this.f21662c + ", codeLength=" + this.f21663d + ")";
    }
}
