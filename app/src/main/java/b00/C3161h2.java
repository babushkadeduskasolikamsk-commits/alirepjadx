package b00;

import b00.C3170k;
import com.google.android.gms.common.Feature;
import i10.C15270j;

/* renamed from: b00.h2 */
/* loaded from: classes5.dex */
public final class C3161h2 extends AbstractC3145d2 {

    /* renamed from: c */
    public final C3170k.a f11445c;

    public C3161h2(C3170k.a aVar, C15270j c15270j) {
        super(4, c15270j);
        this.f11445c = aVar;
    }

    @Override // b00.AbstractC3196q1
    /* renamed from: f */
    public final Feature[] mo14703f(C3144d1 c3144d1) {
        C3204s1 c3204s1 = (C3204s1) c3144d1.m14655v().get(this.f11445c);
        if (c3204s1 == null) {
            return null;
        }
        return c3204s1.f11559a.m14766c();
    }

    @Override // b00.AbstractC3196q1
    /* renamed from: g */
    public final boolean mo14704g(C3144d1 c3144d1) {
        C3204s1 c3204s1 = (C3204s1) c3144d1.m14655v().get(this.f11445c);
        return c3204s1 != null && c3204s1.f11559a.m14768e();
    }

    @Override // b00.AbstractC3145d2
    /* renamed from: h */
    public final void mo14663h(C3144d1 c3144d1) {
        C3204s1 c3204s1 = (C3204s1) c3144d1.m14655v().remove(this.f11445c);
        if (c3204s1 == null) {
            this.f11399b.m53171e(Boolean.FALSE);
            return;
        }
        c3204s1.f11560b.mo14845b(c3144d1.m14653t(), this.f11399b);
        c3204s1.f11559a.m14764a();
    }

    @Override // b00.AbstractC3165i2
    /* renamed from: c */
    public final /* bridge */ /* synthetic */ void mo14668c(C3222x c3222x, boolean z11) {
    }
}
