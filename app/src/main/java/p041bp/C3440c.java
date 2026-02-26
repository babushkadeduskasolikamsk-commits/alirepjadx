package p041bp;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p604s8.C21477p;
import p736x8.C22938h;
import s30.C21415i;

/* renamed from: bp.c */
/* loaded from: classes.dex */
public final class C3440c implements Application.ActivityLifecycleCallbacks {

    /* renamed from: a */
    public static final b f12035a = new b(null);

    /* renamed from: bp.c$a */
    public static final class a extends FragmentManager.AbstractC2028l {

        /* renamed from: a */
        public final Map f12036a = new LinkedHashMap();

        @Override // androidx.fragment.app.FragmentManager.AbstractC2028l
        /* renamed from: b */
        public void mo9829b(FragmentManager fm2, Fragment fragment, Context context) {
            Intrinsics.checkNotNullParameter(fm2, "fm");
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            Intrinsics.checkNotNullParameter(context, "context");
            String simpleName = fragment.getClass().getSimpleName();
            Intrinsics.checkNotNull(simpleName);
            try {
                Map map = this.f12036a;
                FragmentActivity fragmentActivityM9613p4 = fragment.m9613p4();
                Intrinsics.checkNotNullExpressionValue(fragmentActivityM9613p4, "requireActivity(...)");
                map.put(fragment, new C3442e(fragmentActivityM9613p4, simpleName));
                C3442e c3442e = (C3442e) this.f12036a.get(fragment);
                if (c3442e != null) {
                    c3442e.m15323b();
                }
            } catch (Throwable th2) {
                C21415i.m68740b().m68743e(th2);
                C22938h c22938h = C22938h.f67907a;
                String message = th2.getMessage();
                if (message == null) {
                    message = "";
                }
                c22938h.m72754b(simpleName, message);
            }
            super.mo9829b(fm2, fragment, context);
        }

        @Override // androidx.fragment.app.FragmentManager.AbstractC2028l
        /* renamed from: e */
        public void mo9832e(FragmentManager fm2, Fragment fragment) {
            Intrinsics.checkNotNullParameter(fm2, "fm");
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            String simpleName = fragment.getClass().getSimpleName();
            Intrinsics.checkNotNull(simpleName);
            try {
                C3442e c3442e = (C3442e) this.f12036a.get(fragment);
                if (c3442e != null) {
                    c3442e.m15324c();
                }
                this.f12036a.remove(fragment);
            } catch (Throwable th2) {
                C21415i.m68740b().m68743e(th2);
                C22938h c22938h = C22938h.f67907a;
                String message = th2.getMessage();
                if (message == null) {
                    message = "";
                }
                c22938h.m72754b(simpleName, message);
            }
            super.mo9832e(fm2, fragment);
        }

        @Override // androidx.fragment.app.FragmentManager.AbstractC2028l
        /* renamed from: i */
        public void mo9836i(FragmentManager fm2, Fragment fragment) {
            Intrinsics.checkNotNullParameter(fm2, "fm");
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            if (!(fragment instanceof C21477p)) {
                C21415i.m68740b().m68750l("CURRENT_FRAGMENT", fragment.getClass().getSimpleName());
            }
            super.mo9836i(fm2, fragment);
        }
    }

    /* renamed from: bp.c$b */
    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public b() {
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (activity instanceof FragmentActivity) {
            ((FragmentActivity) activity).m9661l1().m9798s1(new a(), true);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        C21415i.m68740b().m68750l("CURRENT_ACTIVITY", activity.getClass().getSimpleName());
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle outState) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(outState, "outState");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }
}
