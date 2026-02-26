package com.yandex.pay.core.network.models;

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
import ua0.C22178v0;
import ua0.C22180v2;
import ua0.InterfaceC22137m0;

@Metadata(m57990d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0087\b\u0018\u0000 +*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0002\u001f+B7\b\u0010\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00018\u0000\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJK\u0010\u0015\u001a\u00020\u0014\"\n\b\u0001\u0010\u0001*\u0004\u0018\u00010\u00022\u000e\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00010\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u000e\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00010\u0012H\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0002HÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR \u0010\u0005\u001a\u00028\u00008\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001f\u0010 \u0012\u0004\b\"\u0010#\u001a\u0004\b\u001f\u0010!R \u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0015\u0010$\u0012\u0004\b&\u0010#\u001a\u0004\b%\u0010\u001aR \u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b'\u0010(\u0012\u0004\b*\u0010#\u001a\u0004\b)\u0010\u0018¨\u0006,"}, m57991d2 = {"Lcom/yandex/pay/core/network/models/Payload;", "T", "", "", "seen0", "data", "code", "", "status", "Lua0/q2;", "serializationConstructorMarker", "<init>", "(ILjava/lang/Object;ILjava/lang/String;Lua0/q2;)V", "self", "Lta0/d;", "output", "Lsa0/f;", "serialDesc", "Lqa0/b;", "typeSerial0", "", "b", "(Lcom/yandex/pay/core/network/models/Payload;Lta0/d;Lsa0/f;Lqa0/b;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/Object;", "()Ljava/lang/Object;", "getData$annotations", "()V", "I", "getCode", "getCode$annotations", "c", "Ljava/lang/String;", "getStatus", "getStatus$annotations", "Companion", "core-network_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
@Serializable
/* loaded from: classes4.dex */
public final /* data */ class Payload<T> {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: d */
    public static final InterfaceC21492f f40383d;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final Object data;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final int code;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final String status;

    @Metadata(m57990d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00070\u0005\"\u0004\b\u0001\u0010\u00042\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00010\u0005¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m57991d2 = {"Lcom/yandex/pay/core/network/models/Payload$Companion;", "", "<init>", "()V", "T", "Lqa0/b;", "typeSerial0", "Lcom/yandex/pay/core/network/models/Payload;", "serializer", "(Lqa0/b;)Lqa0/b;", "core-network_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
    public static final class Companion {
        public Companion() {
        }

        @NotNull
        public final <T> InterfaceC20417b serializer(@NotNull InterfaceC20417b typeSerial0) {
            Intrinsics.checkNotNullParameter(typeSerial0, "typeSerial0");
            return new C13582a(typeSerial0);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* renamed from: com.yandex.pay.core.network.models.Payload$a */
    public /* synthetic */ class C13582a implements InterfaceC22137m0 {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC20417b f40387a;

        @NotNull
        private final InterfaceC21492f descriptor;

        public C13582a() {
            C22109g2 c22109g2 = new C22109g2("com.yandex.pay.core.network.models.Payload", this, 3);
            c22109g2.m70506o("data", false);
            c22109g2.m70506o("code", false);
            c22109g2.m70506o("status", false);
            this.descriptor = c22109g2;
        }

        @Override // qa0.InterfaceC20416a
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Payload deserialize(InterfaceC21831e decoder) {
            int i11;
            int i12;
            Object obj;
            String strMo60357D;
            Intrinsics.checkNotNullParameter(decoder, "decoder");
            InterfaceC21492f interfaceC21492f = this.descriptor;
            InterfaceC21829c interfaceC21829cMo60071b = decoder.mo60071b(interfaceC21492f);
            if (interfaceC21829cMo60071b.mo60364n()) {
                Object objMo60215u = interfaceC21829cMo60071b.mo60215u(interfaceC21492f, 0, this.f40387a, null);
                int iMo60356C = interfaceC21829cMo60071b.mo60356C(interfaceC21492f, 1);
                obj = objMo60215u;
                strMo60357D = interfaceC21829cMo60071b.mo60357D(interfaceC21492f, 2);
                i11 = iMo60356C;
                i12 = 7;
            } else {
                Object objMo60215u2 = null;
                String strMo60357D2 = null;
                int iMo60356C2 = 0;
                int i13 = 0;
                boolean z11 = true;
                while (z11) {
                    int iMo60093w = interfaceC21829cMo60071b.mo60093w(interfaceC21492f);
                    if (iMo60093w == -1) {
                        z11 = false;
                    } else if (iMo60093w == 0) {
                        objMo60215u2 = interfaceC21829cMo60071b.mo60215u(interfaceC21492f, 0, this.f40387a, objMo60215u2);
                        i13 |= 1;
                    } else if (iMo60093w == 1) {
                        iMo60356C2 = interfaceC21829cMo60071b.mo60356C(interfaceC21492f, 1);
                        i13 |= 2;
                    } else {
                        if (iMo60093w != 2) {
                            throw new UnknownFieldException(iMo60093w);
                        }
                        strMo60357D2 = interfaceC21829cMo60071b.mo60357D(interfaceC21492f, 2);
                        i13 |= 4;
                    }
                }
                i11 = iMo60356C2;
                i12 = i13;
                obj = objMo60215u2;
                strMo60357D = strMo60357D2;
            }
            interfaceC21829cMo60071b.mo60072c(interfaceC21492f);
            return new Payload(i12, obj, i11, strMo60357D, null);
        }

        @Override // qa0.InterfaceC20427l
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final void serialize(InterfaceC21832f encoder, Payload value) {
            Intrinsics.checkNotNullParameter(encoder, "encoder");
            Intrinsics.checkNotNullParameter(value, "value");
            InterfaceC21492f interfaceC21492f = this.descriptor;
            InterfaceC21830d interfaceC21830dMo60114b = encoder.mo60114b(interfaceC21492f);
            Payload.m48211b(value, interfaceC21830dMo60114b, interfaceC21492f, this.f40387a);
            interfaceC21830dMo60114b.mo60221c(interfaceC21492f);
        }

        @Override // ua0.InterfaceC22137m0
        public final InterfaceC20417b[] childSerializers() {
            return new InterfaceC20417b[]{this.f40387a, C22178v0.f65814a, C22180v2.f65818a};
        }

        @Override // qa0.InterfaceC20417b, qa0.InterfaceC20427l, qa0.InterfaceC20416a
        public final InterfaceC21492f getDescriptor() {
            return this.descriptor;
        }

        @Override // ua0.InterfaceC22137m0
        public final InterfaceC20417b[] typeParametersSerializers() {
            return new InterfaceC20417b[]{this.f40387a};
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public C13582a(InterfaceC20417b typeSerial0) {
            this();
            Intrinsics.checkNotNullParameter(typeSerial0, "typeSerial0");
            this.f40387a = typeSerial0;
        }
    }

    static {
        C22109g2 c22109g2 = new C22109g2("com.yandex.pay.core.network.models.Payload", null, 3);
        c22109g2.m70506o("data", false);
        c22109g2.m70506o("code", false);
        c22109g2.m70506o("status", false);
        f40383d = c22109g2;
    }

    public /* synthetic */ Payload(int i11, Object obj, int i12, String str, AbstractC22159q2 abstractC22159q2) {
        if (7 != (i11 & 7)) {
            AbstractC22084b2.m70440a(i11, 7, f40383d);
        }
        this.data = obj;
        this.code = i12;
        this.status = str;
    }

    /* renamed from: b */
    public static final /* synthetic */ void m48211b(Payload self, InterfaceC21830d output, InterfaceC21492f serialDesc, InterfaceC20417b typeSerial0) {
        output.mo69755k(serialDesc, 0, typeSerial0, self.data);
        output.mo69757m(serialDesc, 1, self.code);
        output.mo69759s(serialDesc, 2, self.status);
    }

    /* renamed from: a, reason: from getter */
    public final Object getData() {
        return this.data;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Payload)) {
            return false;
        }
        Payload payload = (Payload) other;
        return Intrinsics.areEqual(this.data, payload.data) && this.code == payload.code && Intrinsics.areEqual(this.status, payload.status);
    }

    public int hashCode() {
        Object obj = this.data;
        return ((((obj == null ? 0 : obj.hashCode()) * 31) + this.code) * 31) + this.status.hashCode();
    }

    public String toString() {
        return "Payload(data=" + this.data + ", code=" + this.code + ", status=" + this.status + ")";
    }
}
