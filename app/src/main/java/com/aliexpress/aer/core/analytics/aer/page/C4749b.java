package com.aliexpress.aer.core.analytics.aer.page;

import androidx.paging.AbstractC2394o;
import java.util.Map;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import pe.C20170g;

/* renamed from: com.aliexpress.aer.core.analytics.aer.page.b */
/* loaded from: classes.dex */
public final class C4749b {

    /* renamed from: a */
    public final String f17093a;

    /* renamed from: b */
    public final String f17094b;

    /* renamed from: c */
    public final String f17095c;

    /* renamed from: d */
    public final Integer f17096d;

    /* renamed from: e */
    public final String f17097e;

    /* renamed from: f */
    public final String f17098f;

    /* renamed from: g */
    public final String f17099g;

    /* renamed from: h */
    public final String f17100h;

    /* renamed from: i */
    public final String f17101i;

    /* renamed from: j */
    public final String f17102j;

    /* renamed from: k */
    public final String f17103k;

    /* renamed from: l */
    public final String f17104l;

    /* renamed from: m */
    public final boolean f17105m;

    /* renamed from: n */
    public final boolean f17106n;

    /* renamed from: o */
    public final boolean f17107o;

    /* renamed from: p */
    public final String f17108p;

    /* renamed from: q */
    public final String f17109q;

    /* renamed from: r */
    public final C20170g f17110r;

    /* renamed from: s */
    public final Map f17111s;

    /* renamed from: t */
    public final Map f17112t;

    public C4749b(String str, String str2, String str3, Integer num, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, boolean z11, boolean z12, boolean z13, String str12, String str13, C20170g c20170g, Map pageViewTrackingInfo, Map extraParameters) {
        Intrinsics.checkNotNullParameter(pageViewTrackingInfo, "pageViewTrackingInfo");
        Intrinsics.checkNotNullParameter(extraParameters, "extraParameters");
        this.f17093a = str;
        this.f17094b = str2;
        this.f17095c = str3;
        this.f17096d = num;
        this.f17097e = str4;
        this.f17098f = str5;
        this.f17099g = str6;
        this.f17100h = str7;
        this.f17101i = str8;
        this.f17102j = str9;
        this.f17103k = str10;
        this.f17104l = str11;
        this.f17105m = z11;
        this.f17106n = z12;
        this.f17107o = z13;
        this.f17108p = str12;
        this.f17109q = str13;
        this.f17110r = c20170g;
        this.f17111s = pageViewTrackingInfo;
        this.f17112t = extraParameters;
    }

    /* renamed from: b */
    public static /* synthetic */ C4749b m19843b(C4749b c4749b, String str, String str2, String str3, Integer num, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, boolean z11, boolean z12, boolean z13, String str12, String str13, C20170g c20170g, Map map, Map map2, int i11, Object obj) {
        Map map3;
        Map map4;
        String str14 = (i11 & 1) != 0 ? c4749b.f17093a : str;
        String str15 = (i11 & 2) != 0 ? c4749b.f17094b : str2;
        String str16 = (i11 & 4) != 0 ? c4749b.f17095c : str3;
        Integer num2 = (i11 & 8) != 0 ? c4749b.f17096d : num;
        String str17 = (i11 & 16) != 0 ? c4749b.f17097e : str4;
        String str18 = (i11 & 32) != 0 ? c4749b.f17098f : str5;
        String str19 = (i11 & 64) != 0 ? c4749b.f17099g : str6;
        String str20 = (i11 & 128) != 0 ? c4749b.f17100h : str7;
        String str21 = (i11 & 256) != 0 ? c4749b.f17101i : str8;
        String str22 = (i11 & 512) != 0 ? c4749b.f17102j : str9;
        String str23 = (i11 & 1024) != 0 ? c4749b.f17103k : str10;
        String str24 = (i11 & 2048) != 0 ? c4749b.f17104l : str11;
        boolean z14 = (i11 & 4096) != 0 ? c4749b.f17105m : z11;
        boolean z15 = (i11 & 8192) != 0 ? c4749b.f17106n : z12;
        String str25 = str14;
        boolean z16 = (i11 & 16384) != 0 ? c4749b.f17107o : z13;
        String str26 = (i11 & 32768) != 0 ? c4749b.f17108p : str12;
        String str27 = (i11 & 65536) != 0 ? c4749b.f17109q : str13;
        C20170g c20170g2 = (i11 & 131072) != 0 ? c4749b.f17110r : c20170g;
        Map map5 = (i11 & 262144) != 0 ? c4749b.f17111s : map;
        if ((i11 & 524288) != 0) {
            map4 = map5;
            map3 = c4749b.f17112t;
        } else {
            map3 = map2;
            map4 = map5;
        }
        return c4749b.m19844a(str25, str15, str16, num2, str17, str18, str19, str20, str21, str22, str23, str24, z14, z15, z16, str26, str27, c20170g2, map4, map3);
    }

