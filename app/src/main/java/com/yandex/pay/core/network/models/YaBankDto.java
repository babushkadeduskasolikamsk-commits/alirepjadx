package com.yandex.pay.core.network.models;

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
import ua0.C22116i;
import ua0.InterfaceC22137m0;

@Metadata(m57990d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0015\b\u0087\b\u0018\u0000 *2\u00020\u0001:\u0002\u0014*BM\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ'\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001c\u001a\u00020\u00042\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\"\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0014\u0010\u001e\u0012\u0004\b \u0010!\u001a\u0004\b\u0005\u0010\u001fR\"\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\"\u0010\u001e\u0012\u0004\b#\u0010!\u001a\u0004\b\u0006\u0010\u001fR\"\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b$\u0010\u001e\u0012\u0004\b%\u0010!\u001a\u0004\b\u0007\u0010\u001fR\"\u0010\b\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b&\u0010\u001e\u0012\u0004\b'\u0010!\u001a\u0004\b\b\u0010\u001fR\"\u0010\t\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b(\u0010\u001e\u0012\u0004\b)\u0010!\u001a\u0004\b\t\u0010\u001f¨\u0006+"}, m57991d2 = {"Lcom/yandex/pay/core/network/models/YaBankDto;", "", "", "seen0", "", "isYaBank", "isSplit", "isPlus", "isOwner", "isPro", "Lua0/q2;", "serializationConstructorMarker", "<init>", "(ILjava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Lua0/q2;)V", "self", "Lta0/d;", "output", "Lsa0/f;", "serialDesc", "", "a", "(Lcom/yandex/pay/core/network/models/YaBankDto;Lta0/d;Lsa0/f;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "isYaBank$annotations", "()V", "b", "isSplit$annotations", "c", "isPlus$annotations", "d", "isOwner$annotations", "e", "isPro$annotations", "Companion", "core-network_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
@Serializable
/* loaded from: classes4.dex */
public final /* data */ class YaBankDto {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final Boolean isYaBank;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final Boolean isSplit;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final Boolean isPlus;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final Boolean isOwner;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final Boolean isPro;

    @Metadata(m57990d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m57991d2 = {"Lcom/yandex/pay/core/network/models/YaBankDto$Companion;", "", "<init>", "()V", "Lqa0/b;", "Lcom/yandex/pay/core/network/models/YaBankDto;", "serializer", "()Lqa0/b;", "core-network_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
    public static final class Companion {
        public Companion() {
        }

        @NotNull
        public final InterfaceC20417b serializer() {
            return C13610a.f40523a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* renamed from: com.yandex.pay.core.network.models.YaBankDto$a */
    public /* synthetic */ class C13610a implements InterfaceC22137m0 {

        /* renamed from: a */
        public static final C13610a f40523a;

        @NotNull
        private static final InterfaceC21492f descriptor;

        static {
            C13610a c13610a = new C13610a();
            f40523a = c13610a;
            C22109g2 c22109g2 = new C22109g2("com.yandex.pay.core.network.models.YaBankDto", c13610a, 5);
            c22109g2.m70506o("is_yabank", false);
            c22109g2.m70506o("is_split", false);
            c22109g2.m70506o("is_plus", false);
            c22109g2.m70506o("is_owner", false);
            c22109g2.m70506o("is_pro", false);
            descriptor = c22109g2;
        }

        @Override // qa0.InterfaceC20416a
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final YaBankDto deserialize(InterfaceC21831e decoder) {
            int i11;
            Boolean bool;
            Boolean bool2;
            Boolean bool3;
            Boolean bool4;
            Boolean bool5;
            Intrinsics.checkNotNullParameter(decoder, "decoder");
            InterfaceC21492f interfaceC21492f = descriptor;
            InterfaceC21829c interfaceC21829cMo60071b = decoder.mo60071b(interfaceC21492f);
            Boolean bool6 = null;
            if (interfaceC21829cMo60071b.mo60364n()) {
                C22116i c22116i = C22116i.f65724a;
                Boolean bool7 = (Boolean) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 0, c22116i, null);
                Boolean bool8 = (Boolean) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 1, c22116i, null);
                Boolean bool9 = (Boolean) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 2, c22116i, null);
                Boolean bool10 = (Boolean) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 3, c22116i, null);
                bool5 = (Boolean) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 4, c22116i, null);
                bool4 = bool10;
                bool3 = bool9;
                bool2 = bool8;
                bool = bool7;
                i11 = 31;
            } else {
                Boolean bool11 = null;
                Boolean bool12 = null;
                Boolean bool13 = null;
                Boolean bool14 = null;
                int i12 = 0;
                boolean z11 = true;
                while (z11) {
                    int iMo60093w = interfaceC21829cMo60071b.mo60093w(interfaceC21492f);
                    if (iMo60093w == -1) {
                        z11 = false;
                    } else if (iMo60093w == 0) {
                        bool6 = (Boolean) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 0, C22116i.f65724a, bool6);
                        i12 |= 1;
                    } else if (iMo60093w == 1) {
                        bool11 = (Boolean) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 1, C22116i.f65724a, bool11);
                        i12 |= 2;
                    } else if (iMo60093w == 2) {
                        bool12 = (Boolean) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 2, C22116i.f65724a, bool12);
                        i12 |= 4;
                    } else if (iMo60093w == 3) {
                        bool13 = (Boolean) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 3, C22116i.f65724a, bool13);
                        i12 |= 8;
                    } else {
                        if (iMo60093w != 4) {
                            throw new UnknownFieldException(iMo60093w);
                        }
                        bool14 = (Boolean) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 4, C22116i.f65724a, bool14);
                        i12 |= 16;
                    }
                }
                i11 = i12;
                bool = bool6;
                bool2 = bool11;
                bool3 = bool12;
                bool4 = bool13;
                bool5 = bool14;
            }
            interfaceC21829cMo60071b.mo60072c(interfaceC21492f);
            return new YaBankDto(i11, bool, bool2, bool3, bool4, bool5, null);
        }

        @Override // qa0.InterfaceC20427l
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final void serialize(InterfaceC21832f encoder, YaBankDto value) {
            Intrinsics.checkNotNullParameter(encoder, "encoder");
            Intrinsics.checkNotNullParameter(value, "value");
            InterfaceC21492f interfaceC21492f = descriptor;
            InterfaceC21830d interfaceC21830dMo60114b = encoder.mo60114b(interfaceC21492f);
            YaBankDto.m48305a(value, interfaceC21830dMo60114b, interfaceC21492f);
            interfaceC21830dMo60114b.mo60221c(interfaceC21492f);
        }

        @Override // ua0.InterfaceC22137m0
        public final InterfaceC20417b[] childSerializers() {
            C22116i c22116i = C22116i.f65724a;
            return new InterfaceC20417b[]{AbstractC20722a.m66310u(c22116i), AbstractC20722a.m66310u(c22116i), AbstractC20722a.m66310u(c22116i), AbstractC20722a.m66310u(c22116i), AbstractC20722a.m66310u(c22116i)};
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

    public /* synthetic */ YaBankDto(int i11, Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, Boolean bool5, AbstractC22159q2 abstractC22159q2) {
        if (31 != (i11 & 31)) {
            AbstractC22084b2.m70440a(i11, 31, C13610a.f40523a.getDescriptor());
        }
        this.isYaBank = bool;
        this.isSplit = bool2;
        this.isPlus = bool3;
        this.isOwner = bool4;
        this.isPro = bool5;
    }

    /* renamed from: a */
    public static final /* synthetic */ void m48305a(YaBankDto self, InterfaceC21830d output, InterfaceC21492f serialDesc) {
        C22116i c22116i = C22116i.f65724a;
        output.mo60156D(serialDesc, 0, c22116i, self.isYaBank);
        output.mo60156D(serialDesc, 1, c22116i, self.isSplit);
        output.mo60156D(serialDesc, 2, c22116i, self.isPlus);
        output.mo60156D(serialDesc, 3, c22116i, self.isOwner);
        output.mo60156D(serialDesc, 4, c22116i, self.isPro);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof YaBankDto)) {
            return false;
        }
        YaBankDto yaBankDto = (YaBankDto) other;
        return Intrinsics.areEqual(this.isYaBank, yaBankDto.isYaBank) && Intrinsics.areEqual(this.isSplit, yaBankDto.isSplit) && Intrinsics.areEqual(this.isPlus, yaBankDto.isPlus) && Intrinsics.areEqual(this.isOwner, yaBankDto.isOwner) && Intrinsics.areEqual(this.isPro, yaBankDto.isPro);
    }

    public int hashCode() {
        Boolean bool = this.isYaBank;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Boolean bool2 = this.isSplit;
        int iHashCode2 = (iHashCode + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.isPlus;
        int iHashCode3 = (iHashCode2 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Boolean bool4 = this.isOwner;
        int iHashCode4 = (iHashCode3 + (bool4 == null ? 0 : bool4.hashCode())) * 31;
        Boolean bool5 = this.isPro;
        return iHashCode4 + (bool5 != null ? bool5.hashCode() : 0);
    }

    public String toString() {
        return "YaBankDto(isYaBank=" + this.isYaBank + ", isSplit=" + this.isSplit + ", isPlus=" + this.isPlus + ", isOwner=" + this.isOwner + ", isPro=" + this.isPro + ")";
    }
}
