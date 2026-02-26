package com.yandex.pay.core.network.models.split;

import com.yandex.pay.core.network.models.split.SplitPlanAnnotationDto;
import com.yandex.pay.core.network.models.split.SplitPlanPaymentDto;
import com.yandex.pay.core.network.models.split.SplitPlanVisualPropertyDto;
import java.util.List;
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
import ua0.C22101f;
import ua0.C22109g2;
import ua0.C22180v2;
import ua0.InterfaceC22137m0;

@Metadata(m57990d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b \b\u0087\b\u0018\u0000 @2\u00020\u0001:\u0002$@Bg\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0004\u0012\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0012\u0010\u0013J'\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0014\u001a\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u001a\u0010\"\u001a\u00020!2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\"\u0010#R \u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b$\u0010%\u0012\u0004\b'\u0010(\u001a\u0004\b&\u0010\u001dR \u0010\u0006\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001a\u0010%\u0012\u0004\b*\u0010(\u001a\u0004\b)\u0010\u001dR \u0010\u0007\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b+\u0010%\u0012\u0004\b-\u0010(\u001a\u0004\b,\u0010\u001dR \u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b.\u0010/\u0012\u0004\b2\u0010(\u001a\u0004\b0\u00101R \u0010\u000b\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b3\u00104\u0012\u0004\b7\u0010(\u001a\u0004\b5\u00106R \u0010\f\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b8\u0010%\u0012\u0004\b:\u0010(\u001a\u0004\b9\u0010\u001dR&\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b;\u0010<\u0012\u0004\b?\u0010(\u001a\u0004\b=\u0010>¨\u0006A"}, m57991d2 = {"Lcom/yandex/pay/core/network/models/split/SplitPlanDto;", "", "", "seen0", "", "id", "sum", "productType", "Lcom/yandex/pay/core/network/models/split/SplitPlanVisualPropertyDto;", "visualProperties", "Lcom/yandex/pay/core/network/models/split/SplitPlanAnnotationDto;", "annotation", "constructorSplit", "", "Lcom/yandex/pay/core/network/models/split/SplitPlanPaymentDto;", "payments", "Lua0/q2;", "serializationConstructorMarker", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/yandex/pay/core/network/models/split/SplitPlanVisualPropertyDto;Lcom/yandex/pay/core/network/models/split/SplitPlanAnnotationDto;Ljava/lang/String;Ljava/util/List;Lua0/q2;)V", "self", "Lta0/d;", "output", "Lsa0/f;", "serialDesc", "", "b", "(Lcom/yandex/pay/core/network/models/split/SplitPlanDto;Lta0/d;Lsa0/f;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getId", "getId$annotations", "()V", "getSum", "getSum$annotations", "c", "getProductType", "getProductType$annotations", "d", "Lcom/yandex/pay/core/network/models/split/SplitPlanVisualPropertyDto;", "getVisualProperties", "()Lcom/yandex/pay/core/network/models/split/SplitPlanVisualPropertyDto;", "getVisualProperties$annotations", "e", "Lcom/yandex/pay/core/network/models/split/SplitPlanAnnotationDto;", "getAnnotation", "()Lcom/yandex/pay/core/network/models/split/SplitPlanAnnotationDto;", "getAnnotation$annotations", "f", "getConstructorSplit", "getConstructorSplit$annotations", "g", "Ljava/util/List;", "getPayments", "()Ljava/util/List;", "getPayments$annotations", "Companion", "core-network_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
@Serializable
/* loaded from: classes4.dex */
public final /* data */ class SplitPlanDto {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: h */
    public static final InterfaceC20417b[] f40724h = {null, null, null, null, null, null, new C22101f(SplitPlanPaymentDto.C13667a.f40739a)};

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String id;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final String sum;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final String productType;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final SplitPlanVisualPropertyDto visualProperties;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final SplitPlanAnnotationDto annotation;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final String constructorSplit;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final List payments;

    @Metadata(m57990d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m57991d2 = {"Lcom/yandex/pay/core/network/models/split/SplitPlanDto$Companion;", "", "<init>", "()V", "Lqa0/b;", "Lcom/yandex/pay/core/network/models/split/SplitPlanDto;", "serializer", "()Lqa0/b;", "core-network_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
    public static final class Companion {
        public Companion() {
        }

        @NotNull
        public final InterfaceC20417b serializer() {
            return C13665a.f40732a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* renamed from: com.yandex.pay.core.network.models.split.SplitPlanDto$a */
    public /* synthetic */ class C13665a implements InterfaceC22137m0 {

        /* renamed from: a */
        public static final C13665a f40732a;

        @NotNull
        private static final InterfaceC21492f descriptor;

        static {
            C13665a c13665a = new C13665a();
            f40732a = c13665a;
            C22109g2 c22109g2 = new C22109g2("com.yandex.pay.core.network.models.split.SplitPlanDto", c13665a, 7);
            c22109g2.m70506o("id", false);
            c22109g2.m70506o("sum", false);
            c22109g2.m70506o("product_type", false);
            c22109g2.m70506o("visual_properties", false);
            c22109g2.m70506o("annotation", false);
            c22109g2.m70506o("constructor", false);
            c22109g2.m70506o("payments", false);
            descriptor = c22109g2;
        }

        @Override // qa0.InterfaceC20416a
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final SplitPlanDto deserialize(InterfaceC21831e decoder) {
            int i11;
            List list;
            String str;
            String str2;
            String str3;
            SplitPlanVisualPropertyDto splitPlanVisualPropertyDto;
            SplitPlanAnnotationDto splitPlanAnnotationDto;
            String str4;
            Intrinsics.checkNotNullParameter(decoder, "decoder");
            InterfaceC21492f interfaceC21492f = descriptor;
            InterfaceC21829c interfaceC21829cMo60071b = decoder.mo60071b(interfaceC21492f);
            InterfaceC20417b[] interfaceC20417bArr = SplitPlanDto.f40724h;
            String strMo60357D = null;
            if (interfaceC21829cMo60071b.mo60364n()) {
                String strMo60357D2 = interfaceC21829cMo60071b.mo60357D(interfaceC21492f, 0);
                String strMo60357D3 = interfaceC21829cMo60071b.mo60357D(interfaceC21492f, 1);
                String strMo60357D4 = interfaceC21829cMo60071b.mo60357D(interfaceC21492f, 2);
                SplitPlanVisualPropertyDto splitPlanVisualPropertyDto2 = (SplitPlanVisualPropertyDto) interfaceC21829cMo60071b.mo60215u(interfaceC21492f, 3, SplitPlanVisualPropertyDto.C13668a.f40746a, null);
                SplitPlanAnnotationDto splitPlanAnnotationDto2 = (SplitPlanAnnotationDto) interfaceC21829cMo60071b.mo60215u(interfaceC21492f, 4, SplitPlanAnnotationDto.C13663a.f40718a, null);
                String strMo60357D5 = interfaceC21829cMo60071b.mo60357D(interfaceC21492f, 5);
                list = (List) interfaceC21829cMo60071b.mo60215u(interfaceC21492f, 6, interfaceC20417bArr[6], null);
                str = strMo60357D2;
                str4 = strMo60357D5;
                splitPlanVisualPropertyDto = splitPlanVisualPropertyDto2;
                splitPlanAnnotationDto = splitPlanAnnotationDto2;
                str3 = strMo60357D4;
                str2 = strMo60357D3;
                i11 = 127;
            } else {
                List list2 = null;
                String strMo60357D6 = null;
                String strMo60357D7 = null;
                SplitPlanVisualPropertyDto splitPlanVisualPropertyDto3 = null;
                SplitPlanAnnotationDto splitPlanAnnotationDto3 = null;
                String strMo60357D8 = null;
                int i12 = 0;
                boolean z11 = true;
                while (z11) {
                    int iMo60093w = interfaceC21829cMo60071b.mo60093w(interfaceC21492f);
                    switch (iMo60093w) {
                        case -1:
                            z11 = false;
                            break;
                        case 0:
                            i12 |= 1;
                            strMo60357D = interfaceC21829cMo60071b.mo60357D(interfaceC21492f, 0);
                            continue;
                        case 1:
                            strMo60357D6 = interfaceC21829cMo60071b.mo60357D(interfaceC21492f, 1);
                            i12 |= 2;
                            continue;
                        case 2:
                            strMo60357D7 = interfaceC21829cMo60071b.mo60357D(interfaceC21492f, 2);
                            i12 |= 4;
                            break;
                        case 3:
                            splitPlanVisualPropertyDto3 = (SplitPlanVisualPropertyDto) interfaceC21829cMo60071b.mo60215u(interfaceC21492f, 3, SplitPlanVisualPropertyDto.C13668a.f40746a, splitPlanVisualPropertyDto3);
                            i12 |= 8;
                            break;
                        case 4:
                            splitPlanAnnotationDto3 = (SplitPlanAnnotationDto) interfaceC21829cMo60071b.mo60215u(interfaceC21492f, 4, SplitPlanAnnotationDto.C13663a.f40718a, splitPlanAnnotationDto3);
                            i12 |= 16;
                            break;
                        case 5:
                            strMo60357D8 = interfaceC21829cMo60071b.mo60357D(interfaceC21492f, 5);
                            i12 |= 32;
                            break;
                        case 6:
                            list2 = (List) interfaceC21829cMo60071b.mo60215u(interfaceC21492f, 6, interfaceC20417bArr[6], list2);
                            i12 |= 64;
                            break;
                        default:
                            throw new UnknownFieldException(iMo60093w);
                    }
                }
                i11 = i12;
                list = list2;
                str = strMo60357D;
                str2 = strMo60357D6;
                str3 = strMo60357D7;
                splitPlanVisualPropertyDto = splitPlanVisualPropertyDto3;
                splitPlanAnnotationDto = splitPlanAnnotationDto3;
                str4 = strMo60357D8;
            }
            interfaceC21829cMo60071b.mo60072c(interfaceC21492f);
            return new SplitPlanDto(i11, str, str2, str3, splitPlanVisualPropertyDto, splitPlanAnnotationDto, str4, list, null);
        }

        @Override // qa0.InterfaceC20427l
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final void serialize(InterfaceC21832f encoder, SplitPlanDto value) {
            Intrinsics.checkNotNullParameter(encoder, "encoder");
            Intrinsics.checkNotNullParameter(value, "value");
            InterfaceC21492f interfaceC21492f = descriptor;
            InterfaceC21830d interfaceC21830dMo60114b = encoder.mo60114b(interfaceC21492f);
            SplitPlanDto.m48588b(value, interfaceC21830dMo60114b, interfaceC21492f);
            interfaceC21830dMo60114b.mo60221c(interfaceC21492f);
        }

        @Override // ua0.InterfaceC22137m0
        public final InterfaceC20417b[] childSerializers() {
            InterfaceC20417b interfaceC20417b = SplitPlanDto.f40724h[6];
            C22180v2 c22180v2 = C22180v2.f65818a;
            return new InterfaceC20417b[]{c22180v2, c22180v2, c22180v2, SplitPlanVisualPropertyDto.C13668a.f40746a, SplitPlanAnnotationDto.C13663a.f40718a, c22180v2, interfaceC20417b};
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

    public /* synthetic */ SplitPlanDto(int i11, String str, String str2, String str3, SplitPlanVisualPropertyDto splitPlanVisualPropertyDto, SplitPlanAnnotationDto splitPlanAnnotationDto, String str4, List list, AbstractC22159q2 abstractC22159q2) {
        if (127 != (i11 & 127)) {
            AbstractC22084b2.m70440a(i11, 127, C13665a.f40732a.getDescriptor());
        }
        this.id = str;
        this.sum = str2;
        this.productType = str3;
        this.visualProperties = splitPlanVisualPropertyDto;
        this.annotation = splitPlanAnnotationDto;
        this.constructorSplit = str4;
        this.payments = list;
    }

    /* renamed from: b */
    public static final /* synthetic */ void m48588b(SplitPlanDto self, InterfaceC21830d output, InterfaceC21492f serialDesc) {
        InterfaceC20417b[] interfaceC20417bArr = f40724h;
        output.mo69759s(serialDesc, 0, self.id);
        output.mo69759s(serialDesc, 1, self.sum);
        output.mo69759s(serialDesc, 2, self.productType);
        output.mo69755k(serialDesc, 3, SplitPlanVisualPropertyDto.C13668a.f40746a, self.visualProperties);
        output.mo69755k(serialDesc, 4, SplitPlanAnnotationDto.C13663a.f40718a, self.annotation);
        output.mo69759s(serialDesc, 5, self.constructorSplit);
        output.mo69755k(serialDesc, 6, interfaceC20417bArr[6], self.payments);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SplitPlanDto)) {
            return false;
        }
        SplitPlanDto splitPlanDto = (SplitPlanDto) other;
        return Intrinsics.areEqual(this.id, splitPlanDto.id) && Intrinsics.areEqual(this.sum, splitPlanDto.sum) && Intrinsics.areEqual(this.productType, splitPlanDto.productType) && Intrinsics.areEqual(this.visualProperties, splitPlanDto.visualProperties) && Intrinsics.areEqual(this.annotation, splitPlanDto.annotation) && Intrinsics.areEqual(this.constructorSplit, splitPlanDto.constructorSplit) && Intrinsics.areEqual(this.payments, splitPlanDto.payments);
    }

    public int hashCode() {
        return (((((((((((this.id.hashCode() * 31) + this.sum.hashCode()) * 31) + this.productType.hashCode()) * 31) + this.visualProperties.hashCode()) * 31) + this.annotation.hashCode()) * 31) + this.constructorSplit.hashCode()) * 31) + this.payments.hashCode();
    }

    public String toString() {
        return "SplitPlanDto(id=" + this.id + ", sum=" + this.sum + ", productType=" + this.productType + ", visualProperties=" + this.visualProperties + ", annotation=" + this.annotation + ", constructorSplit=" + this.constructorSplit + ", payments=" + this.payments + ")";
    }
}
