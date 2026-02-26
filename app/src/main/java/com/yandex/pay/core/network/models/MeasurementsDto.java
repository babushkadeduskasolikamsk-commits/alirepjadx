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
import ua0.C22132l0;
import ua0.InterfaceC22137m0;

@Metadata(m57990d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0087\b\u0018\u0000 ,2\u00020\u0001:\u0002\u0013,B;\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ'\u0010\u0013\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR \u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0013\u0010\u001e\u0012\u0004\b!\u0010\"\u001a\u0004\b\u001f\u0010 R \u0010\u0006\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b#\u0010\u001e\u0012\u0004\b%\u0010\"\u001a\u0004\b$\u0010 R \u0010\u0007\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b&\u0010\u001e\u0012\u0004\b(\u0010\"\u001a\u0004\b'\u0010 R \u0010\b\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b)\u0010\u001e\u0012\u0004\b+\u0010\"\u001a\u0004\b*\u0010 ¨\u0006-"}, m57991d2 = {"Lcom/yandex/pay/core/network/models/MeasurementsDto;", "", "", "seen0", "", "length", "height", "width", "weight", "Lua0/q2;", "serializationConstructorMarker", "<init>", "(IFFFFLua0/q2;)V", "self", "Lta0/d;", "output", "Lsa0/f;", "serialDesc", "", "a", "(Lcom/yandex/pay/core/network/models/MeasurementsDto;Lta0/d;Lsa0/f;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "F", "getLength", "()F", "getLength$annotations", "()V", "b", "getHeight", "getHeight$annotations", "c", "getWidth", "getWidth$annotations", "d", "getWeight", "getWeight$annotations", "Companion", "core-network_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
@Serializable
/* loaded from: classes4.dex */
public final /* data */ class MeasurementsDto {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final float length;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final float height;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final float width;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final float weight;

    @Metadata(m57990d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m57991d2 = {"Lcom/yandex/pay/core/network/models/MeasurementsDto$Companion;", "", "<init>", "()V", "Lqa0/b;", "Lcom/yandex/pay/core/network/models/MeasurementsDto;", "serializer", "()Lqa0/b;", "core-network_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
    public static final class Companion {
        public Companion() {
        }

        @NotNull
        public final InterfaceC20417b serializer() {
            return C13574a.f40353a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* renamed from: com.yandex.pay.core.network.models.MeasurementsDto$a */
    public /* synthetic */ class C13574a implements InterfaceC22137m0 {

        /* renamed from: a */
        public static final C13574a f40353a;

        @NotNull
        private static final InterfaceC21492f descriptor;

        static {
            C13574a c13574a = new C13574a();
            f40353a = c13574a;
            C22109g2 c22109g2 = new C22109g2("com.yandex.pay.core.network.models.MeasurementsDto", c13574a, 4);
            c22109g2.m70506o("length", false);
            c22109g2.m70506o("height", false);
            c22109g2.m70506o("width", false);
            c22109g2.m70506o("weight", false);
            descriptor = c22109g2;
        }

        @Override // qa0.InterfaceC20416a
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final MeasurementsDto deserialize(InterfaceC21831e decoder) {
            float fMo60367s;
            float fMo60367s2;
            float f11;
            float f12;
            int i11;
            Intrinsics.checkNotNullParameter(decoder, "decoder");
            InterfaceC21492f interfaceC21492f = descriptor;
            InterfaceC21829c interfaceC21829cMo60071b = decoder.mo60071b(interfaceC21492f);
            if (interfaceC21829cMo60071b.mo60364n()) {
                fMo60367s = interfaceC21829cMo60071b.mo60367s(interfaceC21492f, 0);
                float fMo60367s3 = interfaceC21829cMo60071b.mo60367s(interfaceC21492f, 1);
                float fMo60367s4 = interfaceC21829cMo60071b.mo60367s(interfaceC21492f, 2);
                fMo60367s2 = interfaceC21829cMo60071b.mo60367s(interfaceC21492f, 3);
                f11 = fMo60367s4;
                f12 = fMo60367s3;
                i11 = 15;
            } else {
                fMo60367s = 0.0f;
                float fMo60367s5 = 0.0f;
                float fMo60367s6 = 0.0f;
                float fMo60367s7 = 0.0f;
                int i12 = 0;
                boolean z11 = true;
                while (z11) {
                    int iMo60093w = interfaceC21829cMo60071b.mo60093w(interfaceC21492f);
                    if (iMo60093w == -1) {
                        z11 = false;
                    } else if (iMo60093w == 0) {
                        fMo60367s = interfaceC21829cMo60071b.mo60367s(interfaceC21492f, 0);
                        i12 |= 1;
                    } else if (iMo60093w == 1) {
                        fMo60367s7 = interfaceC21829cMo60071b.mo60367s(interfaceC21492f, 1);
                        i12 |= 2;
                    } else if (iMo60093w == 2) {
                        fMo60367s6 = interfaceC21829cMo60071b.mo60367s(interfaceC21492f, 2);
                        i12 |= 4;
                    } else {
                        if (iMo60093w != 3) {
                            throw new UnknownFieldException(iMo60093w);
                        }
                        fMo60367s5 = interfaceC21829cMo60071b.mo60367s(interfaceC21492f, 3);
                        i12 |= 8;
                    }
                }
                fMo60367s2 = fMo60367s5;
                f11 = fMo60367s6;
                f12 = fMo60367s7;
                i11 = i12;
            }
            float f13 = fMo60367s;
            interfaceC21829cMo60071b.mo60072c(interfaceC21492f);
            return new MeasurementsDto(i11, f13, f12, f11, fMo60367s2, null);
        }

        @Override // qa0.InterfaceC20427l
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final void serialize(InterfaceC21832f encoder, MeasurementsDto value) {
            Intrinsics.checkNotNullParameter(encoder, "encoder");
            Intrinsics.checkNotNullParameter(value, "value");
            InterfaceC21492f interfaceC21492f = descriptor;
            InterfaceC21830d interfaceC21830dMo60114b = encoder.mo60114b(interfaceC21492f);
            MeasurementsDto.m48183a(value, interfaceC21830dMo60114b, interfaceC21492f);
            interfaceC21830dMo60114b.mo60221c(interfaceC21492f);
        }

        @Override // ua0.InterfaceC22137m0
        public final InterfaceC20417b[] childSerializers() {
            C22132l0 c22132l0 = C22132l0.f65750a;
            return new InterfaceC20417b[]{c22132l0, c22132l0, c22132l0, c22132l0};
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

    public /* synthetic */ MeasurementsDto(int i11, float f11, float f12, float f13, float f14, AbstractC22159q2 abstractC22159q2) {
        if (15 != (i11 & 15)) {
            AbstractC22084b2.m70440a(i11, 15, C13574a.f40353a.getDescriptor());
        }
        this.length = f11;
        this.height = f12;
        this.width = f13;
        this.weight = f14;
    }

    /* renamed from: a */
    public static final /* synthetic */ void m48183a(MeasurementsDto self, InterfaceC21830d output, InterfaceC21492f serialDesc) {
        output.mo69754j(serialDesc, 0, self.length);
        output.mo69754j(serialDesc, 1, self.height);
        output.mo69754j(serialDesc, 2, self.width);
        output.mo69754j(serialDesc, 3, self.weight);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MeasurementsDto)) {
            return false;
        }
        MeasurementsDto measurementsDto = (MeasurementsDto) other;
        return Float.compare(this.length, measurementsDto.length) == 0 && Float.compare(this.height, measurementsDto.height) == 0 && Float.compare(this.width, measurementsDto.width) == 0 && Float.compare(this.weight, measurementsDto.weight) == 0;
    }

    public int hashCode() {
        return (((((Float.floatToIntBits(this.length) * 31) + Float.floatToIntBits(this.height)) * 31) + Float.floatToIntBits(this.width)) * 31) + Float.floatToIntBits(this.weight);
    }

    public String toString() {
        return "MeasurementsDto(length=" + this.length + ", height=" + this.height + ", width=" + this.width + ", weight=" + this.weight + ")";
    }
}
