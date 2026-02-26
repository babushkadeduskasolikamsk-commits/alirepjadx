package kotlinx.datetime.internal.format.parser;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.internal.format.parser.InterfaceC18637g;
import oa0.C19615a;

/* renamed from: kotlinx.datetime.internal.format.parser.d */
/* loaded from: classes6.dex */
public final class C18634d extends AbstractC18635e {

    /* renamed from: c */
    public final int f54107c;

    /* renamed from: d */
    public final int f54108d;

    /* renamed from: e */
    public final InterfaceC18631a f54109e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C18634d(int i11, int i12, InterfaceC18631a setter, String name) {
        super(i11 == i12 ? Integer.valueOf(i11) : null, name, null);
        Intrinsics.checkNotNullParameter(setter, "setter");
        Intrinsics.checkNotNullParameter(name, "name");
        this.f54107c = i11;
        this.f54108d = i12;
        this.f54109e = setter;
        if (1 > i11 || i11 >= 10) {
            throw new IllegalArgumentException(("Invalid minimum length " + i11 + " for field " + m59896c() + ": expected 1..9").toString());
        }
        if (i11 > i12 || i12 >= 10) {
            throw new IllegalArgumentException(("Invalid maximum length " + i12 + " for field " + m59896c() + ": expected " + i11 + "..9").toString());
        }
    }

    @Override // kotlinx.datetime.internal.format.parser.AbstractC18635e
    /* renamed from: a */
    public InterfaceC18637g mo59894a(Object obj, CharSequence input, int i11, int i12) {
        Intrinsics.checkNotNullParameter(input, "input");
        int i13 = i12 - i11;
        int i14 = this.f54107c;
        if (i13 < i14) {
            return new InterfaceC18637g.c(i14);
        }
        int i15 = this.f54108d;
        return i13 > i15 ? new InterfaceC18637g.d(i15) : AbstractC18636f.m59902f(this.f54109e, obj, new C19615a(AbstractC18636f.m59900d(input, i11, i12), i13));
    }
}
