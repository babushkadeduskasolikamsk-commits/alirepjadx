package com.p130vk.sdk.api.base.dto;

import com.google.gson.annotations.SerializedName;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u0010\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\bJ\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J&\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u000fJ\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\bR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, m57991d2 = {"Lcom/vk/sdk/api/base/dto/BaseLinkApplication;", "", "appId", "", "store", "Lcom/vk/sdk/api/base/dto/BaseLinkApplicationStore;", "(Ljava/lang/Float;Lcom/vk/sdk/api/base/dto/BaseLinkApplicationStore;)V", "getAppId", "()Ljava/lang/Float;", "Ljava/lang/Float;", "getStore", "()Lcom/vk/sdk/api/base/dto/BaseLinkApplicationStore;", "component1", "component2", "copy", "(Ljava/lang/Float;Lcom/vk/sdk/api/base/dto/BaseLinkApplicationStore;)Lcom/vk/sdk/api/base/dto/BaseLinkApplication;", "equals", "", "other", "hashCode", "", "toString", "", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class BaseLinkApplication {

    @SerializedName(CommonUrlParts.APP_ID)
    @Nullable
    private final Float appId;

    @SerializedName("store")
    @Nullable
    private final BaseLinkApplicationStore store;

    public BaseLinkApplication() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ BaseLinkApplication copy$default(BaseLinkApplication baseLinkApplication, Float f11, BaseLinkApplicationStore baseLinkApplicationStore, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            f11 = baseLinkApplication.appId;
        }
        if ((i11 & 2) != 0) {
            baseLinkApplicationStore = baseLinkApplication.store;
        }
        return baseLinkApplication.copy(f11, baseLinkApplicationStore);
    }

    @Nullable
    /* renamed from: component1, reason: from getter */
    public final Float getAppId() {
        return this.appId;
    }

    @Nullable
    /* renamed from: component2, reason: from getter */
    public final BaseLinkApplicationStore getStore() {
        return this.store;
    }

    @NotNull
    public final BaseLinkApplication copy(@Nullable Float appId, @Nullable BaseLinkApplicationStore store) {
        return new BaseLinkApplication(appId, store);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BaseLinkApplication)) {
            return false;
        }
        BaseLinkApplication baseLinkApplication = (BaseLinkApplication) other;
        return Intrinsics.areEqual((Object) this.appId, (Object) baseLinkApplication.appId) && Intrinsics.areEqual(this.store, baseLinkApplication.store);
    }

    @Nullable
    public final Float getAppId() {
        return this.appId;
    }

    @Nullable
    public final BaseLinkApplicationStore getStore() {
        return this.store;
    }

    public int hashCode() {
        Float f11 = this.appId;
        int iHashCode = (f11 == null ? 0 : f11.hashCode()) * 31;
        BaseLinkApplicationStore baseLinkApplicationStore = this.store;
        return iHashCode + (baseLinkApplicationStore != null ? baseLinkApplicationStore.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "BaseLinkApplication(appId=" + this.appId + ", store=" + this.store + ")";
    }

    public BaseLinkApplication(@Nullable Float f11, @Nullable BaseLinkApplicationStore baseLinkApplicationStore) {
        this.appId = f11;
        this.store = baseLinkApplicationStore;
    }

    public /* synthetic */ BaseLinkApplication(Float f11, BaseLinkApplicationStore baseLinkApplicationStore, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : f11, (i11 & 2) != 0 ? null : baseLinkApplicationStore);
    }
}
