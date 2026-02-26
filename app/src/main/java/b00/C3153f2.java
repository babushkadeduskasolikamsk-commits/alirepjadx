package b00;

import b00.C3170k;
import com.google.android.gms.common.Feature;
import i10.C15270j;

/* renamed from: b00.f2 */
/* loaded from: classes5.dex */
public final class C3153f2 extends AbstractC3145d2 {

    /* renamed from: c */
    public final C3204s1 f11430c;

    public C3153f2(C3204s1 c3204s1, C15270j c15270j) {
        super(3, c15270j);
        this.f11430c = c3204s1;
    }

    @Override // b00.AbstractC3196q1
    /* renamed from: f */
    public final Feature[] mo14703f(C3144d1 c3144d1) {
        return this.f11430c.f11559a.m14766c();
    }

    @Override // b00.AbstractC3196q1
    /* renamed from: g */
    public final boolean mo14704g(C3144d1 c3144d1) {
        return this.f11430c.f11559a.m14768e();
    }

    @Override // b00.AbstractC3145d2
    /* renamed from: h */
    public final void mo14663h(C3144d1 c3144d1) {
        C3204s1 c3204s1 = this.f11430c;
        AbstractC3182n abstractC3182n = c3204s1.f11559a;
        abstractC3182n.mo14767d(c3144d1.m14653t(), this.f11399b);
        C3170k.a aVarM14765b = abstractC3182n.m14765b();
        if (aVarM14765b != null) {
            c3144d1.m14655v().put(aVarM14765b, c3204s1);
        }
    }

    @Override // b00.AbstractC3165i2
    /* renamed from: c */
    public final /* bridge */ /* synthetic */ void mo14668c(C3222x c3222x, boolean z11) {
    }
}
