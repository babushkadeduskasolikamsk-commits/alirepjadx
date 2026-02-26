package com.p117my.tracker.personalize;

/* loaded from: classes5.dex */
public final class PersonalizeItem {
    public final double discountPrice;
    public final int discountValue;
    public final String payload;
    public final double price;
    public final String sku;
    public final int value;

    public PersonalizeItem(String str, String str2, double d11, double d12, int i11, int i12) {
        this.sku = str;
        this.payload = str2;
        this.price = d11;
        this.discountPrice = d12;
        this.value = i11;
        this.discountValue = i12;
    }
}
