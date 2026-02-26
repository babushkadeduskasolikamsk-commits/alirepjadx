package com.aliexpress.aer.webview.presentation.fragment;

import androidx.paging.AbstractC2394o;
import com.aliexpress.aer.kernel.design.errorviews.AbstractC5593a;
import com.aliexpress.aer.webview.domain.usecase.AerWebViewParameters;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p194eo.C14279d;

/* renamed from: com.aliexpress.aer.webview.presentation.fragment.y */
/* loaded from: classes4.dex */
public final class C7606y {

    /* renamed from: a */
    public final String f23572a;

    /* renamed from: b */
    public final C14279d f23573b;

    /* renamed from: c */
    public final AbstractC5593a f23574c;

    /* renamed from: d */
    public final boolean f23575d;

    /* renamed from: e */
    public final AerWebViewParameters.C7533c f23576e;

    public C7606y(String str, C14279d loadingIndicator, AbstractC5593a abstractC5593a, boolean z11, AerWebViewParameters.C7533c c7533c) {
        Intrinsics.checkNotNullParameter(loadingIndicator, "loadingIndicator");
        this.f23572a = str;
        this.f23573b = loadingIndicator;
        this.f23574c = abstractC5593a;
        this.f23575d = z11;
        this.f23576e = c7533c;
    }

    /* renamed from: b */
    public static /* synthetic */ C7606y m28897b(C7606y c7606y, String str, C14279d c14279d, AbstractC5593a abstractC5593a, boolean z11, AerWebViewParameters.C7533c c7533c, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = c7606y.f23572a;
        }
        if ((i11 & 2) != 0) {
            c14279d = c7606y.f23573b;
        }
        if ((i11 & 4) != 0) {
            abstractC5593a = c7606y.f23574c;
        }
        if ((i11 & 8) != 0) {
            z11 = c7606y.f23575d;
        }
        if ((i11 & 16) != 0) {
            c7533c = c7606y.f23576e;
        }
        AerWebViewParameters.C7533c c7533c2 = c7533c;
        AbstractC5593a abstractC5593a2 = abstractC5593a;
        return c7606y.m28898a(str, c14279d, abstractC5593a2, z11, c7533c2);
    }

    /* renamed from: a */
    public final C7606y m28898a(String str, C14279d loadingIndicator, AbstractC5593a abstractC5593a, boolean z11, AerWebViewParameters.C7533c c7533c) {
        Intrinsics.checkNotNullParameter(loadingIndicator, "loadingIndicator");
        return new C7606y(str, loadingIndicator, abstractC5593a, z11, c7533c);
    }

    /* renamed from: c */
    public final AbstractC5593a m28899c() {
        return this.f23574c;
    }

    /* renamed from: d */
    public final C14279d m28900d() {
        return this.f23573b;
    }

    /* renamed from: e */
    public final String m28901e() {
        return this.f23572a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7606y)) {
            return false;
        }
        C7606y c7606y = (C7606y) obj;
        return Intrinsics.areEqual(this.f23572a, c7606y.f23572a) && Intrinsics.areEqual(this.f23573b, c7606y.f23573b) && Intrinsics.areEqual(this.f23574c, c7606y.f23574c) && this.f23575d == c7606y.f23575d && Intrinsics.areEqual(this.f23576e, c7606y.f23576e);
    }

    /* renamed from: f */
    public final AerWebViewParameters.C7533c m28902f() {
        return this.f23576e;
    }

    /* renamed from: g */
    public final boolean m28903g() {
        return this.f23575d;
    }

    public int hashCode() {
        String str = this.f23572a;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.f23573b.hashCode()) * 31;
        AbstractC5593a abstractC5593a = this.f23574c;
        int iHashCode2 = (((iHashCode + (abstractC5593a == null ? 0 : abstractC5593a.hashCode())) * 31) + AbstractC2394o.m11299a(this.f23575d)) * 31;
        AerWebViewParameters.C7533c c7533c = this.f23576e;
        return iHashCode2 + (c7533c != null ? c7533c.hashCode() : 0);
    }

    public String toString() {
        return "ViewState(returnUrl=" + this.f23572a + ", loadingIndicator=" + this.f23573b + ", errorType=" + this.f23574c + ", isEmptyStubVisible=" + this.f23575d + ", toolbarConfig=" + this.f23576e + ")";
    }

    public /* synthetic */ C7606y(String str, C14279d c14279d, AbstractC5593a abstractC5593a, boolean z11, AerWebViewParameters.C7533c c7533c, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : str, (i11 & 2) != 0 ? new C14279d(false, 1, null) : c14279d, (i11 & 4) != 0 ? null : abstractC5593a, (i11 & 8) != 0 ? false : z11, (i11 & 16) != 0 ? null : c7533c);
    }
}
