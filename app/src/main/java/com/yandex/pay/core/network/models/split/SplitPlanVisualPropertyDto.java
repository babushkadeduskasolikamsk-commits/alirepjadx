package com.yandex.pay.core.network.models.split;

import com.aliexpress.module.share.service.ShareConstants;
import com.yandex.pay.core.network.models.split.SplitPlanColorsDto;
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
import ua0.C22109g2;
import ua0.C22180v2;
import ua0.InterfaceC22137m0;

@Metadata(m57990d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0019\b\u0087\b\u0018\u0000 52\u00020\u0001:\u0002\u00165BW\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJ'\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR \u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0016\u0010 \u0012\u0004\b#\u0010$\u001a\u0004\b!\u0010\"R \u0010\u0006\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b%\u0010 \u0012\u0004\b'\u0010$\u001a\u0004\b&\u0010\"R \u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b(\u0010)\u0012\u0004\b+\u0010$\u001a\u0004\b*\u0010\u0019R \u0010\t\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b,\u0010)\u0012\u0004\b.\u0010$\u001a\u0004\b-\u0010\u0019R \u0010\n\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b/\u0010)\u0012\u0004\b1\u0010$\u001a\u0004\b0\u0010\u0019R \u0010\u000b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b2\u0010)\u0012\u0004\b4\u0010$\u001a\u0004\b3\u0010\u0019¨\u00066"}, m57991d2 = {"Lcom/yandex/pay/core/network/models/split/SplitPlanVisualPropertyDto;", "", "", "seen0", "Lcom/yandex/pay/core/network/models/split/SplitPlanColorsDto;", "accountColors", "checkout", "", "nextDateDescription", "nextPaymentsDescription", ShareConstants.SHARE_TITLE, "shortTitle", "Lua0/q2;", "serializationConstructorMarker", "<init>", "(ILcom/yandex/pay/core/network/models/split/SplitPlanColorsDto;Lcom/yandex/pay/core/network/models/split/SplitPlanColorsDto;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lua0/q2;)V", "self", "Lta0/d;", "output", "Lsa0/f;", "serialDesc", "", "a", "(Lcom/yandex/pay/core/network/models/split/SplitPlanVisualPropertyDto;Lta0/d;Lsa0/f;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/yandex/pay/core/network/models/split/SplitPlanColorsDto;", "getAccountColors", "()Lcom/yandex/pay/core/network/models/split/SplitPlanColorsDto;", "getAccountColors$annotations", "()V", "b", "getCheckout", "getCheckout$annotations", "c", "Ljava/lang/String;", "getNextDateDescription", "getNextDateDescription$annotations", "d", "getNextPaymentsDescription", "getNextPaymentsDescription$annotations", "e", "getTitle", "getTitle$annotations", "f", "getShortTitle", "getShortTitle$annotations", "Companion", "core-network_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
@Serializable
/* loaded from: classes4.dex */
public final /* data */ class SplitPlanVisualPropertyDto {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final SplitPlanColorsDto accountColors;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final SplitPlanColorsDto checkout;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final String nextDateDescription;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String nextPaymentsDescription;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final String title;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final String shortTitle;

    @Metadata(m57990d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m57991d2 = {"Lcom/yandex/pay/core/network/models/split/SplitPlanVisualPropertyDto$Companion;", "", "<init>", "()V", "Lqa0/b;", "Lcom/yandex/pay/core/network/models/split/SplitPlanVisualPropertyDto;", "serializer", "()Lqa0/b;", "core-network_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
    public static final class Companion {
        public Companion() {
        }

        @NotNull
        public final InterfaceC20417b serializer() {
            return C13668a.f40746a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* renamed from: com.yandex.pay.core.network.models.split.SplitPlanVisualPropertyDto$a */
    public /* synthetic */ class C13668a implements InterfaceC22137m0 {

        /* renamed from: a */
        public static final C13668a f40746a;

        @NotNull
        private static final InterfaceC21492f descriptor;

        static {
            C13668a c13668a = new C13668a();
            f40746a = c13668a;
            C22109g2 c22109g2 = new C22109g2("com.yandex.pay.core.network.models.split.SplitPlanVisualPropertyDto", c13668a, 6);
            c22109g2.m70506o("account_colors", false);
            c22109g2.m70506o("checkout_colors", false);
            c22109g2.m70506o("next_dates_description", false);
            c22109g2.m70506o("next_payments_description", false);
            c22109g2.m70506o(ShareConstants.SHARE_TITLE, false);
            c22109g2.m70506o("short_title", false);
            descriptor = c22109g2;
        }

        @Override // qa0.InterfaceC20416a
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final SplitPlanVisualPropertyDto deserialize(InterfaceC21831e decoder) {
            int i11;
            SplitPlanColorsDto splitPlanColorsDto;
            SplitPlanColorsDto splitPlanColorsDto2;
            String str;
            String str2;
            String str3;
            String strMo60357D;
            Intrinsics.checkNotNullParameter(decoder, "decoder");
            InterfaceC21492f interfaceC21492f = descriptor;
            InterfaceC21829c interfaceC21829cMo60071b = decoder.mo60071b(interfaceC21492f);
            int i12 = 5;
            SplitPlanColorsDto splitPlanColorsDto3 = null;
            if (interfaceC21829cMo60071b.mo60364n()) {
                SplitPlanColorsDto.C13664a c13664a = SplitPlanColorsDto.C13664a.f40723a;
                SplitPlanColorsDto splitPlanColorsDto4 = (SplitPlanColorsDto) interfaceC21829cMo60071b.mo60215u(interfaceC21492f, 0, c13664a, null);
                SplitPlanColorsDto splitPlanColorsDto5 = (SplitPlanColorsDto) interfaceC21829cMo60071b.mo60215u(interfaceC21492f, 1, c13664a, null);
                String strMo60357D2 = interfaceC21829cMo60071b.mo60357D(interfaceC21492f, 2);
                String strMo60357D3 = interfaceC21829cMo60071b.mo60357D(interfaceC21492f, 3);
                String strMo60357D4 = interfaceC21829cMo60071b.mo60357D(interfaceC21492f, 4);
                splitPlanColorsDto2 = splitPlanColorsDto5;
                strMo60357D = interfaceC21829cMo60071b.mo60357D(interfaceC21492f, 5);
                str2 = strMo60357D3;
                str3 = strMo60357D4;
                str = strMo60357D2;
                splitPlanColorsDto = splitPlanColorsDto4;
                i11 = 63;
            } else {
                SplitPlanColorsDto splitPlanColorsDto6 = null;
                String strMo60357D5 = null;
                String strMo60357D6 = null;
                String strMo60357D7 = null;
                String strMo60357D8 = null;
                int i13 = 0;
                boolean z11 = true;
                while (z11) {
                    int iMo60093w = interfaceC21829cMo60071b.mo60093w(interfaceC21492f);
                    switch (iMo60093w) {
                        case -1:
                            i12 = 5;
                            z11 = false;
                            continue;
                        case 0:
                            splitPlanColorsDto3 = (SplitPlanColorsDto) interfaceC21829cMo60071b.mo60215u(interfaceC21492f, 0, SplitPlanColorsDto.C13664a.f40723a, splitPlanColorsDto3);
                            i13 |= 1;
                            i12 = 5;
                            break;
                        case 1:
                            splitPlanColorsDto6 = (SplitPlanColorsDto) interfaceC21829cMo60071b.mo60215u(interfaceC21492f, 1, SplitPlanColorsDto.C13664a.f40723a, splitPlanColorsDto6);
                            i13 |= 2;
                            break;
                        case 2:
                            strMo60357D5 = interfaceC21829cMo60071b.mo60357D(interfaceC21492f, 2);
                            i13 |= 4;
                            break;
                        case 3:
                            strMo60357D6 = interfaceC21829cMo60071b.mo60357D(interfaceC21492f, 3);
                            i13 |= 8;
                            break;
                        case 4:
                            strMo60357D7 = interfaceC21829cMo60071b.mo60357D(interfaceC21492f, 4);
                            i13 |= 16;
                            break;
                        case 5:
                            strMo60357D8 = interfaceC21829cMo60071b.mo60357D(interfaceC21492f, i12);
                            i13 |= 32;
                            break;
                        default:
                            throw new UnknownFieldException(iMo60093w);
                    }
                }
                i11 = i13;
                splitPlanColorsDto = splitPlanColorsDto3;
                splitPlanColorsDto2 = splitPlanColorsDto6;
                str = strMo60357D5;
                str2 = strMo60357D6;
                str3 = strMo60357D7;
                strMo60357D = strMo60357D8;
            }
            interfaceC21829cMo60071b.mo60072c(interfaceC21492f);
            return new SplitPlanVisualPropertyDto(i11, splitPlanColorsDto, splitPlanColorsDto2, str, str2, str3, strMo60357D, null);
        }

        @Override // qa0.InterfaceC20427l
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final void serialize(InterfaceC21832f encoder, SplitPlanVisualPropertyDto value) {
            Intrinsics.checkNotNullParameter(encoder, "encoder");
            Intrinsics.checkNotNullParameter(value, "value");
            InterfaceC21492f interfaceC21492f = descriptor;
            InterfaceC21830d interfaceC21830dMo60114b = encoder.mo60114b(interfaceC21492f);
            SplitPlanVisualPropertyDto.m48603a(value, interfaceC21830dMo60114b, interfaceC21492f);
            interfaceC21830dMo60114b.mo60221c(interfaceC21492f);
        }

        @Override // ua0.InterfaceC22137m0
        public final InterfaceC20417b[] childSerializers() {
            SplitPlanColorsDto.C13664a c13664a = SplitPlanColorsDto.C13664a.f40723a;
            C22180v2 c22180v2 = C22180v2.f65818a;
            return new InterfaceC20417b[]{c13664a, c13664a, c22180v2, c22180v2, c22180v2, c22180v2};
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

    public /* synthetic */ SplitPlanVisualPropertyDto(int i11, SplitPlanColorsDto splitPlanColorsDto, SplitPlanColorsDto splitPlanColorsDto2, String str, String str2, String str3, String str4, AbstractC22159q2 abstractC22159q2) {
        if (63 != (i11 & 63)) {
            AbstractC22084b2.m70440a(i11, 63, C13668a.f40746a.getDescriptor());
        }
        this.accountColors = splitPlanColorsDto;
        this.checkout = splitPlanColorsDto2;
        this.nextDateDescription = str;
        this.nextPaymentsDescription = str2;
        this.title = str3;
        this.shortTitle = str4;
    }

    /* renamed from: a */
    public static final /* synthetic */ void m48603a(SplitPlanVisualPropertyDto self, InterfaceC21830d output, InterfaceC21492f serialDesc) {
        SplitPlanColorsDto.C13664a c13664a = SplitPlanColorsDto.C13664a.f40723a;
        output.mo69755k(serialDesc, 0, c13664a, self.accountColors);
        output.mo69755k(serialDesc, 1, c13664a, self.checkout);
        output.mo69759s(serialDesc, 2, self.nextDateDescription);
        output.mo69759s(serialDesc, 3, self.nextPaymentsDescription);
        output.mo69759s(serialDesc, 4, self.title);
        output.mo69759s(serialDesc, 5, self.shortTitle);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SplitPlanVisualPropertyDto)) {
            return false;
        }
        SplitPlanVisualPropertyDto splitPlanVisualPropertyDto = (SplitPlanVisualPropertyDto) other;
        return Intrinsics.areEqual(this.accountColors, splitPlanVisualPropertyDto.accountColors) && Intrinsics.areEqual(this.checkout, splitPlanVisualPropertyDto.checkout) && Intrinsics.areEqual(this.nextDateDescription, splitPlanVisualPropertyDto.nextDateDescription) && Intrinsics.areEqual(this.nextPaymentsDescription, splitPlanVisualPropertyDto.nextPaymentsDescription) && Intrinsics.areEqual(this.title, splitPlanVisualPropertyDto.title) && Intrinsics.areEqual(this.shortTitle, splitPlanVisualPropertyDto.shortTitle);
    }

    public int hashCode() {
        return (((((((((this.accountColors.hashCode() * 31) + this.checkout.hashCode()) * 31) + this.nextDateDescription.hashCode()) * 31) + this.nextPaymentsDescription.hashCode()) * 31) + this.title.hashCode()) * 31) + this.shortTitle.hashCode();
    }

    public String toString() {
        return "SplitPlanVisualPropertyDto(accountColors=" + this.accountColors + ", checkout=" + this.checkout + ", nextDateDescription=" + this.nextDateDescription + ", nextPaymentsDescription=" + this.nextPaymentsDescription + ", title=" + this.title + ", shortTitle=" + this.shortTitle + ")";
    }
}
