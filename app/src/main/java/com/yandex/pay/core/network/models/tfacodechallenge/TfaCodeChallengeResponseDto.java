package com.yandex.pay.core.network.models.tfacodechallenge;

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
import ua0.InterfaceC22137m0;

@Metadata(m57990d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u0000 \u001f2\u00020\u0001:\u0002\u0010\u001fB%\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ'\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR \u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0010\u0010\u001b\u0012\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001c\u0010\u0014¨\u0006 "}, m57991d2 = {"Lcom/yandex/pay/core/network/models/tfacodechallenge/TfaCodeChallengeResponseDto;", "", "", "seen0", "Lcom/yandex/pay/core/network/models/operation/OperationId;", "operationId", "Lua0/q2;", "serializationConstructorMarker", "<init>", "(ILjava/lang/String;Lua0/q2;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "self", "Lta0/d;", "output", "Lsa0/f;", "serialDesc", "", "a", "(Lcom/yandex/pay/core/network/models/tfacodechallenge/TfaCodeChallengeResponseDto;Lta0/d;Lsa0/f;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getOperationId-IAUCPcE", "getOperationId-IAUCPcE$annotations", "()V", "Companion", "core-network_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
@Serializable
/* loaded from: classes4.dex */
public final /* data */ class TfaCodeChallengeResponseDto {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String operationId;

    @Metadata(m57990d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m57991d2 = {"Lcom/yandex/pay/core/network/models/tfacodechallenge/TfaCodeChallengeResponseDto$Companion;", "", "<init>", "()V", "Lqa0/b;", "Lcom/yandex/pay/core/network/models/tfacodechallenge/TfaCodeChallengeResponseDto;", "serializer", "()Lqa0/b;", "core-network_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
    public static final class Companion {
        public Companion() {
        }

        @NotNull
        public final InterfaceC20417b serializer() {
            return C13671a.f40757a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* renamed from: com.yandex.pay.core.network.models.tfacodechallenge.TfaCodeChallengeResponseDto$a */
    public /* synthetic */ class C13671a implements InterfaceC22137m0 {

        /* renamed from: a */
        public static final C13671a f40757a;

        @NotNull
        private static final InterfaceC21492f descriptor;

        static {
            C13671a c13671a = new C13671a();
            f40757a = c13671a;
            C22109g2 c22109g2 = new C22109g2("com.yandex.pay.core.network.models.tfacodechallenge.TfaCodeChallengeResponseDto", c13671a, 1);
            c22109g2.m70506o("operation_id", false);
            descriptor = c22109g2;
        }

        @Override // qa0.InterfaceC20416a
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final TfaCodeChallengeResponseDto deserialize(InterfaceC21831e decoder) {
            String value;
            Intrinsics.checkNotNullParameter(decoder, "decoder");
            InterfaceC21492f interfaceC21492f = descriptor;
            InterfaceC21829c interfaceC21829cMo60071b = decoder.mo60071b(interfaceC21492f);
            int i11 = 1;
            AbstractC22159q2 abstractC22159q2 = null;
            byte b11 = 0;
            if (interfaceC21829cMo60071b.mo60364n()) {
                OperationId operationId = (OperationId) interfaceC21829cMo60071b.mo60215u(interfaceC21492f, 0, OperationId.C13641a.f40622a, null);
                value = operationId != null ? operationId.getValue() : null;
            } else {
                value = null;
                boolean z11 = true;
                int i12 = 0;
                while (z11) {
                    int iMo60093w = interfaceC21829cMo60071b.mo60093w(interfaceC21492f);
                    if (iMo60093w == -1) {
                        z11 = false;
                    } else {
                        if (iMo60093w != 0) {
                            throw new UnknownFieldException(iMo60093w);
                        }
                        OperationId operationId2 = (OperationId) interfaceC21829cMo60071b.mo60215u(interfaceC21492f, 0, OperationId.C13641a.f40622a, value != null ? OperationId.m48467a(value) : null);
                        value = operationId2 != null ? operationId2.getValue() : null;
                        i12 = 1;
                    }
                }
                i11 = i12;
            }
            interfaceC21829cMo60071b.mo60072c(interfaceC21492f);
            return new TfaCodeChallengeResponseDto(i11, value, abstractC22159q2, b11 == true ? 1 : 0);
        }

        @Override // qa0.InterfaceC20427l
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final void serialize(InterfaceC21832f encoder, TfaCodeChallengeResponseDto value) {
            Intrinsics.checkNotNullParameter(encoder, "encoder");
            Intrinsics.checkNotNullParameter(value, "value");
            InterfaceC21492f interfaceC21492f = descriptor;
            InterfaceC21830d interfaceC21830dMo60114b = encoder.mo60114b(interfaceC21492f);
            TfaCodeChallengeResponseDto.m48614a(value, interfaceC21830dMo60114b, interfaceC21492f);
            interfaceC21830dMo60114b.mo60221c(interfaceC21492f);
        }

        @Override // ua0.InterfaceC22137m0
        public final InterfaceC20417b[] childSerializers() {
            return new InterfaceC20417b[]{OperationId.C13641a.f40622a};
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

    public /* synthetic */ TfaCodeChallengeResponseDto(int i11, String str, AbstractC22159q2 abstractC22159q2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i11, str, abstractC22159q2);
    }

    /* renamed from: a */
    public static final /* synthetic */ void m48614a(TfaCodeChallengeResponseDto self, InterfaceC21830d output, InterfaceC21492f serialDesc) {
        output.mo69755k(serialDesc, 0, OperationId.C13641a.f40622a, OperationId.m48467a(self.operationId));
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof TfaCodeChallengeResponseDto) && OperationId.m48470d(this.operationId, ((TfaCodeChallengeResponseDto) other).operationId);
    }

    public int hashCode() {
        return OperationId.m48471e(this.operationId);
    }

    public String toString() {
        return "TfaCodeChallengeResponseDto(operationId=" + OperationId.m48472f(this.operationId) + ")";
    }

    public /* synthetic */ TfaCodeChallengeResponseDto(int i11, String str, AbstractC22159q2 abstractC22159q2) {
        if (1 != (i11 & 1)) {
            AbstractC22084b2.m70440a(i11, 1, C13671a.f40757a.getDescriptor());
        }
        this.operationId = str;
    }
}
