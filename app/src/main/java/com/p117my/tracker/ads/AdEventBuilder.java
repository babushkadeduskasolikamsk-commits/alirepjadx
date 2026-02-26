package com.p117my.tracker.ads;

/* loaded from: classes5.dex */
public final class AdEventBuilder {

    /* renamed from: a */
    final int f37843a;

    /* renamed from: b */
    final int f37844b;

    /* renamed from: c */
    final double f37845c;

    /* renamed from: d */
    final String f37846d;

    /* renamed from: e */
    String f37847e;

    /* renamed from: f */
    String f37848f;

    /* renamed from: g */
    String f37849g;

    /* renamed from: h */
    String f37850h;

    private AdEventBuilder(int i11, int i12, double d11, String str) {
        this.f37843a = i11;
        this.f37844b = i12;
        this.f37845c = d11;
        this.f37846d = str;
    }

    public static AdEventBuilder newClickBuilder(int i11) {
        return new AdEventBuilder(18, i11, Double.NaN, null);
    }

    public static AdEventBuilder newImpressionBuilder(int i11) {
        return new AdEventBuilder(17, i11, Double.NaN, null);
    }

    public static AdEventBuilder newRevenueBuilder(int i11, double d11, String str) {
        return new AdEventBuilder(19, i11, d11, str);
    }

    public AdEvent build() {
        return new AdEvent(this.f37843a, this.f37844b, this.f37845c, this.f37846d, this.f37847e, this.f37848f, this.f37849g, this.f37850h);
    }

    public AdEventBuilder withAdFormat(String str) {
        this.f37850h = str;
        return this;
    }

    public AdEventBuilder withAdId(String str) {
        this.f37849g = str;
        return this;
    }

    public AdEventBuilder withPlacementId(String str) {
        this.f37848f = str;
        return this;
    }

    public AdEventBuilder withSource(String str) {
        this.f37847e = str;
        return this;
    }
}
