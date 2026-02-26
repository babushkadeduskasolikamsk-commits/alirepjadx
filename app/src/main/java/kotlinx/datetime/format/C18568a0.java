package kotlinx.datetime.format;

import androidx.paging.AbstractC2394o;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.datetime.internal.format.ReducedIntFieldDirective;

/* renamed from: kotlinx.datetime.format.a0 */
/* loaded from: classes6.dex */
public final class C18568a0 extends ReducedIntFieldDirective {

    /* renamed from: d */
    public final int f53914d;

    /* renamed from: e */
    public final boolean f53915e;

    public /* synthetic */ C18568a0(int i11, boolean z11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(i11, (i12 & 2) != 0 ? false : z11);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C18568a0)) {
            return false;
        }
        C18568a0 c18568a0 = (C18568a0) obj;
        return this.f53914d == c18568a0.f53914d && this.f53915e == c18568a0.f53915e;
    }

    public int hashCode() {
        return (this.f53914d * 31) + AbstractC2394o.m11299a(this.f53915e);
    }

    public C18568a0(int i11, boolean z11) {
        super(DateFields.f53858a.m59565d(), 2, i11);
        this.f53914d = i11;
        this.f53915e = z11;
    }
}
