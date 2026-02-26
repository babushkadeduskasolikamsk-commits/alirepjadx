package com.yandex.pay.core.network.common;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m57990d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0019\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001b¨\u0006\u001c"}, m57991d2 = {"Lcom/yandex/pay/core/network/common/Header;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "Accept", "Authorization", "Connection", "ContentType", "OAuthToken", "RequestId", "ServiceToken", "SessionId", "FormId", "UserAgent", "Platform", "PlatformSdk", "SdkVersion", "LibVersion", "AppVersion", "MerchantId", "ClientApp", "AccountUid", "PlatformVersion", "Environment", "core-network_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final class Header {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ Header[] $VALUES;

    @NotNull
    private final String value;
    public static final Header Accept = new Header("Accept", 0, "Accept");
    public static final Header Authorization = new Header("Authorization", 1, "Authorization");
    public static final Header Connection = new Header("Connection", 2, "Connection");
    public static final Header ContentType = new Header("ContentType", 3, "Content-Type");
    public static final Header OAuthToken = new Header("OAuthToken", 4, "X-Oauth-Token");
    public static final Header RequestId = new Header("RequestId", 5, "X-Request-Id");
    public static final Header ServiceToken = new Header("ServiceToken", 6, "X-Service-Token");
    public static final Header SessionId = new Header("SessionId", 7, "x-pay-session-id");
    public static final Header FormId = new Header("FormId", 8, "x-pay-form-id");
    public static final Header UserAgent = new Header("UserAgent", 9, "User-Agent");
    public static final Header Platform = new Header("Platform", 10, "x-yandex-pay-platform");
    public static final Header PlatformSdk = new Header("PlatformSdk", 11, "X-SDK-Platform");
    public static final Header SdkVersion = new Header("SdkVersion", 12, "X-SDK-Version");
    public static final Header LibVersion = new Header("LibVersion", 13, "x-yandex-pay-sdk-version");
    public static final Header AppVersion = new Header("AppVersion", 14, "x-yandex-pay-app-version");
    public static final Header MerchantId = new Header("MerchantId", 15, "X-Merchant-Id");
    public static final Header ClientApp = new Header("ClientApp", 16, "X-Client-App");
    public static final Header AccountUid = new Header("AccountUid", 17, "X-Account-UID");
    public static final Header PlatformVersion = new Header("PlatformVersion", 18, "X-Platform-Version");
    public static final Header Environment = new Header("Environment", 19, "X-Pay-Environment");

    private static final /* synthetic */ Header[] $values() {
        return new Header[]{Accept, Authorization, Connection, ContentType, OAuthToken, RequestId, ServiceToken, SessionId, FormId, UserAgent, Platform, PlatformSdk, SdkVersion, LibVersion, AppVersion, MerchantId, ClientApp, AccountUid, PlatformVersion, Environment};
    }

    static {
        Header[] headerArr$values = $values();
        $VALUES = headerArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(headerArr$values);
    }

    private Header(String str, int i11, String str2) {
        this.value = str2;
    }

    @NotNull
    public static EnumEntries<Header> getEntries() {
        return $ENTRIES;
    }

    public static Header valueOf(String str) {
        return (Header) Enum.valueOf(Header.class, str);
    }

    public static Header[] values() {
        return (Header[]) $VALUES.clone();
    }

    @NotNull
    public final String getValue() {
        return this.value;
    }
}
