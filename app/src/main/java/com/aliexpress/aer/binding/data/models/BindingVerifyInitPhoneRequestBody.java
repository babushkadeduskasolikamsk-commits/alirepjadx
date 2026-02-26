package com.aliexpress.aer.binding.data.models;

import com.aliexpress.aer.login.tools.dto.VerificationChannel;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p457od.InterfaceC19635a;

@Metadata(m57990d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0097\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0015\u001a\u0004\b\u0016\u0010\t¨\u0006\u0017"}, m57991d2 = {"Lcom/aliexpress/aer/binding/data/models/BindingVerifyInitPhoneRequestBody;", "Lod/a;", "Lcom/aliexpress/aer/login/tools/dto/VerificationChannel;", "channel", "", "mobilePhone", "<init>", "(Lcom/aliexpress/aer/login/tools/dto/VerificationChannel;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/aliexpress/aer/login/tools/dto/VerificationChannel;", "getChannel", "()Lcom/aliexpress/aer/login/tools/dto/VerificationChannel;", "Ljava/lang/String;", "getMobilePhone", "module-binding_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class BindingVerifyInitPhoneRequestBody implements InterfaceC19635a {

    @SerializedName("channel")
    @NotNull
    private final VerificationChannel channel;

    @SerializedName("mobilePhone")
    @NotNull
    private final String mobilePhone;

    public BindingVerifyInitPhoneRequestBody(@NotNull VerificationChannel channel, @NotNull String mobilePhone) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(mobilePhone, "mobilePhone");
        this.channel = channel;
        this.mobilePhone = mobilePhone;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BindingVerifyInitPhoneRequestBody)) {
            return false;
        }
        BindingVerifyInitPhoneRequestBody bindingVerifyInitPhoneRequestBody = (BindingVerifyInitPhoneRequestBody) other;
        return this.channel == bindingVerifyInitPhoneRequestBody.channel && Intrinsics.areEqual(this.mobilePhone, bindingVerifyInitPhoneRequestBody.mobilePhone);
    }

    public int hashCode() {
        return (this.channel.hashCode() * 31) + this.mobilePhone.hashCode();
    }

    public String toString() {
        return "BindingVerifyInitPhoneRequestBody(channel=" + this.channel + ", mobilePhone=" + this.mobilePhone + ")";
    }
}
