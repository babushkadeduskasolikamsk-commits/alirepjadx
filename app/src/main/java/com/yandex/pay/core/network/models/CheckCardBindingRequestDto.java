package com.yandex.pay.core.network.models;

import com.yandex.pay.core.network.models.cards.PurchaseToken;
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
import ua0.InterfaceC22137m0;

@Metadata(m57990d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u0000 \u001f2\u00020\u0001:\u0002\u0010\u001fB%\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ'\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR \u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0010\u0010\u001b\u0012\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001c\u0010\u0014¨\u0006 "}, m57991d2 = {"Lcom/yandex/pay/core/network/models/CheckCardBindingRequestDto;", "", "", "seen0", "Lcom/yandex/pay/core/network/models/cards/PurchaseToken;", "purchaseToken", "Lua0/q2;", "serializationConstructorMarker", "<init>", "(ILjava/lang/String;Lua0/q2;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "self", "Lta0/d;", "output", "Lsa0/f;", "serialDesc", "", "a", "(Lcom/yandex/pay/core/network/models/CheckCardBindingRequestDto;Lta0/d;Lsa0/f;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getPurchaseToken-ObkHFu8", "getPurchaseToken-ObkHFu8$annotations", "()V", "Companion", "core-network_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
@Serializable
/* loaded from: classes4.dex */
public final /* data */ class CheckCardBindingRequestDto {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String purchaseToken;

    @Metadata(m57990d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m57991d2 = {"Lcom/yandex/pay/core/network/models/CheckCardBindingRequestDto$Companion;", "", "<init>", "()V", "Lqa0/b;", "Lcom/yandex/pay/core/network/models/CheckCardBindingRequestDto;", "serializer", "()Lqa0/b;", "core-network_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
    public static final class Companion {
        public Companion() {
        }

        @NotNull
        public final InterfaceC20417b serializer() {
            return C13550a.f40257a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* renamed from: com.yandex.pay.core.network.models.CheckCardBindingRequestDto$a */
    public /* synthetic */ class C13550a implements InterfaceC22137m0 {

        /* renamed from: a */
        public static final C13550a f40257a;

        @NotNull
        private static final InterfaceC21492f descriptor;

        static {
            C13550a c13550a = new C13550a();
            f40257a = c13550a;
            C22109g2 c22109g2 = new C22109g2("com.yandex.pay.core.network.models.CheckCardBindingRequestDto", c13550a, 1);
            c22109g2.m70506o("purchase_token", false);
            descriptor = c22109g2;
        }

        @Override // qa0.InterfaceC20416a
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CheckCardBindingRequestDto deserialize(InterfaceC21831e decoder) {
            String value;
            Intrinsics.checkNotNullParameter(decoder, "decoder");
            InterfaceC21492f interfaceC21492f = descriptor;
            InterfaceC21829c interfaceC21829cMo60071b = decoder.mo60071b(interfaceC21492f);
            int i11 = 1;
            AbstractC22159q2 abstractC22159q2 = null;
            byte b11 = 0;
            if (interfaceC21829cMo60071b.mo60364n()) {
                PurchaseToken purchaseToken = (PurchaseToken) interfaceC21829cMo60071b.mo60215u(interfaceC21492f, 0, PurchaseToken.C13620a.f40550a, null);
                value = purchaseToken != null ? purchaseToken.getValue() : null;
            } else {
                value = null;
                boolean z11 = true;
                int i12 = 0;
                while (z11) {
                    int iMo60093w = interfaceC21829cMo60071b.mo60093w(interfaceC21492f);
                    if (iMo60093w == -1) {
                        z11 = false;
                    } else {
                        if (iMo60093w != 0) {
                            throw new UnknownFieldException(iMo60093w);
                        }
                        PurchaseToken purchaseToken2 = (PurchaseToken) interfaceC21829cMo60071b.mo60215u(interfaceC21492f, 0, PurchaseToken.C13620a.f40550a, value != null ? PurchaseToken.m48359a(value) : null);
                        value = purchaseToken2 != null ? purchaseToken2.getValue() : null;
                        i12 = 1;
                    }
                }
                i11 = i12;
            }
            interfaceC21829cMo60071b.mo60072c(interfaceC21492f);
            return new CheckCardBindingRequestDto(i11, value, abstractC22159q2, b11 == true ? 1 : 0);
        }

        @Override // qa0.InterfaceC20427l
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final void serialize(InterfaceC21832f encoder, CheckCardBindingRequestDto value) {
            Intrinsics.checkNotNullParameter(encoder, "encoder");
            Intrinsics.checkNotNullParameter(value, "value");
            InterfaceC21492f interfaceC21492f = descriptor;
            InterfaceC21830d interfaceC21830dMo60114b = encoder.mo60114b(interfaceC21492f);
            CheckCardBindingRequestDto.m48099a(value, interfaceC21830dMo60114b, interfaceC21492f);
            interfaceC21830dMo60114b.mo60221c(interfaceC21492f);
        }

        @Override // ua0.InterfaceC22137m0
        public final InterfaceC20417b[] childSerializers() {
            return new InterfaceC20417b[]{PurchaseToken.C13620a.f40550a};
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

    public /* synthetic */ CheckCardBindingRequestDto(int i11, String str, AbstractC22159q2 abstractC22159q2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i11, str, abstractC22159q2);
    }

    /* renamed from: a */
    public static final /* synthetic */ void m48099a(CheckCardBindingRequestDto self, InterfaceC21830d output, InterfaceC21492f serialDesc) {
        output.mo69755k(serialDesc, 0, PurchaseToken.C13620a.f40550a, PurchaseToken.m48359a(self.purchaseToken));
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof CheckCardBindingRequestDto) && PurchaseToken.m48362d(this.purchaseToken, ((CheckCardBindingRequestDto) other).purchaseToken);
    }

    public int hashCode() {
        return PurchaseToken.m48363e(this.purchaseToken);
    }

    public String toString() {
        return "CheckCardBindingRequestDto(purchaseToken=" + PurchaseToken.m48364f(this.purchaseToken) + ")";
    }

    public /* synthetic */ CheckCardBindingRequestDto(int i11, String str, AbstractC22159q2 abstractC22159q2) {
        if (1 != (i11 & 1)) {
            AbstractC22084b2.m70440a(i11, 1, C13550a.f40257a.getDescriptor());
        }
        this.purchaseToken = str;
    }
}
