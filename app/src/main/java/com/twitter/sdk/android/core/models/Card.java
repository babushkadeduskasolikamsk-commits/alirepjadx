package com.twitter.sdk.android.core.models;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes5.dex */
public class Card {

    @SerializedName("binding_values")
    public final C13047a bindingValues;

    @SerializedName("name")
    public final String name;

    public Card(C13047a c13047a, String str) {
        this.bindingValues = c13047a;
        this.name = str;
    }
}
