package com.aliexpress.aer.login.data.models;

import androidx.annotation.Keep;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
@Metadata(m57990d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0018B+\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0006HÆ\u0003J-\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0019"}, m57991d2 = {"Lcom/aliexpress/aer/login/data/models/PreCheckRequestBody;", "", "phone", "", "email", "snsInfo", "Lcom/aliexpress/aer/login/data/models/PreCheckRequestBody$SnsInfo;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/aliexpress/aer/login/data/models/PreCheckRequestBody$SnsInfo;)V", "getPhone", "()Ljava/lang/String;", "getEmail", "getSnsInfo", "()Lcom/aliexpress/aer/login/data/models/PreCheckRequestBody$SnsInfo;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "SnsInfo", "module-login_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class PreCheckRequestBody {

    @Nullable
    private final String email;

    @Nullable
    private final String phone;

    @Nullable
    private final SnsInfo snsInfo;

    @Keep
    @Metadata(m57990d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, m57991d2 = {"Lcom/aliexpress/aer/login/data/models/PreCheckRequestBody$SnsInfo;", "", "partnerUserId", "", "snsType", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getPartnerUserId", "()Ljava/lang/String;", "getSnsType", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "module-login_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final /* data */ class SnsInfo {

        @Nullable
        private final String partnerUserId;

        @Nullable
        private final String snsType;

        public SnsInfo(@Nullable String str, @Nullable String str2) {
            this.partnerUserId = str;
            this.snsType = str2;
        }

        public static /* synthetic */ SnsInfo copy$default(SnsInfo snsInfo, String str, String str2, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                str = snsInfo.partnerUserId;
            }
            if ((i11 & 2) != 0) {
                str2 = snsInfo.snsType;
            }
            return snsInfo.copy(str, str2);
        }

        @Nullable
        /* renamed from: component1, reason: from getter */
        public final String getPartnerUserId() {
            return this.partnerUserId;
        }

        @Nullable
        /* renamed from: component2, reason: from getter */
        public final String getSnsType() {
            return this.snsType;
        }

        @NotNull
        public final SnsInfo copy(@Nullable String partnerUserId, @Nullable String snsType) {
            return new SnsInfo(partnerUserId, snsType);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SnsInfo)) {
                return false;
            }
            SnsInfo snsInfo = (SnsInfo) other;
            return Intrinsics.areEqual(this.partnerUserId, snsInfo.partnerUserId) && Intrinsics.areEqual(this.snsType, snsInfo.snsType);
        }

        @Nullable
        public final String getPartnerUserId() {
            return this.partnerUserId;
        }

        @Nullable
        public final String getSnsType() {
            return this.snsType;
        }

        public int hashCode() {
            String str = this.partnerUserId;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.snsType;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "SnsInfo(partnerUserId=" + this.partnerUserId + ", snsType=" + this.snsType + ")";
        }
    }

    public PreCheckRequestBody() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ PreCheckRequestBody copy$default(PreCheckRequestBody preCheckRequestBody, String str, String str2, SnsInfo snsInfo, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = preCheckRequestBody.phone;
        }
        if ((i11 & 2) != 0) {
            str2 = preCheckRequestBody.email;
        }
        if ((i11 & 4) != 0) {
            snsInfo = preCheckRequestBody.snsInfo;
        }
        return preCheckRequestBody.copy(str, str2, snsInfo);
    }

    @Nullable
    /* renamed from: component1, reason: from getter */
    public final String getPhone() {
        return this.phone;
    }

    @Nullable
    /* renamed from: component2, reason: from getter */
    public final String getEmail() {
        return this.email;
    }

    @Nullable
    /* renamed from: component3, reason: from getter */
    public final SnsInfo getSnsInfo() {
        return this.snsInfo;
    }

    @NotNull
    public final PreCheckRequestBody copy(@Nullable String phone, @Nullable String email, @Nullable SnsInfo snsInfo) {
        return new PreCheckRequestBody(phone, email, snsInfo);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PreCheckRequestBody)) {
            return false;
        }
        PreCheckRequestBody preCheckRequestBody = (PreCheckRequestBody) other;
        return Intrinsics.areEqual(this.phone, preCheckRequestBody.phone) && Intrinsics.areEqual(this.email, preCheckRequestBody.email) && Intrinsics.areEqual(this.snsInfo, preCheckRequestBody.snsInfo);
    }

    @Nullable
    public final String getEmail() {
        return this.email;
    }

    @Nullable
    public final String getPhone() {
        return this.phone;
    }

    @Nullable
    public final SnsInfo getSnsInfo() {
        return this.snsInfo;
    }

    public int hashCode() {
        String str = this.phone;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.email;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        SnsInfo snsInfo = this.snsInfo;
        return iHashCode2 + (snsInfo != null ? snsInfo.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PreCheckRequestBody(phone=" + this.phone + ", email=" + this.email + ", snsInfo=" + this.snsInfo + ")";
    }

    public PreCheckRequestBody(@Nullable String str, @Nullable String str2, @Nullable SnsInfo snsInfo) {
        this.phone = str;
        this.email = str2;
        this.snsInfo = snsInfo;
    }

    public /* synthetic */ PreCheckRequestBody(String str, String str2, SnsInfo snsInfo, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : str, (i11 & 2) != 0 ? null : str2, (i11 & 4) != 0 ? null : snsInfo);
    }
}
