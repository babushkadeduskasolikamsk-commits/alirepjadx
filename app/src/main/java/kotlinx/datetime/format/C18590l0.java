package kotlinx.datetime.format;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.internal.format.UnsignedIntFieldFormatDirective;

/* renamed from: kotlinx.datetime.format.l0 */
/* loaded from: classes6.dex */
public final class C18590l0 extends UnsignedIntFieldFormatDirective {

    /* renamed from: e */
    public final Padding f54007e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C18590l0(Padding padding) {
        super(OffsetFields.f53895a.m59600c(), padding == Padding.ZERO ? 2 : 1, padding == Padding.SPACE ? 2 : null);
        Intrinsics.checkNotNullParameter(padding, "padding");
        this.f54007e = padding;
    }

    public boolean equals(Object obj) {
        return (obj instanceof C18590l0) && this.f54007e == ((C18590l0) obj).f54007e;
    }

    public int hashCode() {
        return this.f54007e.hashCode();
    }
}
