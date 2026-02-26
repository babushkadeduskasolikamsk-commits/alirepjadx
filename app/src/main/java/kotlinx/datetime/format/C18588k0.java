package kotlinx.datetime.format;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.internal.format.UnsignedIntFieldFormatDirective;

/* renamed from: kotlinx.datetime.format.k0 */
/* loaded from: classes6.dex */
public final class C18588k0 extends UnsignedIntFieldFormatDirective {

    /* renamed from: e */
    public final Padding f54006e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C18588k0(Padding padding) {
        super(OffsetFields.f53895a.m59599b(), padding == Padding.ZERO ? 2 : 1, padding == Padding.SPACE ? 2 : null);
        Intrinsics.checkNotNullParameter(padding, "padding");
        this.f54006e = padding;
    }

    public boolean equals(Object obj) {
        return (obj instanceof C18588k0) && this.f54006e == ((C18588k0) obj).f54006e;
    }

    public int hashCode() {
        return this.f54006e.hashCode();
    }
}
