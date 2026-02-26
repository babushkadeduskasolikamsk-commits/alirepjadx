package pe;

import androidx.paging.AbstractC2394o;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: pe.b */
/* loaded from: classes.dex */
public final class C20165b {

    @Nullable
    private final String adId;

    @NotNull
    private final String adjustId;
    private final int apiVersion;

    @NotNull
    private final String appVersion;

    @NotNull
    private final String carrier;

    @NotNull
    private final String chinaDeviceId;

    @Nullable
    private final String deviceId;

    @NotNull
    private final String domainName;
    private final boolean isDebug;

    @NotNull
    private final String mobileDeviceBranding;

    @NotNull
    private final String mobileDeviceModel;

    @NotNull
    private final String namespace;

    @NotNull
    private final String osVersion;

    @NotNull
    private final String platform;
    private final int screenResolutionX;
    private final int screenResolutionY;

    public C20165b(@NotNull String domainName, @Nullable String str, @NotNull String chinaDeviceId, @Nullable String str2, @NotNull String namespace, @NotNull String platform, @NotNull String appVersion, int i11, int i12, @NotNull String mobileDeviceModel, @NotNull String mobileDeviceBranding, @NotNull String carrier, @NotNull String osVersion, int i13, boolean z11, @NotNull String adjustId) {
        Intrinsics.checkNotNullParameter(domainName, "domainName");
        Intrinsics.checkNotNullParameter(chinaDeviceId, "chinaDeviceId");
        Intrinsics.checkNotNullParameter(namespace, "namespace");
        Intrinsics.checkNotNullParameter(platform, "platform");
        Intrinsics.checkNotNullParameter(appVersion, "appVersion");
        Intrinsics.checkNotNullParameter(mobileDeviceModel, "mobileDeviceModel");
        Intrinsics.checkNotNullParameter(mobileDeviceBranding, "mobileDeviceBranding");
        Intrinsics.checkNotNullParameter(carrier, "carrier");
        Intrinsics.checkNotNullParameter(osVersion, "osVersion");
        Intrinsics.checkNotNullParameter(adjustId, "adjustId");
        this.domainName = domainName;
        this.deviceId = str;
        this.chinaDeviceId = chinaDeviceId;
        this.adId = str2;
        this.namespace = namespace;
        this.platform = platform;
        this.appVersion = appVersion;
        this.screenResolutionX = i11;
        this.screenResolutionY = i12;
        this.mobileDeviceModel = mobileDeviceModel;
        this.mobileDeviceBranding = mobileDeviceBranding;
        this.carrier = carrier;
        this.osVersion = osVersion;
        this.apiVersion = i13;
        this.isDebug = z11;
        this.adjustId = adjustId;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20165b)) {
            return false;
        }
        C20165b c20165b = (C20165b) obj;
        return Intrinsics.areEqual(this.domainName, c20165b.domainName) && Intrinsics.areEqual(this.deviceId, c20165b.deviceId) && Intrinsics.areEqual(this.chinaDeviceId, c20165b.chinaDeviceId) && Intrinsics.areEqual(this.adId, c20165b.adId) && Intrinsics.areEqual(this.namespace, c20165b.namespace) && Intrinsics.areEqual(this.platform, c20165b.platform) && Intrinsics.areEqual(this.appVersion, c20165b.appVersion) && this.screenResolutionX == c20165b.screenResolutionX && this.screenResolutionY == c20165b.screenResolutionY && Intrinsics.areEqual(this.mobileDeviceModel, c20165b.mobileDeviceModel) && Intrinsics.areEqual(this.mobileDeviceBranding, c20165b.mobileDeviceBranding) && Intrinsics.areEqual(this.carrier, c20165b.carrier) && Intrinsics.areEqual(this.osVersion, c20165b.osVersion) && this.apiVersion == c20165b.apiVersion && this.isDebug == c20165b.isDebug && Intrinsics.areEqual(this.adjustId, c20165b.adjustId);
    }

    @Nullable
    public final String getAdId() {
        return this.adId;
    }

    @NotNull
    public final String getChinaDeviceId() {
        return this.chinaDeviceId;
    }

    public int hashCode() {
        int iHashCode = this.domainName.hashCode() * 31;
        String str = this.deviceId;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.chinaDeviceId.hashCode()) * 31;
        String str2 = this.adId;
        return ((((((((((((((((((((((((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.namespace.hashCode()) * 31) + this.platform.hashCode()) * 31) + this.appVersion.hashCode()) * 31) + this.screenResolutionX) * 31) + this.screenResolutionY) * 31) + this.mobileDeviceModel.hashCode()) * 31) + this.mobileDeviceBranding.hashCode()) * 31) + this.carrier.hashCode()) * 31) + this.osVersion.hashCode()) * 31) + this.apiVersion) * 31) + AbstractC2394o.m11299a(this.isDebug)) * 31) + this.adjustId.hashCode();
    }

    @NotNull
    public String toString() {
        return "Attributes(domainName=" + this.domainName + ", deviceId=" + this.deviceId + ", chinaDeviceId=" + this.chinaDeviceId + ", adId=" + this.adId + ", namespace=" + this.namespace + ", platform=" + this.platform + ", appVersion=" + this.appVersion + ", screenResolutionX=" + this.screenResolutionX + ", screenResolutionY=" + this.screenResolutionY + ", mobileDeviceModel=" + this.mobileDeviceModel + ", mobileDeviceBranding=" + this.mobileDeviceBranding + ", carrier=" + this.carrier + ", osVersion=" + this.osVersion + ", apiVersion=" + this.apiVersion + ", isDebug=" + this.isDebug + ", adjustId=" + this.adjustId + ")";
    }
}
