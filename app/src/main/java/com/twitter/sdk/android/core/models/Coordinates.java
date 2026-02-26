package com.twitter.sdk.android.core.models;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes5.dex */
public class Coordinates {

    @SerializedName("coordinates")
    public final List<Double> coordinates;

    @SerializedName("type")
    public final String type;

    public Coordinates(Double d11, Double d12, String str) {
        ArrayList arrayList = new ArrayList(2);
        arrayList.add(0, d11);
        arrayList.add(1, d12);
        this.coordinates = AbstractC13048b.m46771a(arrayList);
        this.type = str;
    }
}
