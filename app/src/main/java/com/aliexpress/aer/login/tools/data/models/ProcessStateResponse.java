package com.aliexpress.aer.login.tools.data.models;

import androidx.annotation.Keep;
import com.p125uc.webview.export.internal.interfaces.IWaStat;
import java.util.List;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
@Metadata(m57990d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0018B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0006HÆ\u0003J-\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0019"}, m57991d2 = {"Lcom/aliexpress/aer/login/tools/data/models/ProcessStateResponse;", "", "code", "", "message", IWaStat.KEY_VERIFY_RESULT, "Lcom/aliexpress/aer/login/tools/data/models/ProcessStateResponse$Result;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/aliexpress/aer/login/tools/data/models/ProcessStateResponse$Result;)V", "getCode", "()Ljava/lang/String;", "getMessage", "getResult", "()Lcom/aliexpress/aer/login/tools/data/models/ProcessStateResponse$Result;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "Result", "module-login-tools_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class ProcessStateResponse {

    @Nullable
    private final String code;

    @Nullable
    private final String message;

    @Nullable
    private final Result result;

    @Keep
    @Metadata(m57990d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001:\u0005\u0015\u0016\u0017\u0018\u0019B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u001a"}, m57991d2 = {"Lcom/aliexpress/aer/login/tools/data/models/ProcessStateResponse$Result;", "", "processId", "", "nextAction", "Lcom/aliexpress/aer/login/tools/data/models/ProcessStateResponse$Result$NextAction;", "<init>", "(Ljava/lang/String;Lcom/aliexpress/aer/login/tools/data/models/ProcessStateResponse$Result$NextAction;)V", "getProcessId", "()Ljava/lang/String;", "getNextAction", "()Lcom/aliexpress/aer/login/tools/data/models/ProcessStateResponse$Result$NextAction;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "NextAction", "ActionState", "ActionType", "Account", "LastOrder", "module-login-tools_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final /* data */ class Result {

        @Nullable
        private final NextAction nextAction;

        @Nullable
        private final String processId;

        @Keep
        @Metadata(m57990d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BM\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u000bHÆ\u0003Jb\u0010 \u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bHÆ\u0001¢\u0006\u0002\u0010!J\u0013\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010%\u001a\u00020&HÖ\u0001J\t\u0010'\u001a\u00020\u0005HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0012R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018¨\u0006("}, m57991d2 = {"Lcom/aliexpress/aer/login/tools/data/models/ProcessStateResponse$Result$Account;", "", "accountId", "", "firstName", "", "lastName", "avatarUrl", "email", "phone", "lastOrder", "Lcom/aliexpress/aer/login/tools/data/models/ProcessStateResponse$Result$LastOrder;", "<init>", "(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/aliexpress/aer/login/tools/data/models/ProcessStateResponse$Result$LastOrder;)V", "getAccountId", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getFirstName", "()Ljava/lang/String;", "getLastName", "getAvatarUrl", "getEmail", "getPhone", "getLastOrder", "()Lcom/aliexpress/aer/login/tools/data/models/ProcessStateResponse$Result$LastOrder;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/aliexpress/aer/login/tools/data/models/ProcessStateResponse$Result$LastOrder;)Lcom/aliexpress/aer/login/tools/data/models/ProcessStateResponse$Result$Account;", "equals", "", "other", "hashCode", "", "toString", "module-login-tools_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
        public static final /* data */ class Account {

            @Nullable
            private final Long accountId;

            @Nullable
            private final String avatarUrl;

            @Nullable
            private final String email;

            @Nullable
            private final String firstName;

            @Nullable
            private final String lastName;

            @Nullable
            private final LastOrder lastOrder;

            @Nullable
            private final String phone;

            public Account(@Nullable Long l11, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable LastOrder lastOrder) {
                this.accountId = l11;
                this.firstName = str;
                this.lastName = str2;
                this.avatarUrl = str3;
                this.email = str4;
                this.phone = str5;
                this.lastOrder = lastOrder;
            }

            public static /* synthetic */ Account copy$default(Account account, Long l11, String str, String str2, String str3, String str4, String str5, LastOrder lastOrder, int i11, Object obj) {
                if ((i11 & 1) != 0) {
                    l11 = account.accountId;
                }
                if ((i11 & 2) != 0) {
                    str = account.firstName;
                }
                if ((i11 & 4) != 0) {
                    str2 = account.lastName;
                }
                if ((i11 & 8) != 0) {
                    str3 = account.avatarUrl;
                }
                if ((i11 & 16) != 0) {
                    str4 = account.email;
                }
                if ((i11 & 32) != 0) {
                    str5 = account.phone;
                }
                if ((i11 & 64) != 0) {
                    lastOrder = account.lastOrder;
                }
                String str6 = str5;
                LastOrder lastOrder2 = lastOrder;
                String str7 = str4;
                String str8 = str2;
                return account.copy(l11, str, str8, str3, str7, str6, lastOrder2);
            }

            @Nullable
            /* renamed from: component1, reason: from getter */
            public final Long getAccountId() {
                return this.accountId;
            }

            @Nullable
            /* renamed from: component2, reason: from getter */
            public final String getFirstName() {
                return this.firstName;
            }

            @Nullable
            /* renamed from: component3, reason: from getter */
            public final String getLastName() {
                return this.lastName;
            }

            @Nullable
            /* renamed from: component4, reason: from getter */
            public final String getAvatarUrl() {
                return this.avatarUrl;
            }

            @Nullable
            /* renamed from: component5, reason: from getter */
            public final String getEmail() {
                return this.email;
            }

            @Nullable
            /* renamed from: component6, reason: from getter */
            public final String getPhone() {
                return this.phone;
            }

            @Nullable
            /* renamed from: component7, reason: from getter */
            public final LastOrder getLastOrder() {
                return this.lastOrder;
            }

            @NotNull
            public final Account copy(@Nullable Long accountId, @Nullable String firstName, @Nullable String lastName, @Nullable String avatarUrl, @Nullable String email, @Nullable String phone, @Nullable LastOrder lastOrder) {
                return new Account(accountId, firstName, lastName, avatarUrl, email, phone, lastOrder);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Account)) {
                    return false;
                }
                Account account = (Account) other;
                return Intrinsics.areEqual(this.accountId, account.accountId) && Intrinsics.areEqual(this.firstName, account.firstName) && Intrinsics.areEqual(this.lastName, account.lastName) && Intrinsics.areEqual(this.avatarUrl, account.avatarUrl) && Intrinsics.areEqual(this.email, account.email) && Intrinsics.areEqual(this.phone, account.phone) && Intrinsics.areEqual(this.lastOrder, account.lastOrder);
            }

            @Nullable
            public final Long getAccountId() {
                return this.accountId;
            }

            @Nullable
            public final String getAvatarUrl() {
                return this.avatarUrl;
            }

            @Nullable
            public final String getEmail() {
                return this.email;
            }

            @Nullable
            public final String getFirstName() {
                return this.firstName;
            }

            @Nullable
            public final String getLastName() {
                return this.lastName;
            }

            @Nullable
            public final LastOrder getLastOrder() {
                return this.lastOrder;
            }

            @Nullable
            public final String getPhone() {
                return this.phone;
            }

            public int hashCode() {
                Long l11 = this.accountId;
                int iHashCode = (l11 == null ? 0 : l11.hashCode()) * 31;
                String str = this.firstName;
                int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
                String str2 = this.lastName;
                int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
                String str3 = this.avatarUrl;
                int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
                String str4 = this.email;
                int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
                String str5 = this.phone;
                int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
                LastOrder lastOrder = this.lastOrder;
                return iHashCode6 + (lastOrder != null ? lastOrder.hashCode() : 0);
            }

            @NotNull
            public String toString() {
                return "Account(accountId=" + this.accountId + ", firstName=" + this.firstName + ", lastName=" + this.lastName + ", avatarUrl=" + this.avatarUrl + ", email=" + this.email + ", phone=" + this.phone + ", lastOrder=" + this.lastOrder + ")";
            }
        }

        @Keep
        @Metadata(m57990d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J?\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0019\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\f¨\u0006\u001c"}, m57991d2 = {"Lcom/aliexpress/aer/login/tools/data/models/ProcessStateResponse$Result$ActionState;", "", "phone", "", "email", "accounts", "", "Lcom/aliexpress/aer/login/tools/data/models/ProcessStateResponse$Result$Account;", "snsType", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)V", "getPhone", "()Ljava/lang/String;", "getEmail", "getAccounts", "()Ljava/util/List;", "getSnsType", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "module-login-tools_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
        public static final /* data */ class ActionState {

            @Nullable
            private final List<Account> accounts;

            @Nullable
            private final String email;

            @Nullable
            private final String phone;

            @Nullable
            private final String snsType;

            public ActionState(@Nullable String str, @Nullable String str2, @Nullable List<Account> list, @Nullable String str3) {
                this.phone = str;
                this.email = str2;
                this.accounts = list;
                this.snsType = str3;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ ActionState copy$default(ActionState actionState, String str, String str2, List list, String str3, int i11, Object obj) {
                if ((i11 & 1) != 0) {
                    str = actionState.phone;
                }
                if ((i11 & 2) != 0) {
                    str2 = actionState.email;
                }
                if ((i11 & 4) != 0) {
                    list = actionState.accounts;
                }
                if ((i11 & 8) != 0) {
                    str3 = actionState.snsType;
                }
                return actionState.copy(str, str2, list, str3);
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
            public final List<Account> component3() {
                return this.accounts;
            }

            @Nullable
            /* renamed from: component4, reason: from getter */
            public final String getSnsType() {
                return this.snsType;
            }

            @NotNull
            public final ActionState copy(@Nullable String phone, @Nullable String email, @Nullable List<Account> accounts, @Nullable String snsType) {
                return new ActionState(phone, email, accounts, snsType);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof ActionState)) {
                    return false;
                }
                ActionState actionState = (ActionState) other;
                return Intrinsics.areEqual(this.phone, actionState.phone) && Intrinsics.areEqual(this.email, actionState.email) && Intrinsics.areEqual(this.accounts, actionState.accounts) && Intrinsics.areEqual(this.snsType, actionState.snsType);
            }

            @Nullable
            public final List<Account> getAccounts() {
                return this.accounts;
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
            public final String getSnsType() {
                return this.snsType;
            }

            public int hashCode() {
                String str = this.phone;
                int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                String str2 = this.email;
                int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
                List<Account> list = this.accounts;
                int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
                String str3 = this.snsType;
                return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
            }

            @NotNull
            public String toString() {
                return "ActionState(phone=" + this.phone + ", email=" + this.email + ", accounts=" + this.accounts + ", snsType=" + this.snsType + ")";
            }
        }

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        @Keep
        @Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000f\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, m57991d2 = {"Lcom/aliexpress/aer/login/tools/data/models/ProcessStateResponse$Result$ActionType;", "", "<init>", "(Ljava/lang/String;I)V", "EMAIL_VERIFICATION", "IDENTITY_VERIFICATION_BY_PHONE", "IDENTIFY_BY_PASSWORD", "CREATE_SSO_TOKEN", "VERIFY_BY_SNS", "SNS_REGISTER", "PHONE_REGISTER", "SUGGEST_BIND", "SNS_BIND", "PHONE_BIND", "PHONE_VERIFICATION", "SUGGEST_REGISTER", "module-login-tools_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
        public static final class ActionType {
            private static final /* synthetic */ EnumEntries $ENTRIES;
            private static final /* synthetic */ ActionType[] $VALUES;
            public static final ActionType EMAIL_VERIFICATION = new ActionType("EMAIL_VERIFICATION", 0);
            public static final ActionType IDENTITY_VERIFICATION_BY_PHONE = new ActionType("IDENTITY_VERIFICATION_BY_PHONE", 1);
            public static final ActionType IDENTIFY_BY_PASSWORD = new ActionType("IDENTIFY_BY_PASSWORD", 2);
            public static final ActionType CREATE_SSO_TOKEN = new ActionType("CREATE_SSO_TOKEN", 3);
            public static final ActionType VERIFY_BY_SNS = new ActionType("VERIFY_BY_SNS", 4);
            public static final ActionType SNS_REGISTER = new ActionType("SNS_REGISTER", 5);
            public static final ActionType PHONE_REGISTER = new ActionType("PHONE_REGISTER", 6);
            public static final ActionType SUGGEST_BIND = new ActionType("SUGGEST_BIND", 7);
            public static final ActionType SNS_BIND = new ActionType("SNS_BIND", 8);
            public static final ActionType PHONE_BIND = new ActionType("PHONE_BIND", 9);
            public static final ActionType PHONE_VERIFICATION = new ActionType("PHONE_VERIFICATION", 10);
            public static final ActionType SUGGEST_REGISTER = new ActionType("SUGGEST_REGISTER", 11);

            private static final /* synthetic */ ActionType[] $values() {
                return new ActionType[]{EMAIL_VERIFICATION, IDENTITY_VERIFICATION_BY_PHONE, IDENTIFY_BY_PASSWORD, CREATE_SSO_TOKEN, VERIFY_BY_SNS, SNS_REGISTER, PHONE_REGISTER, SUGGEST_BIND, SNS_BIND, PHONE_BIND, PHONE_VERIFICATION, SUGGEST_REGISTER};
            }

            static {
                ActionType[] actionTypeArr$values = $values();
                $VALUES = actionTypeArr$values;
                $ENTRIES = EnumEntriesKt.enumEntries(actionTypeArr$values);
            }

            private ActionType(String str, int i11) {
            }

            @NotNull
            public static EnumEntries<ActionType> getEntries() {
                return $ENTRIES;
            }

            public static ActionType valueOf(String str) {
                return (ActionType) Enum.valueOf(ActionType.class, str);
            }

            public static ActionType[] values() {
                return (ActionType[]) $VALUES.clone();
            }
        }

        @Keep
        @Metadata(m57990d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005HÆ\u0003J'\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, m57991d2 = {"Lcom/aliexpress/aer/login/tools/data/models/ProcessStateResponse$Result$LastOrder;", "", "createdAt", "", "imageUrls", "", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getCreatedAt", "()Ljava/lang/String;", "getImageUrls", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "module-login-tools_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
        public static final /* data */ class LastOrder {

            @Nullable
            private final String createdAt;

            @Nullable
            private final List<String> imageUrls;

            public LastOrder(@Nullable String str, @Nullable List<String> list) {
                this.createdAt = str;
                this.imageUrls = list;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ LastOrder copy$default(LastOrder lastOrder, String str, List list, int i11, Object obj) {
                if ((i11 & 1) != 0) {
                    str = lastOrder.createdAt;
                }
                if ((i11 & 2) != 0) {
                    list = lastOrder.imageUrls;
                }
                return lastOrder.copy(str, list);
            }

            @Nullable
            /* renamed from: component1, reason: from getter */
            public final String getCreatedAt() {
                return this.createdAt;
            }

            @Nullable
            public final List<String> component2() {
                return this.imageUrls;
            }

            @NotNull
            public final LastOrder copy(@Nullable String createdAt, @Nullable List<String> imageUrls) {
                return new LastOrder(createdAt, imageUrls);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof LastOrder)) {
                    return false;
                }
                LastOrder lastOrder = (LastOrder) other;
                return Intrinsics.areEqual(this.createdAt, lastOrder.createdAt) && Intrinsics.areEqual(this.imageUrls, lastOrder.imageUrls);
            }

            @Nullable
            public final String getCreatedAt() {
                return this.createdAt;
            }

            @Nullable
            public final List<String> getImageUrls() {
                return this.imageUrls;
            }

            public int hashCode() {
                String str = this.createdAt;
                int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                List<String> list = this.imageUrls;
                return iHashCode + (list != null ? list.hashCode() : 0);
            }

            @NotNull
            public String toString() {
                return "LastOrder(createdAt=" + this.createdAt + ", imageUrls=" + this.imageUrls + ")";
            }
        }

        @Keep
        @Metadata(m57990d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000eJ\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000eJ\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\nHÆ\u0003JJ\u0010\u001b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001¢\u0006\u0002\u0010\u001cJ\u0013\u0010\u001d\u001a\u00020\u00032\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\bHÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000eR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\u0004\u0010\u000eR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006\""}, m57991d2 = {"Lcom/aliexpress/aer/login/tools/data/models/ProcessStateResponse$Result$NextAction;", "", "canRollback", "", "isFinal", "actionType", "Lcom/aliexpress/aer/login/tools/data/models/ProcessStateResponse$Result$ActionType;", "actionId", "", "actionState", "Lcom/aliexpress/aer/login/tools/data/models/ProcessStateResponse$Result$ActionState;", "<init>", "(Ljava/lang/Boolean;Ljava/lang/Boolean;Lcom/aliexpress/aer/login/tools/data/models/ProcessStateResponse$Result$ActionType;Ljava/lang/String;Lcom/aliexpress/aer/login/tools/data/models/ProcessStateResponse$Result$ActionState;)V", "getCanRollback", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getActionType", "()Lcom/aliexpress/aer/login/tools/data/models/ProcessStateResponse$Result$ActionType;", "getActionId", "()Ljava/lang/String;", "getActionState", "()Lcom/aliexpress/aer/login/tools/data/models/ProcessStateResponse$Result$ActionState;", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/Boolean;Ljava/lang/Boolean;Lcom/aliexpress/aer/login/tools/data/models/ProcessStateResponse$Result$ActionType;Ljava/lang/String;Lcom/aliexpress/aer/login/tools/data/models/ProcessStateResponse$Result$ActionState;)Lcom/aliexpress/aer/login/tools/data/models/ProcessStateResponse$Result$NextAction;", "equals", "other", "hashCode", "", "toString", "module-login-tools_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
        public static final /* data */ class NextAction {

            @Nullable
            private final String actionId;

            @Nullable
            private final ActionState actionState;

            @Nullable
            private final ActionType actionType;

            @Nullable
            private final Boolean canRollback;

            @Nullable
            private final Boolean isFinal;

            public NextAction(@Nullable Boolean bool, @Nullable Boolean bool2, @Nullable ActionType actionType, @Nullable String str, @Nullable ActionState actionState) {
                this.canRollback = bool;
                this.isFinal = bool2;
                this.actionType = actionType;
                this.actionId = str;
                this.actionState = actionState;
            }

            public static /* synthetic */ NextAction copy$default(NextAction nextAction, Boolean bool, Boolean bool2, ActionType actionType, String str, ActionState actionState, int i11, Object obj) {
                if ((i11 & 1) != 0) {
                    bool = nextAction.canRollback;
                }
                if ((i11 & 2) != 0) {
                    bool2 = nextAction.isFinal;
                }
                if ((i11 & 4) != 0) {
                    actionType = nextAction.actionType;
                }
                if ((i11 & 8) != 0) {
                    str = nextAction.actionId;
                }
                if ((i11 & 16) != 0) {
                    actionState = nextAction.actionState;
                }
                ActionState actionState2 = actionState;
                ActionType actionType2 = actionType;
                return nextAction.copy(bool, bool2, actionType2, str, actionState2);
            }

            @Nullable
            /* renamed from: component1, reason: from getter */
            public final Boolean getCanRollback() {
                return this.canRollback;
            }

            @Nullable
            /* renamed from: component2, reason: from getter */
            public final Boolean getIsFinal() {
                return this.isFinal;
            }

            @Nullable
            /* renamed from: component3, reason: from getter */
            public final ActionType getActionType() {
                return this.actionType;
            }

            @Nullable
            /* renamed from: component4, reason: from getter */
            public final String getActionId() {
                return this.actionId;
            }

            @Nullable
            /* renamed from: component5, reason: from getter */
            public final ActionState getActionState() {
                return this.actionState;
            }

            @NotNull
            public final NextAction copy(@Nullable Boolean canRollback, @Nullable Boolean isFinal, @Nullable ActionType actionType, @Nullable String actionId, @Nullable ActionState actionState) {
                return new NextAction(canRollback, isFinal, actionType, actionId, actionState);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof NextAction)) {
                    return false;
                }
                NextAction nextAction = (NextAction) other;
                return Intrinsics.areEqual(this.canRollback, nextAction.canRollback) && Intrinsics.areEqual(this.isFinal, nextAction.isFinal) && this.actionType == nextAction.actionType && Intrinsics.areEqual(this.actionId, nextAction.actionId) && Intrinsics.areEqual(this.actionState, nextAction.actionState);
            }

            @Nullable
            public final String getActionId() {
                return this.actionId;
            }

            @Nullable
            public final ActionState getActionState() {
                return this.actionState;
            }

            @Nullable
            public final ActionType getActionType() {
                return this.actionType;
            }

            @Nullable
            public final Boolean getCanRollback() {
                return this.canRollback;
            }

            public int hashCode() {
                Boolean bool = this.canRollback;
                int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
                Boolean bool2 = this.isFinal;
                int iHashCode2 = (iHashCode + (bool2 == null ? 0 : bool2.hashCode())) * 31;
                ActionType actionType = this.actionType;
                int iHashCode3 = (iHashCode2 + (actionType == null ? 0 : actionType.hashCode())) * 31;
                String str = this.actionId;
                int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
                ActionState actionState = this.actionState;
                return iHashCode4 + (actionState != null ? actionState.hashCode() : 0);
            }

            @Nullable
            public final Boolean isFinal() {
                return this.isFinal;
            }

            @NotNull
            public String toString() {
                return "NextAction(canRollback=" + this.canRollback + ", isFinal=" + this.isFinal + ", actionType=" + this.actionType + ", actionId=" + this.actionId + ", actionState=" + this.actionState + ")";
            }
        }

        public Result(@Nullable String str, @Nullable NextAction nextAction) {
            this.processId = str;
            this.nextAction = nextAction;
        }

        public static /* synthetic */ Result copy$default(Result result, String str, NextAction nextAction, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                str = result.processId;
            }
            if ((i11 & 2) != 0) {
                nextAction = result.nextAction;
            }
            return result.copy(str, nextAction);
        }

        @Nullable
        /* renamed from: component1, reason: from getter */
        public final String getProcessId() {
            return this.processId;
        }

        @Nullable
        /* renamed from: component2, reason: from getter */
        public final NextAction getNextAction() {
            return this.nextAction;
        }

        @NotNull
        public final Result copy(@Nullable String processId, @Nullable NextAction nextAction) {
            return new Result(processId, nextAction);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Result)) {
                return false;
            }
            Result result = (Result) other;
            return Intrinsics.areEqual(this.processId, result.processId) && Intrinsics.areEqual(this.nextAction, result.nextAction);
        }

        @Nullable
        public final NextAction getNextAction() {
            return this.nextAction;
        }

        @Nullable
        public final String getProcessId() {
            return this.processId;
        }

        public int hashCode() {
            String str = this.processId;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            NextAction nextAction = this.nextAction;
            return iHashCode + (nextAction != null ? nextAction.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Result(processId=" + this.processId + ", nextAction=" + this.nextAction + ")";
        }
    }

    public ProcessStateResponse(@Nullable String str, @Nullable String str2, @Nullable Result result) {
        this.code = str;
        this.message = str2;
        this.result = result;
    }

    public static /* synthetic */ ProcessStateResponse copy$default(ProcessStateResponse processStateResponse, String str, String str2, Result result, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = processStateResponse.code;
        }
        if ((i11 & 2) != 0) {
            str2 = processStateResponse.message;
        }
        if ((i11 & 4) != 0) {
            result = processStateResponse.result;
        }
        return processStateResponse.copy(str, str2, result);
    }

    @Nullable
    /* renamed from: component1, reason: from getter */
    public final String getCode() {
        return this.code;
    }

    @Nullable
    /* renamed from: component2, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    @Nullable
    /* renamed from: component3, reason: from getter */
    public final Result getResult() {
        return this.result;
    }

    @NotNull
    public final ProcessStateResponse copy(@Nullable String code, @Nullable String message, @Nullable Result result) {
        return new ProcessStateResponse(code, message, result);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProcessStateResponse)) {
            return false;
        }
        ProcessStateResponse processStateResponse = (ProcessStateResponse) other;
        return Intrinsics.areEqual(this.code, processStateResponse.code) && Intrinsics.areEqual(this.message, processStateResponse.message) && Intrinsics.areEqual(this.result, processStateResponse.result);
    }

    @Nullable
    public final String getCode() {
        return this.code;
    }

    @Nullable
    public final String getMessage() {
        return this.message;
    }

    @Nullable
    public final Result getResult() {
        return this.result;
    }

    public int hashCode() {
        String str = this.code;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.message;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Result result = this.result;
        return iHashCode2 + (result != null ? result.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ProcessStateResponse(code=" + this.code + ", message=" + this.message + ", result=" + this.result + ")";
    }
}
