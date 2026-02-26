package com.p130vk.sdk.api.account.dto;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0012"}, m57991d2 = {"Lcom/vk/sdk/api/account/dto/AccountChangePasswordResponse;", "", "token", "", "secret", "(Ljava/lang/String;Ljava/lang/String;)V", "getSecret", "()Ljava/lang/String;", "getToken", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class AccountChangePasswordResponse {

    @SerializedName("secret")
    @Nullable
    private final String secret;

    @SerializedName("token")
    @NotNull
    private final String token;

    public AccountChangePasswordResponse(@NotNull String token, @Nullable String str) {
        Intrinsics.checkNotNullParameter(token, "token");
        this.token = token;
        this.secret = str;
    }

    public static /* synthetic */ AccountChangePasswordResponse copy$default(AccountChangePasswordResponse accountChangePasswordResponse, String str, String str2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = accountChangePasswordResponse.token;
        }
        if ((i11 & 2) != 0) {
            str2 = accountChangePasswordResponse.secret;
        }
        return accountChangePasswordResponse.copy(str, str2);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getToken() {
        return this.token;
    }

    @Nullable
    /* renamed from: component2, reason: from getter */
    public final String getSecret() {
        return this.secret;
    }

    @NotNull
    public final AccountChangePasswordResponse copy(@NotNull String token, @Nullable String secret) {
        Intrinsics.checkNotNullParameter(token, "token");
        return new AccountChangePasswordResponse(token, secret);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AccountChangePasswordResponse)) {
            return false;
        }
        AccountChangePasswordResponse accountChangePasswordResponse = (AccountChangePasswordResponse) other;
        return Intrinsics.areEqual(this.token, accountChangePasswordResponse.token) && Intrinsics.areEqual(this.secret, accountChangePasswordResponse.secret);
    }

    @Nullable
    public final String getSecret() {
        return this.secret;
    }

    @NotNull
    public final String getToken() {
        return this.token;
    }

    public int hashCode() {
        int iHashCode = this.token.hashCode() * 31;
        String str = this.secret;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public String toString() {
        return "AccountChangePasswordResponse(token=" + this.token + ", secret=" + this.secret + ")";
    }

    public /* synthetic */ AccountChangePasswordResponse(String str, String str2, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i11 & 2) != 0 ? null : str2);
    }
}
