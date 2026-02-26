package com.yandex.pay.core.network.models.paytoken;

import com.yandex.pay.core.network.models.paytoken.AuthMethodsDto;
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
@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0087\u0081\u0002\u0018\u0000 \u00062\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0006B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0007"}, m57991d2 = {"Lcom/yandex/pay/core/network/models/paytoken/AuthMethodsDto;", "", "<init>", "(Ljava/lang/String;I)V", "PAN_ONLY", "CLOUD_TOKEN", "Companion", "core-network_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
@Serializable
/* loaded from: classes4.dex */
public final class AuthMethodsDto {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ AuthMethodsDto[] $VALUES;

    @NotNull
    private static final Lazy<InterfaceC20417b> $cachedSerializer$delegate;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;
    public static final AuthMethodsDto PAN_ONLY = new AuthMethodsDto("PAN_ONLY", 0);
    public static final AuthMethodsDto CLOUD_TOKEN = new AuthMethodsDto("CLOUD_TOKEN", 1);

    @Metadata(m57990d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m57991d2 = {"Lcom/yandex/pay/core/network/models/paytoken/AuthMethodsDto$Companion;", "", "<init>", "()V", "Lqa0/b;", "Lcom/yandex/pay/core/network/models/paytoken/AuthMethodsDto;", "serializer", "()Lqa0/b;", "core-network_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
    public static final class Companion {
        public Companion() {
        }

        /* renamed from: a */
        public final /* synthetic */ InterfaceC20417b m48486a() {
            return (InterfaceC20417b) AuthMethodsDto.$cachedSerializer$delegate.getValue();
        }

        @NotNull
        public final InterfaceC20417b serializer() {
            return m48486a();
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static final /* synthetic */ AuthMethodsDto[] $values() {
        return new AuthMethodsDto[]{PAN_ONLY, CLOUD_TOKEN};
    }

    static {
        AuthMethodsDto[] authMethodsDtoArr$values = $values();
        $VALUES = authMethodsDtoArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(authMethodsDtoArr$values);
        INSTANCE = new Companion(null);
        $cachedSerializer$delegate = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: d70.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AuthMethodsDto._init_$_anonymous_();
            }
        });
    }

    private AuthMethodsDto(String str, int i11) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ InterfaceC20417b _init_$_anonymous_() {
        return AbstractC22117i0.m70533b("com.yandex.pay.core.network.models.paytoken.AuthMethodsDto", values());
    }

    @NotNull
    public static EnumEntries<AuthMethodsDto> getEntries() {
        return $ENTRIES;
    }

    public static AuthMethodsDto valueOf(String str) {
        return (AuthMethodsDto) Enum.valueOf(AuthMethodsDto.class, str);
    }

    public static AuthMethodsDto[] values() {
        return (AuthMethodsDto[]) $VALUES.clone();
    }
}
