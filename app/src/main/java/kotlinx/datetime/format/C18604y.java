package kotlinx.datetime.format;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.internal.format.UnsignedIntFieldFormatDirective;

/* renamed from: kotlinx.datetime.format.y */
/* loaded from: classes6.dex */
public final class C18604y extends UnsignedIntFieldFormatDirective {

    /* renamed from: e */
    public final Padding f54044e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C18604y(Padding padding) {
        super(DateFields.f53858a.m59564c(), padding == Padding.ZERO ? 2 : 1, padding == Padding.SPACE ? 2 : null);
        Intrinsics.checkNotNullParameter(padding, "padding");
        this.f54044e = padding;
    }

    public boolean equals(Object obj) {
        return (obj instanceof C18604y) && this.f54044e == ((C18604y) obj).f54044e;
    }

    public int hashCode() {
        return this.f54044e.hashCode();
    }
}
