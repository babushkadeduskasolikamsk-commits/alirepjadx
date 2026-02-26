package com.yandex.pay.core.models;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m57990d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, m57991d2 = {"Lcom/yandex/pay/core/models/PaymentFlow;", "", "isOffline", "", "<init>", "(Ljava/lang/String;IZ)V", "()Z", "PAY_OFFLINE", "PAY_BOX_OFFLINE", "PAY_ONLINE", "core-models_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final class PaymentFlow {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PaymentFlow[] $VALUES;
    private final boolean isOffline;
    public static final PaymentFlow PAY_OFFLINE = new PaymentFlow("PAY_OFFLINE", 0, true);
    public static final PaymentFlow PAY_BOX_OFFLINE = new PaymentFlow("PAY_BOX_OFFLINE", 1, true);
    public static final PaymentFlow PAY_ONLINE = new PaymentFlow("PAY_ONLINE", 2, false);

    private static final /* synthetic */ PaymentFlow[] $values() {
        return new PaymentFlow[]{PAY_OFFLINE, PAY_BOX_OFFLINE, PAY_ONLINE};
    }

    static {
        PaymentFlow[] paymentFlowArr$values = $values();
        $VALUES = paymentFlowArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(paymentFlowArr$values);
    }

    private PaymentFlow(String str, int i11, boolean z11) {
        this.isOffline = z11;
    }

    @NotNull
    public static EnumEntries<PaymentFlow> getEntries() {
        return $ENTRIES;
    }

    public static PaymentFlow valueOf(String str) {
        return (PaymentFlow) Enum.valueOf(PaymentFlow.class, str);
    }

    public static PaymentFlow[] values() {
        return (PaymentFlow[]) $VALUES.clone();
    }

    /* renamed from: isOffline, reason: from getter */
    public final boolean getIsOffline() {
        return this.isOffline;
    }
}
