package kotlinx.datetime.format;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.internal.format.UnsignedIntFieldFormatDirective;

/* renamed from: kotlinx.datetime.format.m */
/* loaded from: classes6.dex */
public final class C18591m extends UnsignedIntFieldFormatDirective {

    /* renamed from: e */
    public final Padding f54008e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C18591m(Padding padding) {
        super(DateFields.f53858a.m59562a(), padding == Padding.ZERO ? 2 : 1, padding == Padding.SPACE ? 2 : null);
        Intrinsics.checkNotNullParameter(padding, "padding");
        this.f54008e = padding;
    }

    public boolean equals(Object obj) {
        return (obj instanceof C18591m) && this.f54008e == ((C18591m) obj).f54008e;
    }

    public int hashCode() {
        return this.f54008e.hashCode();
    }
}
