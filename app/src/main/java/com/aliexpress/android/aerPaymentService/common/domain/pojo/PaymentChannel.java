package com.aliexpress.android.aerPaymentService.common.domain.pojo;

import java.util.Locale;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m57990d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u0000 \f2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\fB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\r"}, m57991d2 = {"Lcom/aliexpress/android/aerPaymentService/common/domain/pojo/PaymentChannel;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "MMR", "REDBOX", "SBP_BOX", "ALIPAY", "Companion", "module-aer-payment-service_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final class PaymentChannel {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PaymentChannel[] $VALUES;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    @NotNull
    private final String value;
    public static final PaymentChannel MMR = new PaymentChannel("MMR", 0, "Mmr");
    public static final PaymentChannel REDBOX = new PaymentChannel("REDBOX", 1, "Redbox");
    public static final PaymentChannel SBP_BOX = new PaymentChannel("SBP_BOX", 2, "SbpBox");
    public static final PaymentChannel ALIPAY = new PaymentChannel("ALIPAY", 3, "aepay");

    @Metadata(m57990d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, m57991d2 = {"Lcom/aliexpress/android/aerPaymentService/common/domain/pojo/PaymentChannel$Companion;", "", "<init>", "()V", "parse", "Lcom/aliexpress/android/aerPaymentService/common/domain/pojo/PaymentChannel;", "paymentChannel", "", "module-aer-payment-service_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Nullable
        public final PaymentChannel parse(@Nullable String paymentChannel) {
            String lowerCase;
            if (paymentChannel != null) {
                lowerCase = paymentChannel.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            } else {
                lowerCase = null;
            }
            PaymentChannel paymentChannel2 = PaymentChannel.MMR;
            String value = paymentChannel2.getValue();
            Locale locale = Locale.ROOT;
            String lowerCase2 = value.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
            if (Intrinsics.areEqual(lowerCase, lowerCase2)) {
                return paymentChannel2;
            }
            PaymentChannel paymentChannel3 = PaymentChannel.REDBOX;
            String lowerCase3 = paymentChannel3.getValue().toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase3, "toLowerCase(...)");
            if (Intrinsics.areEqual(lowerCase, lowerCase3)) {
                return paymentChannel3;
            }
            PaymentChannel paymentChannel4 = PaymentChannel.SBP_BOX;
            String lowerCase4 = paymentChannel4.getValue().toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase4, "toLowerCase(...)");
            if (Intrinsics.areEqual(lowerCase, lowerCase4)) {
                return paymentChannel4;
            }
            PaymentChannel paymentChannel5 = PaymentChannel.ALIPAY;
            String lowerCase5 = paymentChannel5.getValue().toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase5, "toLowerCase(...)");
            if (Intrinsics.areEqual(lowerCase, lowerCase5)) {
                return paymentChannel5;
            }
            return null;
        }

        private Companion() {
        }
    }

    private static final /* synthetic */ PaymentChannel[] $values() {
        return new PaymentChannel[]{MMR, REDBOX, SBP_BOX, ALIPAY};
    }

    static {
        PaymentChannel[] paymentChannelArr$values = $values();
        $VALUES = paymentChannelArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(paymentChannelArr$values);
        INSTANCE = new Companion(null);
    }

    private PaymentChannel(String str, int i11, String str2) {
        this.value = str2;
    }

    @NotNull
    public static EnumEntries<PaymentChannel> getEntries() {
        return $ENTRIES;
    }

    public static PaymentChannel valueOf(String str) {
        return (PaymentChannel) Enum.valueOf(PaymentChannel.class, str);
    }

    public static PaymentChannel[] values() {
        return (PaymentChannel[]) $VALUES.clone();
    }

    @NotNull
    public final String getValue() {
        return this.value;
    }
}
