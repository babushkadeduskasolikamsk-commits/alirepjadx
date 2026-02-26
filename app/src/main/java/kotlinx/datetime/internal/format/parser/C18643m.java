package kotlinx.datetime.internal.format.parser;

import kotlin.jvm.internal.Intrinsics;
import oa0.AbstractC19620f;

/* renamed from: kotlinx.datetime.internal.format.parser.m */
/* loaded from: classes6.dex */
public final class C18643m extends AbstractC18635e {

    /* renamed from: c */
    public final int f54125c;

    /* renamed from: d */
    public final InterfaceC18631a f54126d;

    /* renamed from: e */
    public final int f54127e;

    /* renamed from: f */
    public final int f54128f;

    /* renamed from: g */
    public final int f54129g;

    /* renamed from: h */
    public final int f54130h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C18643m(int i11, InterfaceC18631a setter, String name, int i12) {
        super(Integer.valueOf(i11), name, null);
        Intrinsics.checkNotNullParameter(setter, "setter");
        Intrinsics.checkNotNullParameter(name, "name");
        this.f54125c = i11;
        this.f54126d = setter;
        this.f54127e = i12;
        int i13 = AbstractC19620f.m62643b()[mo59895b().intValue()];
        this.f54128f = i13;
        int i14 = i12 % i13;
        this.f54129g = i14;
        this.f54130h = i12 - i14;
        int iIntValue = mo59895b().intValue();
        if (1 > iIntValue || iIntValue >= 10) {
            throw new IllegalArgumentException(("Invalid length for field " + m59896c() + ": " + mo59895b().intValue()).toString());
        }
    }

    @Override // kotlinx.datetime.internal.format.parser.AbstractC18635e
    /* renamed from: a */
    public InterfaceC18637g mo59894a(Object obj, CharSequence input, int i11, int i12) {
        Intrinsics.checkNotNullParameter(input, "input");
        int iM59900d = AbstractC18636f.m59900d(input, i11, i12);
        return AbstractC18636f.m59902f(this.f54126d, obj, Integer.valueOf((iM59900d >= this.f54129g ? this.f54130h : this.f54130h + this.f54128f) + iM59900d));
    }

    @Override // kotlinx.datetime.internal.format.parser.AbstractC18635e
    /* renamed from: b */
    public Integer mo59895b() {
        return Integer.valueOf(this.f54125c);
    }
}
