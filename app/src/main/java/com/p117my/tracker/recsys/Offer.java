package com.p117my.tracker.recsys;

/* loaded from: classes5.dex */
public final class Offer {
    public final double discountPrice;
    public final int discountValue;
    public final String itemId;
    public final String placementId;
    public final double price;
    public final int splitId;
    public final int testId;
    public final int value;

    public Offer(String str, String str2, double d11, double d12, int i11, int i12, int i13, int i14) {
        this.placementId = str;
        this.itemId = str2;
        this.price = d11;
        this.discountPrice = d12;
        this.value = i11;
        this.discountValue = i12;
        this.testId = i13;
        this.splitId = i14;
    }
}
