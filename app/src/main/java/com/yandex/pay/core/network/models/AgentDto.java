package com.yandex.pay.core.network.models;

import com.yandex.pay.core.network.models.PaymentsOperatorDto;
import com.yandex.pay.core.network.models.TransferOperatorDto;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.UnknownFieldException;
import org.jetbrains.annotations.NotNull;
import qa0.InterfaceC20417b;
import ra0.AbstractC20722a;
import sa0.InterfaceC21492f;
import ta0.InterfaceC21829c;
import ta0.InterfaceC21830d;
import ta0.InterfaceC21831e;
import ta0.InterfaceC21832f;
import ua0.AbstractC22084b2;
import ua0.AbstractC22159q2;
import ua0.C22101f;
import ua0.C22109g2;
import ua0.C22178v0;
import ua0.C22180v2;
import ua0.InterfaceC22137m0;

@Metadata(m57990d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u001b\b\u0087\b\u0018\u0000 82\u00020\u0001:\u0002!8BQ\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J'\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010\u001f\u001a\u00020\u001e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001f\u0010 R \u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b!\u0010\"\u0012\u0004\b$\u0010%\u001a\u0004\b#\u0010\u001cR\"\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0017\u0010&\u0012\u0004\b(\u0010%\u001a\u0004\b'\u0010\u001aR\"\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b)\u0010*\u0012\u0004\b-\u0010%\u001a\u0004\b+\u0010,R\"\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b.\u0010/\u0012\u0004\b2\u0010%\u001a\u0004\b0\u00101R(\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b3\u00104\u0012\u0004\b7\u0010%\u001a\u0004\b5\u00106¨\u00069"}, m57991d2 = {"Lcom/yandex/pay/core/network/models/AgentDto;", "", "", "seen0", "agentType", "", "operation", "Lcom/yandex/pay/core/network/models/TransferOperatorDto;", "transferOperator", "Lcom/yandex/pay/core/network/models/PaymentsOperatorDto;", "paymentsOperator", "", "phones", "Lua0/q2;", "serializationConstructorMarker", "<init>", "(IILjava/lang/String;Lcom/yandex/pay/core/network/models/TransferOperatorDto;Lcom/yandex/pay/core/network/models/PaymentsOperatorDto;Ljava/util/List;Lua0/q2;)V", "self", "Lta0/d;", "output", "Lsa0/f;", "serialDesc", "", "b", "(Lcom/yandex/pay/core/network/models/AgentDto;Lta0/d;Lsa0/f;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "getAgentType", "getAgentType$annotations", "()V", "Ljava/lang/String;", "getOperation", "getOperation$annotations", "c", "Lcom/yandex/pay/core/network/models/TransferOperatorDto;", "getTransferOperator", "()Lcom/yandex/pay/core/network/models/TransferOperatorDto;", "getTransferOperator$annotations", "d", "Lcom/yandex/pay/core/network/models/PaymentsOperatorDto;", "getPaymentsOperator", "()Lcom/yandex/pay/core/network/models/PaymentsOperatorDto;", "getPaymentsOperator$annotations", "e", "Ljava/util/List;", "getPhones", "()Ljava/util/List;", "getPhones$annotations", "Companion", "core-network_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
@Serializable
/* loaded from: classes4.dex */
public final /* data */ class AgentDto {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: f */
    public static final InterfaceC20417b[] f40197f = {null, null, null, null, new C22101f(C22180v2.f65818a)};

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final int agentType;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final String operation;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final TransferOperatorDto transferOperator;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final PaymentsOperatorDto paymentsOperator;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final List phones;

    @Metadata(m57990d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m57991d2 = {"Lcom/yandex/pay/core/network/models/AgentDto$Companion;", "", "<init>", "()V", "Lqa0/b;", "Lcom/yandex/pay/core/network/models/AgentDto;", "serializer", "()Lqa0/b;", "core-network_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
    public static final class Companion {
        public Companion() {
        }

        @NotNull
        public final InterfaceC20417b serializer() {
            return C13538a.f40203a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* renamed from: com.yandex.pay.core.network.models.AgentDto$a */
    public /* synthetic */ class C13538a implements InterfaceC22137m0 {

        /* renamed from: a */
        public static final C13538a f40203a;

        @NotNull
        private static final InterfaceC21492f descriptor;

        static {
            C13538a c13538a = new C13538a();
            f40203a = c13538a;
            C22109g2 c22109g2 = new C22109g2("com.yandex.pay.core.network.models.AgentDto", c13538a, 5);
            c22109g2.m70506o("agent_type", false);
            c22109g2.m70506o("operation", true);
            c22109g2.m70506o("transfer_operator", true);
            c22109g2.m70506o("payments_operator", true);
            c22109g2.m70506o("phones", true);
            descriptor = c22109g2;
        }

        @Override // qa0.InterfaceC20416a
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final AgentDto deserialize(InterfaceC21831e decoder) {
            int iMo60356C;
            int i11;
            String str;
            TransferOperatorDto transferOperatorDto;
            PaymentsOperatorDto paymentsOperatorDto;
            List list;
            Intrinsics.checkNotNullParameter(decoder, "decoder");
            InterfaceC21492f interfaceC21492f = descriptor;
            InterfaceC21829c interfaceC21829cMo60071b = decoder.mo60071b(interfaceC21492f);
            InterfaceC20417b[] interfaceC20417bArr = AgentDto.f40197f;
            if (interfaceC21829cMo60071b.mo60364n()) {
                iMo60356C = interfaceC21829cMo60071b.mo60356C(interfaceC21492f, 0);
                String str2 = (String) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 1, C22180v2.f65818a, null);
                TransferOperatorDto transferOperatorDto2 = (TransferOperatorDto) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 2, TransferOperatorDto.C13599a.f40467a, null);
                PaymentsOperatorDto paymentsOperatorDto2 = (PaymentsOperatorDto) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 3, PaymentsOperatorDto.C13585a.f40397a, null);
                list = (List) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 4, interfaceC20417bArr[4], null);
                paymentsOperatorDto = paymentsOperatorDto2;
                transferOperatorDto = transferOperatorDto2;
                str = str2;
                i11 = 31;
            } else {
                String str3 = null;
                TransferOperatorDto transferOperatorDto3 = null;
                PaymentsOperatorDto paymentsOperatorDto3 = null;
                List list2 = null;
                iMo60356C = 0;
                int i12 = 0;
                boolean z11 = true;
                while (z11) {
                    int iMo60093w = interfaceC21829cMo60071b.mo60093w(interfaceC21492f);
                    if (iMo60093w == -1) {
                        z11 = false;
                    } else if (iMo60093w == 0) {
                        iMo60356C = interfaceC21829cMo60071b.mo60356C(interfaceC21492f, 0);
                        i12 |= 1;
                    } else if (iMo60093w == 1) {
                        str3 = (String) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 1, C22180v2.f65818a, str3);
                        i12 |= 2;
                    } else if (iMo60093w == 2) {
                        transferOperatorDto3 = (TransferOperatorDto) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 2, TransferOperatorDto.C13599a.f40467a, transferOperatorDto3);
                        i12 |= 4;
                    } else if (iMo60093w == 3) {
                        paymentsOperatorDto3 = (PaymentsOperatorDto) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 3, PaymentsOperatorDto.C13585a.f40397a, paymentsOperatorDto3);
                        i12 |= 8;
                    } else {
                        if (iMo60093w != 4) {
                            throw new UnknownFieldException(iMo60093w);
                        }
                        list2 = (List) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 4, interfaceC20417bArr[4], list2);
                        i12 |= 16;
                    }
                }
                i11 = i12;
                str = str3;
                transferOperatorDto = transferOperatorDto3;
                paymentsOperatorDto = paymentsOperatorDto3;
                list = list2;
            }
            int i13 = iMo60356C;
            interfaceC21829cMo60071b.mo60072c(interfaceC21492f);
            return new AgentDto(i11, i13, str, transferOperatorDto, paymentsOperatorDto, list, null);
        }

        @Override // qa0.InterfaceC20427l
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final void serialize(InterfaceC21832f encoder, AgentDto value) {
            Intrinsics.checkNotNullParameter(encoder, "encoder");
            Intrinsics.checkNotNullParameter(value, "value");
            InterfaceC21492f interfaceC21492f = descriptor;
            InterfaceC21830d interfaceC21830dMo60114b = encoder.mo60114b(interfaceC21492f);
            AgentDto.m48060b(value, interfaceC21830dMo60114b, interfaceC21492f);
            interfaceC21830dMo60114b.mo60221c(interfaceC21492f);
        }

        @Override // ua0.InterfaceC22137m0
        public final InterfaceC20417b[] childSerializers() {
            return new InterfaceC20417b[]{C22178v0.f65814a, AbstractC20722a.m66310u(C22180v2.f65818a), AbstractC20722a.m66310u(TransferOperatorDto.C13599a.f40467a), AbstractC20722a.m66310u(PaymentsOperatorDto.C13585a.f40397a), AbstractC20722a.m66310u(AgentDto.f40197f[4])};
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

    public /* synthetic */ AgentDto(int i11, int i12, String str, TransferOperatorDto transferOperatorDto, PaymentsOperatorDto paymentsOperatorDto, List list, AbstractC22159q2 abstractC22159q2) {
        if (1 != (i11 & 1)) {
            AbstractC22084b2.m70440a(i11, 1, C13538a.f40203a.getDescriptor());
        }
        this.agentType = i12;
        if ((i11 & 2) == 0) {
            this.operation = null;
        } else {
            this.operation = str;
        }
        if ((i11 & 4) == 0) {
            this.transferOperator = null;
        } else {
            this.transferOperator = transferOperatorDto;
        }
        if ((i11 & 8) == 0) {
            this.paymentsOperator = null;
        } else {
            this.paymentsOperator = paymentsOperatorDto;
        }
        if ((i11 & 16) == 0) {
            this.phones = null;
        } else {
            this.phones = list;
        }
    }

    /* renamed from: b */
    public static final /* synthetic */ void m48060b(AgentDto self, InterfaceC21830d output, InterfaceC21492f serialDesc) {
        InterfaceC20417b[] interfaceC20417bArr = f40197f;
        output.mo69757m(serialDesc, 0, self.agentType);
        if (output.mo60133u(serialDesc, 1) || self.operation != null) {
            output.mo60156D(serialDesc, 1, C22180v2.f65818a, self.operation);
        }
        if (output.mo60133u(serialDesc, 2) || self.transferOperator != null) {
            output.mo60156D(serialDesc, 2, TransferOperatorDto.C13599a.f40467a, self.transferOperator);
        }
        if (output.mo60133u(serialDesc, 3) || self.paymentsOperator != null) {
            output.mo60156D(serialDesc, 3, PaymentsOperatorDto.C13585a.f40397a, self.paymentsOperator);
        }
        if (!output.mo60133u(serialDesc, 4) && self.phones == null) {
            return;
        }
        output.mo60156D(serialDesc, 4, interfaceC20417bArr[4], self.phones);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AgentDto)) {
            return false;
        }
        AgentDto agentDto = (AgentDto) other;
        return this.agentType == agentDto.agentType && Intrinsics.areEqual(this.operation, agentDto.operation) && Intrinsics.areEqual(this.transferOperator, agentDto.transferOperator) && Intrinsics.areEqual(this.paymentsOperator, agentDto.paymentsOperator) && Intrinsics.areEqual(this.phones, agentDto.phones);
    }

    public int hashCode() {
        int i11 = this.agentType * 31;
        String str = this.operation;
        int iHashCode = (i11 + (str == null ? 0 : str.hashCode())) * 31;
        TransferOperatorDto transferOperatorDto = this.transferOperator;
        int iHashCode2 = (iHashCode + (transferOperatorDto == null ? 0 : transferOperatorDto.hashCode())) * 31;
        PaymentsOperatorDto paymentsOperatorDto = this.paymentsOperator;
        int iHashCode3 = (iHashCode2 + (paymentsOperatorDto == null ? 0 : paymentsOperatorDto.hashCode())) * 31;
        List list = this.phones;
        return iHashCode3 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        return "AgentDto(agentType=" + this.agentType + ", operation=" + this.operation + ", transferOperator=" + this.transferOperator + ", paymentsOperator=" + this.paymentsOperator + ", phones=" + this.phones + ")";
    }
}
