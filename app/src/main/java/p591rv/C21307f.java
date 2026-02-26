package p591rv;

import com.bumptech.glide.load.DataSource;
import p591rv.C21308g;

/* renamed from: rv.f */
/* loaded from: classes4.dex */
public class C21307f implements InterfaceC21306e {

    /* renamed from: a */
    public final C21308g.a f63246a;

    /* renamed from: b */
    public C21308g f63247b;

    public C21307f(C21308g.a aVar) {
        this.f63246a = aVar;
    }

    @Override // p591rv.InterfaceC21306e
    /* renamed from: a */
    public InterfaceC21305d mo32749a(DataSource dataSource, boolean z11) {
        if (dataSource == DataSource.MEMORY_CACHE || !z11) {
            return C21304c.m68508b();
        }
        if (this.f63247b == null) {
            this.f63247b = new C21308g(this.f63246a);
        }
        return this.f63247b;
    }
}
