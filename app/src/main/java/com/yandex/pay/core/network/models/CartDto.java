package com.yandex.pay.core.network.models;

import com.p125uc.webview.export.cyclone.StatAction;
import com.yandex.pay.core.network.models.CartItemDto;
import com.yandex.pay.core.network.models.CartTotalDto;
import com.yandex.pay.core.network.models.CouponDto;
import com.yandex.pay.core.network.models.DiscountDto;
import com.yandex.pay.core.network.models.MeasurementsDto;
import com.yandex.pay.core.network.models.renderdetails.CartId;
import com.yandex.pay.core.network.models.renderdetails.ExternalId;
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
import ua0.InterfaceC22137m0;

@Metadata(m57990d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b \b\u0087\b\u0018\u0000 D2\u00020\u0001:\u0002(DBs\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u0004\u0012\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u0004\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0015\u0010\u0016J'\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001aH\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010 \u001a\u00020\u001fHÖ\u0001¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\"\u0010#J\u001a\u0010&\u001a\u00020%2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b&\u0010'R&\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b(\u0010)\u0012\u0004\b,\u0010-\u001a\u0004\b*\u0010+R\"\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001d\u0010.\u0012\u0004\b1\u0010-\u001a\u0004\b/\u00100R\"\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b2\u00103\u0012\u0004\b5\u0010-\u001a\u0004\b4\u0010!R\"\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b6\u00103\u0012\u0004\b8\u0010-\u001a\u0004\b7\u0010!R(\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b9\u0010)\u0012\u0004\b;\u0010-\u001a\u0004\b:\u0010+R(\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b<\u0010)\u0012\u0004\b>\u0010-\u001a\u0004\b=\u0010+R\"\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b?\u0010@\u0012\u0004\bC\u0010-\u001a\u0004\bA\u0010B¨\u0006E"}, m57991d2 = {"Lcom/yandex/pay/core/network/models/CartDto;", "", "", "seen0", "", "Lcom/yandex/pay/core/network/models/CartItemDto;", "items", "Lcom/yandex/pay/core/network/models/CartTotalDto;", StatAction.KEY_TOTAL, "Lcom/yandex/pay/core/network/models/renderdetails/CartId;", "cartId", "Lcom/yandex/pay/core/network/models/renderdetails/ExternalId;", "externalId", "Lcom/yandex/pay/core/network/models/CouponDto;", "coupons", "Lcom/yandex/pay/core/network/models/DiscountDto;", "discounts", "Lcom/yandex/pay/core/network/models/MeasurementsDto;", "measurements", "Lua0/q2;", "serializationConstructorMarker", "<init>", "(ILjava/util/List;Lcom/yandex/pay/core/network/models/CartTotalDto;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lcom/yandex/pay/core/network/models/MeasurementsDto;Lua0/q2;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "self", "Lta0/d;", "output", "Lsa0/f;", "serialDesc", "", "b", "(Lcom/yandex/pay/core/network/models/CartDto;Lta0/d;Lsa0/f;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/List;", "getItems", "()Ljava/util/List;", "getItems$annotations", "()V", "Lcom/yandex/pay/core/network/models/CartTotalDto;", "getTotal", "()Lcom/yandex/pay/core/network/models/CartTotalDto;", "getTotal$annotations", "c", "Ljava/lang/String;", "getCartId-MhWRopk", "getCartId-MhWRopk$annotations", "d", "getExternalId-lBl6u6E", "getExternalId-lBl6u6E$annotations", "e", "getCoupons", "getCoupons$annotations", "f", "getDiscounts", "getDiscounts$annotations", "g", "Lcom/yandex/pay/core/network/models/MeasurementsDto;", "getMeasurements", "()Lcom/yandex/pay/core/network/models/MeasurementsDto;", "getMeasurements$annotations", "Companion", "core-network_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
@Serializable
/* loaded from: classes4.dex */
public final /* data */ class CartDto {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: h */
    public static final InterfaceC20417b[] f40229h = {new C22101f(CartItemDto.C13547a.f40249a), null, null, null, new C22101f(CouponDto.C13558a.f40289a), new C22101f(DiscountDto.C13561a.f40305a), null};

    /* renamed from: a, reason: from kotlin metadata */
    public final List items;

    /* renamed from: b, reason: from kotlin metadata */
    public final CartTotalDto total;

    /* renamed from: c, reason: from kotlin metadata */
    public final String cartId;

    /* renamed from: d, reason: from kotlin metadata */
    public final String externalId;

    /* renamed from: e, reason: from kotlin metadata */
    public final List coupons;

    /* renamed from: f, reason: from kotlin metadata */
    public final List discounts;

    /* renamed from: g, reason: from kotlin metadata */
    public final MeasurementsDto measurements;

    @Metadata(m57990d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m57991d2 = {"Lcom/yandex/pay/core/network/models/CartDto$Companion;", "", "<init>", "()V", "Lqa0/b;", "Lcom/yandex/pay/core/network/models/CartDto;", "serializer", "()Lqa0/b;", "core-network_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
    public static final class Companion {
        public Companion() {
        }

        @NotNull
        public final InterfaceC20417b serializer() {
            return C13546a.f40237a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* renamed from: com.yandex.pay.core.network.models.CartDto$a */
    public /* synthetic */ class C13546a implements InterfaceC22137m0 {

        /* renamed from: a */
        public static final C13546a f40237a;

        @NotNull
        private static final InterfaceC21492f descriptor;

        static {
            C13546a c13546a = new C13546a();
            f40237a = c13546a;
            C22109g2 c22109g2 = new C22109g2("com.yandex.pay.core.network.models.CartDto", c13546a, 7);
            c22109g2.m70506o("items", false);
            c22109g2.m70506o(StatAction.KEY_TOTAL, true);
            c22109g2.m70506o("cart_id", true);
            c22109g2.m70506o("external_id", true);
            c22109g2.m70506o("coupons", true);
            c22109g2.m70506o("discounts", true);
            c22109g2.m70506o("measurements", true);
            descriptor = c22109g2;
        }

        @Override // qa0.InterfaceC20416a
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CartDto deserialize(InterfaceC21831e decoder) {
            List list;
            CartTotalDto cartTotalDto;
            List list2;
            List list3;
            MeasurementsDto measurementsDto;
            String str;
            String str2;
            int i11;
            Intrinsics.checkNotNullParameter(decoder, "decoder");
            InterfaceC21492f interfaceC21492f = descriptor;
            InterfaceC21829c interfaceC21829cMo60071b = decoder.mo60071b(interfaceC21492f);
            InterfaceC20417b[] interfaceC20417bArr = CartDto.f40229h;
            int i12 = 6;
            List list4 = null;
            if (interfaceC21829cMo60071b.mo60364n()) {
                List list5 = (List) interfaceC21829cMo60071b.mo60215u(interfaceC21492f, 0, interfaceC20417bArr[0], null);
                CartTotalDto cartTotalDto2 = (CartTotalDto) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 1, CartTotalDto.C13548a.f40253a, null);
                CartId cartId = (CartId) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 2, CartId.C13658a.f40686a, null);
                String value = cartId != null ? cartId.getValue() : null;
                ExternalId externalId = (ExternalId) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 3, ExternalId.C13660a.f40690a, null);
                String value2 = externalId != null ? externalId.getValue() : null;
                List list6 = (List) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 4, interfaceC20417bArr[4], null);
                list = (List) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 5, interfaceC20417bArr[5], null);
                list3 = list5;
                measurementsDto = (MeasurementsDto) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 6, MeasurementsDto.C13574a.f40353a, null);
                str = value2;
                str2 = value;
                list2 = list6;
                cartTotalDto = cartTotalDto2;
                i11 = 127;
            } else {
                List list7 = null;
                CartTotalDto cartTotalDto3 = null;
                List list8 = null;
                MeasurementsDto measurementsDto2 = null;
                String value3 = null;
                String value4 = null;
                int i13 = 0;
                char c11 = 0;
                boolean z11 = true;
                while (z11) {
                    int iMo60093w = interfaceC21829cMo60071b.mo60093w(interfaceC21492f);
                    switch (iMo60093w) {
                        case -1:
                            i12 = 6;
                            c11 = 0;
                            z11 = false;
                            continue;
                        case 0:
                            list8 = (List) interfaceC21829cMo60071b.mo60215u(interfaceC21492f, 0, interfaceC20417bArr[c11], list8);
                            i13 |= 1;
                            i12 = 6;
                            c11 = 0;
                            continue;
                        case 1:
                            cartTotalDto3 = (CartTotalDto) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 1, CartTotalDto.C13548a.f40253a, cartTotalDto3);
                            i13 |= 2;
                            i12 = 6;
                            break;
                        case 2:
                            CartId cartId2 = (CartId) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 2, CartId.C13658a.f40686a, value4 != null ? CartId.m48547a(value4) : null);
                            value4 = cartId2 != null ? cartId2.getValue() : null;
                            i13 |= 4;
                            break;
                        case 3:
                            ExternalId externalId2 = (ExternalId) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 3, ExternalId.C13660a.f40690a, value3 != null ? ExternalId.m48565a(value3) : null);
                            value3 = externalId2 != null ? externalId2.getValue() : null;
                            i13 |= 8;
                            break;
                        case 4:
                            list4 = (List) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 4, interfaceC20417bArr[4], list4);
                            i13 |= 16;
                            break;
                        case 5:
                            list7 = (List) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 5, interfaceC20417bArr[5], list7);
                            i13 |= 32;
                            break;
                        case 6:
                            measurementsDto2 = (MeasurementsDto) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, i12, MeasurementsDto.C13574a.f40353a, measurementsDto2);
                            i13 |= 64;
                            break;
                        default:
                            throw new UnknownFieldException(iMo60093w);
                    }
                }
                list = list7;
                cartTotalDto = cartTotalDto3;
                list2 = list4;
                list3 = list8;
                measurementsDto = measurementsDto2;
                str = value3;
                str2 = value4;
                i11 = i13;
            }
            interfaceC21829cMo60071b.mo60072c(interfaceC21492f);
            return new CartDto(i11, list3, cartTotalDto, str2, str, list2, list, measurementsDto, null, null);
        }

        @Override // qa0.InterfaceC20427l
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final void serialize(InterfaceC21832f encoder, CartDto value) {
            Intrinsics.checkNotNullParameter(encoder, "encoder");
            Intrinsics.checkNotNullParameter(value, "value");
            InterfaceC21492f interfaceC21492f = descriptor;
            InterfaceC21830d interfaceC21830dMo60114b = encoder.mo60114b(interfaceC21492f);
            CartDto.m48085b(value, interfaceC21830dMo60114b, interfaceC21492f);
            interfaceC21830dMo60114b.mo60221c(interfaceC21492f);
        }

        @Override // ua0.InterfaceC22137m0
        public final InterfaceC20417b[] childSerializers() {
            InterfaceC20417b[] interfaceC20417bArr = CartDto.f40229h;
            return new InterfaceC20417b[]{interfaceC20417bArr[0], AbstractC20722a.m66310u(CartTotalDto.C13548a.f40253a), AbstractC20722a.m66310u(CartId.C13658a.f40686a), AbstractC20722a.m66310u(ExternalId.C13660a.f40690a), AbstractC20722a.m66310u(interfaceC20417bArr[4]), AbstractC20722a.m66310u(interfaceC20417bArr[5]), AbstractC20722a.m66310u(MeasurementsDto.C13574a.f40353a)};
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

    public /* synthetic */ CartDto(int i11, List list, CartTotalDto cartTotalDto, String str, String str2, List list2, List list3, MeasurementsDto measurementsDto, AbstractC22159q2 abstractC22159q2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i11, list, cartTotalDto, str, str2, list2, list3, measurementsDto, abstractC22159q2);
    }

    /* renamed from: b */
    public static final /* synthetic */ void m48085b(CartDto self, InterfaceC21830d output, InterfaceC21492f serialDesc) {
        InterfaceC20417b[] interfaceC20417bArr = f40229h;
        output.mo69755k(serialDesc, 0, interfaceC20417bArr[0], self.items);
        if (output.mo60133u(serialDesc, 1) || self.total != null) {
            output.mo60156D(serialDesc, 1, CartTotalDto.C13548a.f40253a, self.total);
        }
        if (output.mo60133u(serialDesc, 2) || self.cartId != null) {
            CartId.C13658a c13658a = CartId.C13658a.f40686a;
            String str = self.cartId;
            output.mo60156D(serialDesc, 2, c13658a, str != null ? CartId.m48547a(str) : null);
        }
        if (output.mo60133u(serialDesc, 3) || self.externalId != null) {
            ExternalId.C13660a c13660a = ExternalId.C13660a.f40690a;
            String str2 = self.externalId;
            output.mo60156D(serialDesc, 3, c13660a, str2 != null ? ExternalId.m48565a(str2) : null);
        }
        if (output.mo60133u(serialDesc, 4) || self.coupons != null) {
            output.mo60156D(serialDesc, 4, interfaceC20417bArr[4], self.coupons);
        }
        if (output.mo60133u(serialDesc, 5) || self.discounts != null) {
            output.mo60156D(serialDesc, 5, interfaceC20417bArr[5], self.discounts);
        }
        if (!output.mo60133u(serialDesc, 6) && self.measurements == null) {
            return;
        }
        output.mo60156D(serialDesc, 6, MeasurementsDto.C13574a.f40353a, self.measurements);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0042  */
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
            boolean r1 = r5 instanceof com.yandex.pay.core.network.models.CartDto
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.yandex.pay.core.network.models.CartDto r5 = (com.yandex.pay.core.network.models.CartDto) r5
            java.util.List r1 = r4.items
            java.util.List r3 = r5.items
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            com.yandex.pay.core.network.models.CartTotalDto r1 = r4.total
            com.yandex.pay.core.network.models.CartTotalDto r3 = r5.total
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            java.lang.String r1 = r4.cartId
            java.lang.String r3 = r5.cartId
            if (r1 != 0) goto L2e
            if (r3 != 0) goto L2c
            r1 = 1
            goto L35
        L2c:
            r1 = 0
            goto L35
        L2e:
            if (r3 != 0) goto L31
            goto L2c
        L31:
            boolean r1 = com.yandex.pay.core.network.models.renderdetails.CartId.m48550d(r1, r3)
        L35:
            if (r1 != 0) goto L38
            return r2
        L38:
            java.lang.String r1 = r4.externalId
            java.lang.String r3 = r5.externalId
            if (r1 != 0) goto L44
            if (r3 != 0) goto L42
            r1 = 1
            goto L4b
        L42:
            r1 = 0
            goto L4b
        L44:
            if (r3 != 0) goto L47
            goto L42
        L47:
            boolean r1 = com.yandex.pay.core.network.models.renderdetails.ExternalId.m48568d(r1, r3)
        L4b:
            if (r1 != 0) goto L4e
            return r2
        L4e:
            java.util.List r1 = r4.coupons
            java.util.List r3 = r5.coupons
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L59
            return r2
        L59:
            java.util.List r1 = r4.discounts
            java.util.List r3 = r5.discounts
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L64
            return r2
        L64:
            com.yandex.pay.core.network.models.MeasurementsDto r1 = r4.measurements
            com.yandex.pay.core.network.models.MeasurementsDto r5 = r5.measurements
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r5)
            if (r5 != 0) goto L6f
            return r2
        L6f:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.yandex.pay.core.network.models.CartDto.equals(java.lang.Object):boolean");
    }

    public int hashCode() {
        int iHashCode = this.items.hashCode() * 31;
        CartTotalDto cartTotalDto = this.total;
        int iHashCode2 = (iHashCode + (cartTotalDto == null ? 0 : cartTotalDto.hashCode())) * 31;
        String str = this.cartId;
        int iM48551e = (iHashCode2 + (str == null ? 0 : CartId.m48551e(str))) * 31;
        String str2 = this.externalId;
        int iM48569e = (iM48551e + (str2 == null ? 0 : ExternalId.m48569e(str2))) * 31;
        List list = this.coupons;
        int iHashCode3 = (iM48569e + (list == null ? 0 : list.hashCode())) * 31;
        List list2 = this.discounts;
        int iHashCode4 = (iHashCode3 + (list2 == null ? 0 : list2.hashCode())) * 31;
        MeasurementsDto measurementsDto = this.measurements;
        return iHashCode4 + (measurementsDto != null ? measurementsDto.hashCode() : 0);
    }

    public String toString() {
        List list = this.items;
        CartTotalDto cartTotalDto = this.total;
        String str = this.cartId;
        String strM48552f = str == null ? "null" : CartId.m48552f(str);
        String str2 = this.externalId;
        return "CartDto(items=" + list + ", total=" + cartTotalDto + ", cartId=" + strM48552f + ", externalId=" + (str2 != null ? ExternalId.m48570f(str2) : "null") + ", coupons=" + this.coupons + ", discounts=" + this.discounts + ", measurements=" + this.measurements + ")";
    }

    public /* synthetic */ CartDto(int i11, List list, CartTotalDto cartTotalDto, String str, String str2, List list2, List list3, MeasurementsDto measurementsDto, AbstractC22159q2 abstractC22159q2) {
        if (1 != (i11 & 1)) {
            AbstractC22084b2.m70440a(i11, 1, C13546a.f40237a.getDescriptor());
        }
        this.items = list;
        if ((i11 & 2) == 0) {
            this.total = null;
        } else {
            this.total = cartTotalDto;
        }
        if ((i11 & 4) == 0) {
            this.cartId = null;
        } else {
            this.cartId = str;
        }
        if ((i11 & 8) == 0) {
            this.externalId = null;
        } else {
            this.externalId = str2;
        }
        if ((i11 & 16) == 0) {
            this.coupons = null;
        } else {
            this.coupons = list2;
        }
        if ((i11 & 32) == 0) {
            this.discounts = null;
        } else {
            this.discounts = list3;
        }
        if ((i11 & 64) == 0) {
            this.measurements = null;
        } else {
            this.measurements = measurementsDto;
        }
    }
}
