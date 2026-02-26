package androidx.slidingpanelayout.widget;

import android.app.Activity;
import androidx.window.layout.C2909s;
import androidx.window.layout.InterfaceC2895e;
import androidx.window.layout.InterfaceC2900j;
import androidx.window.layout.InterfaceC2906p;
import java.util.Iterator;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AbstractC18431j;
import kotlinx.coroutines.AbstractC18452o0;
import kotlinx.coroutines.AbstractC18453o1;
import kotlinx.coroutines.InterfaceC18512v1;

/* loaded from: classes3.dex */
public final class FoldingFeatureObserver {

    /* renamed from: a */
    public final InterfaceC2906p f9964a;

    /* renamed from: b */
    public final Executor f9965b;

    /* renamed from: c */
    public InterfaceC18512v1 f9966c;

    /* renamed from: d */
    public InterfaceC2780a f9967d;

    /* renamed from: androidx.slidingpanelayout.widget.FoldingFeatureObserver$a */
    public interface InterfaceC2780a {
        /* renamed from: a */
        void mo13119a(InterfaceC2900j interfaceC2900j);
    }

    public FoldingFeatureObserver(InterfaceC2906p windowInfoTracker, Executor executor) {
        Intrinsics.checkNotNullParameter(windowInfoTracker, "windowInfoTracker");
        Intrinsics.checkNotNullParameter(executor, "executor");
        this.f9964a = windowInfoTracker;
        this.f9965b = executor;
    }

    /* renamed from: d */
    public final InterfaceC2900j m13115d(C2909s c2909s) {
        Object next;
        Iterator it = c2909s.m13688a().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((InterfaceC2895e) next) instanceof InterfaceC2900j) {
                break;
            }
        }
        if (next instanceof InterfaceC2900j) {
            return (InterfaceC2900j) next;
        }
        return null;
    }

    /* renamed from: e */
    public final void m13116e(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        InterfaceC18512v1 interfaceC18512v1 = this.f9966c;
        if (interfaceC18512v1 != null) {
            InterfaceC18512v1.a.m59396a(interfaceC18512v1, null, 1, null);
        }
        this.f9966c = AbstractC18431j.m59116d(AbstractC18452o0.m59180a(AbstractC18453o1.m59190b(this.f9965b)), null, null, new FoldingFeatureObserver$registerLayoutStateChangeCallback$1(this, activity, null), 3, null);
    }

    /* renamed from: f */
    public final void m13117f(InterfaceC2780a onFoldingFeatureChangeListener) {
        Intrinsics.checkNotNullParameter(onFoldingFeatureChangeListener, "onFoldingFeatureChangeListener");
        this.f9967d = onFoldingFeatureChangeListener;
    }

    /* renamed from: g */
    public final void m13118g() {
        InterfaceC18512v1 interfaceC18512v1 = this.f9966c;
        if (interfaceC18512v1 == null) {
            return;
        }
        InterfaceC18512v1.a.m59396a(interfaceC18512v1, null, 1, null);
    }
}
