package ua0;

import java.util.Arrays;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Typography;
import kotlinx.serialization.SerializationException;
import qa0.InterfaceC20417b;
import sa0.InterfaceC21492f;
import ta0.InterfaceC21831e;
import ta0.InterfaceC21832f;

/* renamed from: ua0.h0 */
/* loaded from: classes3.dex */
public final class C22112h0 implements InterfaceC20417b {

    /* renamed from: a */
    public final Enum[] f65718a;

    /* renamed from: b */
    public InterfaceC21492f f65719b;

    /* renamed from: c */
    public final Lazy f65720c;

    public C22112h0(final String serialName, Enum[] values) {
        Intrinsics.checkNotNullParameter(serialName, "serialName");
        Intrinsics.checkNotNullParameter(values, "values");
        this.f65718a = values;
        this.f65720c = LazyKt.lazy(new Function0() { // from class: ua0.g0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C22112h0.m70520c(this.f65699a, serialName);
            }
        });
    }

    /* renamed from: c */
    public static final InterfaceC21492f m70520c(C22112h0 c22112h0, String str) {
        InterfaceC21492f interfaceC21492f = c22112h0.f65719b;
        return interfaceC21492f == null ? c22112h0.m70521b(str) : interfaceC21492f;
    }

    /* renamed from: b */
    public final InterfaceC21492f m70521b(String str) {
        C22102f0 c22102f0 = new C22102f0(str, this.f65718a.length);
        for (Enum r02 : this.f65718a) {
            C22109g2.m70501p(c22102f0, r02.name(), false, 2, null);
        }
        return c22102f0;
    }

    @Override // qa0.InterfaceC20416a
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public Enum deserialize(InterfaceC21831e decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        int iMo60197B = decoder.mo60197B(getDescriptor());
        if (iMo60197B >= 0) {
            Enum[] enumArr = this.f65718a;
            if (iMo60197B < enumArr.length) {
                return enumArr[iMo60197B];
            }
        }
        throw new SerializationException(iMo60197B + " is not among valid " + getDescriptor().mo68986h() + " enum values, values size is " + this.f65718a.length);
    }

    @Override // qa0.InterfaceC20427l
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public void serialize(InterfaceC21832f encoder, Enum value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        int iIndexOf = ArraysKt.indexOf(this.f65718a, value);
        if (iIndexOf != -1) {
            encoder.mo60223q(getDescriptor(), iIndexOf);
            return;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(value);
        sb2.append(" is not a valid enum ");
        sb2.append(getDescriptor().mo68986h());
        sb2.append(", must be one of ");
        String string = Arrays.toString(this.f65718a);
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        sb2.append(string);
        throw new SerializationException(sb2.toString());
    }

    @Override // qa0.InterfaceC20417b, qa0.InterfaceC20427l, qa0.InterfaceC20416a
    public InterfaceC21492f getDescriptor() {
        return (InterfaceC21492f) this.f65720c.getValue();
    }

    public String toString() {
        return "kotlinx.serialization.internal.EnumSerializer<" + getDescriptor().mo68986h() + Typography.greater;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C22112h0(String serialName, Enum[] values, InterfaceC21492f descriptor) {
        this(serialName, values);
        Intrinsics.checkNotNullParameter(serialName, "serialName");
        Intrinsics.checkNotNullParameter(values, "values");
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        this.f65719b = descriptor;
    }
}
