package p484p4;

import android.content.Context;
import androidx.work.AbstractC2995m;
import androidx.work.impl.InterfaceC2975t;
import androidx.work.impl.background.systemalarm.C2938a;
import p667v4.AbstractC22390x;
import p667v4.C22387u;

/* renamed from: p4.d */
/* loaded from: classes3.dex */
public class C20055d implements InterfaceC2975t {

    /* renamed from: b */
    public static final String f58808b = AbstractC2995m.m14049i("SystemAlarmScheduler");

    /* renamed from: a */
    public final Context f58809a;

    public C20055d(Context context) {
        this.f58809a = context.getApplicationContext();
    }

    @Override // androidx.work.impl.InterfaceC2975t
    /* renamed from: a */
    public void mo13973a(C22387u... c22387uArr) {
        for (C22387u c22387u : c22387uArr) {
            m64349b(c22387u);
        }
    }

    /* renamed from: b */
    public final void m64349b(C22387u c22387u) {
        AbstractC2995m.m14047e().mo14050a(f58808b, "Scheduling work with workSpecId " + c22387u.f66478a);
        this.f58809a.startService(C2938a.m13842f(this.f58809a, AbstractC22390x.m71375a(c22387u)));
    }

    @Override // androidx.work.impl.InterfaceC2975t
    /* renamed from: d */
    public void mo13974d(String str) {
        this.f58809a.startService(C2938a.m13843g(this.f58809a, str));
    }

    @Override // androidx.work.impl.InterfaceC2975t
    /* renamed from: e */
    public boolean mo13975e() {
        return true;
    }
}
