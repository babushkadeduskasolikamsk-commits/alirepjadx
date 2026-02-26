package kotlinx.datetime.format;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.internal.format.UnsignedIntFieldFormatDirective;

/* renamed from: kotlinx.datetime.format.j0 */
/* loaded from: classes6.dex */
public final class C18586j0 extends UnsignedIntFieldFormatDirective {

    /* renamed from: e */
    public final Padding f54005e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C18586j0(Padding padding) {
        super(OffsetFields.f53895a.m59598a(), padding == Padding.ZERO ? 2 : 1, padding == Padding.SPACE ? 2 : null);
        Intrinsics.checkNotNullParameter(padding, "padding");
        this.f54005e = padding;
    }

    public boolean equals(Object obj) {
        return (obj instanceof C18586j0) && this.f54005e == ((C18586j0) obj).f54005e;
    }

    public int hashCode() {
        return this.f54005e.hashCode();
    }
}
