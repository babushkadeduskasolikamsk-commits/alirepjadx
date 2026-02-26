package com.aliexpress.aer.login.data.models;

import androidx.annotation.Keep;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
@Metadata(m57990d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\nHÆ\u0003JO\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\"HÖ\u0001J\t\u0010#\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006$"}, m57991d2 = {"Lcom/aliexpress/aer/login/data/models/LoginByEmailRequestBody;", "", "login", "", "email", "password", "loginType", CommonUrlParts.LOCALE, "currency", "environment", "Lcom/aliexpress/aer/login/data/models/Environment;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/aliexpress/aer/login/data/models/Environment;)V", "getLogin", "()Ljava/lang/String;", "getEmail", "getPassword", "getLoginType", "getLocale", "getCurrency", "getEnvironment", "()Lcom/aliexpress/aer/login/data/models/Environment;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", "toString", "module-login_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class LoginByEmailRequestBody {

    @NotNull
    private final String currency;

    @NotNull
    private final String email;

    @NotNull
    private final Environment environment;

    @NotNull
    private final String locale;

    @NotNull
    private final String login;

    @NotNull
    private final String loginType;

    @NotNull
    private final String password;

    public LoginByEmailRequestBody(@NotNull String login, @NotNull String email, @NotNull String password, @NotNull String loginType, @NotNull String locale, @NotNull String currency, @NotNull Environment environment) {
        Intrinsics.checkNotNullParameter(login, "login");
        Intrinsics.checkNotNullParameter(email, "email");
        Intrinsics.checkNotNullParameter(password, "password");
        Intrinsics.checkNotNullParameter(loginType, "loginType");
        Intrinsics.checkNotNullParameter(locale, "locale");
        Intrinsics.checkNotNullParameter(currency, "currency");
        Intrinsics.checkNotNullParameter(environment, "environment");
        this.login = login;
        this.email = email;
        this.password = password;
        this.loginType = loginType;
        this.locale = locale;
        this.currency = currency;
        this.environment = environment;
    }

    public static /* synthetic */ LoginByEmailRequestBody copy$default(LoginByEmailRequestBody loginByEmailRequestBody, String str, String str2, String str3, String str4, String str5, String str6, Environment environment, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = loginByEmailRequestBody.login;
        }
        if ((i11 & 2) != 0) {
            str2 = loginByEmailRequestBody.email;
        }
        if ((i11 & 4) != 0) {
            str3 = loginByEmailRequestBody.password;
        }
        if ((i11 & 8) != 0) {
            str4 = loginByEmailRequestBody.loginType;
        }
        if ((i11 & 16) != 0) {
            str5 = loginByEmailRequestBody.locale;
        }
        if ((i11 & 32) != 0) {
            str6 = loginByEmailRequestBody.currency;
        }
        if ((i11 & 64) != 0) {
            environment = loginByEmailRequestBody.environment;
        }
        String str7 = str6;
        Environment environment2 = environment;
        String str8 = str5;
        String str9 = str3;
        return loginByEmailRequestBody.copy(str, str2, str9, str4, str8, str7, environment2);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getLogin() {
        return this.login;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getEmail() {
        return this.email;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getPassword() {
        return this.password;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final String getLoginType() {
        return this.loginType;
    }

    @NotNull
    /* renamed from: component5, reason: from getter */
    public final String getLocale() {
        return this.locale;
    }

    @NotNull
    /* renamed from: component6, reason: from getter */
    public final String getCurrency() {
        return this.currency;
    }

    @NotNull
    /* renamed from: component7, reason: from getter */
    public final Environment getEnvironment() {
        return this.environment;
    }

    @NotNull
    public final LoginByEmailRequestBody copy(@NotNull String login, @NotNull String email, @NotNull String password, @NotNull String loginType, @NotNull String locale, @NotNull String currency, @NotNull Environment environment) {
        Intrinsics.checkNotNullParameter(login, "login");
        Intrinsics.checkNotNullParameter(email, "email");
        Intrinsics.checkNotNullParameter(password, "password");
        Intrinsics.checkNotNullParameter(loginType, "loginType");
        Intrinsics.checkNotNullParameter(locale, "locale");
        Intrinsics.checkNotNullParameter(currency, "currency");
        Intrinsics.checkNotNullParameter(environment, "environment");
        return new LoginByEmailRequestBody(login, email, password, loginType, locale, currency, environment);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LoginByEmailRequestBody)) {
            return false;
        }
        LoginByEmailRequestBody loginByEmailRequestBody = (LoginByEmailRequestBody) other;
        return Intrinsics.areEqual(this.login, loginByEmailRequestBody.login) && Intrinsics.areEqual(this.email, loginByEmailRequestBody.email) && Intrinsics.areEqual(this.password, loginByEmailRequestBody.password) && Intrinsics.areEqual(this.loginType, loginByEmailRequestBody.loginType) && Intrinsics.areEqual(this.locale, loginByEmailRequestBody.locale) && Intrinsics.areEqual(this.currency, loginByEmailRequestBody.currency) && Intrinsics.areEqual(this.environment, loginByEmailRequestBody.environment);
    }

    @NotNull
    public final String getCurrency() {
        return this.currency;
    }

    @NotNull
    public final String getEmail() {
        return this.email;
    }

    @NotNull
    public final Environment getEnvironment() {
        return this.environment;
    }

    @NotNull
    public final String getLocale() {
        return this.locale;
    }

    @NotNull
    public final String getLogin() {
        return this.login;
    }

    @NotNull
    public final String getLoginType() {
        return this.loginType;
    }

    @NotNull
    public final String getPassword() {
        return this.password;
    }

    public int hashCode() {
        return (((((((((((this.login.hashCode() * 31) + this.email.hashCode()) * 31) + this.password.hashCode()) * 31) + this.loginType.hashCode()) * 31) + this.locale.hashCode()) * 31) + this.currency.hashCode()) * 31) + this.environment.hashCode();
    }

    @NotNull
    public String toString() {
        return "LoginByEmailRequestBody(login=" + this.login + ", email=" + this.email + ", password=" + this.password + ", loginType=" + this.loginType + ", locale=" + this.locale + ", currency=" + this.currency + ", environment=" + this.environment + ")";
    }

    public /* synthetic */ LoginByEmailRequestBody(String str, String str2, String str3, String str4, String str5, String str6, Environment environment, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, (i11 & 8) != 0 ? "EMAIL" : str4, str5, str6, environment);
    }
}
