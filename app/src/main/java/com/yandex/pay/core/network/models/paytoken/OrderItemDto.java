package com.yandex.pay.core.network.models.paytoken;

import com.google.firebase.messaging.Constants;
import com.yandex.pay.core.network.models.paytoken.OrderItemQuantityDto;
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

@Metadata(m57990d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0087\b\u0018\u0000 -2\u00020\u0001:\u0002\u0014-BC\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ'\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR \u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0014\u0010\u001e\u0012\u0004\b \u0010!\u001a\u0004\b\u001f\u0010\u0017R \u0010\u0006\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\"\u0010\u001e\u0012\u0004\b$\u0010!\u001a\u0004\b#\u0010\u0017R\"\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b%\u0010\u001e\u0012\u0004\b'\u0010!\u001a\u0004\b&\u0010\u0017R\"\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b(\u0010)\u0012\u0004\b,\u0010!\u001a\u0004\b*\u0010+¨\u0006."}, m57991d2 = {"Lcom/yandex/pay/core/network/models/paytoken/OrderItemDto;", "", "", "seen0", "", Constants.ScionAnalytics.PARAM_LABEL, "amount", "type", "Lcom/yandex/pay/core/network/models/paytoken/OrderItemQuantityDto;", "quantity", "Lua0/q2;", "serializationConstructorMarker", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/yandex/pay/core/network/models/paytoken/OrderItemQuantityDto;Lua0/q2;)V", "self", "Lta0/d;", "output", "Lsa0/f;", "serialDesc", "", "a", "(Lcom/yandex/pay/core/network/models/paytoken/OrderItemDto;Lta0/d;Lsa0/f;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getLabel", "getLabel$annotations", "()V", "b", "getAmount", "getAmount$annotations", "c", "getType", "getType$annotations", "d", "Lcom/yandex/pay/core/network/models/paytoken/OrderItemQuantityDto;", "getQuantity", "()Lcom/yandex/pay/core/network/models/paytoken/OrderItemQuantityDto;", "getQuantity$annotations", "Companion", "core-network_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
@Serializable
/* loaded from: classes4.dex */
public final /* data */ class OrderItemDto {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String label;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final String amount;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final String type;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final OrderItemQuantityDto quantity;

    @Metadata(m57990d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m57991d2 = {"Lcom/yandex/pay/core/network/models/paytoken/OrderItemDto$Companion;", "", "<init>", "()V", "Lqa0/b;", "Lcom/yandex/pay/core/network/models/paytoken/OrderItemDto;", "serializer", "()Lqa0/b;", "core-network_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
    public static final class Companion {
        public Companion() {
        }

        @NotNull
        public final InterfaceC20417b serializer() {
            return C13646a.f40640a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* renamed from: com.yandex.pay.core.network.models.paytoken.OrderItemDto$a */
    public /* synthetic */ class C13646a implements InterfaceC22137m0 {

        /* renamed from: a */
        public static final C13646a f40640a;

        @NotNull
        private static final InterfaceC21492f descriptor;

        static {
            C13646a c13646a = new C13646a();
            f40640a = c13646a;
            C22109g2 c22109g2 = new C22109g2("com.yandex.pay.core.network.models.paytoken.OrderItemDto", c13646a, 4);
            c22109g2.m70506o(Constants.ScionAnalytics.PARAM_LABEL, false);
            c22109g2.m70506o("amount", false);
            c22109g2.m70506o("type", true);
            c22109g2.m70506o("quantity", true);
            descriptor = c22109g2;
        }

        @Override // qa0.InterfaceC20416a
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final OrderItemDto deserialize(InterfaceC21831e decoder) {
            int i11;
            String str;
            String str2;
            String str3;
            OrderItemQuantityDto orderItemQuantityDto;
            Intrinsics.checkNotNullParameter(decoder, "decoder");
            InterfaceC21492f interfaceC21492f = descriptor;
            InterfaceC21829c interfaceC21829cMo60071b = decoder.mo60071b(interfaceC21492f);
            String strMo60357D = null;
            if (interfaceC21829cMo60071b.mo60364n()) {
                String strMo60357D2 = interfaceC21829cMo60071b.mo60357D(interfaceC21492f, 0);
                String strMo60357D3 = interfaceC21829cMo60071b.mo60357D(interfaceC21492f, 1);
                String str4 = (String) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 2, C22180v2.f65818a, null);
                str = strMo60357D2;
                orderItemQuantityDto = (OrderItemQuantityDto) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 3, OrderItemQuantityDto.C13647a.f40643a, null);
                str3 = str4;
                str2 = strMo60357D3;
                i11 = 15;
            } else {
                String strMo60357D4 = null;
                String str5 = null;
                OrderItemQuantityDto orderItemQuantityDto2 = null;
                int i12 = 0;
                boolean z11 = true;
                while (z11) {
                    int iMo60093w = interfaceC21829cMo60071b.mo60093w(interfaceC21492f);
                    if (iMo60093w == -1) {
                        z11 = false;
                    } else if (iMo60093w == 0) {
                        strMo60357D = interfaceC21829cMo60071b.mo60357D(interfaceC21492f, 0);
                        i12 |= 1;
                    } else if (iMo60093w == 1) {
                        strMo60357D4 = interfaceC21829cMo60071b.mo60357D(interfaceC21492f, 1);
                        i12 |= 2;
                    } else if (iMo60093w == 2) {
                        str5 = (String) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 2, C22180v2.f65818a, str5);
                        i12 |= 4;
                    } else {
                        if (iMo60093w != 3) {
                            throw new UnknownFieldException(iMo60093w);
                        }
                        orderItemQuantityDto2 = (OrderItemQuantityDto) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 3, OrderItemQuantityDto.C13647a.f40643a, orderItemQuantityDto2);
                        i12 |= 8;
                    }
                }
                i11 = i12;
                str = strMo60357D;
                str2 = strMo60357D4;
                str3 = str5;
                orderItemQuantityDto = orderItemQuantityDto2;
            }
            interfaceC21829cMo60071b.mo60072c(interfaceC21492f);
            return new OrderItemDto(i11, str, str2, str3, orderItemQuantityDto, null);
        }

        @Override // qa0.InterfaceC20427l
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final void serialize(InterfaceC21832f encoder, OrderItemDto value) {
            Intrinsics.checkNotNullParameter(encoder, "encoder");
            Intrinsics.checkNotNullParameter(value, "value");
            InterfaceC21492f interfaceC21492f = descriptor;
            InterfaceC21830d interfaceC21830dMo60114b = encoder.mo60114b(interfaceC21492f);
            OrderItemDto.m48496a(value, interfaceC21830dMo60114b, interfaceC21492f);
            interfaceC21830dMo60114b.mo60221c(interfaceC21492f);
        }

        @Override // ua0.InterfaceC22137m0
        public final InterfaceC20417b[] childSerializers() {
            C22180v2 c22180v2 = C22180v2.f65818a;
            return new InterfaceC20417b[]{c22180v2, c22180v2, AbstractC20722a.m66310u(c22180v2), AbstractC20722a.m66310u(OrderItemQuantityDto.C13647a.f40643a)};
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

    public /* synthetic */ OrderItemDto(int i11, String str, String str2, String str3, OrderItemQuantityDto orderItemQuantityDto, AbstractC22159q2 abstractC22159q2) {
        if (3 != (i11 & 3)) {
            AbstractC22084b2.m70440a(i11, 3, C13646a.f40640a.getDescriptor());
        }
        this.label = str;
        this.amount = str2;
        if ((i11 & 4) == 0) {
            this.type = null;
        } else {
            this.type = str3;
        }
        if ((i11 & 8) == 0) {
            this.quantity = null;
        } else {
            this.quantity = orderItemQuantityDto;
        }
    }

    /* renamed from: a */
    public static final /* synthetic */ void m48496a(OrderItemDto self, InterfaceC21830d output, InterfaceC21492f serialDesc) {
        output.mo69759s(serialDesc, 0, self.label);
        output.mo69759s(serialDesc, 1, self.amount);
        if (output.mo60133u(serialDesc, 2) || self.type != null) {
            output.mo60156D(serialDesc, 2, C22180v2.f65818a, self.type);
        }
        if (!output.mo60133u(serialDesc, 3) && self.quantity == null) {
            return;
        }
        output.mo60156D(serialDesc, 3, OrderItemQuantityDto.C13647a.f40643a, self.quantity);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrderItemDto)) {
            return false;
        }
        OrderItemDto orderItemDto = (OrderItemDto) other;
        return Intrinsics.areEqual(this.label, orderItemDto.label) && Intrinsics.areEqual(this.amount, orderItemDto.amount) && Intrinsics.areEqual(this.type, orderItemDto.type) && Intrinsics.areEqual(this.quantity, orderItemDto.quantity);
    }

    public int hashCode() {
        int iHashCode = ((this.label.hashCode() * 31) + this.amount.hashCode()) * 31;
        String str = this.type;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        OrderItemQuantityDto orderItemQuantityDto = this.quantity;
        return iHashCode2 + (orderItemQuantityDto != null ? orderItemQuantityDto.hashCode() : 0);
    }

    public String toString() {
        return "OrderItemDto(label=" + this.label + ", amount=" + this.amount + ", type=" + this.type + ", quantity=" + this.quantity + ")";
    }
}
