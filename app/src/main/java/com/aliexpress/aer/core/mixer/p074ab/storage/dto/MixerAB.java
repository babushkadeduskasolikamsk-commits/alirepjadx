package com.aliexpress.aer.core.mixer.p074ab.storage.dto;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J;\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0016\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001c"}, m57991d2 = {"Lcom/aliexpress/aer/core/mixer/ab/storage/dto/MixerAB;", "", "alias", "", "bucketId", "bucketValue", "layerName", "value", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAlias", "()Ljava/lang/String;", "getBucketId", "getBucketValue", "getLayerName", "getValue", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "mixer-ab-storage_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes.dex */
public final /* data */ class MixerAB {

    @SerializedName("alias")
    @NotNull
    private final String alias;

    @SerializedName("bucket_id")
    @NotNull
    private final String bucketId;

    @SerializedName("bucket_value")
    @NotNull
    private final String bucketValue;

    @SerializedName("layer_name")
    @NotNull
    private final String layerName;

    @SerializedName("value")
    @NotNull
    private final String value;

    public MixerAB(@NotNull String alias, @NotNull String bucketId, @NotNull String bucketValue, @NotNull String layerName, @NotNull String value) {
        Intrinsics.checkNotNullParameter(alias, "alias");
        Intrinsics.checkNotNullParameter(bucketId, "bucketId");
        Intrinsics.checkNotNullParameter(bucketValue, "bucketValue");
        Intrinsics.checkNotNullParameter(layerName, "layerName");
        Intrinsics.checkNotNullParameter(value, "value");
        this.alias = alias;
        this.bucketId = bucketId;
        this.bucketValue = bucketValue;
        this.layerName = layerName;
        this.value = value;
    }

    public static /* synthetic */ MixerAB copy$default(MixerAB mixerAB, String str, String str2, String str3, String str4, String str5, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = mixerAB.alias;
        }
        if ((i11 & 2) != 0) {
            str2 = mixerAB.bucketId;
        }
        if ((i11 & 4) != 0) {
            str3 = mixerAB.bucketValue;
        }
        if ((i11 & 8) != 0) {
            str4 = mixerAB.layerName;
        }
        if ((i11 & 16) != 0) {
            str5 = mixerAB.value;
        }
        String str6 = str5;
        String str7 = str3;
        return mixerAB.copy(str, str2, str7, str4, str6);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getAlias() {
        return this.alias;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getBucketId() {
        return this.bucketId;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getBucketValue() {
        return this.bucketValue;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final String getLayerName() {
        return this.layerName;
    }

    @NotNull
    /* renamed from: component5, reason: from getter */
    public final String getValue() {
        return this.value;
    }

    @NotNull
    public final MixerAB copy(@NotNull String alias, @NotNull String bucketId, @NotNull String bucketValue, @NotNull String layerName, @NotNull String value) {
        Intrinsics.checkNotNullParameter(alias, "alias");
        Intrinsics.checkNotNullParameter(bucketId, "bucketId");
        Intrinsics.checkNotNullParameter(bucketValue, "bucketValue");
        Intrinsics.checkNotNullParameter(layerName, "layerName");
        Intrinsics.checkNotNullParameter(value, "value");
        return new MixerAB(alias, bucketId, bucketValue, layerName, value);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MixerAB)) {
            return false;
        }
        MixerAB mixerAB = (MixerAB) other;
        return Intrinsics.areEqual(this.alias, mixerAB.alias) && Intrinsics.areEqual(this.bucketId, mixerAB.bucketId) && Intrinsics.areEqual(this.bucketValue, mixerAB.bucketValue) && Intrinsics.areEqual(this.layerName, mixerAB.layerName) && Intrinsics.areEqual(this.value, mixerAB.value);
    }

    @NotNull
    public final String getAlias() {
        return this.alias;
    }

    @NotNull
    public final String getBucketId() {
        return this.bucketId;
    }

    @NotNull
    public final String getBucketValue() {
        return this.bucketValue;
    }

    @NotNull
    public final String getLayerName() {
        return this.layerName;
    }

    @NotNull
    public final String getValue() {
        return this.value;
    }

    public int hashCode() {
        return (((((((this.alias.hashCode() * 31) + this.bucketId.hashCode()) * 31) + this.bucketValue.hashCode()) * 31) + this.layerName.hashCode()) * 31) + this.value.hashCode();
    }

    @NotNull
    public String toString() {
        return "MixerAB(alias=" + this.alias + ", bucketId=" + this.bucketId + ", bucketValue=" + this.bucketValue + ", layerName=" + this.layerName + ", value=" + this.value + ")";
    }
}
