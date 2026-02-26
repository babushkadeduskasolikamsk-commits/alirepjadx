package p20;

import android.os.Bundle;
import com.google.android.play.core.integrity.IntegrityServiceException;
import i10.C15270j;
import v20.AbstractBinderC22346l;
import v20.C22348n;

/* renamed from: p20.w */
/* loaded from: classes5.dex */
public final class BinderC20038w extends AbstractBinderC22346l {

    /* renamed from: a */
    public final C22348n f58767a = new C22348n("OnRequestIntegrityTokenCallback");

    /* renamed from: g */
    public final C15270j f58768g;

    /* renamed from: h */
    public final /* synthetic */ C20039x f58769h;

    public BinderC20038w(C20039x c20039x, C15270j c15270j) {
        this.f58769h = c20039x;
        this.f58768g = c15270j;
    }

    @Override // v20.InterfaceC22347m
    /* renamed from: W */
    public final void mo64322W(Bundle bundle) {
        this.f58769h.f58772c.m71275r(this.f58768g);
        this.f58767a.m71255d("onRequestIntegrityToken", new Object[0]);
        int i11 = bundle.getInt("error");
        if (i11 != 0) {
            this.f58768g.m53170d(new IntegrityServiceException(i11, null));
            return;
        }
        String string = bundle.getString("token");
        if (string == null) {
            this.f58768g.m53170d(new IntegrityServiceException(-100, null));
            return;
        }
        C15270j c15270j = this.f58768g;
        C20023h c20023h = new C20023h();
        c20023h.mo64304a(string);
        c15270j.m53171e(c20023h.mo64305b());
    }
}
