package pe;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: pe.h */
/* loaded from: classes.dex */
public final class C20171h {

    @Nullable
    private final String backendName;

    @Nullable
    private final String backendVersion;

    @Nullable
    private final String frontendName;

    @Nullable
    private final String frontendVersion;

    @Nullable
    private final String uuid;

    public C20171h(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5) {
        this.uuid = str;
        this.frontendName = str2;
        this.frontendVersion = str3;
        this.backendName = str4;
        this.backendVersion = str5;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20171h)) {
            return false;
        }
        C20171h c20171h = (C20171h) obj;
        return Intrinsics.areEqual(this.uuid, c20171h.uuid) && Intrinsics.areEqual(this.frontendName, c20171h.frontendName) && Intrinsics.areEqual(this.frontendVersion, c20171h.frontendVersion) && Intrinsics.areEqual(this.backendName, c20171h.backendName) && Intrinsics.areEqual(this.backendVersion, c20171h.backendVersion);
    }

    public int hashCode() {
        String str = this.uuid;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.frontendName;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.frontendVersion;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.backendName;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.backendVersion;
        return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "Widget(uuid=" + this.uuid + ", frontendName=" + this.frontendName + ", frontendVersion=" + this.frontendVersion + ", backendName=" + this.backendName + ", backendVersion=" + this.backendVersion + ")";
    }
}
