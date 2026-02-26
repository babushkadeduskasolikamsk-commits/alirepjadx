package s20;

import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.zip.ZipFile;

/* renamed from: s20.i */
/* loaded from: classes5.dex */
public final class C21393i implements InterfaceC21396l {

    /* renamed from: a */
    public final /* synthetic */ AbstractC21405u f63359a;

    /* renamed from: b */
    public final /* synthetic */ Set f63360b;

    /* renamed from: c */
    public final /* synthetic */ AtomicBoolean f63361c;

    /* renamed from: d */
    public final /* synthetic */ C21399o f63362d;

    public C21393i(C21399o c21399o, AbstractC21405u abstractC21405u, Set set, AtomicBoolean atomicBoolean) {
        this.f63362d = c21399o;
        this.f63359a = abstractC21405u;
        this.f63360b = set;
        this.f63361c = atomicBoolean;
    }

    @Override // s20.InterfaceC21396l
    /* renamed from: a */
    public final void mo68710a(ZipFile zipFile, Set set) {
        this.f63362d.m68716f(this.f63359a, set, new C21392h(this));
    }
}
