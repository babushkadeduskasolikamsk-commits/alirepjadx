package p591rv;

import android.view.View;
import p591rv.InterfaceC21305d;

/* renamed from: rv.g */
/* loaded from: classes4.dex */
public class C21308g implements InterfaceC21305d {

    /* renamed from: a */
    public final a f63248a;

    /* renamed from: rv.g$a */
    public interface a {
        /* renamed from: a */
        void mo68510a(View view);
    }

    public C21308g(a aVar) {
        this.f63248a = aVar;
    }

    @Override // p591rv.InterfaceC21305d
    /* renamed from: a */
    public boolean mo32747a(Object obj, InterfaceC21305d.a aVar) {
        if (aVar.getView() == null) {
            return false;
        }
        this.f63248a.mo68510a(aVar.getView());
        return false;
    }
}
