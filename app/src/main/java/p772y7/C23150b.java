package p772y7;

import java.util.concurrent.TimeUnit;
import okhttp3.C19769x;
import p618t7.C21783d;
import p618t7.C21787h;
import p670v7.InterfaceC22420a;

/* renamed from: y7.b */
/* loaded from: classes4.dex */
public class C23150b implements InterfaceC22420a {

    /* renamed from: a */
    public C19769x f68655a;

    @Override // p670v7.InterfaceC22420a
    /* renamed from: b */
    public boolean mo29857b() {
        this.f68655a.m63592o().m63172a();
        return true;
    }

    @Override // p670v7.InterfaceC22420a
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public C19769x mo29856a() {
        if (this.f68655a == null) {
            C19769x.a aVar = new C19769x.a();
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            this.f68655a = aVar.m63633g(10000L, timeUnit).m63622T(20000L, timeUnit).m63624V(C21787h.m69660b().m69661a()).m63620R(new C21783d()).m63630d();
        }
        return this.f68655a;
    }
}
