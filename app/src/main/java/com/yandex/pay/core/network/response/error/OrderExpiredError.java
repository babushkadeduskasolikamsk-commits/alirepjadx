package com.yandex.pay.core.network.response.error;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.Serializable;
import org.jetbrains.annotations.NotNull;
import qa0.InterfaceC20417b;
import sa0.InterfaceC21492f;
import ta0.InterfaceC21830d;
import ua0.AbstractC22159q2;

@Metadata(m57990d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\b\u0007\u0018\u0000 \u00172\u00020\u0001:\u0002\u0012\u0017B%\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ'\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0001¢\u0006\u0004\b\u0010\u0010\u0011R \u0010\u0005\u001a\u00020\u00048\u0016X\u0097\u0004¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u0012\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0012\u0010\u0014¨\u0006\u0018"}, m57991d2 = {"Lcom/yandex/pay/core/network/response/error/OrderExpiredError;", "Lcom/yandex/pay/core/network/response/error/YPayApiErrorDetails;", "", "seen0", "", "message", "Lua0/q2;", "serializationConstructorMarker", "<init>", "(ILjava/lang/String;Lua0/q2;)V", "self", "Lta0/d;", "output", "Lsa0/f;", "serialDesc", "", "b", "(Lcom/yandex/pay/core/network/response/error/OrderExpiredError;Lta0/d;Lsa0/f;)V", "a", "Ljava/lang/String;", "()Ljava/lang/String;", "getMessage$annotations", "()V", "Companion", "core-network_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
@Serializable
/* loaded from: classes4.dex */
public final class OrderExpiredError extends YPayApiErrorDetails {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata */
    public final String message;

    @Metadata(m57990d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m57991d2 = {"Lcom/yandex/pay/core/network/response/error/OrderExpiredError$Companion;", "", "<init>", "()V", "Lqa0/b;", "Lcom/yandex/pay/core/network/response/error/OrderExpiredError;", "serializer", "()Lqa0/b;", "core-network_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
    public static final class Companion {
        public Companion() {
        }

        @NotNull
        public final InterfaceC20417b serializer() {
            return C13683a.f40784a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ OrderExpiredError(int i11, String str, AbstractC22159q2 abstractC22159q2) {
        super(null);
        if ((i11 & 1) == 0) {
            this.message = "ORDER_EXPIRED_ERROR";
        } else {
            this.message = str;
        }
    }

    /* renamed from: b */
    public static final /* synthetic */ void m48657b(OrderExpiredError self, InterfaceC21830d output, InterfaceC21492f serialDesc) {
        if (!output.mo60133u(serialDesc, 0) && Intrinsics.areEqual(self.getMessage(), "ORDER_EXPIRED_ERROR")) {
            return;
        }
        output.mo69759s(serialDesc, 0, self.getMessage());
    }

    @Override // com.yandex.pay.core.network.response.error.YPayApiErrorDetails
    /* renamed from: a, reason: from getter */
    public String getMessage() {
        return this.message;
    }
}
