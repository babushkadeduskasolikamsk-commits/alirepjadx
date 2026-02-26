package com.yandex.pay.core.network.models;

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
import ua0.AbstractC22159q2;
import ua0.C22101f;
import ua0.C22109g2;
import ua0.C22180v2;
import ua0.InterfaceC22137m0;

@Metadata(m57990d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0087\b\u0018\u0000 -2\u00020\u0001:\u0002\u001e-BI\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ'\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\"\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u0012\u0004\b!\u0010\"\u001a\u0004\b \u0010\u0017R\"\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0014\u0010\u001f\u0012\u0004\b$\u0010\"\u001a\u0004\b#\u0010\u0017R\"\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b%\u0010\u001f\u0012\u0004\b'\u0010\"\u001a\u0004\b&\u0010\u0017R(\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b(\u0010)\u0012\u0004\b,\u0010\"\u001a\u0004\b*\u0010+¨\u0006."}, m57991d2 = {"Lcom/yandex/pay/core/network/models/TransferOperatorDto;", "", "", "seen0", "", "inn", "name", "address", "", "phones", "Lua0/q2;", "serializationConstructorMarker", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lua0/q2;)V", "self", "Lta0/d;", "output", "Lsa0/f;", "serialDesc", "", "b", "(Lcom/yandex/pay/core/network/models/TransferOperatorDto;Lta0/d;Lsa0/f;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getInn", "getInn$annotations", "()V", "getName", "getName$annotations", "c", "getAddress", "getAddress$annotations", "d", "Ljava/util/List;", "getPhones", "()Ljava/util/List;", "getPhones$annotations", "Companion", "core-network_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
@Serializable
/* loaded from: classes4.dex */
public final /* data */ class TransferOperatorDto {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: e */
    public static final InterfaceC20417b[] f40462e = {null, null, null, new C22101f(C22180v2.f65818a)};

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String inn;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final String name;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final String address;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final List phones;

    @Metadata(m57990d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m57991d2 = {"Lcom/yandex/pay/core/network/models/TransferOperatorDto$Companion;", "", "<init>", "()V", "Lqa0/b;", "Lcom/yandex/pay/core/network/models/TransferOperatorDto;", "serializer", "()Lqa0/b;", "core-network_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
    public static final class Companion {
        public Companion() {
        }

        @NotNull
        public final InterfaceC20417b serializer() {
            return C13599a.f40467a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* renamed from: com.yandex.pay.core.network.models.TransferOperatorDto$a */
    public /* synthetic */ class C13599a implements InterfaceC22137m0 {

        /* renamed from: a */
        public static final C13599a f40467a;

        @NotNull
        private static final InterfaceC21492f descriptor;

        static {
            C13599a c13599a = new C13599a();
            f40467a = c13599a;
            C22109g2 c22109g2 = new C22109g2("com.yandex.pay.core.network.models.TransferOperatorDto", c13599a, 4);
            c22109g2.m70506o("inn", true);
            c22109g2.m70506o("name", true);
            c22109g2.m70506o("address", true);
            c22109g2.m70506o("phones", true);
            descriptor = c22109g2;
        }

        @Override // qa0.InterfaceC20416a
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final TransferOperatorDto deserialize(InterfaceC21831e decoder) {
            int i11;
            String str;
            String str2;
            String str3;
            List list;
            Intrinsics.checkNotNullParameter(decoder, "decoder");
            InterfaceC21492f interfaceC21492f = descriptor;
            InterfaceC21829c interfaceC21829cMo60071b = decoder.mo60071b(interfaceC21492f);
            InterfaceC20417b[] interfaceC20417bArr = TransferOperatorDto.f40462e;
            String str4 = null;
            if (interfaceC21829cMo60071b.mo60364n()) {
                C22180v2 c22180v2 = C22180v2.f65818a;
                String str5 = (String) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 0, c22180v2, null);
                String str6 = (String) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 1, c22180v2, null);
                String str7 = (String) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 2, c22180v2, null);
                list = (List) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 3, interfaceC20417bArr[3], null);
                str3 = str7;
                str2 = str6;
                str = str5;
                i11 = 15;
            } else {
                String str8 = null;
                String str9 = null;
                List list2 = null;
                int i12 = 0;
                boolean z11 = true;
                while (z11) {
                    int iMo60093w = interfaceC21829cMo60071b.mo60093w(interfaceC21492f);
                    if (iMo60093w == -1) {
                        z11 = false;
                    } else if (iMo60093w == 0) {
                        str4 = (String) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 0, C22180v2.f65818a, str4);
                        i12 |= 1;
                    } else if (iMo60093w == 1) {
                        str8 = (String) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 1, C22180v2.f65818a, str8);
                        i12 |= 2;
                    } else if (iMo60093w == 2) {
                        str9 = (String) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 2, C22180v2.f65818a, str9);
                        i12 |= 4;
                    } else {
                        if (iMo60093w != 3) {
                            throw new UnknownFieldException(iMo60093w);
                        }
                        list2 = (List) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 3, interfaceC20417bArr[3], list2);
                        i12 |= 8;
                    }
                }
                i11 = i12;
                str = str4;
                str2 = str8;
                str3 = str9;
                list = list2;
            }
            interfaceC21829cMo60071b.mo60072c(interfaceC21492f);
            return new TransferOperatorDto(i11, str, str2, str3, list, null);
        }

        @Override // qa0.InterfaceC20427l
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final void serialize(InterfaceC21832f encoder, TransferOperatorDto value) {
            Intrinsics.checkNotNullParameter(encoder, "encoder");
            Intrinsics.checkNotNullParameter(value, "value");
            InterfaceC21492f interfaceC21492f = descriptor;
            InterfaceC21830d interfaceC21830dMo60114b = encoder.mo60114b(interfaceC21492f);
            TransferOperatorDto.m48268b(value, interfaceC21830dMo60114b, interfaceC21492f);
            interfaceC21830dMo60114b.mo60221c(interfaceC21492f);
        }

        @Override // ua0.InterfaceC22137m0
        public final InterfaceC20417b[] childSerializers() {
            InterfaceC20417b[] interfaceC20417bArr = TransferOperatorDto.f40462e;
            C22180v2 c22180v2 = C22180v2.f65818a;
            return new InterfaceC20417b[]{AbstractC20722a.m66310u(c22180v2), AbstractC20722a.m66310u(c22180v2), AbstractC20722a.m66310u(c22180v2), AbstractC20722a.m66310u(interfaceC20417bArr[3])};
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

    public /* synthetic */ TransferOperatorDto(int i11, String str, String str2, String str3, List list, AbstractC22159q2 abstractC22159q2) {
        if ((i11 & 1) == 0) {
            this.inn = null;
        } else {
            this.inn = str;
        }
        if ((i11 & 2) == 0) {
            this.name = null;
        } else {
            this.name = str2;
        }
        if ((i11 & 4) == 0) {
            this.address = null;
        } else {
            this.address = str3;
        }
        if ((i11 & 8) == 0) {
            this.phones = null;
        } else {
            this.phones = list;
        }
    }

    /* renamed from: b */
    public static final /* synthetic */ void m48268b(TransferOperatorDto self, InterfaceC21830d output, InterfaceC21492f serialDesc) {
        InterfaceC20417b[] interfaceC20417bArr = f40462e;
        if (output.mo60133u(serialDesc, 0) || self.inn != null) {
            output.mo60156D(serialDesc, 0, C22180v2.f65818a, self.inn);
        }
        if (output.mo60133u(serialDesc, 1) || self.name != null) {
            output.mo60156D(serialDesc, 1, C22180v2.f65818a, self.name);
        }
        if (output.mo60133u(serialDesc, 2) || self.address != null) {
            output.mo60156D(serialDesc, 2, C22180v2.f65818a, self.address);
        }
        if (!output.mo60133u(serialDesc, 3) && self.phones == null) {
            return;
        }
        output.mo60156D(serialDesc, 3, interfaceC20417bArr[3], self.phones);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TransferOperatorDto)) {
            return false;
        }
        TransferOperatorDto transferOperatorDto = (TransferOperatorDto) other;
        return Intrinsics.areEqual(this.inn, transferOperatorDto.inn) && Intrinsics.areEqual(this.name, transferOperatorDto.name) && Intrinsics.areEqual(this.address, transferOperatorDto.address) && Intrinsics.areEqual(this.phones, transferOperatorDto.phones);
    }

    public int hashCode() {
        String str = this.inn;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.name;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.address;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        List list = this.phones;
        return iHashCode3 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        return "TransferOperatorDto(inn=" + this.inn + ", name=" + this.name + ", address=" + this.address + ", phones=" + this.phones + ")";
    }
}
