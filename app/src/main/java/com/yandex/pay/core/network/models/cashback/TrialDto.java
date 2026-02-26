package com.yandex.pay.core.network.models.cashback;

import androidx.paging.AbstractC2394o;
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
import ua0.C22109g2;
import ua0.C22116i;
import ua0.InterfaceC22137m0;

@Metadata(m57990d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0013\b\u0087\b\u0018\u0000 %2\u00020\u0001:\u0002\u0011%B-\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ'\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u0019\u001a\u00020\u00042\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR \u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0011\u0010\u001b\u0012\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001c\u0010\u001dR\"\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b \u0010!\u0012\u0004\b$\u0010\u001f\u001a\u0004\b\"\u0010#¨\u0006&"}, m57991d2 = {"Lcom/yandex/pay/core/network/models/cashback/TrialDto;", "", "", "seen0", "", "editable", "accepted", "Lua0/q2;", "serializationConstructorMarker", "<init>", "(IZLjava/lang/Boolean;Lua0/q2;)V", "self", "Lta0/d;", "output", "Lsa0/f;", "serialDesc", "", "a", "(Lcom/yandex/pay/core/network/models/cashback/TrialDto;Lta0/d;Lsa0/f;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "getEditable", "()Z", "getEditable$annotations", "()V", "b", "Ljava/lang/Boolean;", "getAccepted", "()Ljava/lang/Boolean;", "getAccepted$annotations", "Companion", "core-network_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
@Serializable
/* loaded from: classes4.dex */
public final /* data */ class TrialDto {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final boolean editable;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final Boolean accepted;

    @Metadata(m57990d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m57991d2 = {"Lcom/yandex/pay/core/network/models/cashback/TrialDto$Companion;", "", "<init>", "()V", "Lqa0/b;", "Lcom/yandex/pay/core/network/models/cashback/TrialDto;", "serializer", "()Lqa0/b;", "core-network_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
    public static final class Companion {
        public Companion() {
        }

        @NotNull
        public final InterfaceC20417b serializer() {
            return C13627a.f40573a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* renamed from: com.yandex.pay.core.network.models.cashback.TrialDto$a */
    public /* synthetic */ class C13627a implements InterfaceC22137m0 {

        /* renamed from: a */
        public static final C13627a f40573a;

        @NotNull
        private static final InterfaceC21492f descriptor;

        static {
            C13627a c13627a = new C13627a();
            f40573a = c13627a;
            C22109g2 c22109g2 = new C22109g2("com.yandex.pay.core.network.models.cashback.TrialDto", c13627a, 2);
            c22109g2.m70506o("editable", false);
            c22109g2.m70506o("accepted", true);
            descriptor = c22109g2;
        }

        @Override // qa0.InterfaceC20416a
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final TrialDto deserialize(InterfaceC21831e decoder) {
            boolean zMo60361f;
            Boolean bool;
            int i11;
            Intrinsics.checkNotNullParameter(decoder, "decoder");
            InterfaceC21492f interfaceC21492f = descriptor;
            InterfaceC21829c interfaceC21829cMo60071b = decoder.mo60071b(interfaceC21492f);
            AbstractC22159q2 abstractC22159q2 = null;
            if (interfaceC21829cMo60071b.mo60364n()) {
                zMo60361f = interfaceC21829cMo60071b.mo60361f(interfaceC21492f, 0);
                bool = (Boolean) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 1, C22116i.f65724a, null);
                i11 = 3;
            } else {
                Boolean bool2 = null;
                zMo60361f = false;
                int i12 = 0;
                boolean z11 = true;
                while (z11) {
                    int iMo60093w = interfaceC21829cMo60071b.mo60093w(interfaceC21492f);
                    if (iMo60093w == -1) {
                        z11 = false;
                    } else if (iMo60093w == 0) {
                        zMo60361f = interfaceC21829cMo60071b.mo60361f(interfaceC21492f, 0);
                        i12 |= 1;
                    } else {
                        if (iMo60093w != 1) {
                            throw new UnknownFieldException(iMo60093w);
                        }
                        bool2 = (Boolean) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 1, C22116i.f65724a, bool2);
                        i12 |= 2;
                    }
                }
                bool = bool2;
                i11 = i12;
            }
            interfaceC21829cMo60071b.mo60072c(interfaceC21492f);
            return new TrialDto(i11, zMo60361f, bool, abstractC22159q2);
        }

        @Override // qa0.InterfaceC20427l
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final void serialize(InterfaceC21832f encoder, TrialDto value) {
            Intrinsics.checkNotNullParameter(encoder, "encoder");
            Intrinsics.checkNotNullParameter(value, "value");
            InterfaceC21492f interfaceC21492f = descriptor;
            InterfaceC21830d interfaceC21830dMo60114b = encoder.mo60114b(interfaceC21492f);
            TrialDto.m48400a(value, interfaceC21830dMo60114b, interfaceC21492f);
            interfaceC21830dMo60114b.mo60221c(interfaceC21492f);
        }

        @Override // ua0.InterfaceC22137m0
        public final InterfaceC20417b[] childSerializers() {
            C22116i c22116i = C22116i.f65724a;
            return new InterfaceC20417b[]{c22116i, AbstractC20722a.m66310u(c22116i)};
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

    public /* synthetic */ TrialDto(int i11, boolean z11, Boolean bool, AbstractC22159q2 abstractC22159q2) {
        if (1 != (i11 & 1)) {
            AbstractC22084b2.m70440a(i11, 1, C13627a.f40573a.getDescriptor());
        }
        this.editable = z11;
        if ((i11 & 2) == 0) {
            this.accepted = null;
        } else {
            this.accepted = bool;
        }
    }

    /* renamed from: a */
    public static final /* synthetic */ void m48400a(TrialDto self, InterfaceC21830d output, InterfaceC21492f serialDesc) {
        output.mo69749C(serialDesc, 0, self.editable);
        if (!output.mo60133u(serialDesc, 1) && self.accepted == null) {
            return;
        }
        output.mo60156D(serialDesc, 1, C22116i.f65724a, self.accepted);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TrialDto)) {
            return false;
        }
        TrialDto trialDto = (TrialDto) other;
        return this.editable == trialDto.editable && Intrinsics.areEqual(this.accepted, trialDto.accepted);
    }

    public int hashCode() {
        int iM11299a = AbstractC2394o.m11299a(this.editable) * 31;
        Boolean bool = this.accepted;
        return iM11299a + (bool == null ? 0 : bool.hashCode());
    }

    public String toString() {
        return "TrialDto(editable=" + this.editable + ", accepted=" + this.accepted + ")";
    }
}
