package d20;

import android.graphics.Typeface;

/* renamed from: d20.a */
/* loaded from: classes5.dex */
public final class C13950a extends AbstractC13955f {

    /* renamed from: a */
    public final Typeface f41381a;

    /* renamed from: b */
    public final a f41382b;

    /* renamed from: c */
    public boolean f41383c;

    /* renamed from: d20.a$a */
    public interface a {
        /* renamed from: a */
        void mo39101a(Typeface typeface);
    }

    public C13950a(a aVar, Typeface typeface) {
        this.f41381a = typeface;
        this.f41382b = aVar;
    }

    @Override // d20.AbstractC13955f
    /* renamed from: a */
    public void mo38498a(int i11) {
        m49390d(this.f41381a);
    }

    @Override // d20.AbstractC13955f
    /* renamed from: b */
    public void mo38499b(Typeface typeface, boolean z11) {
        m49390d(typeface);
    }

    /* renamed from: c */
    public void m49389c() {
        this.f41383c = true;
    }

    /* renamed from: d */
    public final void m49390d(Typeface typeface) {
        if (this.f41383c) {
            return;
        }
        this.f41382b.mo39101a(typeface);
    }
}
