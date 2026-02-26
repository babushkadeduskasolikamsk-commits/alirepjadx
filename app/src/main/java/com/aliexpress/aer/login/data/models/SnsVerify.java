package com.aliexpress.aer.login.data.models;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0080\b\u0018\u00002\u00020\u0001B1\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\fR\u001a\u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0016\u0010\fR\u001a\u0010\u0005\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0014\u001a\u0004\b\u0017\u0010\fR\u001a\u0010\u0006\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0014\u001a\u0004\b\u0018\u0010\fR\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, m57991d2 = {"Lcom/aliexpress/aer/login/data/models/SnsVerify;", "", "", "email", "snsToken", "snsPartnerId", "snsType", "Lcom/aliexpress/aer/login/data/models/Environment;", "environment", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/aliexpress/aer/login/data/models/Environment;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getEmail", "getSnsToken", "getSnsPartnerId", "getSnsType", "Lcom/aliexpress/aer/login/data/models/Environment;", "getEnvironment", "()Lcom/aliexpress/aer/login/data/models/Environment;", "module-login_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class SnsVerify {

    @SerializedName("email")
    @Nullable
    private final String email;

    @SerializedName("environment")
    @NotNull
    private final Environment environment;

    @SerializedName("snsPartnerId")
    @NotNull
    private final String snsPartnerId;

    @SerializedName("snsToken")
    @NotNull
    private final String snsToken;

    @SerializedName("snsType")
    @NotNull
    private final String snsType;

    public SnsVerify(@Nullable String str, @NotNull String snsToken, @NotNull String snsPartnerId, @NotNull String snsType, @NotNull Environment environment) {
        Intrinsics.checkNotNullParameter(snsToken, "snsToken");
        Intrinsics.checkNotNullParameter(snsPartnerId, "snsPartnerId");
        Intrinsics.checkNotNullParameter(snsType, "snsType");
        Intrinsics.checkNotNullParameter(environment, "environment");
        this.email = str;
        this.snsToken = snsToken;
        this.snsPartnerId = snsPartnerId;
        this.snsType = snsType;
        this.environment = environment;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SnsVerify)) {
            return false;
        }
        SnsVerify snsVerify = (SnsVerify) other;
        return Intrinsics.areEqual(this.email, snsVerify.email) && Intrinsics.areEqual(this.snsToken, snsVerify.snsToken) && Intrinsics.areEqual(this.snsPartnerId, snsVerify.snsPartnerId) && Intrinsics.areEqual(this.snsType, snsVerify.snsType) && Intrinsics.areEqual(this.environment, snsVerify.environment);
    }

    public int hashCode() {
        String str = this.email;
        return ((((((((str == null ? 0 : str.hashCode()) * 31) + this.snsToken.hashCode()) * 31) + this.snsPartnerId.hashCode()) * 31) + this.snsType.hashCode()) * 31) + this.environment.hashCode();
    }

    public String toString() {
        return "SnsVerify(email=" + this.email + ", snsToken=" + this.snsToken + ", snsPartnerId=" + this.snsPartnerId + ", snsType=" + this.snsType + ", environment=" + this.environment + ")";
    }
}
