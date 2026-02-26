package com.aliexpress.aer.delivery.address.data.model;

import com.google.gson.annotations.SerializedName;
import com.p125uc.webview.export.internal.interfaces.IWaStat;
import java.util.Map;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0080\b\u0018\u00002\u00020\u0001:\u0002\u0016\u0017B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0018"}, m57991d2 = {"Lcom/aliexpress/aer/delivery/address/data/model/CreatePartialAddressLightResponse;", "", "code", "Lcom/aliexpress/aer/delivery/address/data/model/CreatePartialAddressLightResponse$Status;", IWaStat.KEY_VERIFY_RESULT, "Lcom/aliexpress/aer/delivery/address/data/model/CreatePartialAddressLightResponse$Data;", "<init>", "(Lcom/aliexpress/aer/delivery/address/data/model/CreatePartialAddressLightResponse$Status;Lcom/aliexpress/aer/delivery/address/data/model/CreatePartialAddressLightResponse$Data;)V", "getCode", "()Lcom/aliexpress/aer/delivery/address/data/model/CreatePartialAddressLightResponse$Status;", "getResult", "()Lcom/aliexpress/aer/delivery/address/data/model/CreatePartialAddressLightResponse$Data;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Status", "Data", "module-delivery-address_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class CreatePartialAddressLightResponse {

    @SerializedName("code")
    @NotNull
    private final Status code;

    @SerializedName(IWaStat.KEY_VERIFY_RESULT)
    @NotNull
    private final Data result;

    @Metadata(m57990d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BS\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\nHÆ\u0003Jc\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\nHÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\"HÖ\u0001J\t\u0010#\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0018\u0010\b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\"\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\n8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006$"}, m57991d2 = {"Lcom/aliexpress/aer/delivery/address/data/model/CreatePartialAddressLightResponse$Data;", "", "addressId", "", "countryCode", "stateName", "stateCode", "cityName", "cityCode", "validationErrors", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "getAddressId", "()Ljava/lang/String;", "getCountryCode", "getStateName", "getStateCode", "getCityName", "getCityCode", "getValidationErrors", "()Ljava/util/Map;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", "toString", "module-delivery-address_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final /* data */ class Data {

        @SerializedName("addressId")
        @NotNull
        private final String addressId;

        @SerializedName("cityCode")
        @Nullable
        private final String cityCode;

        @SerializedName("cityName")
        @Nullable
        private final String cityName;

        @SerializedName("countryCode")
        @NotNull
        private final String countryCode;

        @SerializedName("stateCode")
        @Nullable
        private final String stateCode;

        @SerializedName("stateName")
        @Nullable
        private final String stateName;

        @SerializedName("validationErrors")
        @NotNull
        private final Map<String, String> validationErrors;

        public Data(@NotNull String addressId, @NotNull String countryCode, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @NotNull Map<String, String> validationErrors) {
            Intrinsics.checkNotNullParameter(addressId, "addressId");
            Intrinsics.checkNotNullParameter(countryCode, "countryCode");
            Intrinsics.checkNotNullParameter(validationErrors, "validationErrors");
            this.addressId = addressId;
            this.countryCode = countryCode;
            this.stateName = str;
            this.stateCode = str2;
            this.cityName = str3;
            this.cityCode = str4;
            this.validationErrors = validationErrors;
        }

        public static /* synthetic */ Data copy$default(Data data, String str, String str2, String str3, String str4, String str5, String str6, Map map, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                str = data.addressId;
            }
            if ((i11 & 2) != 0) {
                str2 = data.countryCode;
            }
            if ((i11 & 4) != 0) {
                str3 = data.stateName;
            }
            if ((i11 & 8) != 0) {
                str4 = data.stateCode;
            }
            if ((i11 & 16) != 0) {
                str5 = data.cityName;
            }
            if ((i11 & 32) != 0) {
                str6 = data.cityCode;
            }
            if ((i11 & 64) != 0) {
                map = data.validationErrors;
            }
            String str7 = str6;
            Map map2 = map;
            String str8 = str5;
            String str9 = str3;
            return data.copy(str, str2, str9, str4, str8, str7, map2);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String getAddressId() {
            return this.addressId;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final String getCountryCode() {
            return this.countryCode;
        }

        @Nullable
        /* renamed from: component3, reason: from getter */
        public final String getStateName() {
            return this.stateName;
        }

        @Nullable
        /* renamed from: component4, reason: from getter */
        public final String getStateCode() {
            return this.stateCode;
        }

        @Nullable
        /* renamed from: component5, reason: from getter */
        public final String getCityName() {
            return this.cityName;
        }

        @Nullable
        /* renamed from: component6, reason: from getter */
        public final String getCityCode() {
            return this.cityCode;
        }

        @NotNull
        public final Map<String, String> component7() {
            return this.validationErrors;
        }

        @NotNull
        public final Data copy(@NotNull String addressId, @NotNull String countryCode, @Nullable String stateName, @Nullable String stateCode, @Nullable String cityName, @Nullable String cityCode, @NotNull Map<String, String> validationErrors) {
            Intrinsics.checkNotNullParameter(addressId, "addressId");
            Intrinsics.checkNotNullParameter(countryCode, "countryCode");
            Intrinsics.checkNotNullParameter(validationErrors, "validationErrors");
            return new Data(addressId, countryCode, stateName, stateCode, cityName, cityCode, validationErrors);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Data)) {
                return false;
            }
            Data data = (Data) other;
            return Intrinsics.areEqual(this.addressId, data.addressId) && Intrinsics.areEqual(this.countryCode, data.countryCode) && Intrinsics.areEqual(this.stateName, data.stateName) && Intrinsics.areEqual(this.stateCode, data.stateCode) && Intrinsics.areEqual(this.cityName, data.cityName) && Intrinsics.areEqual(this.cityCode, data.cityCode) && Intrinsics.areEqual(this.validationErrors, data.validationErrors);
        }

        @NotNull
        public final String getAddressId() {
            return this.addressId;
        }

        @Nullable
        public final String getCityCode() {
            return this.cityCode;
        }

        @Nullable
        public final String getCityName() {
            return this.cityName;
        }

        @NotNull
        public final String getCountryCode() {
            return this.countryCode;
        }

        @Nullable
        public final String getStateCode() {
            return this.stateCode;
        }

        @Nullable
        public final String getStateName() {
            return this.stateName;
        }

        @NotNull
        public final Map<String, String> getValidationErrors() {
            return this.validationErrors;
        }

        public int hashCode() {
            int iHashCode = ((this.addressId.hashCode() * 31) + this.countryCode.hashCode()) * 31;
            String str = this.stateName;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.stateCode;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.cityName;
            int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.cityCode;
            return ((iHashCode4 + (str4 != null ? str4.hashCode() : 0)) * 31) + this.validationErrors.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(addressId=" + this.addressId + ", countryCode=" + this.countryCode + ", stateName=" + this.stateName + ", stateCode=" + this.stateCode + ", cityName=" + this.cityName + ", cityCode=" + this.cityCode + ", validationErrors=" + this.validationErrors + ")";
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m57991d2 = {"Lcom/aliexpress/aer/delivery/address/data/model/CreatePartialAddressLightResponse$Status;", "", "<init>", "(Ljava/lang/String;I)V", "OK", "VALIDATION_ERROR", "module-delivery-address_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final class Status {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Status[] $VALUES;

        /* renamed from: OK */
        public static final Status f18467OK = new Status("OK", 0);
        public static final Status VALIDATION_ERROR = new Status("VALIDATION_ERROR", 1);

        private static final /* synthetic */ Status[] $values() {
            return new Status[]{f18467OK, VALIDATION_ERROR};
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

    public CreatePartialAddressLightResponse(@NotNull Status code, @NotNull Data result) {
        Intrinsics.checkNotNullParameter(code, "code");
        Intrinsics.checkNotNullParameter(result, "result");
        this.code = code;
        this.result = result;
    }

    public static /* synthetic */ CreatePartialAddressLightResponse copy$default(CreatePartialAddressLightResponse createPartialAddressLightResponse, Status status, Data data, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            status = createPartialAddressLightResponse.code;
        }
        if ((i11 & 2) != 0) {
            data = createPartialAddressLightResponse.result;
        }
        return createPartialAddressLightResponse.copy(status, data);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final Status getCode() {
        return this.code;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final Data getResult() {
        return this.result;
    }

    @NotNull
    public final CreatePartialAddressLightResponse copy(@NotNull Status code, @NotNull Data result) {
        Intrinsics.checkNotNullParameter(code, "code");
        Intrinsics.checkNotNullParameter(result, "result");
        return new CreatePartialAddressLightResponse(code, result);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CreatePartialAddressLightResponse)) {
            return false;
        }
        CreatePartialAddressLightResponse createPartialAddressLightResponse = (CreatePartialAddressLightResponse) other;
        return this.code == createPartialAddressLightResponse.code && Intrinsics.areEqual(this.result, createPartialAddressLightResponse.result);
    }

    @NotNull
    public final Status getCode() {
        return this.code;
    }

    @NotNull
    public final Data getResult() {
        return this.result;
    }

    public int hashCode() {
        return (this.code.hashCode() * 31) + this.result.hashCode();
    }

    @NotNull
    public String toString() {
        return "CreatePartialAddressLightResponse(code=" + this.code + ", result=" + this.result + ")";
    }
}
