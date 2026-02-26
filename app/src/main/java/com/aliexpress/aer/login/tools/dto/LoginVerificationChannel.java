package com.aliexpress.aer.login.tools.dto;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, m57991d2 = {"Lcom/aliexpress/aer/login/tools/dto/LoginVerificationChannel;", "", "<init>", "(Ljava/lang/String;I)V", "SMS", "CALL", "SMS_SMART_DELIVERY", "CALL_SMART_DELIVERY", "LIBVERIFY", "TELEGRAM_VERIFY", "module-login-tools_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final class LoginVerificationChannel {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ LoginVerificationChannel[] $VALUES;
    public static final LoginVerificationChannel SMS = new LoginVerificationChannel("SMS", 0);
    public static final LoginVerificationChannel CALL = new LoginVerificationChannel("CALL", 1);
    public static final LoginVerificationChannel SMS_SMART_DELIVERY = new LoginVerificationChannel("SMS_SMART_DELIVERY", 2);
    public static final LoginVerificationChannel CALL_SMART_DELIVERY = new LoginVerificationChannel("CALL_SMART_DELIVERY", 3);
    public static final LoginVerificationChannel LIBVERIFY = new LoginVerificationChannel("LIBVERIFY", 4);
    public static final LoginVerificationChannel TELEGRAM_VERIFY = new LoginVerificationChannel("TELEGRAM_VERIFY", 5);

    private static final /* synthetic */ LoginVerificationChannel[] $values() {
        return new LoginVerificationChannel[]{SMS, CALL, SMS_SMART_DELIVERY, CALL_SMART_DELIVERY, LIBVERIFY, TELEGRAM_VERIFY};
    }

    static {
        LoginVerificationChannel[] loginVerificationChannelArr$values = $values();
        $VALUES = loginVerificationChannelArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(loginVerificationChannelArr$values);
    }

    private LoginVerificationChannel(String str, int i11) {
    }

    @NotNull
    public static EnumEntries<LoginVerificationChannel> getEntries() {
        return $ENTRIES;
    }

    public static LoginVerificationChannel valueOf(String str) {
        return (LoginVerificationChannel) Enum.valueOf(LoginVerificationChannel.class, str);
    }

    public static LoginVerificationChannel[] values() {
        return (LoginVerificationChannel[]) $VALUES.clone();
    }
}
