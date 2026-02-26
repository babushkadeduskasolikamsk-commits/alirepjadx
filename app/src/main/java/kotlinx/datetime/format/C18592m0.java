package kotlinx.datetime.format;

import androidx.paging.AbstractC2394o;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.internal.format.SignedIntFieldFormatDirective;

/* renamed from: kotlinx.datetime.format.m0 */
/* loaded from: classes6.dex */
public final class C18592m0 extends SignedIntFieldFormatDirective {

    /* renamed from: f */
    public final Padding f54009f;

    /* renamed from: g */
    public final boolean f54010g;

    public /* synthetic */ C18592m0(Padding padding, boolean z11, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(padding, (i11 & 2) != 0 ? false : z11);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C18592m0)) {
            return false;
        }
        C18592m0 c18592m0 = (C18592m0) obj;
        return this.f54009f == c18592m0.f54009f && this.f54010g == c18592m0.f54010g;
    }

    public int hashCode() {
        return (this.f54009f.hashCode() * 31) + AbstractC2394o.m11299a(this.f54010g);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C18592m0(Padding padding, boolean z11) {
        super(DateFields.f53858a.m59565d(), Integer.valueOf(padding != Padding.ZERO ? 1 : 4), null, padding == Padding.SPACE ? 4 : null, 4);
        Intrinsics.checkNotNullParameter(padding, "padding");
        this.f54009f = padding;
        this.f54010g = z11;
    }
}
