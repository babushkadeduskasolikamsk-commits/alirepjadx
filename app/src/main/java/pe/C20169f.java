package pe;

import com.aliexpress.service.app.AbstractC8160a;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p516qe.C20467d;

/* renamed from: pe.f */
/* loaded from: classes4.dex */
public final class C20169f extends AbstractC20164a {

    @Nullable
    private final String adId;

    @NotNull
    private final String backendConfig;

    @NotNull
    private final String deviceId;

    @Nullable
    private final String memberSeq;

    @NotNull
    private final String name;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20169f(@NotNull String name, @NotNull String deviceId, @Nullable String str, @Nullable String str2, @NotNull String backendConfig) {
        super(null);
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(deviceId, "deviceId");
        Intrinsics.checkNotNullParameter(backendConfig, "backendConfig");
        this.name = name;
        this.deviceId = deviceId;
        this.adId = str;
        this.memberSeq = str2;
        this.backendConfig = backendConfig;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20169f)) {
            return false;
        }
        C20169f c20169f = (C20169f) obj;
        return Intrinsics.areEqual(this.name, c20169f.name) && Intrinsics.areEqual(this.deviceId, c20169f.deviceId) && Intrinsics.areEqual(this.adId, c20169f.adId) && Intrinsics.areEqual(this.memberSeq, c20169f.memberSeq) && Intrinsics.areEqual(this.backendConfig, c20169f.backendConfig);
    }

    public int hashCode() {
        int iHashCode = ((this.name.hashCode() * 31) + this.deviceId.hashCode()) * 31;
        String str = this.adId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.memberSeq;
        return ((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.backendConfig.hashCode();
    }

    @NotNull
    public String toString() {
        return "TemporaryPushTrackerEvent(name=" + this.name + ", deviceId=" + this.deviceId + ", adId=" + this.adId + ", memberSeq=" + this.memberSeq + ", backendConfig=" + this.backendConfig + ")";
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C20169f(@NotNull String name, @NotNull String backendConfig) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(backendConfig, "backendConfig");
        C20467d c20467d = C20467d.f60189a;
        this(name, c20467d.m65456e().getChinaDeviceId(), c20467d.m65456e().getAdId(), AbstractC8160a.m30716a(), backendConfig);
    }
}
