package com.yandex.pay.core.network.models.paytoken;

import com.yandex.pay.core.network.models.paytoken.CardNetworkDto;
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
@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0010\b\u0087\u0081\u0002\u0018\u0000 \u00102\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0010B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0011"}, m57991d2 = {"Lcom/yandex/pay/core/network/models/paytoken/CardNetworkDto;", "", "<init>", "(Ljava/lang/String;I)V", "AMEX", "DISCOVER", "JCB", "MASTERCARD", "VISA", "MIR", "UNIONPAY", "UZCARD", "MAESTRO", "VISAELECTRON", "HUMOCARD", "UNKNOWN", "Companion", "core-network_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
@Serializable
/* loaded from: classes4.dex */
public final class CardNetworkDto {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ CardNetworkDto[] $VALUES;

    @NotNull
    private static final Lazy<InterfaceC20417b> $cachedSerializer$delegate;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;
    public static final CardNetworkDto AMEX = new CardNetworkDto("AMEX", 0);
    public static final CardNetworkDto DISCOVER = new CardNetworkDto("DISCOVER", 1);
    public static final CardNetworkDto JCB = new CardNetworkDto("JCB", 2);
    public static final CardNetworkDto MASTERCARD = new CardNetworkDto("MASTERCARD", 3);
    public static final CardNetworkDto VISA = new CardNetworkDto("VISA", 4);
    public static final CardNetworkDto MIR = new CardNetworkDto("MIR", 5);
    public static final CardNetworkDto UNIONPAY = new CardNetworkDto("UNIONPAY", 6);
    public static final CardNetworkDto UZCARD = new CardNetworkDto("UZCARD", 7);
    public static final CardNetworkDto MAESTRO = new CardNetworkDto("MAESTRO", 8);
    public static final CardNetworkDto VISAELECTRON = new CardNetworkDto("VISAELECTRON", 9);
    public static final CardNetworkDto HUMOCARD = new CardNetworkDto("HUMOCARD", 10);
    public static final CardNetworkDto UNKNOWN = new CardNetworkDto("UNKNOWN", 11);

    @Metadata(m57990d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m57991d2 = {"Lcom/yandex/pay/core/network/models/paytoken/CardNetworkDto$Companion;", "", "<init>", "()V", "Lqa0/b;", "Lcom/yandex/pay/core/network/models/paytoken/CardNetworkDto;", "serializer", "()Lqa0/b;", "core-network_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
    public static final class Companion {
        public Companion() {
        }

        /* renamed from: a */
        public final /* synthetic */ InterfaceC20417b m48488a() {
            return (InterfaceC20417b) CardNetworkDto.$cachedSerializer$delegate.getValue();
        }

        @NotNull
        public final InterfaceC20417b serializer() {
            return m48488a();
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static final /* synthetic */ CardNetworkDto[] $values() {
        return new CardNetworkDto[]{AMEX, DISCOVER, JCB, MASTERCARD, VISA, MIR, UNIONPAY, UZCARD, MAESTRO, VISAELECTRON, HUMOCARD, UNKNOWN};
    }

    static {
        CardNetworkDto[] cardNetworkDtoArr$values = $values();
        $VALUES = cardNetworkDtoArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(cardNetworkDtoArr$values);
        INSTANCE = new Companion(null);
        $cachedSerializer$delegate = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: d70.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CardNetworkDto._init_$_anonymous_();
            }
        });
    }

    private CardNetworkDto(String str, int i11) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ InterfaceC20417b _init_$_anonymous_() {
        return AbstractC22117i0.m70533b("com.yandex.pay.core.network.models.paytoken.CardNetworkDto", values());
    }

    @NotNull
    public static EnumEntries<CardNetworkDto> getEntries() {
        return $ENTRIES;
    }

    public static CardNetworkDto valueOf(String str) {
        return (CardNetworkDto) Enum.valueOf(CardNetworkDto.class, str);
    }

    public static CardNetworkDto[] values() {
        return (CardNetworkDto[]) $VALUES.clone();
    }
}
