package com.p130vk.sdk.api.ads.dto;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007J\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\tJ\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0006HÆ\u0003J2\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u0010\u0012J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\u000b\u0010\tR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u001a"}, m57991d2 = {"Lcom/vk/sdk/api/ads/dto/AdsStatsSex;", "", "clicksRate", "", "impressionsRate", "value", "Lcom/vk/sdk/api/ads/dto/AdsStatsSexValue;", "(Ljava/lang/Float;Ljava/lang/Float;Lcom/vk/sdk/api/ads/dto/AdsStatsSexValue;)V", "getClicksRate", "()Ljava/lang/Float;", "Ljava/lang/Float;", "getImpressionsRate", "getValue", "()Lcom/vk/sdk/api/ads/dto/AdsStatsSexValue;", "component1", "component2", "component3", "copy", "(Ljava/lang/Float;Ljava/lang/Float;Lcom/vk/sdk/api/ads/dto/AdsStatsSexValue;)Lcom/vk/sdk/api/ads/dto/AdsStatsSex;", "equals", "", "other", "hashCode", "", "toString", "", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class AdsStatsSex {

    @SerializedName("clicks_rate")
    @Nullable
    private final Float clicksRate;

    @SerializedName("impressions_rate")
    @Nullable
    private final Float impressionsRate;

    @SerializedName("value")
    @Nullable
    private final AdsStatsSexValue value;

    public AdsStatsSex() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ AdsStatsSex copy$default(AdsStatsSex adsStatsSex, Float f11, Float f12, AdsStatsSexValue adsStatsSexValue, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            f11 = adsStatsSex.clicksRate;
        }
        if ((i11 & 2) != 0) {
            f12 = adsStatsSex.impressionsRate;
        }
        if ((i11 & 4) != 0) {
            adsStatsSexValue = adsStatsSex.value;
        }
        return adsStatsSex.copy(f11, f12, adsStatsSexValue);
    }

    @Nullable
    /* renamed from: component1, reason: from getter */
    public final Float getClicksRate() {
        return this.clicksRate;
    }

    @Nullable
    /* renamed from: component2, reason: from getter */
    public final Float getImpressionsRate() {
        return this.impressionsRate;
    }

    @Nullable
    /* renamed from: component3, reason: from getter */
    public final AdsStatsSexValue getValue() {
        return this.value;
    }

    @NotNull
    public final AdsStatsSex copy(@Nullable Float clicksRate, @Nullable Float impressionsRate, @Nullable AdsStatsSexValue value) {
        return new AdsStatsSex(clicksRate, impressionsRate, value);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AdsStatsSex)) {
            return false;
        }
        AdsStatsSex adsStatsSex = (AdsStatsSex) other;
        return Intrinsics.areEqual((Object) this.clicksRate, (Object) adsStatsSex.clicksRate) && Intrinsics.areEqual((Object) this.impressionsRate, (Object) adsStatsSex.impressionsRate) && this.value == adsStatsSex.value;
    }

    @Nullable
    public final Float getClicksRate() {
        return this.clicksRate;
    }

    @Nullable
    public final Float getImpressionsRate() {
        return this.impressionsRate;
    }

    @Nullable
    public final AdsStatsSexValue getValue() {
        return this.value;
    }

    public int hashCode() {
        Float f11 = this.clicksRate;
        int iHashCode = (f11 == null ? 0 : f11.hashCode()) * 31;
        Float f12 = this.impressionsRate;
        int iHashCode2 = (iHashCode + (f12 == null ? 0 : f12.hashCode())) * 31;
        AdsStatsSexValue adsStatsSexValue = this.value;
        return iHashCode2 + (adsStatsSexValue != null ? adsStatsSexValue.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "AdsStatsSex(clicksRate=" + this.clicksRate + ", impressionsRate=" + this.impressionsRate + ", value=" + this.value + ")";
    }

    public AdsStatsSex(@Nullable Float f11, @Nullable Float f12, @Nullable AdsStatsSexValue adsStatsSexValue) {
        this.clicksRate = f11;
        this.impressionsRate = f12;
        this.value = adsStatsSexValue;
    }

    public /* synthetic */ AdsStatsSex(Float f11, Float f12, AdsStatsSexValue adsStatsSexValue, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : f11, (i11 & 2) != 0 ? null : f12, (i11 & 4) != 0 ? null : adsStatsSexValue);
    }
}
