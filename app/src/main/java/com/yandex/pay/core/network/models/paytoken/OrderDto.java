package com.yandex.pay.core.network.models.paytoken;

import com.p125uc.webview.export.cyclone.StatAction;
import com.yandex.pay.core.network.models.paytoken.OrderItemDto;
import com.yandex.pay.core.network.models.paytoken.OrderTotalDto;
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
import ua0.C22180v2;
import ua0.InterfaceC22137m0;

@Metadata(m57990d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0087\b\u0018\u0000 -2\u00020\u0001:\u0002\u001f-B?\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR \u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001f\u0010 \u0012\u0004\b\"\u0010#\u001a\u0004\b!\u0010\u0018R \u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0015\u0010$\u0012\u0004\b'\u0010#\u001a\u0004\b%\u0010&R(\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b(\u0010)\u0012\u0004\b,\u0010#\u001a\u0004\b*\u0010+¨\u0006."}, m57991d2 = {"Lcom/yandex/pay/core/network/models/paytoken/OrderDto;", "", "", "seen0", "", "orderId", "Lcom/yandex/pay/core/network/models/paytoken/OrderTotalDto;", StatAction.KEY_TOTAL, "", "Lcom/yandex/pay/core/network/models/paytoken/OrderItemDto;", "items", "Lua0/q2;", "serializationConstructorMarker", "<init>", "(ILjava/lang/String;Lcom/yandex/pay/core/network/models/paytoken/OrderTotalDto;Ljava/util/List;Lua0/q2;)V", "self", "Lta0/d;", "output", "Lsa0/f;", "serialDesc", "", "b", "(Lcom/yandex/pay/core/network/models/paytoken/OrderDto;Lta0/d;Lsa0/f;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getOrderId", "getOrderId$annotations", "()V", "Lcom/yandex/pay/core/network/models/paytoken/OrderTotalDto;", "getTotal", "()Lcom/yandex/pay/core/network/models/paytoken/OrderTotalDto;", "getTotal$annotations", "c", "Ljava/util/List;", "getItems", "()Ljava/util/List;", "getItems$annotations", "Companion", "core-network_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
@Serializable
/* loaded from: classes4.dex */
public final /* data */ class OrderDto {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: d */
    public static final InterfaceC20417b[] f40631d = {null, null, new C22101f(OrderItemDto.C13646a.f40640a)};

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String orderId;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final OrderTotalDto total;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final List items;

    @Metadata(m57990d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m57991d2 = {"Lcom/yandex/pay/core/network/models/paytoken/OrderDto$Companion;", "", "<init>", "()V", "Lqa0/b;", "Lcom/yandex/pay/core/network/models/paytoken/OrderDto;", "serializer", "()Lqa0/b;", "core-network_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
    public static final class Companion {
        public Companion() {
        }

        @NotNull
        public final InterfaceC20417b serializer() {
            return C13645a.f40635a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* renamed from: com.yandex.pay.core.network.models.paytoken.OrderDto$a */
    public /* synthetic */ class C13645a implements InterfaceC22137m0 {

        /* renamed from: a */
        public static final C13645a f40635a;

        @NotNull
        private static final InterfaceC21492f descriptor;

        static {
            C13645a c13645a = new C13645a();
            f40635a = c13645a;
            C22109g2 c22109g2 = new C22109g2("com.yandex.pay.core.network.models.paytoken.OrderDto", c13645a, 3);
            c22109g2.m70506o("id", false);
            c22109g2.m70506o(StatAction.KEY_TOTAL, false);
            c22109g2.m70506o("items", true);
            descriptor = c22109g2;
        }

        @Override // qa0.InterfaceC20416a
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final OrderDto deserialize(InterfaceC21831e decoder) {
            int i11;
            String str;
            OrderTotalDto orderTotalDto;
            List list;
            Intrinsics.checkNotNullParameter(decoder, "decoder");
            InterfaceC21492f interfaceC21492f = descriptor;
            InterfaceC21829c interfaceC21829cMo60071b = decoder.mo60071b(interfaceC21492f);
            InterfaceC20417b[] interfaceC20417bArr = OrderDto.f40631d;
            String strMo60357D = null;
            if (interfaceC21829cMo60071b.mo60364n()) {
                String strMo60357D2 = interfaceC21829cMo60071b.mo60357D(interfaceC21492f, 0);
                OrderTotalDto orderTotalDto2 = (OrderTotalDto) interfaceC21829cMo60071b.mo60215u(interfaceC21492f, 1, OrderTotalDto.C13648a.f40647a, null);
                list = (List) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 2, interfaceC20417bArr[2], null);
                str = strMo60357D2;
                orderTotalDto = orderTotalDto2;
                i11 = 7;
            } else {
                OrderTotalDto orderTotalDto3 = null;
                List list2 = null;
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
                        orderTotalDto3 = (OrderTotalDto) interfaceC21829cMo60071b.mo60215u(interfaceC21492f, 1, OrderTotalDto.C13648a.f40647a, orderTotalDto3);
                        i12 |= 2;
                    } else {
                        if (iMo60093w != 2) {
                            throw new UnknownFieldException(iMo60093w);
                        }
                        list2 = (List) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 2, interfaceC20417bArr[2], list2);
                        i12 |= 4;
                    }
                }
                i11 = i12;
                str = strMo60357D;
                orderTotalDto = orderTotalDto3;
                list = list2;
            }
            interfaceC21829cMo60071b.mo60072c(interfaceC21492f);
            return new OrderDto(i11, str, orderTotalDto, list, null);
        }

        @Override // qa0.InterfaceC20427l
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final void serialize(InterfaceC21832f encoder, OrderDto value) {
            Intrinsics.checkNotNullParameter(encoder, "encoder");
            Intrinsics.checkNotNullParameter(value, "value");
            InterfaceC21492f interfaceC21492f = descriptor;
            InterfaceC21830d interfaceC21830dMo60114b = encoder.mo60114b(interfaceC21492f);
            OrderDto.m48493b(value, interfaceC21830dMo60114b, interfaceC21492f);
            interfaceC21830dMo60114b.mo60221c(interfaceC21492f);
        }

        @Override // ua0.InterfaceC22137m0
        public final InterfaceC20417b[] childSerializers() {
            return new InterfaceC20417b[]{C22180v2.f65818a, OrderTotalDto.C13648a.f40647a, AbstractC20722a.m66310u(OrderDto.f40631d[2])};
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

    public /* synthetic */ OrderDto(int i11, String str, OrderTotalDto orderTotalDto, List list, AbstractC22159q2 abstractC22159q2) {
        if (3 != (i11 & 3)) {
            AbstractC22084b2.m70440a(i11, 3, C13645a.f40635a.getDescriptor());
        }
        this.orderId = str;
        this.total = orderTotalDto;
        if ((i11 & 4) == 0) {
            this.items = null;
        } else {
            this.items = list;
        }
    }

    /* renamed from: b */
    public static final /* synthetic */ void m48493b(OrderDto self, InterfaceC21830d output, InterfaceC21492f serialDesc) {
        InterfaceC20417b[] interfaceC20417bArr = f40631d;
        output.mo69759s(serialDesc, 0, self.orderId);
        output.mo69755k(serialDesc, 1, OrderTotalDto.C13648a.f40647a, self.total);
        if (!output.mo60133u(serialDesc, 2) && self.items == null) {
            return;
        }
        output.mo60156D(serialDesc, 2, interfaceC20417bArr[2], self.items);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrderDto)) {
            return false;
        }
        OrderDto orderDto = (OrderDto) other;
        return Intrinsics.areEqual(this.orderId, orderDto.orderId) && Intrinsics.areEqual(this.total, orderDto.total) && Intrinsics.areEqual(this.items, orderDto.items);
    }

    public int hashCode() {
        int iHashCode = ((this.orderId.hashCode() * 31) + this.total.hashCode()) * 31;
        List list = this.items;
        return iHashCode + (list == null ? 0 : list.hashCode());
    }

    public String toString() {
        return "OrderDto(orderId=" + this.orderId + ", total=" + this.total + ", items=" + this.items + ")";
    }
}
