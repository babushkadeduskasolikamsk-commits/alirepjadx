package com.p130vk.sdk.api.account.dto;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001BY\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\fJ\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0010J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003Jb\u0010\u001f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010 J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020\u0005HÖ\u0001J\t\u0010%\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010R\u0018\u0010\t\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0018\u0010\n\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000eR\u0018\u0010\u000b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000eR\u0018\u0010\u0007\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006&"}, m57991d2 = {"Lcom/vk/sdk/api/account/dto/AccountNameRequest;", "", "firstName", "", "id", "", "lastName", "status", "Lcom/vk/sdk/api/account/dto/AccountNameRequestStatus;", "lang", "linkHref", "linkLabel", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Lcom/vk/sdk/api/account/dto/AccountNameRequestStatus;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getFirstName", "()Ljava/lang/String;", "getId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getLang", "getLastName", "getLinkHref", "getLinkLabel", "getStatus", "()Lcom/vk/sdk/api/account/dto/AccountNameRequestStatus;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Lcom/vk/sdk/api/account/dto/AccountNameRequestStatus;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/vk/sdk/api/account/dto/AccountNameRequest;", "equals", "", "other", "hashCode", "toString", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class AccountNameRequest {

    @SerializedName("first_name")
    @Nullable
    private final String firstName;

    @SerializedName("id")
    @Nullable
    private final Integer id;

    @SerializedName("lang")
    @Nullable
    private final String lang;

    @SerializedName("last_name")
    @Nullable
    private final String lastName;

    @SerializedName("link_href")
    @Nullable
    private final String linkHref;

    @SerializedName("link_label")
    @Nullable
    private final String linkLabel;

    @SerializedName("status")
    @Nullable
    private final AccountNameRequestStatus status;

    public AccountNameRequest() {
        this(null, null, null, null, null, null, null, 127, null);
    }

    public static /* synthetic */ AccountNameRequest copy$default(AccountNameRequest accountNameRequest, String str, Integer num, String str2, AccountNameRequestStatus accountNameRequestStatus, String str3, String str4, String str5, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = accountNameRequest.firstName;
        }
        if ((i11 & 2) != 0) {
            num = accountNameRequest.id;
        }
        if ((i11 & 4) != 0) {
            str2 = accountNameRequest.lastName;
        }
        if ((i11 & 8) != 0) {
            accountNameRequestStatus = accountNameRequest.status;
        }
        if ((i11 & 16) != 0) {
            str3 = accountNameRequest.lang;
        }
        if ((i11 & 32) != 0) {
            str4 = accountNameRequest.linkHref;
        }
        if ((i11 & 64) != 0) {
            str5 = accountNameRequest.linkLabel;
        }
        String str6 = str4;
        String str7 = str5;
        String str8 = str3;
        String str9 = str2;
        return accountNameRequest.copy(str, num, str9, accountNameRequestStatus, str8, str6, str7);
    }

    @Nullable
    /* renamed from: component1, reason: from getter */
    public final String getFirstName() {
        return this.firstName;
    }

    @Nullable
    /* renamed from: component2, reason: from getter */
    public final Integer getId() {
        return this.id;
    }

    @Nullable
    /* renamed from: component3, reason: from getter */
    public final String getLastName() {
        return this.lastName;
    }

    @Nullable
    /* renamed from: component4, reason: from getter */
    public final AccountNameRequestStatus getStatus() {
        return this.status;
    }

    @Nullable
    /* renamed from: component5, reason: from getter */
    public final String getLang() {
        return this.lang;
    }

    @Nullable
    /* renamed from: component6, reason: from getter */
    public final String getLinkHref() {
        return this.linkHref;
    }

    @Nullable
    /* renamed from: component7, reason: from getter */
    public final String getLinkLabel() {
        return this.linkLabel;
    }

    @NotNull
    public final AccountNameRequest copy(@Nullable String firstName, @Nullable Integer id2, @Nullable String lastName, @Nullable AccountNameRequestStatus status, @Nullable String lang, @Nullable String linkHref, @Nullable String linkLabel) {
        return new AccountNameRequest(firstName, id2, lastName, status, lang, linkHref, linkLabel);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AccountNameRequest)) {
            return false;
        }
        AccountNameRequest accountNameRequest = (AccountNameRequest) other;
        return Intrinsics.areEqual(this.firstName, accountNameRequest.firstName) && Intrinsics.areEqual(this.id, accountNameRequest.id) && Intrinsics.areEqual(this.lastName, accountNameRequest.lastName) && this.status == accountNameRequest.status && Intrinsics.areEqual(this.lang, accountNameRequest.lang) && Intrinsics.areEqual(this.linkHref, accountNameRequest.linkHref) && Intrinsics.areEqual(this.linkLabel, accountNameRequest.linkLabel);
    }

    @Nullable
    public final String getFirstName() {
        return this.firstName;
    }

    @Nullable
    public final Integer getId() {
        return this.id;
    }

    @Nullable
    public final String getLang() {
        return this.lang;
    }

    @Nullable
    public final String getLastName() {
        return this.lastName;
    }

    @Nullable
    public final String getLinkHref() {
        return this.linkHref;
    }

    @Nullable
    public final String getLinkLabel() {
        return this.linkLabel;
    }

    @Nullable
    public final AccountNameRequestStatus getStatus() {
        return this.status;
    }

    public int hashCode() {
        String str = this.firstName;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.id;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.lastName;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        AccountNameRequestStatus accountNameRequestStatus = this.status;
        int iHashCode4 = (iHashCode3 + (accountNameRequestStatus == null ? 0 : accountNameRequestStatus.hashCode())) * 31;
        String str3 = this.lang;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.linkHref;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.linkLabel;
        return iHashCode6 + (str5 != null ? str5.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "AccountNameRequest(firstName=" + this.firstName + ", id=" + this.id + ", lastName=" + this.lastName + ", status=" + this.status + ", lang=" + this.lang + ", linkHref=" + this.linkHref + ", linkLabel=" + this.linkLabel + ")";
    }

    public AccountNameRequest(@Nullable String str, @Nullable Integer num, @Nullable String str2, @Nullable AccountNameRequestStatus accountNameRequestStatus, @Nullable String str3, @Nullable String str4, @Nullable String str5) {
        this.firstName = str;
        this.id = num;
        this.lastName = str2;
        this.status = accountNameRequestStatus;
        this.lang = str3;
        this.linkHref = str4;
        this.linkLabel = str5;
    }

    public /* synthetic */ AccountNameRequest(String str, Integer num, String str2, AccountNameRequestStatus accountNameRequestStatus, String str3, String str4, String str5, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : str, (i11 & 2) != 0 ? null : num, (i11 & 4) != 0 ? null : str2, (i11 & 8) != 0 ? null : accountNameRequestStatus, (i11 & 16) != 0 ? null : str3, (i11 & 32) != 0 ? null : str4, (i11 & 64) != 0 ? null : str5);
    }
}
