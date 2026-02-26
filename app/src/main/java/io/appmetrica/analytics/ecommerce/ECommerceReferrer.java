package io.appmetrica.analytics.ecommerce;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* loaded from: classes5.dex */
public class ECommerceReferrer {

    /* renamed from: a */
    private String f45811a;

    /* renamed from: b */
    private String f45812b;

    /* renamed from: c */
    private ECommerceScreen f45813c;

    @Nullable
    public String getIdentifier() {
        return this.f45812b;
    }

    @Nullable
    public ECommerceScreen getScreen() {
        return this.f45813c;
    }

    @Nullable
    public String getType() {
        return this.f45811a;
    }

    @NonNull
    public ECommerceReferrer setIdentifier(@Nullable String str) {
        this.f45812b = str;
        return this;
    }

    @NonNull
    public ECommerceReferrer setScreen(@Nullable ECommerceScreen eCommerceScreen) {
        this.f45813c = eCommerceScreen;
        return this;
    }

    @NonNull
    public ECommerceReferrer setType(@Nullable String str) {
        this.f45811a = str;
        return this;
    }

    public String toString() {
        return "ECommerceReferrer{type='" + this.f45811a + "', identifier='" + this.f45812b + "', screen=" + this.f45813c + '}';
    }
}
