package kotlinx.datetime.format;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.internal.format.UnsignedIntFieldFormatDirective;

/* renamed from: kotlinx.datetime.format.p */
/* loaded from: classes6.dex */
public final class C18595p extends UnsignedIntFieldFormatDirective {

    /* renamed from: e */
    public final Padding f54017e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C18595p(Padding padding) {
        super(TimeFields.f53901a.m59605b(), padding == Padding.ZERO ? 2 : 1, padding == Padding.SPACE ? 2 : null);
        Intrinsics.checkNotNullParameter(padding, "padding");
        this.f54017e = padding;
    }

    public boolean equals(Object obj) {
        return (obj instanceof C18595p) && this.f54017e == ((C18595p) obj).f54017e;
    }

    public int hashCode() {
        return this.f54017e.hashCode();
    }
}
