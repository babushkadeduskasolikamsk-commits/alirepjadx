package pe;

import androidx.paging.AbstractC2394o;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: pe.g */
/* loaded from: classes.dex */
public final class C20170g {

    @Nullable
    private final Boolean abOverride;

    @Nullable
    private final String aerAbTest;

    @Nullable
    private final String aerAbTestIds;

    @Nullable
    private final String cityId;

    @Nullable
    private final String clientId;

    @Nullable
    private final String clientIdChina;

    @Nullable
    private final String country;

    @Nullable
    private final String currency;

    @Nullable
    private final String encryptedData;

    @Nullable
    private final String lang;
    private final boolean login;

    @Nullable
    private final String provinceId;

    @Nullable
    private final String region;

    public C20170g(@Nullable String str, @Nullable String str2, @Nullable String str3, boolean z11, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9, @Nullable String str10, @Nullable String str11, @Nullable Boolean bool) {
        this.clientId = str;
        this.clientIdChina = str2;
        this.lang = str3;
        this.login = z11;
        this.currency = str4;
        this.region = str5;
        this.provinceId = str6;
        this.cityId = str7;
        this.country = str8;
        this.aerAbTest = str9;
        this.aerAbTestIds = str10;
        this.encryptedData = str11;
        this.abOverride = bool;
    }

    public static /* synthetic */ C20170g copy$default(C20170g c20170g, String str, String str2, String str3, boolean z11, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, Boolean bool, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = c20170g.clientId;
        }
        return c20170g.copy(str, (i11 & 2) != 0 ? c20170g.clientIdChina : str2, (i11 & 4) != 0 ? c20170g.lang : str3, (i11 & 8) != 0 ? c20170g.login : z11, (i11 & 16) != 0 ? c20170g.currency : str4, (i11 & 32) != 0 ? c20170g.region : str5, (i11 & 64) != 0 ? c20170g.provinceId : str6, (i11 & 128) != 0 ? c20170g.cityId : str7, (i11 & 256) != 0 ? c20170g.country : str8, (i11 & 512) != 0 ? c20170g.aerAbTest : str9, (i11 & 1024) != 0 ? c20170g.aerAbTestIds : str10, (i11 & 2048) != 0 ? c20170g.encryptedData : str11, (i11 & 4096) != 0 ? c20170g.abOverride : bool);
    }

    @NotNull
    public final C20170g copy(@Nullable String str, @Nullable String str2, @Nullable String str3, boolean z11, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9, @Nullable String str10, @Nullable String str11, @Nullable Boolean bool) {
        return new C20170g(str, str2, str3, z11, str4, str5, str6, str7, str8, str9, str10, str11, bool);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20170g)) {
            return false;
        }
        C20170g c20170g = (C20170g) obj;
        return Intrinsics.areEqual(this.clientId, c20170g.clientId) && Intrinsics.areEqual(this.clientIdChina, c20170g.clientIdChina) && Intrinsics.areEqual(this.lang, c20170g.lang) && this.login == c20170g.login && Intrinsics.areEqual(this.currency, c20170g.currency) && Intrinsics.areEqual(this.region, c20170g.region) && Intrinsics.areEqual(this.provinceId, c20170g.provinceId) && Intrinsics.areEqual(this.cityId, c20170g.cityId) && Intrinsics.areEqual(this.country, c20170g.country) && Intrinsics.areEqual(this.aerAbTest, c20170g.aerAbTest) && Intrinsics.areEqual(this.aerAbTestIds, c20170g.aerAbTestIds) && Intrinsics.areEqual(this.encryptedData, c20170g.encryptedData) && Intrinsics.areEqual(this.abOverride, c20170g.abOverride);
    }

    public final boolean getLogin() {
        return this.login;
    }

    public int hashCode() {
        String str = this.clientId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.clientIdChina;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.lang;
        int iHashCode3 = (((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31) + AbstractC2394o.m11299a(this.login)) * 31;
        String str4 = this.currency;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.region;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.provinceId;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.cityId;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.country;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.aerAbTest;
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.aerAbTestIds;
        int iHashCode10 = (iHashCode9 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.encryptedData;
        int iHashCode11 = (iHashCode10 + (str11 == null ? 0 : str11.hashCode())) * 31;
        Boolean bool = this.abOverride;
        return iHashCode11 + (bool != null ? bool.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "User(clientId=" + this.clientId + ", clientIdChina=" + this.clientIdChina + ", lang=" + this.lang + ", login=" + this.login + ", currency=" + this.currency + ", region=" + this.region + ", provinceId=" + this.provinceId + ", cityId=" + this.cityId + ", country=" + this.country + ", aerAbTest=" + this.aerAbTest + ", aerAbTestIds=" + this.aerAbTestIds + ", encryptedData=" + this.encryptedData + ", abOverride=" + this.abOverride + ")";
    }

    public /* synthetic */ C20170g(String str, String str2, String str3, boolean z11, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, Boolean bool, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : str, (i11 & 2) != 0 ? null : str2, (i11 & 4) != 0 ? null : str3, (i11 & 8) != 0 ? false : z11, (i11 & 16) != 0 ? null : str4, (i11 & 32) != 0 ? null : str5, (i11 & 64) != 0 ? null : str6, (i11 & 128) != 0 ? null : str7, (i11 & 256) != 0 ? null : str8, (i11 & 512) != 0 ? null : str9, (i11 & 1024) != 0 ? null : str10, (i11 & 2048) != 0 ? null : str11, (i11 & 4096) != 0 ? null : bool);
    }
}
