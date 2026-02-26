package com.yandex.pay.core.network.models.operation;

import com.yandex.pay.core.network.models.operation.OperationId;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.UnknownFieldException;
import org.jetbrains.annotations.NotNull;
import qa0.InterfaceC20417b;
import sa0.InterfaceC21492f;
import ta0.InterfaceC21829c;
import ta0.InterfaceC21830d;
import ta0.InterfaceC21831e;
import ta0.InterfaceC21832f;
import ua0.AbstractC22084b2;
import ua0.AbstractC22159q2;
import ua0.C22109g2;
import ua0.C22180v2;
import ua0.InterfaceC22137m0;

@Metadata(m57990d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u0000 #2\u00020\u0001:\u0002\u0012#B/\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\u0012\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR \u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0012\u0010\u001c\u0012\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001d\u0010\u0015R \u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b \u0010\u001c\u0012\u0004\b\"\u0010\u001f\u001a\u0004\b!\u0010\u0015¨\u0006$"}, m57991d2 = {"Lcom/yandex/pay/core/network/models/operation/OperationDto;", "", "", "seen0", "Lcom/yandex/pay/core/network/models/operation/OperationId;", "operationId", "", "status", "Lua0/q2;", "serializationConstructorMarker", "<init>", "(ILjava/lang/String;Ljava/lang/String;Lua0/q2;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "self", "Lta0/d;", "output", "Lsa0/f;", "serialDesc", "", "a", "(Lcom/yandex/pay/core/network/models/operation/OperationDto;Lta0/d;Lsa0/f;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getOperationId-IAUCPcE", "getOperationId-IAUCPcE$annotations", "()V", "b", "getStatus", "getStatus$annotations", "Companion", "core-network_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
@Serializable
/* loaded from: classes4.dex */
public final /* data */ class OperationDto {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String operationId;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final String status;

    @Metadata(m57990d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m57991d2 = {"Lcom/yandex/pay/core/network/models/operation/OperationDto$Companion;", "", "<init>", "()V", "Lqa0/b;", "Lcom/yandex/pay/core/network/models/operation/OperationDto;", "serializer", "()Lqa0/b;", "core-network_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
    public static final class Companion {
        public Companion() {
        }

        @NotNull
        public final InterfaceC20417b serializer() {
            return C13640a.f40620a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* renamed from: com.yandex.pay.core.network.models.operation.OperationDto$a */
    public /* synthetic */ class C13640a implements InterfaceC22137m0 {

        /* renamed from: a */
        public static final C13640a f40620a;

        @NotNull
        private static final InterfaceC21492f descriptor;

        static {
            C13640a c13640a = new C13640a();
            f40620a = c13640a;
            C22109g2 c22109g2 = new C22109g2("com.yandex.pay.core.network.models.operation.OperationDto", c13640a, 2);
            c22109g2.m70506o("operation_id", false);
            c22109g2.m70506o("status", false);
            descriptor = c22109g2;
        }

        @Override // qa0.InterfaceC20416a
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final OperationDto deserialize(InterfaceC21831e decoder) {
            String strMo60357D;
            int i11;
            String str;
            Intrinsics.checkNotNullParameter(decoder, "decoder");
            InterfaceC21492f interfaceC21492f = descriptor;
            InterfaceC21829c interfaceC21829cMo60071b = decoder.mo60071b(interfaceC21492f);
            if (interfaceC21829cMo60071b.mo60364n()) {
                OperationId operationId = (OperationId) interfaceC21829cMo60071b.mo60215u(interfaceC21492f, 0, OperationId.C13641a.f40622a, null);
                String value = operationId != null ? operationId.getValue() : null;
                strMo60357D = interfaceC21829cMo60071b.mo60357D(interfaceC21492f, 1);
                str = value;
                i11 = 3;
            } else {
                strMo60357D = null;
                String value2 = null;
                int i12 = 0;
                boolean z11 = true;
                while (z11) {
                    int iMo60093w = interfaceC21829cMo60071b.mo60093w(interfaceC21492f);
                    if (iMo60093w == -1) {
                        z11 = false;
                    } else if (iMo60093w == 0) {
                        OperationId operationId2 = (OperationId) interfaceC21829cMo60071b.mo60215u(interfaceC21492f, 0, OperationId.C13641a.f40622a, value2 != null ? OperationId.m48467a(value2) : null);
                        value2 = operationId2 != null ? operationId2.getValue() : null;
                        i12 |= 1;
                    } else {
                        if (iMo60093w != 1) {
                            throw new UnknownFieldException(iMo60093w);
                        }
                        strMo60357D = interfaceC21829cMo60071b.mo60357D(interfaceC21492f, 1);
                        i12 |= 2;
                    }
                }
                i11 = i12;
                str = value2;
            }
            String str2 = strMo60357D;
            interfaceC21829cMo60071b.mo60072c(interfaceC21492f);
            return new OperationDto(i11, str, str2, null, null);
        }

        @Override // qa0.InterfaceC20427l
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final void serialize(InterfaceC21832f encoder, OperationDto value) {
            Intrinsics.checkNotNullParameter(encoder, "encoder");
            Intrinsics.checkNotNullParameter(value, "value");
            InterfaceC21492f interfaceC21492f = descriptor;
            InterfaceC21830d interfaceC21830dMo60114b = encoder.mo60114b(interfaceC21492f);
            OperationDto.m48464a(value, interfaceC21830dMo60114b, interfaceC21492f);
            interfaceC21830dMo60114b.mo60221c(interfaceC21492f);
        }

        @Override // ua0.InterfaceC22137m0
        public final InterfaceC20417b[] childSerializers() {
            return new InterfaceC20417b[]{OperationId.C13641a.f40622a, C22180v2.f65818a};
        }

        @Override // qa0.InterfaceC20417b, qa0.InterfaceC20427l, qa0.InterfaceC20416a
        public final InterfaceC21492f getDescriptor() {
            return descriptor;
        }

        @Override // ua0.InterfaceC22137m0
        public InterfaceC20417b[] typeParametersSerializers() {
            return InterfaceC22137m0.a.m70582a(this);
        }
    }

    public /* synthetic */ OperationDto(int i11, String str, String str2, AbstractC22159q2 abstractC22159q2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i11, str, str2, abstractC22159q2);
    }

    /* renamed from: a */
    public static final /* synthetic */ void m48464a(OperationDto self, InterfaceC21830d output, InterfaceC21492f serialDesc) {
        output.mo69755k(serialDesc, 0, OperationId.C13641a.f40622a, OperationId.m48467a(self.operationId));
        output.mo69759s(serialDesc, 1, self.status);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OperationDto)) {
            return false;
        }
        OperationDto operationDto = (OperationDto) other;
        return OperationId.m48470d(this.operationId, operationDto.operationId) && Intrinsics.areEqual(this.status, operationDto.status);
    }

    public int hashCode() {
        return (OperationId.m48471e(this.operationId) * 31) + this.status.hashCode();
    }

    public String toString() {
        return "OperationDto(operationId=" + OperationId.m48472f(this.operationId) + ", status=" + this.status + ")";
    }

    public /* synthetic */ OperationDto(int i11, String str, String str2, AbstractC22159q2 abstractC22159q2) {
        if (3 != (i11 & 3)) {
            AbstractC22084b2.m70440a(i11, 3, C13640a.f40620a.getDescriptor());
        }
        this.operationId = str;
        this.status = str2;
    }
}
