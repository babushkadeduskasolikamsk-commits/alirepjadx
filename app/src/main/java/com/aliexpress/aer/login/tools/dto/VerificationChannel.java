package com.aliexpress.aer.login.tools.dto;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, m57991d2 = {"Lcom/aliexpress/aer/login/tools/dto/VerificationChannel;", "", "<init>", "(Ljava/lang/String;I)V", "EMAIL", "SMS", "CALL", "SMS_SMART_DELIVERY", "CALL_SMART_DELIVERY", "LIBVERIFY", "TELEGRAM_VERIFY", "module-login-tools_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final class VerificationChannel {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ VerificationChannel[] $VALUES;
    public static final VerificationChannel EMAIL = new VerificationChannel("EMAIL", 0);
    public static final VerificationChannel SMS = new VerificationChannel("SMS", 1);
    public static final VerificationChannel CALL = new VerificationChannel("CALL", 2);
    public static final VerificationChannel SMS_SMART_DELIVERY = new VerificationChannel("SMS_SMART_DELIVERY", 3);
    public static final VerificationChannel CALL_SMART_DELIVERY = new VerificationChannel("CALL_SMART_DELIVERY", 4);
    public static final VerificationChannel LIBVERIFY = new VerificationChannel("LIBVERIFY", 5);
    public static final VerificationChannel TELEGRAM_VERIFY = new VerificationChannel("TELEGRAM_VERIFY", 6);

    private static final /* synthetic */ VerificationChannel[] $values() {
        return new VerificationChannel[]{EMAIL, SMS, CALL, SMS_SMART_DELIVERY, CALL_SMART_DELIVERY, LIBVERIFY, TELEGRAM_VERIFY};
    }

    static {
        VerificationChannel[] verificationChannelArr$values = $values();
        $VALUES = verificationChannelArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(verificationChannelArr$values);
    }

    private VerificationChannel(String str, int i11) {
    }

    @NotNull
    public static EnumEntries<VerificationChannel> getEntries() {
        return $ENTRIES;
    }

    public static VerificationChannel valueOf(String str) {
        return (VerificationChannel) Enum.valueOf(VerificationChannel.class, str);
    }

    public static VerificationChannel[] values() {
        return (VerificationChannel[]) $VALUES.clone();
    }
}
