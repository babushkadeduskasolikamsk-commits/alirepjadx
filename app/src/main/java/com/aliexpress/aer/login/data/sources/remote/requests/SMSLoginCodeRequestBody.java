package com.aliexpress.aer.login.data.sources.remote.requests;

import com.aliexpress.aer.login.data.models.Environment;
import com.aliexpress.aer.login.tools.dto.LoginVerificationChannel;
import com.google.gson.annotations.SerializedName;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(m57990d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\rR\u001a\u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0015\u001a\u0004\b\u0017\u0010\rR\u001a\u0010\u0005\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0015\u001a\u0004\b\u0018\u0010\rR\u001a\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001a\u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, m57991d2 = {"Lcom/aliexpress/aer/login/data/sources/remote/requests/SMSLoginCodeRequestBody;", "", "", "phone", CommonUrlParts.LOCALE, "currency", "Lcom/aliexpress/aer/login/tools/dto/LoginVerificationChannel;", "channel", "Lcom/aliexpress/aer/login/data/models/Environment;", "environment", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/aliexpress/aer/login/tools/dto/LoginVerificationChannel;Lcom/aliexpress/aer/login/data/models/Environment;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getPhone", "getLocale", "getCurrency", "Lcom/aliexpress/aer/login/tools/dto/LoginVerificationChannel;", "getChannel", "()Lcom/aliexpress/aer/login/tools/dto/LoginVerificationChannel;", "Lcom/aliexpress/aer/login/data/models/Environment;", "getEnvironment", "()Lcom/aliexpress/aer/login/data/models/Environment;", "module-login_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class SMSLoginCodeRequestBody {

    @SerializedName("channel")
    @NotNull
    private final LoginVerificationChannel channel;

    @SerializedName("currency")
    @NotNull
    private final String currency;

    @SerializedName("environment")
    @NotNull
    private final Environment environment;

    @SerializedName(CommonUrlParts.LOCALE)
    @NotNull
    private final String locale;

    @SerializedName("phone")
    @NotNull
    private final String phone;

    public SMSLoginCodeRequestBody(@NotNull String phone, @NotNull String locale, @NotNull String currency, @NotNull LoginVerificationChannel channel, @NotNull Environment environment) {
        Intrinsics.checkNotNullParameter(phone, "phone");
        Intrinsics.checkNotNullParameter(locale, "locale");
        Intrinsics.checkNotNullParameter(currency, "currency");
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(environment, "environment");
        this.phone = phone;
        this.locale = locale;
        this.currency = currency;
        this.channel = channel;
        this.environment = environment;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SMSLoginCodeRequestBody)) {
            return false;
        }
        SMSLoginCodeRequestBody sMSLoginCodeRequestBody = (SMSLoginCodeRequestBody) other;
        return Intrinsics.areEqual(this.phone, sMSLoginCodeRequestBody.phone) && Intrinsics.areEqual(this.locale, sMSLoginCodeRequestBody.locale) && Intrinsics.areEqual(this.currency, sMSLoginCodeRequestBody.currency) && this.channel == sMSLoginCodeRequestBody.channel && Intrinsics.areEqual(this.environment, sMSLoginCodeRequestBody.environment);
    }

    public int hashCode() {
        return (((((((this.phone.hashCode() * 31) + this.locale.hashCode()) * 31) + this.currency.hashCode()) * 31) + this.channel.hashCode()) * 31) + this.environment.hashCode();
    }

    public String toString() {
        return "SMSLoginCodeRequestBody(phone=" + this.phone + ", locale=" + this.locale + ", currency=" + this.currency + ", channel=" + this.channel + ", environment=" + this.environment + ")";
    }
}
