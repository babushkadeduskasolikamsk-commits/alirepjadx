package kotlinx.datetime.format;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.internal.format.UnsignedIntFieldFormatDirective;

/* renamed from: kotlinx.datetime.format.b0 */
/* loaded from: classes6.dex */
public final class C18570b0 extends UnsignedIntFieldFormatDirective {

    /* renamed from: e */
    public final Padding f53916e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C18570b0(Padding padding) {
        super(TimeFields.f53901a.m59607d(), padding == Padding.ZERO ? 2 : 1, padding == Padding.SPACE ? 2 : null);
        Intrinsics.checkNotNullParameter(padding, "padding");
        this.f53916e = padding;
    }

    public boolean equals(Object obj) {
        return (obj instanceof C18570b0) && this.f53916e == ((C18570b0) obj).f53916e;
    }

    public int hashCode() {
        return this.f53916e.hashCode();
    }
}
