package com.aliexpress.aer.module.push.analytics.presentation.model.pojo;

import androidx.annotation.Keep;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
@Metadata(m57990d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0001¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0001HÆ\u0003JC\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0001HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001d"}, m57991d2 = {"Lcom/aliexpress/aer/module/push/analytics/presentation/model/pojo/MobilePushTrack;", "", "name", "", "deviceId", "adId", "memberSeq", "backendConfig", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V", "getName", "()Ljava/lang/String;", "getDeviceId", "getAdId", "getMemberSeq", "getBackendConfig", "()Ljava/lang/Object;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "module-push-analytics_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class MobilePushTrack {

    @Nullable
    private final String adId;

    @NotNull
    private final Object backendConfig;

    @Nullable
    private final String deviceId;

    @Nullable
    private final String memberSeq;

    @Nullable
    private final String name;

    public MobilePushTrack(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @NotNull Object backendConfig) {
        Intrinsics.checkNotNullParameter(backendConfig, "backendConfig");
        this.name = str;
        this.deviceId = str2;
        this.adId = str3;
        this.memberSeq = str4;
        this.backendConfig = backendConfig;
    }

    public static /* synthetic */ MobilePushTrack copy$default(MobilePushTrack mobilePushTrack, String str, String str2, String str3, String str4, Object obj, int i11, Object obj2) {
        if ((i11 & 1) != 0) {
            str = mobilePushTrack.name;
        }
        if ((i11 & 2) != 0) {
            str2 = mobilePushTrack.deviceId;
        }
        if ((i11 & 4) != 0) {
            str3 = mobilePushTrack.adId;
        }
        if ((i11 & 8) != 0) {
            str4 = mobilePushTrack.memberSeq;
        }
        if ((i11 & 16) != 0) {
            obj = mobilePushTrack.backendConfig;
        }
        Object obj3 = obj;
        String str5 = str3;
        return mobilePushTrack.copy(str, str2, str5, str4, obj3);
    }

    @Nullable
    /* renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    @Nullable
    /* renamed from: component2, reason: from getter */
    public final String getDeviceId() {
        return this.deviceId;
    }

    @Nullable
    /* renamed from: component3, reason: from getter */
    public final String getAdId() {
        return this.adId;
    }

    @Nullable
    /* renamed from: component4, reason: from getter */
    public final String getMemberSeq() {
        return this.memberSeq;
    }

    @NotNull
    /* renamed from: component5, reason: from getter */
    public final Object getBackendConfig() {
        return this.backendConfig;
    }

    @NotNull
    public final MobilePushTrack copy(@Nullable String name, @Nullable String deviceId, @Nullable String adId, @Nullable String memberSeq, @NotNull Object backendConfig) {
        Intrinsics.checkNotNullParameter(backendConfig, "backendConfig");
        return new MobilePushTrack(name, deviceId, adId, memberSeq, backendConfig);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MobilePushTrack)) {
            return false;
        }
        MobilePushTrack mobilePushTrack = (MobilePushTrack) other;
        return Intrinsics.areEqual(this.name, mobilePushTrack.name) && Intrinsics.areEqual(this.deviceId, mobilePushTrack.deviceId) && Intrinsics.areEqual(this.adId, mobilePushTrack.adId) && Intrinsics.areEqual(this.memberSeq, mobilePushTrack.memberSeq) && Intrinsics.areEqual(this.backendConfig, mobilePushTrack.backendConfig);
    }

    @Nullable
    public final String getAdId() {
        return this.adId;
    }

    @NotNull
    public final Object getBackendConfig() {
        return this.backendConfig;
    }

    @Nullable
    public final String getDeviceId() {
        return this.deviceId;
    }

    @Nullable
    public final String getMemberSeq() {
        return this.memberSeq;
    }

    @Nullable
    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        String str = this.name;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.deviceId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.adId;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.memberSeq;
        return ((iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31) + this.backendConfig.hashCode();
    }

    @NotNull
    public String toString() {
        return "MobilePushTrack(name=" + this.name + ", deviceId=" + this.deviceId + ", adId=" + this.adId + ", memberSeq=" + this.memberSeq + ", backendConfig=" + this.backendConfig + ")";
    }
}
