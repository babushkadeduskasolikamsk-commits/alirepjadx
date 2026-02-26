package com.yandex.pay.core.network.models;

import com.yandex.pay.core.network.models.RequiredBillingFieldsDto;
import com.yandex.pay.core.network.models.RequiredShippingFieldsDto;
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
import ua0.InterfaceC22137m0;

@Metadata(m57990d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u0000 '2\u00020\u0001:\u0002\u0012'B/\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\u0012\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\"\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0012\u0010\u001d\u0012\u0004\b \u0010!\u001a\u0004\b\u001e\u0010\u001fR\"\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\"\u0010#\u0012\u0004\b&\u0010!\u001a\u0004\b$\u0010%¨\u0006("}, m57991d2 = {"Lcom/yandex/pay/core/network/models/RequiredFieldsDto;", "", "", "seen0", "Lcom/yandex/pay/core/network/models/RequiredBillingFieldsDto;", "billingFields", "Lcom/yandex/pay/core/network/models/RequiredShippingFieldsDto;", "shippingFields", "Lua0/q2;", "serializationConstructorMarker", "<init>", "(ILcom/yandex/pay/core/network/models/RequiredBillingFieldsDto;Lcom/yandex/pay/core/network/models/RequiredShippingFieldsDto;Lua0/q2;)V", "self", "Lta0/d;", "output", "Lsa0/f;", "serialDesc", "", "a", "(Lcom/yandex/pay/core/network/models/RequiredFieldsDto;Lta0/d;Lsa0/f;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/yandex/pay/core/network/models/RequiredBillingFieldsDto;", "getBillingFields", "()Lcom/yandex/pay/core/network/models/RequiredBillingFieldsDto;", "getBillingFields$annotations", "()V", "b", "Lcom/yandex/pay/core/network/models/RequiredShippingFieldsDto;", "getShippingFields", "()Lcom/yandex/pay/core/network/models/RequiredShippingFieldsDto;", "getShippingFields$annotations", "Companion", "core-network_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
@Serializable
/* loaded from: classes4.dex */
public final /* data */ class RequiredFieldsDto {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final RequiredBillingFieldsDto billingFields;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final RequiredShippingFieldsDto shippingFields;

    @Metadata(m57990d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m57991d2 = {"Lcom/yandex/pay/core/network/models/RequiredFieldsDto$Companion;", "", "<init>", "()V", "Lqa0/b;", "Lcom/yandex/pay/core/network/models/RequiredFieldsDto;", "serializer", "()Lqa0/b;", "core-network_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
    public static final class Companion {
        public Companion() {
        }

        @NotNull
        public final InterfaceC20417b serializer() {
            return C13590a.f40419a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* renamed from: com.yandex.pay.core.network.models.RequiredFieldsDto$a */
    public /* synthetic */ class C13590a implements InterfaceC22137m0 {

        /* renamed from: a */
        public static final C13590a f40419a;

        @NotNull
        private static final InterfaceC21492f descriptor;

        static {
            C13590a c13590a = new C13590a();
            f40419a = c13590a;
            C22109g2 c22109g2 = new C22109g2("com.yandex.pay.core.network.models.RequiredFieldsDto", c13590a, 2);
            c22109g2.m70506o("billing_contact", true);
            c22109g2.m70506o("shipping_contact", true);
            descriptor = c22109g2;
        }

        @Override // qa0.InterfaceC20416a
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final RequiredFieldsDto deserialize(InterfaceC21831e decoder) {
            RequiredBillingFieldsDto requiredBillingFieldsDto;
            RequiredShippingFieldsDto requiredShippingFieldsDto;
            int i11;
            Intrinsics.checkNotNullParameter(decoder, "decoder");
            InterfaceC21492f interfaceC21492f = descriptor;
            InterfaceC21829c interfaceC21829cMo60071b = decoder.mo60071b(interfaceC21492f);
            AbstractC22159q2 abstractC22159q2 = null;
            if (interfaceC21829cMo60071b.mo60364n()) {
                requiredBillingFieldsDto = (RequiredBillingFieldsDto) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 0, RequiredBillingFieldsDto.C13589a.f40416a, null);
                requiredShippingFieldsDto = (RequiredShippingFieldsDto) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 1, RequiredShippingFieldsDto.C13591a.f40423a, null);
                i11 = 3;
            } else {
                requiredBillingFieldsDto = null;
                RequiredShippingFieldsDto requiredShippingFieldsDto2 = null;
                int i12 = 0;
                boolean z11 = true;
                while (z11) {
                    int iMo60093w = interfaceC21829cMo60071b.mo60093w(interfaceC21492f);
                    if (iMo60093w == -1) {
                        z11 = false;
                    } else if (iMo60093w == 0) {
                        requiredBillingFieldsDto = (RequiredBillingFieldsDto) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 0, RequiredBillingFieldsDto.C13589a.f40416a, requiredBillingFieldsDto);
                        i12 |= 1;
                    } else {
                        if (iMo60093w != 1) {
                            throw new UnknownFieldException(iMo60093w);
                        }
                        requiredShippingFieldsDto2 = (RequiredShippingFieldsDto) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 1, RequiredShippingFieldsDto.C13591a.f40423a, requiredShippingFieldsDto2);
                        i12 |= 2;
                    }
                }
                requiredShippingFieldsDto = requiredShippingFieldsDto2;
                i11 = i12;
            }
            interfaceC21829cMo60071b.mo60072c(interfaceC21492f);
            return new RequiredFieldsDto(i11, requiredBillingFieldsDto, requiredShippingFieldsDto, abstractC22159q2);
        }

        @Override // qa0.InterfaceC20427l
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final void serialize(InterfaceC21832f encoder, RequiredFieldsDto value) {
            Intrinsics.checkNotNullParameter(encoder, "encoder");
            Intrinsics.checkNotNullParameter(value, "value");
            InterfaceC21492f interfaceC21492f = descriptor;
            InterfaceC21830d interfaceC21830dMo60114b = encoder.mo60114b(interfaceC21492f);
            RequiredFieldsDto.m48238a(value, interfaceC21830dMo60114b, interfaceC21492f);
            interfaceC21830dMo60114b.mo60221c(interfaceC21492f);
        }

        @Override // ua0.InterfaceC22137m0
        public final InterfaceC20417b[] childSerializers() {
            return new InterfaceC20417b[]{AbstractC20722a.m66310u(RequiredBillingFieldsDto.C13589a.f40416a), AbstractC20722a.m66310u(RequiredShippingFieldsDto.C13591a.f40423a)};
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

    public /* synthetic */ RequiredFieldsDto(int i11, RequiredBillingFieldsDto requiredBillingFieldsDto, RequiredShippingFieldsDto requiredShippingFieldsDto, AbstractC22159q2 abstractC22159q2) {
        if ((i11 & 1) == 0) {
            this.billingFields = null;
        } else {
            this.billingFields = requiredBillingFieldsDto;
        }
        if ((i11 & 2) == 0) {
            this.shippingFields = null;
        } else {
            this.shippingFields = requiredShippingFieldsDto;
        }
    }

    /* renamed from: a */
    public static final /* synthetic */ void m48238a(RequiredFieldsDto self, InterfaceC21830d output, InterfaceC21492f serialDesc) {
        if (output.mo60133u(serialDesc, 0) || self.billingFields != null) {
            output.mo60156D(serialDesc, 0, RequiredBillingFieldsDto.C13589a.f40416a, self.billingFields);
        }
        if (!output.mo60133u(serialDesc, 1) && self.shippingFields == null) {
            return;
        }
        output.mo60156D(serialDesc, 1, RequiredShippingFieldsDto.C13591a.f40423a, self.shippingFields);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RequiredFieldsDto)) {
            return false;
        }
        RequiredFieldsDto requiredFieldsDto = (RequiredFieldsDto) other;
        return Intrinsics.areEqual(this.billingFields, requiredFieldsDto.billingFields) && Intrinsics.areEqual(this.shippingFields, requiredFieldsDto.shippingFields);
    }

    public int hashCode() {
        RequiredBillingFieldsDto requiredBillingFieldsDto = this.billingFields;
        int iHashCode = (requiredBillingFieldsDto == null ? 0 : requiredBillingFieldsDto.hashCode()) * 31;
        RequiredShippingFieldsDto requiredShippingFieldsDto = this.shippingFields;
        return iHashCode + (requiredShippingFieldsDto != null ? requiredShippingFieldsDto.hashCode() : 0);
    }

    public String toString() {
        return "RequiredFieldsDto(billingFields=" + this.billingFields + ", shippingFields=" + this.shippingFields + ")";
    }
}
