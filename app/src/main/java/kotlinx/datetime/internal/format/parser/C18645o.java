package kotlinx.datetime.internal.format.parser;

import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlinx.datetime.internal.format.parser.InterfaceC18637g;

/* renamed from: kotlinx.datetime.internal.format.parser.o */
/* loaded from: classes6.dex */
public final class C18645o extends AbstractC18635e {

    /* renamed from: c */
    public final Integer f54132c;

    /* renamed from: d */
    public final Integer f54133d;

    /* renamed from: e */
    public final InterfaceC18631a f54134e;

    /* renamed from: f */
    public final boolean f54135f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C18645o(Integer num, Integer num2, InterfaceC18631a setter, String name, boolean z11) {
        super(Intrinsics.areEqual(num, num2) ? num : null, name, null);
        Intrinsics.checkNotNullParameter(setter, "setter");
        Intrinsics.checkNotNullParameter(name, "name");
        this.f54132c = num;
        this.f54133d = num2;
        this.f54134e = setter;
        this.f54135f = z11;
        if (mo59895b() == null || new IntRange(1, 9).contains(mo59895b().intValue())) {
            return;
        }
        throw new IllegalArgumentException(("Invalid length for field " + m59896c() + ": " + mo59895b()).toString());
    }

    @Override // kotlinx.datetime.internal.format.parser.AbstractC18635e
    /* renamed from: a */
    public InterfaceC18637g mo59894a(Object obj, CharSequence input, int i11, int i12) {
        Intrinsics.checkNotNullParameter(input, "input");
        Integer num = this.f54133d;
        if (num != null && i12 - i11 > num.intValue()) {
            return new InterfaceC18637g.d(this.f54133d.intValue());
        }
        Integer num2 = this.f54132c;
        if (num2 != null && i12 - i11 < num2.intValue()) {
            return new InterfaceC18637g.c(this.f54132c.intValue());
        }
        Integer numM59901e = AbstractC18636f.m59901e(input, i11, i12);
        if (numM59901e == null) {
            return InterfaceC18637g.b.f54113a;
        }
        InterfaceC18631a interfaceC18631a = this.f54134e;
        boolean z11 = this.f54135f;
        int iIntValue = numM59901e.intValue();
        if (z11) {
            iIntValue = -iIntValue;
        }
        return AbstractC18636f.m59902f(interfaceC18631a, obj, Integer.valueOf(iIntValue));
    }
}
