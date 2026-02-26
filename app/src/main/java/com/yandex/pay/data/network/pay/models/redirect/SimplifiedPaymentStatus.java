package com.yandex.pay.data.network.pay.models.redirect;

import com.yandex.pay.data.network.pay.models.redirect.SimplifiedPaymentStatus;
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
@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0081\u0081\u0002\u0018\u0000 \u00072\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0007B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\b"}, m57991d2 = {"Lcom/yandex/pay/data/network/pay/models/redirect/SimplifiedPaymentStatus;", "", "<init>", "(Ljava/lang/String;I)V", "PENDING", "SUCCESS", "FAILED", "Companion", "pay_prodRelease"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
@Serializable
/* loaded from: classes4.dex */
public final class SimplifiedPaymentStatus {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ SimplifiedPaymentStatus[] $VALUES;

    @NotNull
    private static final Lazy<InterfaceC20417b> $cachedSerializer$delegate;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;
    public static final SimplifiedPaymentStatus PENDING = new SimplifiedPaymentStatus("PENDING", 0);
    public static final SimplifiedPaymentStatus SUCCESS = new SimplifiedPaymentStatus("SUCCESS", 1);
    public static final SimplifiedPaymentStatus FAILED = new SimplifiedPaymentStatus("FAILED", 2);

    @Metadata(m57990d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m57991d2 = {"Lcom/yandex/pay/data/network/pay/models/redirect/SimplifiedPaymentStatus$Companion;", "", "<init>", "()V", "Lqa0/b;", "Lcom/yandex/pay/data/network/pay/models/redirect/SimplifiedPaymentStatus;", "serializer", "()Lqa0/b;", "pay_prodRelease"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
    public static final class Companion {
        public Companion() {
        }

        /* renamed from: a */
        public final /* synthetic */ InterfaceC20417b m48835a() {
            return (InterfaceC20417b) SimplifiedPaymentStatus.$cachedSerializer$delegate.getValue();
        }

        @NotNull
        public final InterfaceC20417b serializer() {
            return m48835a();
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static final /* synthetic */ SimplifiedPaymentStatus[] $values() {
        return new SimplifiedPaymentStatus[]{PENDING, SUCCESS, FAILED};
    }

    static {
        SimplifiedPaymentStatus[] simplifiedPaymentStatusArr$values = $values();
        $VALUES = simplifiedPaymentStatusArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(simplifiedPaymentStatusArr$values);
        INSTANCE = new Companion(null);
        $cachedSerializer$delegate = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: c80.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SimplifiedPaymentStatus._init_$_anonymous_();
            }
        });
    }

    private SimplifiedPaymentStatus(String str, int i11) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ InterfaceC20417b _init_$_anonymous_() {
        return AbstractC22117i0.m70533b("com.yandex.pay.data.network.pay.models.redirect.SimplifiedPaymentStatus", values());
    }

    @NotNull
    public static EnumEntries<SimplifiedPaymentStatus> getEntries() {
        return $ENTRIES;
    }

    public static SimplifiedPaymentStatus valueOf(String str) {
        return (SimplifiedPaymentStatus) Enum.valueOf(SimplifiedPaymentStatus.class, str);
    }

    public static SimplifiedPaymentStatus[] values() {
        return (SimplifiedPaymentStatus[]) $VALUES.clone();
    }
}
