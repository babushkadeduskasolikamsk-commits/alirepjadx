package com.p117my.tracker.ads;

import com.p117my.tracker.obfuscated.AbstractC12651d0;

/* loaded from: classes5.dex */
public final class AdEvent extends AbstractC12651d0 {
    public final String adFormat;
    public final String adId;
    public final String currency;
    public final int network;
    public final String placementId;
    public final double revenue;
    public final String source;

    public AdEvent(int i11, int i12, double d11, String str, String str2, String str3, String str4, String str5) {
        super(i11);
        this.network = i12;
        this.revenue = d11;
        this.currency = str;
        this.source = str2;
        this.placementId = str3;
        this.adId = str4;
        this.adFormat = str5;
    }
}
