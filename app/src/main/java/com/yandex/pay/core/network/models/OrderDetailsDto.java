package com.yandex.pay.core.network.models;

import com.yandex.pay.core.network.models.CartDto;
import com.yandex.pay.core.network.models.RequiredFieldsDto;
import com.yandex.pay.core.network.models.api.CurrencyCodeDto;
import com.yandex.pay.core.network.models.renderdetails.EncryptedToken;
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
import ua0.AbstractC22117i0;
import ua0.AbstractC22159q2;
import ua0.C22109g2;
import ua0.InterfaceC22137m0;

@Metadata(m57990d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0017\b\u0087\b\u0018\u0000 42\u00020\u0001:\u0002!4BC\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJ'\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010\u001f\u001a\u00020\u001e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001f\u0010 R \u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b!\u0010\"\u0012\u0004\b%\u0010&\u001a\u0004\b#\u0010$R \u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0016\u0010'\u0012\u0004\b*\u0010&\u001a\u0004\b(\u0010)R\"\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b+\u0010,\u0012\u0004\b/\u0010&\u001a\u0004\b-\u0010.R\"\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b0\u00101\u0012\u0004\b3\u0010&\u001a\u0004\b2\u0010\u001a¨\u00065"}, m57991d2 = {"Lcom/yandex/pay/core/network/models/OrderDetailsDto;", "", "", "seen0", "Lcom/yandex/pay/core/network/models/api/CurrencyCodeDto;", "currencyCode", "Lcom/yandex/pay/core/network/models/CartDto;", "cart", "Lcom/yandex/pay/core/network/models/RequiredFieldsDto;", "requiredFields", "Lcom/yandex/pay/core/network/models/renderdetails/EncryptedToken;", "encryptedToken", "Lua0/q2;", "serializationConstructorMarker", "<init>", "(ILcom/yandex/pay/core/network/models/api/CurrencyCodeDto;Lcom/yandex/pay/core/network/models/CartDto;Lcom/yandex/pay/core/network/models/RequiredFieldsDto;Ljava/lang/String;Lua0/q2;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "self", "Lta0/d;", "output", "Lsa0/f;", "serialDesc", "", "b", "(Lcom/yandex/pay/core/network/models/OrderDetailsDto;Lta0/d;Lsa0/f;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/yandex/pay/core/network/models/api/CurrencyCodeDto;", "getCurrencyCode", "()Lcom/yandex/pay/core/network/models/api/CurrencyCodeDto;", "getCurrencyCode$annotations", "()V", "Lcom/yandex/pay/core/network/models/CartDto;", "getCart", "()Lcom/yandex/pay/core/network/models/CartDto;", "getCart$annotations", "c", "Lcom/yandex/pay/core/network/models/RequiredFieldsDto;", "getRequiredFields", "()Lcom/yandex/pay/core/network/models/RequiredFieldsDto;", "getRequiredFields$annotations", "d", "Ljava/lang/String;", "getEncryptedToken-dqze1xA", "getEncryptedToken-dqze1xA$annotations", "Companion", "core-network_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
@Serializable
/* loaded from: classes4.dex */
public final /* data */ class OrderDetailsDto {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: e */
    public static final InterfaceC20417b[] f40377e = {AbstractC22117i0.m70533b("com.yandex.pay.core.network.models.api.CurrencyCodeDto", CurrencyCodeDto.values()), null, null, null};

    /* renamed from: a, reason: from kotlin metadata */
    public final CurrencyCodeDto currencyCode;

    /* renamed from: b, reason: from kotlin metadata */
    public final CartDto cart;

    /* renamed from: c, reason: from kotlin metadata */
    public final RequiredFieldsDto requiredFields;

    /* renamed from: d, reason: from kotlin metadata */
    public final String encryptedToken;

    @Metadata(m57990d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m57991d2 = {"Lcom/yandex/pay/core/network/models/OrderDetailsDto$Companion;", "", "<init>", "()V", "Lqa0/b;", "Lcom/yandex/pay/core/network/models/OrderDetailsDto;", "serializer", "()Lqa0/b;", "core-network_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
    public static final class Companion {
        public Companion() {
        }

        @NotNull
        public final InterfaceC20417b serializer() {
            return C13581a.f40382a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* renamed from: com.yandex.pay.core.network.models.OrderDetailsDto$a */
    public /* synthetic */ class C13581a implements InterfaceC22137m0 {

        /* renamed from: a */
        public static final C13581a f40382a;

        @NotNull
        private static final InterfaceC21492f descriptor;

        static {
            C13581a c13581a = new C13581a();
            f40382a = c13581a;
            C22109g2 c22109g2 = new C22109g2("com.yandex.pay.core.network.models.OrderDetailsDto", c13581a, 4);
            c22109g2.m70506o("currency_code", false);
            c22109g2.m70506o("cart", false);
            c22109g2.m70506o("required_fields", true);
            c22109g2.m70506o("t", true);
            descriptor = c22109g2;
        }

        @Override // qa0.InterfaceC20416a
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final OrderDetailsDto deserialize(InterfaceC21831e decoder) {
            CurrencyCodeDto currencyCodeDto;
            CartDto cartDto;
            int i11;
            RequiredFieldsDto requiredFieldsDto;
            String value;
            Intrinsics.checkNotNullParameter(decoder, "decoder");
            InterfaceC21492f interfaceC21492f = descriptor;
            InterfaceC21829c interfaceC21829cMo60071b = decoder.mo60071b(interfaceC21492f);
            InterfaceC20417b[] interfaceC20417bArr = OrderDetailsDto.f40377e;
            if (interfaceC21829cMo60071b.mo60364n()) {
                CurrencyCodeDto currencyCodeDto2 = (CurrencyCodeDto) interfaceC21829cMo60071b.mo60215u(interfaceC21492f, 0, interfaceC20417bArr[0], null);
                CartDto cartDto2 = (CartDto) interfaceC21829cMo60071b.mo60215u(interfaceC21492f, 1, CartDto.C13546a.f40237a, null);
                RequiredFieldsDto requiredFieldsDto2 = (RequiredFieldsDto) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 2, RequiredFieldsDto.C13590a.f40419a, null);
                EncryptedToken encryptedToken = (EncryptedToken) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 3, EncryptedToken.C13659a.f40688a, null);
                currencyCodeDto = currencyCodeDto2;
                cartDto = cartDto2;
                requiredFieldsDto = requiredFieldsDto2;
                value = encryptedToken != null ? encryptedToken.getValue() : null;
                i11 = 15;
            } else {
                CurrencyCodeDto currencyCodeDto3 = null;
                CartDto cartDto3 = null;
                RequiredFieldsDto requiredFieldsDto3 = null;
                String value2 = null;
                int i12 = 0;
                boolean z11 = true;
                while (z11) {
                    int iMo60093w = interfaceC21829cMo60071b.mo60093w(interfaceC21492f);
                    if (iMo60093w == -1) {
                        z11 = false;
                    } else if (iMo60093w == 0) {
                        currencyCodeDto3 = (CurrencyCodeDto) interfaceC21829cMo60071b.mo60215u(interfaceC21492f, 0, interfaceC20417bArr[0], currencyCodeDto3);
                        i12 |= 1;
                    } else if (iMo60093w == 1) {
                        cartDto3 = (CartDto) interfaceC21829cMo60071b.mo60215u(interfaceC21492f, 1, CartDto.C13546a.f40237a, cartDto3);
                        i12 |= 2;
                    } else if (iMo60093w == 2) {
                        requiredFieldsDto3 = (RequiredFieldsDto) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 2, RequiredFieldsDto.C13590a.f40419a, requiredFieldsDto3);
                        i12 |= 4;
                    } else {
                        if (iMo60093w != 3) {
                            throw new UnknownFieldException(iMo60093w);
                        }
                        EncryptedToken encryptedToken2 = (EncryptedToken) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 3, EncryptedToken.C13659a.f40688a, value2 != null ? EncryptedToken.m48556a(value2) : null);
                        value2 = encryptedToken2 != null ? encryptedToken2.getValue() : null;
                        i12 |= 8;
                    }
                }
                currencyCodeDto = currencyCodeDto3;
                cartDto = cartDto3;
                i11 = i12;
                requiredFieldsDto = requiredFieldsDto3;
                value = value2;
            }
            interfaceC21829cMo60071b.mo60072c(interfaceC21492f);
            return new OrderDetailsDto(i11, currencyCodeDto, cartDto, requiredFieldsDto, value, null, null);
        }

        @Override // qa0.InterfaceC20427l
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final void serialize(InterfaceC21832f encoder, OrderDetailsDto value) {
            Intrinsics.checkNotNullParameter(encoder, "encoder");
            Intrinsics.checkNotNullParameter(value, "value");
            InterfaceC21492f interfaceC21492f = descriptor;
            InterfaceC21830d interfaceC21830dMo60114b = encoder.mo60114b(interfaceC21492f);
            OrderDetailsDto.m48208b(value, interfaceC21830dMo60114b, interfaceC21492f);
            interfaceC21830dMo60114b.mo60221c(interfaceC21492f);
        }

        @Override // ua0.InterfaceC22137m0
        public final InterfaceC20417b[] childSerializers() {
            return new InterfaceC20417b[]{OrderDetailsDto.f40377e[0], CartDto.C13546a.f40237a, AbstractC20722a.m66310u(RequiredFieldsDto.C13590a.f40419a), AbstractC20722a.m66310u(EncryptedToken.C13659a.f40688a)};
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

    public /* synthetic */ OrderDetailsDto(int i11, CurrencyCodeDto currencyCodeDto, CartDto cartDto, RequiredFieldsDto requiredFieldsDto, String str, AbstractC22159q2 abstractC22159q2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i11, currencyCodeDto, cartDto, requiredFieldsDto, str, abstractC22159q2);
    }

    /* renamed from: b */
    public static final /* synthetic */ void m48208b(OrderDetailsDto self, InterfaceC21830d output, InterfaceC21492f serialDesc) {
        output.mo69755k(serialDesc, 0, f40377e[0], self.currencyCode);
        output.mo69755k(serialDesc, 1, CartDto.C13546a.f40237a, self.cart);
        if (output.mo60133u(serialDesc, 2) || self.requiredFields != null) {
            output.mo60156D(serialDesc, 2, RequiredFieldsDto.C13590a.f40419a, self.requiredFields);
        }
        if (!output.mo60133u(serialDesc, 3) && self.encryptedToken == null) {
            return;
        }
        EncryptedToken.C13659a c13659a = EncryptedToken.C13659a.f40688a;
        String str = self.encryptedToken;
        output.mo60156D(serialDesc, 3, c13659a, str != null ? EncryptedToken.m48556a(str) : null);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0033  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean equals(java.lang.Object r5) {
        /*
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof com.yandex.pay.core.network.models.OrderDetailsDto
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.yandex.pay.core.network.models.OrderDetailsDto r5 = (com.yandex.pay.core.network.models.OrderDetailsDto) r5
            com.yandex.pay.core.network.models.api.CurrencyCodeDto r1 = r4.currencyCode
            com.yandex.pay.core.network.models.api.CurrencyCodeDto r3 = r5.currencyCode
            if (r1 == r3) goto L13
            return r2
        L13:
            com.yandex.pay.core.network.models.CartDto r1 = r4.cart
            com.yandex.pay.core.network.models.CartDto r3 = r5.cart
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L1e
            return r2
        L1e:
            com.yandex.pay.core.network.models.RequiredFieldsDto r1 = r4.requiredFields
            com.yandex.pay.core.network.models.RequiredFieldsDto r3 = r5.requiredFields
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L29
            return r2
        L29:
            java.lang.String r1 = r4.encryptedToken
            java.lang.String r5 = r5.encryptedToken
            if (r1 != 0) goto L35
            if (r5 != 0) goto L33
            r5 = 1
            goto L3c
        L33:
            r5 = 0
            goto L3c
        L35:
            if (r5 != 0) goto L38
            goto L33
        L38:
            boolean r5 = com.yandex.pay.core.network.models.renderdetails.EncryptedToken.m48559d(r1, r5)
        L3c:
            if (r5 != 0) goto L3f
            return r2
        L3f:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.yandex.pay.core.network.models.OrderDetailsDto.equals(java.lang.Object):boolean");
    }

    public int hashCode() {
        int iHashCode = ((this.currencyCode.hashCode() * 31) + this.cart.hashCode()) * 31;
        RequiredFieldsDto requiredFieldsDto = this.requiredFields;
        int iHashCode2 = (iHashCode + (requiredFieldsDto == null ? 0 : requiredFieldsDto.hashCode())) * 31;
        String str = this.encryptedToken;
        return iHashCode2 + (str != null ? EncryptedToken.m48560e(str) : 0);
    }

    public String toString() {
        CurrencyCodeDto currencyCodeDto = this.currencyCode;
        CartDto cartDto = this.cart;
        RequiredFieldsDto requiredFieldsDto = this.requiredFields;
        String str = this.encryptedToken;
        return "OrderDetailsDto(currencyCode=" + currencyCodeDto + ", cart=" + cartDto + ", requiredFields=" + requiredFieldsDto + ", encryptedToken=" + (str == null ? "null" : EncryptedToken.m48561f(str)) + ")";
    }

    public /* synthetic */ OrderDetailsDto(int i11, CurrencyCodeDto currencyCodeDto, CartDto cartDto, RequiredFieldsDto requiredFieldsDto, String str, AbstractC22159q2 abstractC22159q2) {
        if (3 != (i11 & 3)) {
            AbstractC22084b2.m70440a(i11, 3, C13581a.f40382a.getDescriptor());
        }
        this.currencyCode = currencyCodeDto;
        this.cart = cartDto;
        if ((i11 & 4) == 0) {
            this.requiredFields = null;
        } else {
            this.requiredFields = requiredFieldsDto;
        }
        if ((i11 & 8) == 0) {
            this.encryptedToken = null;
        } else {
            this.encryptedToken = str;
        }
    }
}
