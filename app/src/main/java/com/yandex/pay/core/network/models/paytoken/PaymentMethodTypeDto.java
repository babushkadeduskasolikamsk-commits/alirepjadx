package com.yandex.pay.core.network.models.paytoken;

import com.yandex.pay.core.network.models.paytoken.PaymentMethodTypeDto;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.Serializable;
import org.jetbrains.annotations.NotNull;
import qa0.InterfaceC20417b;
import ua0.AbstractC22117i0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0087\u0081\u0002\u0018\u0000 \u00052\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004¨\u0006\u0006"}, m57991d2 = {"Lcom/yandex/pay/core/network/models/paytoken/PaymentMethodTypeDto;", "", "<init>", "(Ljava/lang/String;I)V", "CARD", "Companion", "core-network_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
@Serializable
/* loaded from: classes4.dex */
public final class PaymentMethodTypeDto {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PaymentMethodTypeDto[] $VALUES;

    @NotNull
    private static final Lazy<InterfaceC20417b> $cachedSerializer$delegate;
    public static final PaymentMethodTypeDto CARD = new PaymentMethodTypeDto("CARD", 0);

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    @Metadata(m57990d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m57991d2 = {"Lcom/yandex/pay/core/network/models/paytoken/PaymentMethodTypeDto$Companion;", "", "<init>", "()V", "Lqa0/b;", "Lcom/yandex/pay/core/network/models/paytoken/PaymentMethodTypeDto;", "serializer", "()Lqa0/b;", "core-network_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
    public static final class Companion {
        public Companion() {
        }

        /* renamed from: a */
        public final /* synthetic */ InterfaceC20417b m48511a() {
            return (InterfaceC20417b) PaymentMethodTypeDto.$cachedSerializer$delegate.getValue();
        }

        @NotNull
        public final InterfaceC20417b serializer() {
            return m48511a();
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static final /* synthetic */ PaymentMethodTypeDto[] $values() {
        return new PaymentMethodTypeDto[]{CARD};
    }

    static {
        PaymentMethodTypeDto[] paymentMethodTypeDtoArr$values = $values();
        $VALUES = paymentMethodTypeDtoArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(paymentMethodTypeDtoArr$values);
        INSTANCE = new Companion(null);
        $cachedSerializer$delegate = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: d70.c
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PaymentMethodTypeDto._init_$_anonymous_();
            }
        });
    }

    private PaymentMethodTypeDto(String str, int i11) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ InterfaceC20417b _init_$_anonymous_() {
        return AbstractC22117i0.m70533b("com.yandex.pay.core.network.models.paytoken.PaymentMethodTypeDto", values());
    }

    @NotNull
    public static EnumEntries<PaymentMethodTypeDto> getEntries() {
        return $ENTRIES;
    }

    public static PaymentMethodTypeDto valueOf(String str) {
        return (PaymentMethodTypeDto) Enum.valueOf(PaymentMethodTypeDto.class, str);
    }

    public static PaymentMethodTypeDto[] values() {
        return (PaymentMethodTypeDto[]) $VALUES.clone();
    }
}
