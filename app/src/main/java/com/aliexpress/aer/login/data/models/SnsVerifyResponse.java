package com.aliexpress.aer.login.data.models;

import com.google.gson.annotations.SerializedName;
import com.p125uc.webview.export.internal.interfaces.IWaStat;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p005a1.AbstractC0051k;

@Metadata(m57990d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001:\u0004\u0018\u0019\u001a\u001bB#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\nR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0012\u001a\u0004\b\u0014\u0010\nR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u001c"}, m57991d2 = {"Lcom/aliexpress/aer/login/data/models/SnsVerifyResponse;", "", "", "code", "message", "Lcom/aliexpress/aer/login/data/models/SnsVerifyResponse$Result;", IWaStat.KEY_VERIFY_RESULT, "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/aliexpress/aer/login/data/models/SnsVerifyResponse$Result;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "a", "b", "Lcom/aliexpress/aer/login/data/models/SnsVerifyResponse$Result;", "c", "()Lcom/aliexpress/aer/login/data/models/SnsVerifyResponse$Result;", "Result", "Account", "LastOrder", "Phone", "module-login_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class SnsVerifyResponse {

    @SerializedName("code")
    @NotNull
    private final String code;

    @SerializedName("message")
    @Nullable
    private final String message;

    @SerializedName(IWaStat.KEY_VERIFY_RESULT)
    @Nullable
    private final Result result;

    @Metadata(m57990d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0086\b\u0018\u00002\u00020\u0001BM\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\u000b\u001a\u00020\u0004\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001a\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001c\u001a\u0004\b\u001d\u0010\u0011R\u001a\u0010\u0006\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001c\u001a\u0004\b\u001e\u0010\u0011R\u001a\u0010\u0007\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001c\u001a\u0004\b\u001f\u0010\u0011R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001c\u001a\u0004\b \u0010\u0011R\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010!\u001a\u0004\b\"\u0010#R\u001a\u0010\u000b\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u001c\u001a\u0004\b$\u0010\u0011R\u001c\u0010\r\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010%\u001a\u0004\b&\u0010'¨\u0006("}, m57991d2 = {"Lcom/aliexpress/aer/login/data/models/SnsVerifyResponse$Account;", "", "", "accountId", "", "firstName", "lastName", "avatarUrl", "email", "Lcom/aliexpress/aer/login/data/models/SnsVerifyResponse$Phone;", "phone", "loginType", "Lcom/aliexpress/aer/login/data/models/SnsVerifyResponse$LastOrder;", "lastOrder", "<init>", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/aliexpress/aer/login/data/models/SnsVerifyResponse$Phone;Ljava/lang/String;Lcom/aliexpress/aer/login/data/models/SnsVerifyResponse$LastOrder;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "J", "a", "()J", "Ljava/lang/String;", "d", "e", "b", "c", "Lcom/aliexpress/aer/login/data/models/SnsVerifyResponse$Phone;", "h", "()Lcom/aliexpress/aer/login/data/models/SnsVerifyResponse$Phone;", "g", "Lcom/aliexpress/aer/login/data/models/SnsVerifyResponse$LastOrder;", "f", "()Lcom/aliexpress/aer/login/data/models/SnsVerifyResponse$LastOrder;", "module-login_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final /* data */ class Account {

        @SerializedName("accountId")
        private final long accountId;

        @SerializedName("avatarUrl")
        @NotNull
        private final String avatarUrl;

        @SerializedName("email")
        @Nullable
        private final String email;

        @SerializedName("firstName")
        @NotNull
        private final String firstName;

        @SerializedName("lastName")
        @NotNull
        private final String lastName;

        @SerializedName("lastOrder")
        @Nullable
        private final LastOrder lastOrder;

        @SerializedName("loginType")
        @NotNull
        private final String loginType;

        @SerializedName("phone")
        @Nullable
        private final Phone phone;

        public Account(long j11, @NotNull String firstName, @NotNull String lastName, @NotNull String avatarUrl, @Nullable String str, @Nullable Phone phone, @NotNull String loginType, @Nullable LastOrder lastOrder) {
            Intrinsics.checkNotNullParameter(firstName, "firstName");
            Intrinsics.checkNotNullParameter(lastName, "lastName");
            Intrinsics.checkNotNullParameter(avatarUrl, "avatarUrl");
            Intrinsics.checkNotNullParameter(loginType, "loginType");
            this.accountId = j11;
            this.firstName = firstName;
            this.lastName = lastName;
            this.avatarUrl = avatarUrl;
            this.email = str;
            this.phone = phone;
            this.loginType = loginType;
            this.lastOrder = lastOrder;
        }

        /* renamed from: a, reason: from getter */
        public final long getAccountId() {
            return this.accountId;
        }

        /* renamed from: b, reason: from getter */
        public final String getAvatarUrl() {
            return this.avatarUrl;
        }

        /* renamed from: c, reason: from getter */
        public final String getEmail() {
            return this.email;
        }

        /* renamed from: d, reason: from getter */
        public final String getFirstName() {
            return this.firstName;
        }

        /* renamed from: e, reason: from getter */
        public final String getLastName() {
            return this.lastName;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Account)) {
                return false;
            }
            Account account = (Account) other;
            return this.accountId == account.accountId && Intrinsics.areEqual(this.firstName, account.firstName) && Intrinsics.areEqual(this.lastName, account.lastName) && Intrinsics.areEqual(this.avatarUrl, account.avatarUrl) && Intrinsics.areEqual(this.email, account.email) && Intrinsics.areEqual(this.phone, account.phone) && Intrinsics.areEqual(this.loginType, account.loginType) && Intrinsics.areEqual(this.lastOrder, account.lastOrder);
        }

        /* renamed from: f, reason: from getter */
        public final LastOrder getLastOrder() {
            return this.lastOrder;
        }

        /* renamed from: g, reason: from getter */
        public final String getLoginType() {
            return this.loginType;
        }

        /* renamed from: h, reason: from getter */
        public final Phone getPhone() {
            return this.phone;
        }

        public int hashCode() {
            int iM126a = ((((((AbstractC0051k.m126a(this.accountId) * 31) + this.firstName.hashCode()) * 31) + this.lastName.hashCode()) * 31) + this.avatarUrl.hashCode()) * 31;
            String str = this.email;
            int iHashCode = (iM126a + (str == null ? 0 : str.hashCode())) * 31;
            Phone phone = this.phone;
            int iHashCode2 = (((iHashCode + (phone == null ? 0 : phone.hashCode())) * 31) + this.loginType.hashCode()) * 31;
            LastOrder lastOrder = this.lastOrder;
            return iHashCode2 + (lastOrder != null ? lastOrder.hashCode() : 0);
        }

        public String toString() {
            return "Account(accountId=" + this.accountId + ", firstName=" + this.firstName + ", lastName=" + this.lastName + ", avatarUrl=" + this.avatarUrl + ", email=" + this.email + ", phone=" + this.phone + ", loginType=" + this.loginType + ", lastOrder=" + this.lastOrder + ")";
        }
    }

    @Metadata(m57990d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\tR \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m57991d2 = {"Lcom/aliexpress/aer/login/data/models/SnsVerifyResponse$LastOrder;", "", "", "createdAt", "", "imageUrls", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "a", "Ljava/util/List;", "b", "()Ljava/util/List;", "module-login_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final /* data */ class LastOrder {

        @SerializedName("createdAt")
        @NotNull
        private final String createdAt;

        @SerializedName("imageUrls")
        @NotNull
        private final List<String> imageUrls;

        public LastOrder(@NotNull String createdAt, @NotNull List<String> imageUrls) {
            Intrinsics.checkNotNullParameter(createdAt, "createdAt");
            Intrinsics.checkNotNullParameter(imageUrls, "imageUrls");
            this.createdAt = createdAt;
            this.imageUrls = imageUrls;
        }

        /* renamed from: a, reason: from getter */
        public final String getCreatedAt() {
            return this.createdAt;
        }

        /* renamed from: b, reason: from getter */
        public final List getImageUrls() {
            return this.imageUrls;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof LastOrder)) {
                return false;
            }
            LastOrder lastOrder = (LastOrder) other;
            return Intrinsics.areEqual(this.createdAt, lastOrder.createdAt) && Intrinsics.areEqual(this.imageUrls, lastOrder.imageUrls);
        }

        public int hashCode() {
            return (this.createdAt.hashCode() * 31) + this.imageUrls.hashCode();
        }

        public String toString() {
            return "LastOrder(createdAt=" + this.createdAt + ", imageUrls=" + this.imageUrls + ")";
        }
    }

    @Metadata(m57990d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\tR\u001a\u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0011\u001a\u0004\b\u0013\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0011\u001a\u0004\b\u0014\u0010\t¨\u0006\u0015"}, m57991d2 = {"Lcom/aliexpress/aer/login/data/models/SnsVerifyResponse$Phone;", "", "", "countryCode", "number", "formattedPhone", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "a", "c", "b", "module-login_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final /* data */ class Phone {

        @SerializedName("countryCode")
        @NotNull
        private final String countryCode;

        @SerializedName("formattedPhone")
        @NotNull
        private final String formattedPhone;

        @SerializedName("number")
        @NotNull
        private final String number;

        public Phone(@NotNull String countryCode, @NotNull String number, @NotNull String formattedPhone) {
            Intrinsics.checkNotNullParameter(countryCode, "countryCode");
            Intrinsics.checkNotNullParameter(number, "number");
            Intrinsics.checkNotNullParameter(formattedPhone, "formattedPhone");
            this.countryCode = countryCode;
            this.number = number;
            this.formattedPhone = formattedPhone;
        }

        /* renamed from: a, reason: from getter */
        public final String getCountryCode() {
            return this.countryCode;
        }

        /* renamed from: b, reason: from getter */
        public final String getFormattedPhone() {
            return this.formattedPhone;
        }

        /* renamed from: c, reason: from getter */
        public final String getNumber() {
            return this.number;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Phone)) {
                return false;
            }
            Phone phone = (Phone) other;
            return Intrinsics.areEqual(this.countryCode, phone.countryCode) && Intrinsics.areEqual(this.number, phone.number) && Intrinsics.areEqual(this.formattedPhone, phone.formattedPhone);
        }

        public int hashCode() {
            return (((this.countryCode.hashCode() * 31) + this.number.hashCode()) * 31) + this.formattedPhone.hashCode();
        }

        public String toString() {
            return "Phone(countryCode=" + this.countryCode + ", number=" + this.number + ", formattedPhone=" + this.formattedPhone + ")";
        }
    }

    @Metadata(m57990d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0013\u001a\u0004\b\u0015\u0010\u000bR \u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m57991d2 = {"Lcom/aliexpress/aer/login/data/models/SnsVerifyResponse$Result;", "", "", "flowSessionId", "nextAction", "", "Lcom/aliexpress/aer/login/data/models/SnsVerifyResponse$Account;", "accounts", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "b", "c", "Ljava/util/List;", "a", "()Ljava/util/List;", "module-login_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final /* data */ class Result {

        @SerializedName("accounts")
        @NotNull
        private final List<Account> accounts;

        @SerializedName("flowSessionId")
        @NotNull
        private final String flowSessionId;

        @SerializedName("nextAction")
        @NotNull
        private final String nextAction;

        public Result(@NotNull String flowSessionId, @NotNull String nextAction, @NotNull List<Account> accounts) {
            Intrinsics.checkNotNullParameter(flowSessionId, "flowSessionId");
            Intrinsics.checkNotNullParameter(nextAction, "nextAction");
            Intrinsics.checkNotNullParameter(accounts, "accounts");
            this.flowSessionId = flowSessionId;
            this.nextAction = nextAction;
            this.accounts = accounts;
        }

        /* renamed from: a, reason: from getter */
        public final List getAccounts() {
            return this.accounts;
        }

        /* renamed from: b, reason: from getter */
        public final String getFlowSessionId() {
            return this.flowSessionId;
        }

        /* renamed from: c, reason: from getter */
        public final String getNextAction() {
            return this.nextAction;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Result)) {
                return false;
            }
            Result result = (Result) other;
            return Intrinsics.areEqual(this.flowSessionId, result.flowSessionId) && Intrinsics.areEqual(this.nextAction, result.nextAction) && Intrinsics.areEqual(this.accounts, result.accounts);
        }

        public int hashCode() {
            return (((this.flowSessionId.hashCode() * 31) + this.nextAction.hashCode()) * 31) + this.accounts.hashCode();
        }

        public String toString() {
            return "Result(flowSessionId=" + this.flowSessionId + ", nextAction=" + this.nextAction + ", accounts=" + this.accounts + ")";
        }
    }

    public SnsVerifyResponse(@NotNull String code, @Nullable String str, @Nullable Result result) {
        Intrinsics.checkNotNullParameter(code, "code");
        this.code = code;
        this.message = str;
        this.result = result;
    }

    /* renamed from: a, reason: from getter */
    public final String getCode() {
        return this.code;
    }

    /* renamed from: b, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    /* renamed from: c, reason: from getter */
    public final Result getResult() {
        return this.result;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SnsVerifyResponse)) {
            return false;
        }
        SnsVerifyResponse snsVerifyResponse = (SnsVerifyResponse) other;
        return Intrinsics.areEqual(this.code, snsVerifyResponse.code) && Intrinsics.areEqual(this.message, snsVerifyResponse.message) && Intrinsics.areEqual(this.result, snsVerifyResponse.result);
    }

    public int hashCode() {
        int iHashCode = this.code.hashCode() * 31;
        String str = this.message;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Result result = this.result;
        return iHashCode2 + (result != null ? result.hashCode() : 0);
    }

    public String toString() {
        return "SnsVerifyResponse(code=" + this.code + ", message=" + this.message + ", result=" + this.result + ")";
    }
}