    /* renamed from: a */
    public final C4749b m19844a(String str, String str2, String str3, Integer num, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, boolean z11, boolean z12, boolean z13, String str12, String str13, C20170g c20170g, Map pageViewTrackingInfo, Map extraParameters) {
        Intrinsics.checkNotNullParameter(pageViewTrackingInfo, "pageViewTrackingInfo");
        Intrinsics.checkNotNullParameter(extraParameters, "extraParameters");
        return new C4749b(str, str2, str3, num, str4, str5, str6, str7, str8, str9, str10, str11, z11, z12, z13, str12, str13, c20170g, pageViewTrackingInfo, extraParameters);
    }

    /* renamed from: c */
    public final String m19845c() {
        return this.f17100h;
    }

    /* renamed from: d */
    public final String m19846d() {
        return this.f17101i;
    }

    /* renamed from: e */
    public final String m19847e() {
        return this.f17094b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4749b)) {
            return false;
        }
        C4749b c4749b = (C4749b) obj;
        return Intrinsics.areEqual(this.f17093a, c4749b.f17093a) && Intrinsics.areEqual(this.f17094b, c4749b.f17094b) && Intrinsics.areEqual(this.f17095c, c4749b.f17095c) && Intrinsics.areEqual(this.f17096d, c4749b.f17096d) && Intrinsics.areEqual(this.f17097e, c4749b.f17097e) && Intrinsics.areEqual(this.f17098f, c4749b.f17098f) && Intrinsics.areEqual(this.f17099g, c4749b.f17099g) && Intrinsics.areEqual(this.f17100h, c4749b.f17100h) && Intrinsics.areEqual(this.f17101i, c4749b.f17101i) && Intrinsics.areEqual(this.f17102j, c4749b.f17102j) && Intrinsics.areEqual(this.f17103k, c4749b.f17103k) && Intrinsics.areEqual(this.f17104l, c4749b.f17104l) && this.f17105m == c4749b.f17105m && this.f17106n == c4749b.f17106n && this.f17107o == c4749b.f17107o && Intrinsics.areEqual(this.f17108p, c4749b.f17108p) && Intrinsics.areEqual(this.f17109q, c4749b.f17109q) && Intrinsics.areEqual(this.f17110r, c4749b.f17110r) && Intrinsics.areEqual(this.f17111s, c4749b.f17111s) && Intrinsics.areEqual(this.f17112t, c4749b.f17112t);
    }

    /* renamed from: f */
    public final String m19848f() {
        return this.f17095c;
    }

    /* renamed from: g */
    public final String m19849g() {
        return this.f17103k;
    }

    /* renamed from: h */
    public final Map m19850h() {
        return this.f17112t;
    }

    public int hashCode() {
        String str = this.f17093a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f17094b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f17095c;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.f17096d;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        String str4 = this.f17097e;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f17098f;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.f17099g;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.f17100h;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.f17101i;
        int iHashCode9 = (iHashCode8 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.f17102j;
        int iHashCode10 = (iHashCode9 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.f17103k;
        int iHashCode11 = (iHashCode10 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.f17104l;
        int iHashCode12 = (((((((iHashCode11 + (str11 == null ? 0 : str11.hashCode())) * 31) + AbstractC2394o.m11299a(this.f17105m)) * 31) + AbstractC2394o.m11299a(this.f17106n)) * 31) + AbstractC2394o.m11299a(this.f17107o)) * 31;
        String str12 = this.f17108p;
        int iHashCode13 = (iHashCode12 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.f17109q;
        int iHashCode14 = (iHashCode13 + (str13 == null ? 0 : str13.hashCode())) * 31;
        C20170g c20170g = this.f17110r;
        return ((((iHashCode14 + (c20170g != null ? c20170g.hashCode() : 0)) * 31) + this.f17111s.hashCode()) * 31) + this.f17112t.hashCode();
    }

    /* renamed from: i */
    public final Integer m19851i() {
        return this.f17096d;
    }

    /* renamed from: j */
    public final String m19852j() {
        return this.f17097e;
    }

    /* renamed from: k */
    public final String m19853k() {
        return this.f17093a;
    }

    /* renamed from: l */
    public final String m19854l() {
        return this.f17099g;
    }

    /* renamed from: m */
    public final String m19855m() {
        return this.f17108p;
    }

    /* renamed from: n */
    public final String m19856n() {
        return this.f17098f;
    }

    /* renamed from: o */
    public final Map m19857o() {
        return this.f17111s;
    }

    /* renamed from: p */
    public final String m19858p() {
        return this.f17109q;
    }

    /* renamed from: q */
    public final String m19859q() {
        return this.f17102j;
    }

    /* renamed from: r */
    public final C20170g m19860r() {
        return this.f17110r;
    }

    /* renamed from: s */
    public final String m19861s() {
        return this.f17104l;
    }

    /* renamed from: t */
    public final boolean m19862t() {
        return this.f17107o;
    }

    public String toString() {
        return "PageParameters(name=" + this.f17093a + ", chinaName=" + this.f17094b + ", currentUrl=" + this.f17095c + ", layoutId=" + this.f17096d + ", layoutName=" + this.f17097e + ", pageLoadId=" + this.f17098f + ", pageEnterId=" + this.f17099g + ", aerAbTest=" + this.f17100h + ", aerAbTestIds=" + this.f17101i + ", traceId=" + this.f17102j + ", eagleEyeTraceId=" + this.f17103k + ", utPageId=" + this.f17104l + ", isTrackingEnabled=" + this.f17105m + ", isNative=" + this.f17106n + ", isModal=" + this.f17107o + ", pageId=" + this.f17108p + ", time=" + this.f17109q + ", user=" + this.f17110r + ", pageViewTrackingInfo=" + this.f17111s + ", extraParameters=" + this.f17112t + ")";
    }

    /* renamed from: u */
    public final boolean m19863u() {
        return this.f17106n;
    }

    /* renamed from: v */
    public final boolean m19864v() {
        return this.f17105m;
    }

    public /* synthetic */ C4749b(String str, String str2, String str3, Integer num, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, boolean z11, boolean z12, boolean z13, String str12, String str13, C20170g c20170g, Map map, Map map2, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : str, (i11 & 2) != 0 ? null : str2, (i11 & 4) != 0 ? null : str3, (i11 & 8) != 0 ? null : num, (i11 & 16) != 0 ? null : str4, (i11 & 32) != 0 ? null : str5, (i11 & 64) != 0 ? null : str6, (i11 & 128) != 0 ? null : str7, (i11 & 256) != 0 ? null : str8, (i11 & 512) != 0 ? null : str9, (i11 & 1024) != 0 ? null : str10, (i11 & 2048) != 0 ? null : str11, (i11 & 4096) != 0 ? true : z11, (i11 & 8192) != 0 ? false : z12, (i11 & 16384) == 0 ? z13 : false, (32768 & i11) != 0 ? null : str12, (i11 & 65536) != 0 ? null : str13, (i11 & 131072) != 0 ? null : c20170g, (i11 & 262144) != 0 ? MapsKt.emptyMap() : map, (i11 & 524288) != 0 ? MapsKt.emptyMap() : map2);
    }
}
