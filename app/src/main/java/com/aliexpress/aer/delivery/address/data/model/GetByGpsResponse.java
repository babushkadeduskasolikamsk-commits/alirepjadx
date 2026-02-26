package com.aliexpress.aer.delivery.address.data.model;

import com.google.gson.annotations.SerializedName;
import com.p125uc.webview.export.internal.interfaces.IWaStat;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p005a1.AbstractC0051k;

@Metadata(m57990d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0080\b\u0018\u00002\u00020\u0001:\u0002\u0016\u0017B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0018"}, m57991d2 = {"Lcom/aliexpress/aer/delivery/address/data/model/GetByGpsResponse;", "", "code", "Lcom/aliexpress/aer/delivery/address/data/model/GetByGpsResponse$Status;", IWaStat.KEY_VERIFY_RESULT, "Lcom/aliexpress/aer/delivery/address/data/model/GetByGpsResponse$Data;", "<init>", "(Lcom/aliexpress/aer/delivery/address/data/model/GetByGpsResponse$Status;Lcom/aliexpress/aer/delivery/address/data/model/GetByGpsResponse$Data;)V", "getCode", "()Lcom/aliexpress/aer/delivery/address/data/model/GetByGpsResponse$Status;", "getResult", "()Lcom/aliexpress/aer/delivery/address/data/model/GetByGpsResponse$Data;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Status", "Data", "module-delivery-address_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class GetByGpsResponse {

    @SerializedName("code")
    @NotNull
    private final Status code;

    @SerializedName(IWaStat.KEY_VERIFY_RESULT)
    @Nullable
    private final Data result;

    @Metadata(m57990d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0006HÆ\u0003JA\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0006HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0018\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000f¨\u0006\u001e"}, m57991d2 = {"Lcom/aliexpress/aer/delivery/address/data/model/GetByGpsResponse$Data;", "", "cityId", "", "regionId", "cityName", "", "regionName", "postalCode", "<init>", "(JJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCityId", "()J", "getRegionId", "getCityName", "()Ljava/lang/String;", "getRegionName", "getPostalCode", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "module-delivery-address_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final /* data */ class Data {

        @SerializedName("cityId")
        private final long cityId;

        @SerializedName("cityName")
        @Nullable
        private final String cityName;

        @SerializedName("postalCode")
        @Nullable
        private final String postalCode;

        @SerializedName("regionId")
        private final long regionId;

        @SerializedName("regionName")
        @Nullable
        private final String regionName;

        public Data(long j11, long j12, @Nullable String str, @Nullable String str2, @Nullable String str3) {
            this.cityId = j11;
            this.regionId = j12;
            this.cityName = str;
            this.regionName = str2;
            this.postalCode = str3;
        }

        public static /* synthetic */ Data copy$default(Data data, long j11, long j12, String str, String str2, String str3, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                j11 = data.cityId;
            }
            long j13 = j11;
            if ((i11 & 2) != 0) {
                j12 = data.regionId;
            }
            long j14 = j12;
            if ((i11 & 4) != 0) {
                str = data.cityName;
            }
            String str4 = str;
            if ((i11 & 8) != 0) {
                str2 = data.regionName;
            }
            String str5 = str2;
            if ((i11 & 16) != 0) {
                str3 = data.postalCode;
            }
            return data.copy(j13, j14, str4, str5, str3);
        }

        /* renamed from: component1, reason: from getter */
        public final long getCityId() {
            return this.cityId;
        }

        /* renamed from: component2, reason: from getter */
        public final long getRegionId() {
            return this.regionId;
        }

        @Nullable
        /* renamed from: component3, reason: from getter */
        public final String getCityName() {
            return this.cityName;
        }

        @Nullable
        /* renamed from: component4, reason: from getter */
        public final String getRegionName() {
            return this.regionName;
        }

        @Nullable
        /* renamed from: component5, reason: from getter */
        public final String getPostalCode() {
            return this.postalCode;
        }

        @NotNull
        public final Data copy(long cityId, long regionId, @Nullable String cityName, @Nullable String regionName, @Nullable String postalCode) {
            return new Data(cityId, regionId, cityName, regionName, postalCode);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Data)) {
                return false;
            }
            Data data = (Data) other;
            return this.cityId == data.cityId && this.regionId == data.regionId && Intrinsics.areEqual(this.cityName, data.cityName) && Intrinsics.areEqual(this.regionName, data.regionName) && Intrinsics.areEqual(this.postalCode, data.postalCode);
        }

        public final long getCityId() {
            return this.cityId;
        }

        @Nullable
        public final String getCityName() {
            return this.cityName;
        }

        @Nullable
        public final String getPostalCode() {
            return this.postalCode;
        }

        public final long getRegionId() {
            return this.regionId;
        }

        @Nullable
        public final String getRegionName() {
            return this.regionName;
        }

        public int hashCode() {
            int iM126a = ((AbstractC0051k.m126a(this.cityId) * 31) + AbstractC0051k.m126a(this.regionId)) * 31;
            String str = this.cityName;
            int iHashCode = (iM126a + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.regionName;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.postalCode;
            return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Data(cityId=" + this.cityId + ", regionId=" + this.regionId + ", cityName=" + this.cityName + ", regionName=" + this.regionName + ", postalCode=" + this.postalCode + ")";
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m57991d2 = {"Lcom/aliexpress/aer/delivery/address/data/model/GetByGpsResponse$Status;", "", "<init>", "(Ljava/lang/String;I)V", "OK", "NOT_FOUND", "module-delivery-address_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final class Status {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Status[] $VALUES;

        /* renamed from: OK */
        public static final Status f18468OK = new Status("OK", 0);
        public static final Status NOT_FOUND = new Status("NOT_FOUND", 1);

        private static final /* synthetic */ Status[] $values() {
            return new Status[]{f18468OK, NOT_FOUND};
        }

        static {
            Status[] statusArr$values = $values();
            $VALUES = statusArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(statusArr$values);
        }

        private Status(String str, int i11) {
        }

        @NotNull
        public static EnumEntries<Status> getEntries() {
            return $ENTRIES;
        }

        public static Status valueOf(String str) {
            return (Status) Enum.valueOf(Status.class, str);
        }

        public static Status[] values() {
            return (Status[]) $VALUES.clone();
        }
    }

    public GetByGpsResponse(@NotNull Status code, @Nullable Data data) {
        Intrinsics.checkNotNullParameter(code, "code");
        this.code = code;
        this.result = data;
    }

    public static /* synthetic */ GetByGpsResponse copy$default(GetByGpsResponse getByGpsResponse, Status status, Data data, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            status = getByGpsResponse.code;
        }
        if ((i11 & 2) != 0) {
            data = getByGpsResponse.result;
        }
        return getByGpsResponse.copy(status, data);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final Status getCode() {
        return this.code;
    }

    @Nullable
    /* renamed from: component2, reason: from getter */
    public final Data getResult() {
        return this.result;
    }

    @NotNull
    public final GetByGpsResponse copy(@NotNull Status code, @Nullable Data result) {
        Intrinsics.checkNotNullParameter(code, "code");
        return new GetByGpsResponse(code, result);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GetByGpsResponse)) {
            return false;
        }
        GetByGpsResponse getByGpsResponse = (GetByGpsResponse) other;
        return this.code == getByGpsResponse.code && Intrinsics.areEqual(this.result, getByGpsResponse.result);
    }

    @NotNull
    public final Status getCode() {
        return this.code;
    }

    @Nullable
    public final Data getResult() {
        return this.result;
    }

    public int hashCode() {
        int iHashCode = this.code.hashCode() * 31;
        Data data = this.result;
        return iHashCode + (data == null ? 0 : data.hashCode());
    }

    @NotNull
    public String toString() {
        return "GetByGpsResponse(code=" + this.code + ", result=" + this.result + ")";
    }
}
