package com.yandex.pay.core.network.models;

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
import ua0.C22109g2;
import ua0.C22116i;
import ua0.InterfaceC22137m0;

@Metadata(m57990d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0014\b\u0087\b\u0018\u0000 '2\u00020\u0001:\u0002\u0012'B9\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\u0012\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001a\u001a\u00020\u00042\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\"\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0012\u0010\u001c\u0012\u0004\b\u001f\u0010 \u001a\u0004\b\u001d\u0010\u001eR\"\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b!\u0010\u001c\u0012\u0004\b#\u0010 \u001a\u0004\b\"\u0010\u001eR\"\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b$\u0010\u001c\u0012\u0004\b&\u0010 \u001a\u0004\b%\u0010\u001e¨\u0006("}, m57991d2 = {"Lcom/yandex/pay/core/network/models/RequiredShippingFieldsDto;", "", "", "seen0", "", "email", "name", "phone", "Lua0/q2;", "serializationConstructorMarker", "<init>", "(ILjava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Lua0/q2;)V", "self", "Lta0/d;", "output", "Lsa0/f;", "serialDesc", "", "a", "(Lcom/yandex/pay/core/network/models/RequiredShippingFieldsDto;Lta0/d;Lsa0/f;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/Boolean;", "getEmail", "()Ljava/lang/Boolean;", "getEmail$annotations", "()V", "b", "getName", "getName$annotations", "c", "getPhone", "getPhone$annotations", "Companion", "core-network_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
@Serializable
/* loaded from: classes4.dex */
public final /* data */ class RequiredShippingFieldsDto {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final Boolean email;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final Boolean name;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final Boolean phone;

    @Metadata(m57990d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m57991d2 = {"Lcom/yandex/pay/core/network/models/RequiredShippingFieldsDto$Companion;", "", "<init>", "()V", "Lqa0/b;", "Lcom/yandex/pay/core/network/models/RequiredShippingFieldsDto;", "serializer", "()Lqa0/b;", "core-network_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
    public static final class Companion {
        public Companion() {
        }

        @NotNull
        public final InterfaceC20417b serializer() {
            return C13591a.f40423a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* renamed from: com.yandex.pay.core.network.models.RequiredShippingFieldsDto$a */
    public /* synthetic */ class C13591a implements InterfaceC22137m0 {

        /* renamed from: a */
        public static final C13591a f40423a;

        @NotNull
        private static final InterfaceC21492f descriptor;

        static {
            C13591a c13591a = new C13591a();
            f40423a = c13591a;
            C22109g2 c22109g2 = new C22109g2("com.yandex.pay.core.network.models.RequiredShippingFieldsDto", c13591a, 3);
            c22109g2.m70506o("email", true);
            c22109g2.m70506o("name", true);
            c22109g2.m70506o("phone", true);
            descriptor = c22109g2;
        }

        @Override // qa0.InterfaceC20416a
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final RequiredShippingFieldsDto deserialize(InterfaceC21831e decoder) {
            int i11;
            Boolean bool;
            Boolean bool2;
            Boolean bool3;
            Intrinsics.checkNotNullParameter(decoder, "decoder");
            InterfaceC21492f interfaceC21492f = descriptor;
            InterfaceC21829c interfaceC21829cMo60071b = decoder.mo60071b(interfaceC21492f);
            Boolean bool4 = null;
            if (interfaceC21829cMo60071b.mo60364n()) {
                C22116i c22116i = C22116i.f65724a;
                Boolean bool5 = (Boolean) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 0, c22116i, null);
                Boolean bool6 = (Boolean) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 1, c22116i, null);
                bool3 = (Boolean) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 2, c22116i, null);
                bool2 = bool6;
                bool = bool5;
                i11 = 7;
            } else {
                Boolean bool7 = null;
                Boolean bool8 = null;
                int i12 = 0;
                boolean z11 = true;
                while (z11) {
                    int iMo60093w = interfaceC21829cMo60071b.mo60093w(interfaceC21492f);
                    if (iMo60093w == -1) {
                        z11 = false;
                    } else if (iMo60093w == 0) {
                        bool4 = (Boolean) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 0, C22116i.f65724a, bool4);
                        i12 |= 1;
                    } else if (iMo60093w == 1) {
                        bool7 = (Boolean) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 1, C22116i.f65724a, bool7);
                        i12 |= 2;
                    } else {
                        if (iMo60093w != 2) {
                            throw new UnknownFieldException(iMo60093w);
                        }
                        bool8 = (Boolean) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 2, C22116i.f65724a, bool8);
                        i12 |= 4;
                    }
                }
                i11 = i12;
                bool = bool4;
                bool2 = bool7;
                bool3 = bool8;
            }
            interfaceC21829cMo60071b.mo60072c(interfaceC21492f);
            return new RequiredShippingFieldsDto(i11, bool, bool2, bool3, null);
        }

        @Override // qa0.InterfaceC20427l
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final void serialize(InterfaceC21832f encoder, RequiredShippingFieldsDto value) {
            Intrinsics.checkNotNullParameter(encoder, "encoder");
            Intrinsics.checkNotNullParameter(value, "value");
            InterfaceC21492f interfaceC21492f = descriptor;
            InterfaceC21830d interfaceC21830dMo60114b = encoder.mo60114b(interfaceC21492f);
            RequiredShippingFieldsDto.m48241a(value, interfaceC21830dMo60114b, interfaceC21492f);
            interfaceC21830dMo60114b.mo60221c(interfaceC21492f);
        }

        @Override // ua0.InterfaceC22137m0
        public final InterfaceC20417b[] childSerializers() {
            C22116i c22116i = C22116i.f65724a;
            return new InterfaceC20417b[]{AbstractC20722a.m66310u(c22116i), AbstractC20722a.m66310u(c22116i), AbstractC20722a.m66310u(c22116i)};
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

    public /* synthetic */ RequiredShippingFieldsDto(int i11, Boolean bool, Boolean bool2, Boolean bool3, AbstractC22159q2 abstractC22159q2) {
        if ((i11 & 1) == 0) {
            this.email = null;
        } else {
            this.email = bool;
        }
        if ((i11 & 2) == 0) {
            this.name = null;
        } else {
            this.name = bool2;
        }
        if ((i11 & 4) == 0) {
            this.phone = null;
        } else {
            this.phone = bool3;
        }
    }

    /* renamed from: a */
    public static final /* synthetic */ void m48241a(RequiredShippingFieldsDto self, InterfaceC21830d output, InterfaceC21492f serialDesc) {
        if (output.mo60133u(serialDesc, 0) || self.email != null) {
            output.mo60156D(serialDesc, 0, C22116i.f65724a, self.email);
        }
        if (output.mo60133u(serialDesc, 1) || self.name != null) {
            output.mo60156D(serialDesc, 1, C22116i.f65724a, self.name);
        }
        if (!output.mo60133u(serialDesc, 2) && self.phone == null) {
            return;
        }
        output.mo60156D(serialDesc, 2, C22116i.f65724a, self.phone);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RequiredShippingFieldsDto)) {
            return false;
        }
        RequiredShippingFieldsDto requiredShippingFieldsDto = (RequiredShippingFieldsDto) other;
        return Intrinsics.areEqual(this.email, requiredShippingFieldsDto.email) && Intrinsics.areEqual(this.name, requiredShippingFieldsDto.name) && Intrinsics.areEqual(this.phone, requiredShippingFieldsDto.phone);
    }

    public int hashCode() {
        Boolean bool = this.email;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Boolean bool2 = this.name;
        int iHashCode2 = (iHashCode + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.phone;
        return iHashCode2 + (bool3 != null ? bool3.hashCode() : 0);
    }

    public String toString() {
        return "RequiredShippingFieldsDto(email=" + this.email + ", name=" + this.name + ", phone=" + this.phone + ")";
    }
}
