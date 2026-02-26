package com.aliexpress.aer.change.data.models;

import com.aliexpress.aer.login.tools.dto.VerificationChannel;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(m57990d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m57991d2 = {"Lcom/aliexpress/aer/change/data/models/ChangeEmailInitOldRequestBody;", "", "Lcom/aliexpress/aer/login/tools/dto/VerificationChannel;", "verificationChannel", "<init>", "(Lcom/aliexpress/aer/login/tools/dto/VerificationChannel;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/aliexpress/aer/login/tools/dto/VerificationChannel;", "getVerificationChannel", "()Lcom/aliexpress/aer/login/tools/dto/VerificationChannel;", "module-change_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class ChangeEmailInitOldRequestBody {

    @SerializedName("verificationChannel")
    @NotNull
    private final VerificationChannel verificationChannel;

    public ChangeEmailInitOldRequestBody(@NotNull VerificationChannel verificationChannel) {
        Intrinsics.checkNotNullParameter(verificationChannel, "verificationChannel");
        this.verificationChannel = verificationChannel;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof ChangeEmailInitOldRequestBody) && this.verificationChannel == ((ChangeEmailInitOldRequestBody) other).verificationChannel;
    }

    public int hashCode() {
        return this.verificationChannel.hashCode();
    }

    public String toString() {
        return "ChangeEmailInitOldRequestBody(verificationChannel=" + this.verificationChannel + ")";
    }
}
