package kotlinx.datetime.format;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.internal.format.UnsignedIntFieldFormatDirective;

/* renamed from: kotlinx.datetime.format.x */
/* loaded from: classes6.dex */
public final class C18603x extends UnsignedIntFieldFormatDirective {

    /* renamed from: e */
    public final Padding f54043e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C18603x(Padding padding) {
        super(TimeFields.f53901a.m59606c(), padding == Padding.ZERO ? 2 : 1, padding == Padding.SPACE ? 2 : null);
        Intrinsics.checkNotNullParameter(padding, "padding");
        this.f54043e = padding;
    }

    public boolean equals(Object obj) {
        return (obj instanceof C18603x) && this.f54043e == ((C18603x) obj).f54043e;
    }

    public int hashCode() {
        return this.f54043e.hashCode();
    }
}
