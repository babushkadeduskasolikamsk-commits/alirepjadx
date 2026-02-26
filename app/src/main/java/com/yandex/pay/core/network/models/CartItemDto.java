package com.yandex.pay.core.network.models;

import com.aliexpress.module.share.service.ShareConstants;
import com.p125uc.webview.export.cyclone.StatAction;
import com.taobao.accs.data.Message;
import com.yandex.pay.core.finances.FinancialAmount;
import com.yandex.pay.core.network.models.CardItemQuantityDto;
import com.yandex.pay.core.network.models.MeasurementsDto;
import com.yandex.pay.core.network.models.ReceiptDto;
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
import ua0.C22180v2;
import ua0.InterfaceC22137m0;

@Metadata(m57990d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b+\b\u0087\b\u0018\u0000 N2\u00020\u0001:\u0002'NB\u007f\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\f\u001a\u0004\u0018\u00010\b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0015\u0010\u0016J'\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001aH\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b!\u0010\"J\u001a\u0010%\u001a\u00020$2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b%\u0010&R \u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b'\u0010(\u0012\u0004\b*\u0010+\u001a\u0004\b)\u0010 R \u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001d\u0010,\u0012\u0004\b/\u0010+\u001a\u0004\b-\u0010.R \u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b0\u00101\u0012\u0004\b4\u0010+\u001a\u0004\b2\u00103R\"\u0010\n\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b5\u0010(\u0012\u0004\b7\u0010+\u001a\u0004\b6\u0010 R\"\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b8\u0010(\u0012\u0004\b:\u0010+\u001a\u0004\b9\u0010 R\"\u0010\f\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b;\u00101\u0012\u0004\b=\u0010+\u001a\u0004\b<\u00103R\"\u0010\r\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b>\u0010(\u0012\u0004\b@\u0010+\u001a\u0004\b?\u0010 R\"\u0010\u000e\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bA\u00101\u0012\u0004\bC\u0010+\u001a\u0004\bB\u00103R\"\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bD\u0010E\u0012\u0004\bH\u0010+\u001a\u0004\bF\u0010GR\"\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bI\u0010J\u0012\u0004\bM\u0010+\u001a\u0004\bK\u0010L¨\u0006O"}, m57991d2 = {"Lcom/yandex/pay/core/network/models/CartItemDto;", "", "", "seen0", "", "productId", "Lcom/yandex/pay/core/network/models/CardItemQuantityDto;", "quantity", "Lcom/yandex/pay/core/finances/FinancialAmount;", StatAction.KEY_TOTAL, "type", ShareConstants.SHARE_TITLE, "subtotal", "discountedUnitPrice", "unitPrice", "Lcom/yandex/pay/core/network/models/MeasurementsDto;", "measurements", "Lcom/yandex/pay/core/network/models/ReceiptDto;", "receipt", "Lua0/q2;", "serializationConstructorMarker", "<init>", "(ILjava/lang/String;Lcom/yandex/pay/core/network/models/CardItemQuantityDto;Lcom/yandex/pay/core/finances/FinancialAmount;Ljava/lang/String;Ljava/lang/String;Lcom/yandex/pay/core/finances/FinancialAmount;Ljava/lang/String;Lcom/yandex/pay/core/finances/FinancialAmount;Lcom/yandex/pay/core/network/models/MeasurementsDto;Lcom/yandex/pay/core/network/models/ReceiptDto;Lua0/q2;)V", "self", "Lta0/d;", "output", "Lsa0/f;", "serialDesc", "", "b", "(Lcom/yandex/pay/core/network/models/CartItemDto;Lta0/d;Lsa0/f;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getProductId", "getProductId$annotations", "()V", "Lcom/yandex/pay/core/network/models/CardItemQuantityDto;", "getQuantity", "()Lcom/yandex/pay/core/network/models/CardItemQuantityDto;", "getQuantity$annotations", "c", "Lcom/yandex/pay/core/finances/FinancialAmount;", "getTotal", "()Lcom/yandex/pay/core/finances/FinancialAmount;", "getTotal$annotations", "d", "getType", "getType$annotations", "e", "getTitle", "getTitle$annotations", "f", "getSubtotal", "getSubtotal$annotations", "g", "getDiscountedUnitPrice", "getDiscountedUnitPrice$annotations", "h", "getUnitPrice", "getUnitPrice$annotations", "i", "Lcom/yandex/pay/core/network/models/MeasurementsDto;", "getMeasurements", "()Lcom/yandex/pay/core/network/models/MeasurementsDto;", "getMeasurements$annotations", "j", "Lcom/yandex/pay/core/network/models/ReceiptDto;", "getReceipt", "()Lcom/yandex/pay/core/network/models/ReceiptDto;", "getReceipt$annotations", "Companion", "core-network_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
@Serializable
/* loaded from: classes4.dex */
public final /* data */ class CartItemDto {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: k */
    public static final InterfaceC20417b[] f40238k;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String productId;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final CardItemQuantityDto quantity;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final FinancialAmount total;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String type;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final String title;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final FinancialAmount subtotal;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final String discountedUnitPrice;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final FinancialAmount unitPrice;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final MeasurementsDto measurements;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final ReceiptDto receipt;

    @Metadata(m57990d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m57991d2 = {"Lcom/yandex/pay/core/network/models/CartItemDto$Companion;", "", "<init>", "()V", "Lqa0/b;", "Lcom/yandex/pay/core/network/models/CartItemDto;", "serializer", "()Lqa0/b;", "core-network_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
    public static final class Companion {
        public Companion() {
        }

        @NotNull
        public final InterfaceC20417b serializer() {
            return C13547a.f40249a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* renamed from: com.yandex.pay.core.network.models.CartItemDto$a */
    public /* synthetic */ class C13547a implements InterfaceC22137m0 {

        /* renamed from: a */
        public static final C13547a f40249a;

        @NotNull
        private static final InterfaceC21492f descriptor;

        static {
            C13547a c13547a = new C13547a();
            f40249a = c13547a;
            C22109g2 c22109g2 = new C22109g2("com.yandex.pay.core.network.models.CartItemDto", c13547a, 10);
            c22109g2.m70506o("product_id", false);
            c22109g2.m70506o("quantity", false);
            c22109g2.m70506o(StatAction.KEY_TOTAL, false);
            c22109g2.m70506o("type", true);
            c22109g2.m70506o(ShareConstants.SHARE_TITLE, true);
            c22109g2.m70506o("subtotal", true);
            c22109g2.m70506o("discounted_unit_price", true);
            c22109g2.m70506o("unit_price", true);
            c22109g2.m70506o("measurements", true);
            c22109g2.m70506o("receipt", true);
            descriptor = c22109g2;
        }

        @Override // qa0.InterfaceC20416a
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CartItemDto deserialize(InterfaceC21831e decoder) {
            int i11;
            MeasurementsDto measurementsDto;
            FinancialAmount financialAmount;
            String str;
            ReceiptDto receiptDto;
            FinancialAmount financialAmount2;
            String str2;
            String str3;
            FinancialAmount financialAmount3;
            String str4;
            CardItemQuantityDto cardItemQuantityDto;
            Intrinsics.checkNotNullParameter(decoder, "decoder");
            InterfaceC21492f interfaceC21492f = descriptor;
            InterfaceC21829c interfaceC21829cMo60071b = decoder.mo60071b(interfaceC21492f);
            InterfaceC20417b[] interfaceC20417bArr = CartItemDto.f40238k;
            int i12 = 9;
            String strMo60357D = null;
            if (interfaceC21829cMo60071b.mo60364n()) {
                String strMo60357D2 = interfaceC21829cMo60071b.mo60357D(interfaceC21492f, 0);
                CardItemQuantityDto cardItemQuantityDto2 = (CardItemQuantityDto) interfaceC21829cMo60071b.mo60215u(interfaceC21492f, 1, CardItemQuantityDto.C13545a.f40228a, null);
                FinancialAmount financialAmount4 = (FinancialAmount) interfaceC21829cMo60071b.mo60215u(interfaceC21492f, 2, interfaceC20417bArr[2], null);
                C22180v2 c22180v2 = C22180v2.f65818a;
                String str5 = (String) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 3, c22180v2, null);
                String str6 = (String) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 4, c22180v2, null);
                FinancialAmount financialAmount5 = (FinancialAmount) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 5, interfaceC20417bArr[5], null);
                String str7 = (String) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 6, c22180v2, null);
                FinancialAmount financialAmount6 = (FinancialAmount) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 7, interfaceC20417bArr[7], null);
                MeasurementsDto measurementsDto2 = (MeasurementsDto) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 8, MeasurementsDto.C13574a.f40353a, null);
                financialAmount2 = financialAmount6;
                str4 = strMo60357D2;
                receiptDto = (ReceiptDto) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 9, ReceiptDto.C13588a.f40412a, null);
                str = str7;
                str3 = str5;
                measurementsDto = measurementsDto2;
                str2 = str6;
                financialAmount = financialAmount5;
                financialAmount3 = financialAmount4;
                cardItemQuantityDto = cardItemQuantityDto2;
                i11 = Message.EXT_HEADER_VALUE_MAX_LEN;
            } else {
                MeasurementsDto measurementsDto3 = null;
                FinancialAmount financialAmount7 = null;
                String str8 = null;
                ReceiptDto receiptDto2 = null;
                FinancialAmount financialAmount8 = null;
                String str9 = null;
                String str10 = null;
                FinancialAmount financialAmount9 = null;
                CardItemQuantityDto cardItemQuantityDto3 = null;
                int i13 = 0;
                char c11 = 2;
                char c12 = 5;
                char c13 = 7;
                boolean z11 = true;
                while (z11) {
                    int iMo60093w = interfaceC21829cMo60071b.mo60093w(interfaceC21492f);
                    switch (iMo60093w) {
                        case -1:
                            c11 = 2;
                            c12 = 5;
                            c13 = 7;
                            z11 = false;
                        case 0:
                            strMo60357D = interfaceC21829cMo60071b.mo60357D(interfaceC21492f, 0);
                            i13 |= 1;
                            i12 = 9;
                            c11 = 2;
                            c12 = 5;
                            c13 = 7;
                        case 1:
                            cardItemQuantityDto3 = (CardItemQuantityDto) interfaceC21829cMo60071b.mo60215u(interfaceC21492f, 1, CardItemQuantityDto.C13545a.f40228a, cardItemQuantityDto3);
                            i13 |= 2;
                            i12 = 9;
                            c11 = 2;
                            c12 = 5;
                            c13 = 7;
                        case 2:
                            financialAmount9 = (FinancialAmount) interfaceC21829cMo60071b.mo60215u(interfaceC21492f, 2, interfaceC20417bArr[c11], financialAmount9);
                            i13 |= 4;
                            i12 = 9;
                            c11 = 2;
                            c12 = 5;
                            c13 = 7;
                        case 3:
                            str10 = (String) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 3, C22180v2.f65818a, str10);
                            i13 |= 8;
                            i12 = 9;
                            c12 = 5;
                            c13 = 7;
                        case 4:
                            str9 = (String) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 4, C22180v2.f65818a, str9);
                            i13 |= 16;
                            i12 = 9;
                            c12 = 5;
                            c13 = 7;
                        case 5:
                            financialAmount7 = (FinancialAmount) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 5, interfaceC20417bArr[c12], financialAmount7);
                            i13 |= 32;
                            i12 = 9;
                            c12 = 5;
                            c13 = 7;
                        case 6:
                            str8 = (String) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 6, C22180v2.f65818a, str8);
                            i13 |= 64;
                            i12 = 9;
                            c13 = 7;
                        case 7:
                            financialAmount8 = (FinancialAmount) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 7, interfaceC20417bArr[c13], financialAmount8);
                            i13 |= 128;
                            i12 = 9;
                            c13 = 7;
                        case 8:
                            measurementsDto3 = (MeasurementsDto) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 8, MeasurementsDto.C13574a.f40353a, measurementsDto3);
                            i13 |= 256;
                            i12 = 9;
                        case 9:
                            receiptDto2 = (ReceiptDto) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, i12, ReceiptDto.C13588a.f40412a, receiptDto2);
                            i13 |= 512;
                        default:
                            throw new UnknownFieldException(iMo60093w);
                    }
                }
                i11 = i13;
                measurementsDto = measurementsDto3;
                financialAmount = financialAmount7;
                str = str8;
                receiptDto = receiptDto2;
                financialAmount2 = financialAmount8;
                str2 = str9;
                str3 = str10;
                financialAmount3 = financialAmount9;
                str4 = strMo60357D;
                cardItemQuantityDto = cardItemQuantityDto3;
            }
            interfaceC21829cMo60071b.mo60072c(interfaceC21492f);
            return new CartItemDto(i11, str4, cardItemQuantityDto, financialAmount3, str3, str2, financialAmount, str, financialAmount2, measurementsDto, receiptDto, null);
        }

        @Override // qa0.InterfaceC20427l
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final void serialize(InterfaceC21832f encoder, CartItemDto value) {
            Intrinsics.checkNotNullParameter(encoder, "encoder");
            Intrinsics.checkNotNullParameter(value, "value");
            InterfaceC21492f interfaceC21492f = descriptor;
            InterfaceC21830d interfaceC21830dMo60114b = encoder.mo60114b(interfaceC21492f);
            CartItemDto.m48089b(value, interfaceC21830dMo60114b, interfaceC21492f);
            interfaceC21830dMo60114b.mo60221c(interfaceC21492f);
        }

        @Override // ua0.InterfaceC22137m0
        public final InterfaceC20417b[] childSerializers() {
            InterfaceC20417b[] interfaceC20417bArr = CartItemDto.f40238k;
            C22180v2 c22180v2 = C22180v2.f65818a;
            return new InterfaceC20417b[]{c22180v2, CardItemQuantityDto.C13545a.f40228a, interfaceC20417bArr[2], AbstractC20722a.m66310u(c22180v2), AbstractC20722a.m66310u(c22180v2), AbstractC20722a.m66310u(interfaceC20417bArr[5]), AbstractC20722a.m66310u(c22180v2), AbstractC20722a.m66310u(interfaceC20417bArr[7]), AbstractC20722a.m66310u(MeasurementsDto.C13574a.f40353a), AbstractC20722a.m66310u(ReceiptDto.C13588a.f40412a)};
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

    static {
        FinancialAmount.Companion companion = FinancialAmount.INSTANCE;
        f40238k = new InterfaceC20417b[]{null, null, companion.serializer(), null, null, companion.serializer(), null, companion.serializer(), null, null};
    }

    public /* synthetic */ CartItemDto(int i11, String str, CardItemQuantityDto cardItemQuantityDto, FinancialAmount financialAmount, String str2, String str3, FinancialAmount financialAmount2, String str4, FinancialAmount financialAmount3, MeasurementsDto measurementsDto, ReceiptDto receiptDto, AbstractC22159q2 abstractC22159q2) {
        if (7 != (i11 & 7)) {
            AbstractC22084b2.m70440a(i11, 7, C13547a.f40249a.getDescriptor());
        }
        this.productId = str;
        this.quantity = cardItemQuantityDto;
        this.total = financialAmount;
        if ((i11 & 8) == 0) {
            this.type = null;
        } else {
            this.type = str2;
        }
        if ((i11 & 16) == 0) {
            this.title = null;
        } else {
            this.title = str3;
        }
        if ((i11 & 32) == 0) {
            this.subtotal = null;
        } else {
            this.subtotal = financialAmount2;
        }
        if ((i11 & 64) == 0) {
            this.discountedUnitPrice = null;
        } else {
            this.discountedUnitPrice = str4;
        }
        if ((i11 & 128) == 0) {
            this.unitPrice = null;
        } else {
            this.unitPrice = financialAmount3;
        }
        if ((i11 & 256) == 0) {
            this.measurements = null;
        } else {
            this.measurements = measurementsDto;
        }
        if ((i11 & 512) == 0) {
            this.receipt = null;
        } else {
            this.receipt = receiptDto;
        }
    }

    /* renamed from: b */
    public static final /* synthetic */ void m48089b(CartItemDto self, InterfaceC21830d output, InterfaceC21492f serialDesc) {
        InterfaceC20417b[] interfaceC20417bArr = f40238k;
        output.mo69759s(serialDesc, 0, self.productId);
        output.mo69755k(serialDesc, 1, CardItemQuantityDto.C13545a.f40228a, self.quantity);
        output.mo69755k(serialDesc, 2, interfaceC20417bArr[2], self.total);
        if (output.mo60133u(serialDesc, 3) || self.type != null) {
            output.mo60156D(serialDesc, 3, C22180v2.f65818a, self.type);
        }
        if (output.mo60133u(serialDesc, 4) || self.title != null) {
            output.mo60156D(serialDesc, 4, C22180v2.f65818a, self.title);
        }
        if (output.mo60133u(serialDesc, 5) || self.subtotal != null) {
            output.mo60156D(serialDesc, 5, interfaceC20417bArr[5], self.subtotal);
        }
        if (output.mo60133u(serialDesc, 6) || self.discountedUnitPrice != null) {
            output.mo60156D(serialDesc, 6, C22180v2.f65818a, self.discountedUnitPrice);
        }
        if (output.mo60133u(serialDesc, 7) || self.unitPrice != null) {
            output.mo60156D(serialDesc, 7, interfaceC20417bArr[7], self.unitPrice);
        }
        if (output.mo60133u(serialDesc, 8) || self.measurements != null) {
            output.mo60156D(serialDesc, 8, MeasurementsDto.C13574a.f40353a, self.measurements);
        }
        if (!output.mo60133u(serialDesc, 9) && self.receipt == null) {
            return;
        }
        output.mo60156D(serialDesc, 9, ReceiptDto.C13588a.f40412a, self.receipt);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CartItemDto)) {
            return false;
        }
        CartItemDto cartItemDto = (CartItemDto) other;
        return Intrinsics.areEqual(this.productId, cartItemDto.productId) && Intrinsics.areEqual(this.quantity, cartItemDto.quantity) && Intrinsics.areEqual(this.total, cartItemDto.total) && Intrinsics.areEqual(this.type, cartItemDto.type) && Intrinsics.areEqual(this.title, cartItemDto.title) && Intrinsics.areEqual(this.subtotal, cartItemDto.subtotal) && Intrinsics.areEqual(this.discountedUnitPrice, cartItemDto.discountedUnitPrice) && Intrinsics.areEqual(this.unitPrice, cartItemDto.unitPrice) && Intrinsics.areEqual(this.measurements, cartItemDto.measurements) && Intrinsics.areEqual(this.receipt, cartItemDto.receipt);
    }

    public int hashCode() {
        int iHashCode = ((((this.productId.hashCode() * 31) + this.quantity.hashCode()) * 31) + this.total.hashCode()) * 31;
        String str = this.type;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.title;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        FinancialAmount financialAmount = this.subtotal;
        int iHashCode4 = (iHashCode3 + (financialAmount == null ? 0 : financialAmount.hashCode())) * 31;
        String str3 = this.discountedUnitPrice;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        FinancialAmount financialAmount2 = this.unitPrice;
        int iHashCode6 = (iHashCode5 + (financialAmount2 == null ? 0 : financialAmount2.hashCode())) * 31;
        MeasurementsDto measurementsDto = this.measurements;
        int iHashCode7 = (iHashCode6 + (measurementsDto == null ? 0 : measurementsDto.hashCode())) * 31;
        ReceiptDto receiptDto = this.receipt;
        return iHashCode7 + (receiptDto != null ? receiptDto.hashCode() : 0);
    }

    public String toString() {
        return "CartItemDto(productId=" + this.productId + ", quantity=" + this.quantity + ", total=" + this.total + ", type=" + this.type + ", title=" + this.title + ", subtotal=" + this.subtotal + ", discountedUnitPrice=" + this.discountedUnitPrice + ", unitPrice=" + this.unitPrice + ", measurements=" + this.measurements + ", receipt=" + this.receipt + ")";
    }
}
