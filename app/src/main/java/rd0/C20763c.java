package rd0;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import androidx.core.view.C1707u0;
import androidx.core.view.InterfaceC1706u;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.DialogInterfaceOnCancelListenerC2066k;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.view.AbstractC0447k;
import androidx.view.ComponentActivity;
import java.util.Iterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt;
import p598s2.C21374c;
import pd0.AbstractC20154c;
import rd0.C20763c;

/* renamed from: rd0.c */
/* loaded from: classes3.dex */
public final class C20763c extends AbstractC20154c {

    /* renamed from: rd0.c$a */
    public final class a extends FragmentManager.AbstractC2028l {
        public a() {
        }

        /* renamed from: s */
        public static final Fragment m66488s(Fragment it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return it.m9640z2();
        }

        /* renamed from: t */
        public static final WindowInsetsCompat m66489t(Fragment fragment, int i11, int i12, a aVar, View view, WindowInsetsCompat insets) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(insets, "insets");
            if (C20766f.f61365a.m66497a(fragment)) {
                view.setPadding(view.getPaddingLeft(), i11, view.getPaddingRight(), i12);
                return insets;
            }
            C21374c c21374cM7460f = insets.m7460f(WindowInsetsCompat.Type.m7483g() + WindowInsetsCompat.Type.m7477a() + WindowInsetsCompat.Type.m7478b());
            Intrinsics.checkNotNullExpressionValue(c21374cM7460f, "getInsets(...)");
            view.setPadding(view.getPaddingLeft(), c21374cM7460f.f63317b, view.getPaddingRight(), c21374cM7460f.f63319d);
            return aVar.m66490q(insets);
        }

        @Override // androidx.fragment.app.FragmentManager.AbstractC2028l
        /* renamed from: d */
        public void mo9831d(FragmentManager fm2, Fragment f11) {
            Intrinsics.checkNotNullParameter(fm2, "fm");
            Intrinsics.checkNotNullParameter(f11, "f");
            super.mo9831d(fm2, f11);
            C20766f c20766f = C20766f.f61365a;
            c20766f.m66500d(f11);
            c20766f.m66499c(f11);
        }

        @Override // androidx.fragment.app.FragmentManager.AbstractC2028l
        /* renamed from: m */
        public void mo9840m(FragmentManager fm2, final Fragment f11, View v11, Bundle bundle) {
            Intrinsics.checkNotNullParameter(fm2, "fm");
            Intrinsics.checkNotNullParameter(f11, "f");
            Intrinsics.checkNotNullParameter(v11, "v");
            super.mo9840m(fm2, f11, v11, bundle);
            Context contextM9619r4 = f11.m9619r4();
            Intrinsics.checkNotNullExpressionValue(contextM9619r4, "requireContext(...)");
            if (!AbstractC20765e.m66496e(contextM9619r4) || C20766f.f61365a.m66498b(f11) || m66491r(f11)) {
                return;
            }
            FragmentActivity fragmentActivityM9576d2 = f11.m9576d2();
            if (fragmentActivityM9576d2 != null) {
                new C1707u0(fragmentActivityM9576d2.getWindow(), v11).m7710e(true);
                new C1707u0(fragmentActivityM9576d2.getWindow(), v11).m7709d(true);
            }
            final int paddingTop = v11.getPaddingTop();
            final int paddingBottom = v11.getPaddingBottom();
            ViewCompat.m7230R0(v11, new InterfaceC1706u() { // from class: rd0.a
                @Override // androidx.core.view.InterfaceC1706u
                /* renamed from: x0 */
                public final WindowInsetsCompat mo1472x0(View view, WindowInsetsCompat windowInsetsCompat) {
                    return C20763c.a.m66489t(f11, paddingTop, paddingBottom, this, view, windowInsetsCompat);
                }
            });
        }

        /* renamed from: q */
        public final WindowInsetsCompat m66490q(WindowInsetsCompat windowInsetsCompat) {
            WindowInsetsCompat.C1653b c1653b = new WindowInsetsCompat.C1653b(windowInsetsCompat);
            int iM7483g = WindowInsetsCompat.Type.m7483g();
            C21374c c21374c = C21374c.f63315e;
            WindowInsetsCompat windowInsetsCompatM7485a = c1653b.m7486b(iM7483g, c21374c).m7486b(WindowInsetsCompat.Type.m7477a(), c21374c).m7486b(WindowInsetsCompat.Type.m7478b(), c21374c).m7485a();
            Intrinsics.checkNotNullExpressionValue(windowInsetsCompatM7485a, "build(...)");
            return windowInsetsCompatM7485a;
        }

        /* renamed from: r */
        public final boolean m66491r(Fragment fragment) {
            if (fragment instanceof DialogInterfaceOnCancelListenerC2066k) {
                return true;
            }
            Iterator it = SequencesKt.generateSequence(fragment.m9640z2(), (Function1<? super Fragment, ? extends Fragment>) new Function1() { // from class: rd0.b
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C20763c.a.m66488s((Fragment) obj);
                }
            }).iterator();
            while (it.hasNext()) {
                if (((Fragment) it.next()) instanceof DialogInterfaceOnCancelListenerC2066k) {
                    return true;
                }
            }
            return false;
        }
    }

    @Override // pd0.AbstractC20154c, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (activity instanceof FragmentActivity) {
            ((FragmentActivity) activity).m9661l1().m9798s1(new a(), true);
        }
    }

    @Override // pd0.AbstractC20154c, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // pd0.AbstractC20154c, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // pd0.AbstractC20154c, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPreCreated(Activity activity, Bundle bundle) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if ((activity instanceof ComponentActivity) && AbstractC20765e.m66496e(activity)) {
            ComponentActivity componentActivity = (ComponentActivity) activity;
            AbstractC0447k.m1214b(componentActivity, null, null, 3, null);
            if (Build.VERSION.SDK_INT >= 29) {
                componentActivity.getWindow().setNavigationBarContrastEnforced(false);
                componentActivity.getWindow().setStatusBarContrastEnforced(false);
            }
        }
    }

    @Override // pd0.AbstractC20154c, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // pd0.AbstractC20154c, android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle outState) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(outState, "outState");
    }

    @Override // pd0.AbstractC20154c, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // pd0.AbstractC20154c, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }
}
