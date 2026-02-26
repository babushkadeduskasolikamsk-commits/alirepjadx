package s40;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import c50.C3613k;
import com.google.firebase.perf.metrics.Trace;
import com.google.firebase.perf.util.AbstractC12205h;
import com.google.firebase.perf.util.C12198a;
import com.google.firebase.perf.util.C12202e;
import java.util.WeakHashMap;
import w40.C22673a;
import x40.AbstractC22912f;

/* renamed from: s40.c */
/* loaded from: classes.dex */
public class C21426c extends FragmentManager.AbstractC2028l {

    /* renamed from: f */
    public static final C22673a f63433f = C22673a.m72213e();

    /* renamed from: a */
    public final WeakHashMap f63434a = new WeakHashMap();

    /* renamed from: b */
    public final C12198a f63435b;

    /* renamed from: c */
    public final C3613k f63436c;

    /* renamed from: d */
    public final C21424a f63437d;

    /* renamed from: e */
    public final C21427d f63438e;

    public C21426c(C12198a c12198a, C3613k c3613k, C21424a c21424a, C21427d c21427d) {
        this.f63435b = c12198a;
        this.f63436c = c3613k;
        this.f63437d = c21424a;
        this.f63438e = c21427d;
    }

    @Override // androidx.fragment.app.FragmentManager.AbstractC2028l
    /* renamed from: f */
    public void mo9833f(FragmentManager fragmentManager, Fragment fragment) {
        super.mo9833f(fragmentManager, fragment);
        C22673a c22673a = f63433f;
        c22673a.m72215b("FragmentMonitor %s.onFragmentPaused ", fragment.getClass().getSimpleName());
        if (!this.f63434a.containsKey(fragment)) {
            c22673a.m72223k("FragmentMonitor: missed a fragment trace from %s", fragment.getClass().getSimpleName());
            return;
        }
        Trace trace = (Trace) this.f63434a.get(fragment);
        this.f63434a.remove(fragment);
        C12202e c12202eM68790f = this.f63438e.m68790f(fragment);
        if (!c12202eM68790f.m43881d()) {
            c22673a.m72223k("onFragmentPaused: recorder failed to trace %s", fragment.getClass().getSimpleName());
        } else {
            AbstractC12205h.m43884a(trace, (AbstractC22912f.a) c12202eM68790f.m43880c());
            trace.stop();
        }
    }

    @Override // androidx.fragment.app.FragmentManager.AbstractC2028l
    /* renamed from: i */
    public void mo9836i(FragmentManager fragmentManager, Fragment fragment) {
        super.mo9836i(fragmentManager, fragment);
        f63433f.m72215b("FragmentMonitor %s.onFragmentResumed", fragment.getClass().getSimpleName());
        Trace trace = new Trace(m68784o(fragment), this.f63436c, this.f63435b, this.f63437d);
        trace.start();
        trace.putAttribute("Parent_fragment", fragment.m9640z2() == null ? "No parent" : fragment.m9640z2().getClass().getSimpleName());
        if (fragment.m9576d2() != null) {
            trace.putAttribute("Hosting_activity", fragment.m9576d2().getClass().getSimpleName());
        }
        this.f63434a.put(fragment, trace);
        this.f63438e.m68788d(fragment);
    }

    /* renamed from: o */
    public String m68784o(Fragment fragment) {
        return "_st_" + fragment.getClass().getSimpleName();
    }
}
