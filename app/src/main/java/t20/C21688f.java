package t20;

import android.app.Activity;
import android.content.res.Resources;
import android.os.Handler;
import android.os.Looper;
import java.util.Collections;
import java.util.Set;
import o20.InterfaceC19559a;

/* renamed from: t20.f */
/* loaded from: classes5.dex */
public final class C21688f implements InterfaceC21678a {

    /* renamed from: a */
    public final C21712r f64071a;

    /* renamed from: b */
    public final C21711q0 f64072b;

    /* renamed from: c */
    public final C21701l0 f64073c;

    /* renamed from: d */
    public final C21715t f64074d;

    /* renamed from: e */
    public final Handler f64075e = new Handler(Looper.getMainLooper());

    public C21688f(C21712r c21712r, C21711q0 c21711q0, C21701l0 c21701l0, C21715t c21715t) {
        this.f64071a = c21712r;
        this.f64072b = c21711q0;
        this.f64073c = c21701l0;
        this.f64074d = c21715t;
    }

    @Override // t20.InterfaceC21678a
    /* renamed from: a */
    public final synchronized void mo69472a(InterfaceC21684d interfaceC21684d) {
        this.f64072b.m40525b(interfaceC21684d);
    }

    @Override // t20.InterfaceC21678a
    /* renamed from: b */
    public final Set mo69473b() {
        return this.f64073c.m69504c();
    }

    @Override // t20.InterfaceC21678a
    /* renamed from: c */
    public final boolean mo69474c(AbstractC21682c abstractC21682c, Activity activity, int i11) {
        return m69492e(abstractC21682c, new C21713r0(this, activity), i11);
    }

    @Override // t20.InterfaceC21678a
    /* renamed from: d */
    public final Set mo69475d() throws Resources.NotFoundException {
        Set setM69505d = this.f64073c.m69505d();
        return setM69505d == null ? Collections.EMPTY_SET : setM69505d;
    }

    /* renamed from: e */
    public final boolean m69492e(AbstractC21682c abstractC21682c, InterfaceC19559a interfaceC19559a, int i11) {
        if (abstractC21682c.mo69484g() != 8 || abstractC21682c.mo69482e() == null) {
            return false;
        }
        interfaceC19559a.mo22357a(abstractC21682c.mo69482e().getIntentSender(), i11, null, 0, 0, 0, null);
        return true;
    }
}
