package s20;

import java.util.Set;
import java.util.zip.ZipFile;

/* renamed from: s20.j */
/* loaded from: classes5.dex */
public final class C21394j implements InterfaceC21396l {

    /* renamed from: a */
    public final /* synthetic */ Set f63363a;

    /* renamed from: b */
    public final /* synthetic */ AbstractC21405u f63364b;

    /* renamed from: c */
    public final /* synthetic */ C21399o f63365c;

    public C21394j(C21399o c21399o, Set set, AbstractC21405u abstractC21405u) {
        this.f63365c = c21399o;
        this.f63363a = set;
        this.f63364b = abstractC21405u;
    }

    @Override // s20.InterfaceC21396l
    /* renamed from: a */
    public final void mo68710a(ZipFile zipFile, Set set) {
        this.f63363a.addAll(C21399o.m68711a(this.f63365c, set, this.f63364b, zipFile));
    }
}
