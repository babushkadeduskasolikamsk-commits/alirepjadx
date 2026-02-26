package com.yandex.pay.core.network.models;

import com.aliexpress.module.share.service.ShareConstants;
import com.taobao.accs.data.Message;
import com.yandex.pay.core.network.models.AgentDto;
import com.yandex.pay.core.network.models.MarkQuantityDto;
import com.yandex.pay.core.network.models.SupplierDto;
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
import ua0.C22178v0;
import ua0.C22180v2;
import ua0.InterfaceC22137m0;

@Metadata(m57990d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b,\b\u0087\b\u0018\u0000 N2\u00020\u0001:\u0002\u001cNB}\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0014\u0010\u0015J'\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0016\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0019H\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b \u0010!J\u001a\u0010$\u001a\u00020#2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b$\u0010%R \u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001c\u0010&\u0012\u0004\b(\u0010)\u001a\u0004\b'\u0010!R\"\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b*\u0010+\u0012\u0004\b-\u0010)\u001a\u0004\b,\u0010\u001fR\"\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b.\u0010+\u0012\u0004\b0\u0010)\u001a\u0004\b/\u0010\u001fR\"\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b1\u00102\u0012\u0004\b5\u0010)\u001a\u0004\b3\u00104R\"\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b6\u00102\u0012\u0004\b8\u0010)\u001a\u0004\b7\u00104R\"\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b9\u00102\u0012\u0004\b;\u0010)\u001a\u0004\b:\u00104R\"\u0010\u000b\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b<\u0010+\u0012\u0004\b>\u0010)\u001a\u0004\b=\u0010\u001fR\"\u0010\r\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b?\u0010@\u0012\u0004\bC\u0010)\u001a\u0004\bA\u0010BR\"\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bD\u0010E\u0012\u0004\bH\u0010)\u001a\u0004\bF\u0010GR\"\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bI\u0010J\u0012\u0004\bM\u0010)\u001a\u0004\bK\u0010L¨\u0006O"}, m57991d2 = {"Lcom/yandex/pay/core/network/models/ReceiptDto;", "", "", "seen0", "tax", "", ShareConstants.SHARE_TITLE, "excise", "paymentMethodType", "paymentSubjectType", "measure", "productCode", "Lcom/yandex/pay/core/network/models/MarkQuantityDto;", "markQuantity", "Lcom/yandex/pay/core/network/models/AgentDto;", "agent", "Lcom/yandex/pay/core/network/models/SupplierDto;", "supplier", "Lua0/q2;", "serializationConstructorMarker", "<init>", "(IILjava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Lcom/yandex/pay/core/network/models/MarkQuantityDto;Lcom/yandex/pay/core/network/models/AgentDto;Lcom/yandex/pay/core/network/models/SupplierDto;Lua0/q2;)V", "self", "Lta0/d;", "output", "Lsa0/f;", "serialDesc", "", "a", "(Lcom/yandex/pay/core/network/models/ReceiptDto;Lta0/d;Lsa0/f;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "I", "getTax", "getTax$annotations", "()V", "b", "Ljava/lang/String;", "getTitle", "getTitle$annotations", "c", "getExcise", "getExcise$annotations", "d", "Ljava/lang/Integer;", "getPaymentMethodType", "()Ljava/lang/Integer;", "getPaymentMethodType$annotations", "e", "getPaymentSubjectType", "getPaymentSubjectType$annotations", "f", "getMeasure", "getMeasure$annotations", "g", "getProductCode", "getProductCode$annotations", "h", "Lcom/yandex/pay/core/network/models/MarkQuantityDto;", "getMarkQuantity", "()Lcom/yandex/pay/core/network/models/MarkQuantityDto;", "getMarkQuantity$annotations", "i", "Lcom/yandex/pay/core/network/models/AgentDto;", "getAgent", "()Lcom/yandex/pay/core/network/models/AgentDto;", "getAgent$annotations", "j", "Lcom/yandex/pay/core/network/models/SupplierDto;", "getSupplier", "()Lcom/yandex/pay/core/network/models/SupplierDto;", "getSupplier$annotations", "Companion", "core-network_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
@Serializable
/* loaded from: classes4.dex */
public final /* data */ class ReceiptDto {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final int tax;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final String title;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final String excise;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final Integer paymentMethodType;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final Integer paymentSubjectType;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final Integer measure;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final String productCode;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final MarkQuantityDto markQuantity;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final AgentDto agent;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final SupplierDto supplier;

    @Metadata(m57990d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m57991d2 = {"Lcom/yandex/pay/core/network/models/ReceiptDto$Companion;", "", "<init>", "()V", "Lqa0/b;", "Lcom/yandex/pay/core/network/models/ReceiptDto;", "serializer", "()Lqa0/b;", "core-network_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
    public static final class Companion {
        public Companion() {
        }

        @NotNull
        public final InterfaceC20417b serializer() {
            return C13588a.f40412a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* renamed from: com.yandex.pay.core.network.models.ReceiptDto$a */
    public /* synthetic */ class C13588a implements InterfaceC22137m0 {

        /* renamed from: a */
        public static final C13588a f40412a;

        @NotNull
        private static final InterfaceC21492f descriptor;

        static {
            C13588a c13588a = new C13588a();
            f40412a = c13588a;
            C22109g2 c22109g2 = new C22109g2("com.yandex.pay.core.network.models.ReceiptDto", c13588a, 10);
            c22109g2.m70506o("tax", false);
            c22109g2.m70506o(ShareConstants.SHARE_TITLE, true);
            c22109g2.m70506o("excise", true);
            c22109g2.m70506o("payment_method_type", true);
            c22109g2.m70506o("payment_subject_type", true);
            c22109g2.m70506o("measure", true);
            c22109g2.m70506o("product_code", true);
            c22109g2.m70506o("mark_quantity", true);
            c22109g2.m70506o("agent", true);
            c22109g2.m70506o("supplier", true);
            descriptor = c22109g2;
        }

        @Override // qa0.InterfaceC20416a
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ReceiptDto deserialize(InterfaceC21831e decoder) {
            int iMo60356C;
            SupplierDto supplierDto;
            AgentDto agentDto;
            String str;
            MarkQuantityDto markQuantityDto;
            Integer num;
            Integer num2;
            Integer num3;
            int i11;
            String str2;
            String str3;
            Intrinsics.checkNotNullParameter(decoder, "decoder");
            InterfaceC21492f interfaceC21492f = descriptor;
            InterfaceC21829c interfaceC21829cMo60071b = decoder.mo60071b(interfaceC21492f);
            int i12 = 9;
            if (interfaceC21829cMo60071b.mo60364n()) {
                iMo60356C = interfaceC21829cMo60071b.mo60356C(interfaceC21492f, 0);
                C22180v2 c22180v2 = C22180v2.f65818a;
                String str4 = (String) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 1, c22180v2, null);
                String str5 = (String) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 2, c22180v2, null);
                C22178v0 c22178v0 = C22178v0.f65814a;
                Integer num4 = (Integer) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 3, c22178v0, null);
                Integer num5 = (Integer) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 4, c22178v0, null);
                Integer num6 = (Integer) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 5, c22178v0, null);
                String str6 = (String) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 6, c22180v2, null);
                MarkQuantityDto markQuantityDto2 = (MarkQuantityDto) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 7, MarkQuantityDto.C13573a.f40348a, null);
                AgentDto agentDto2 = (AgentDto) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 8, AgentDto.C13538a.f40203a, null);
                supplierDto = (SupplierDto) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 9, SupplierDto.C13596a.f40452a, null);
                markQuantityDto = markQuantityDto2;
                str = str6;
                num = num6;
                num3 = num4;
                agentDto = agentDto2;
                num2 = num5;
                str3 = str5;
                str2 = str4;
                i11 = Message.EXT_HEADER_VALUE_MAX_LEN;
            } else {
                SupplierDto supplierDto2 = null;
                AgentDto agentDto3 = null;
                String str7 = null;
                MarkQuantityDto markQuantityDto3 = null;
                Integer num7 = null;
                Integer num8 = null;
                Integer num9 = null;
                String str8 = null;
                String str9 = null;
                iMo60356C = 0;
                int i13 = 0;
                boolean z11 = true;
                while (z11) {
                    int iMo60093w = interfaceC21829cMo60071b.mo60093w(interfaceC21492f);
                    switch (iMo60093w) {
                        case -1:
                            z11 = false;
                        case 0:
                            iMo60356C = interfaceC21829cMo60071b.mo60356C(interfaceC21492f, 0);
                            i13 |= 1;
                            i12 = 9;
                        case 1:
                            str8 = (String) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 1, C22180v2.f65818a, str8);
                            i13 |= 2;
                            i12 = 9;
                        case 2:
                            str9 = (String) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 2, C22180v2.f65818a, str9);
                            i13 |= 4;
                            i12 = 9;
                        case 3:
                            num9 = (Integer) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 3, C22178v0.f65814a, num9);
                            i13 |= 8;
                            i12 = 9;
                        case 4:
                            num8 = (Integer) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 4, C22178v0.f65814a, num8);
                            i13 |= 16;
                            i12 = 9;
                        case 5:
                            num7 = (Integer) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 5, C22178v0.f65814a, num7);
                            i13 |= 32;
                            i12 = 9;
                        case 6:
                            str7 = (String) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 6, C22180v2.f65818a, str7);
                            i13 |= 64;
                            i12 = 9;
                        case 7:
                            markQuantityDto3 = (MarkQuantityDto) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 7, MarkQuantityDto.C13573a.f40348a, markQuantityDto3);
                            i13 |= 128;
                            i12 = 9;
                        case 8:
                            agentDto3 = (AgentDto) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 8, AgentDto.C13538a.f40203a, agentDto3);
                            i13 |= 256;
                        case 9:
                            supplierDto2 = (SupplierDto) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, i12, SupplierDto.C13596a.f40452a, supplierDto2);
                            i13 |= 512;
                        default:
                            throw new UnknownFieldException(iMo60093w);
                    }
                }
                supplierDto = supplierDto2;
                agentDto = agentDto3;
                str = str7;
                markQuantityDto = markQuantityDto3;
                num = num7;
                num2 = num8;
                num3 = num9;
                i11 = i13;
                str2 = str8;
                str3 = str9;
            }
            int i14 = iMo60356C;
            interfaceC21829cMo60071b.mo60072c(interfaceC21492f);
            return new ReceiptDto(i11, i14, str2, str3, num3, num2, num, str, markQuantityDto, agentDto, supplierDto, null);
        }

        @Override // qa0.InterfaceC20427l
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final void serialize(InterfaceC21832f encoder, ReceiptDto value) {
            Intrinsics.checkNotNullParameter(encoder, "encoder");
            Intrinsics.checkNotNullParameter(value, "value");
            InterfaceC21492f interfaceC21492f = descriptor;
            InterfaceC21830d interfaceC21830dMo60114b = encoder.mo60114b(interfaceC21492f);
            ReceiptDto.m48232a(value, interfaceC21830dMo60114b, interfaceC21492f);
            interfaceC21830dMo60114b.mo60221c(interfaceC21492f);
        }

        @Override // ua0.InterfaceC22137m0
        public final InterfaceC20417b[] childSerializers() {
            C22178v0 c22178v0 = C22178v0.f65814a;
            C22180v2 c22180v2 = C22180v2.f65818a;
            return new InterfaceC20417b[]{c22178v0, AbstractC20722a.m66310u(c22180v2), AbstractC20722a.m66310u(c22180v2), AbstractC20722a.m66310u(c22178v0), AbstractC20722a.m66310u(c22178v0), AbstractC20722a.m66310u(c22178v0), AbstractC20722a.m66310u(c22180v2), AbstractC20722a.m66310u(MarkQuantityDto.C13573a.f40348a), AbstractC20722a.m66310u(AgentDto.C13538a.f40203a), AbstractC20722a.m66310u(SupplierDto.C13596a.f40452a)};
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

    public /* synthetic */ ReceiptDto(int i11, int i12, String str, String str2, Integer num, Integer num2, Integer num3, String str3, MarkQuantityDto markQuantityDto, AgentDto agentDto, SupplierDto supplierDto, AbstractC22159q2 abstractC22159q2) {
        if (1 != (i11 & 1)) {
            AbstractC22084b2.m70440a(i11, 1, C13588a.f40412a.getDescriptor());
        }
        this.tax = i12;
        if ((i11 & 2) == 0) {
            this.title = null;
        } else {
            this.title = str;
        }
        if ((i11 & 4) == 0) {
            this.excise = null;
        } else {
            this.excise = str2;
        }
        if ((i11 & 8) == 0) {
            this.paymentMethodType = null;
        } else {
            this.paymentMethodType = num;
        }
        if ((i11 & 16) == 0) {
            this.paymentSubjectType = null;
        } else {
            this.paymentSubjectType = num2;
        }
        if ((i11 & 32) == 0) {
            this.measure = null;
        } else {
            this.measure = num3;
        }
        if ((i11 & 64) == 0) {
            this.productCode = null;
        } else {
            this.productCode = str3;
        }
        if ((i11 & 128) == 0) {
            this.markQuantity = null;
        } else {
            this.markQuantity = markQuantityDto;
        }
        if ((i11 & 256) == 0) {
            this.agent = null;
        } else {
            this.agent = agentDto;
        }
        if ((i11 & 512) == 0) {
            this.supplier = null;
        } else {
            this.supplier = supplierDto;
        }
    }

    /* renamed from: a */
    public static final /* synthetic */ void m48232a(ReceiptDto self, InterfaceC21830d output, InterfaceC21492f serialDesc) {
        output.mo69757m(serialDesc, 0, self.tax);
        if (output.mo60133u(serialDesc, 1) || self.title != null) {
            output.mo60156D(serialDesc, 1, C22180v2.f65818a, self.title);
        }
        if (output.mo60133u(serialDesc, 2) || self.excise != null) {
            output.mo60156D(serialDesc, 2, C22180v2.f65818a, self.excise);
        }
        if (output.mo60133u(serialDesc, 3) || self.paymentMethodType != null) {
            output.mo60156D(serialDesc, 3, C22178v0.f65814a, self.paymentMethodType);
        }
        if (output.mo60133u(serialDesc, 4) || self.paymentSubjectType != null) {
            output.mo60156D(serialDesc, 4, C22178v0.f65814a, self.paymentSubjectType);
        }
        if (output.mo60133u(serialDesc, 5) || self.measure != null) {
            output.mo60156D(serialDesc, 5, C22178v0.f65814a, self.measure);
        }
        if (output.mo60133u(serialDesc, 6) || self.productCode != null) {
            output.mo60156D(serialDesc, 6, C22180v2.f65818a, self.productCode);
        }
        if (output.mo60133u(serialDesc, 7) || self.markQuantity != null) {
            output.mo60156D(serialDesc, 7, MarkQuantityDto.C13573a.f40348a, self.markQuantity);
        }
        if (output.mo60133u(serialDesc, 8) || self.agent != null) {
            output.mo60156D(serialDesc, 8, AgentDto.C13538a.f40203a, self.agent);
        }
        if (!output.mo60133u(serialDesc, 9) && self.supplier == null) {
            return;
        }
        output.mo60156D(serialDesc, 9, SupplierDto.C13596a.f40452a, self.supplier);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReceiptDto)) {
            return false;
        }
        ReceiptDto receiptDto = (ReceiptDto) other;
        return this.tax == receiptDto.tax && Intrinsics.areEqual(this.title, receiptDto.title) && Intrinsics.areEqual(this.excise, receiptDto.excise) && Intrinsics.areEqual(this.paymentMethodType, receiptDto.paymentMethodType) && Intrinsics.areEqual(this.paymentSubjectType, receiptDto.paymentSubjectType) && Intrinsics.areEqual(this.measure, receiptDto.measure) && Intrinsics.areEqual(this.productCode, receiptDto.productCode) && Intrinsics.areEqual(this.markQuantity, receiptDto.markQuantity) && Intrinsics.areEqual(this.agent, receiptDto.agent) && Intrinsics.areEqual(this.supplier, receiptDto.supplier);
    }

    public int hashCode() {
        int i11 = this.tax * 31;
        String str = this.title;
        int iHashCode = (i11 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.excise;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.paymentMethodType;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.paymentSubjectType;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.measure;
        int iHashCode5 = (iHashCode4 + (num3 == null ? 0 : num3.hashCode())) * 31;
        String str3 = this.productCode;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        MarkQuantityDto markQuantityDto = this.markQuantity;
        int iHashCode7 = (iHashCode6 + (markQuantityDto == null ? 0 : markQuantityDto.hashCode())) * 31;
        AgentDto agentDto = this.agent;
        int iHashCode8 = (iHashCode7 + (agentDto == null ? 0 : agentDto.hashCode())) * 31;
        SupplierDto supplierDto = this.supplier;
        return iHashCode8 + (supplierDto != null ? supplierDto.hashCode() : 0);
    }

    public String toString() {
        return "ReceiptDto(tax=" + this.tax + ", title=" + this.title + ", excise=" + this.excise + ", paymentMethodType=" + this.paymentMethodType + ", paymentSubjectType=" + this.paymentSubjectType + ", measure=" + this.measure + ", productCode=" + this.productCode + ", markQuantity=" + this.markQuantity + ", agent=" + this.agent + ", supplier=" + this.supplier + ")";
    }
}
