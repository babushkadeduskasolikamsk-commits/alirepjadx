package p271hi;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.util.Log;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.view.AbstractC2180w;
import androidx.view.InterfaceC2178v;
import androidx.view.LifecycleCoroutineScope;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: hi.h */
/* loaded from: classes.dex */
public abstract class AbstractC15144h {
    /* renamed from: a */
    public static final InterfaceC2178v m52878a(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Object objM52881d = m52881d(view);
        if (objM52881d == null) {
            objM52881d = m52880c(view);
        }
        Intrinsics.checkNotNull(objM52881d, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        return (InterfaceC2178v) objM52881d;
    }

    /* renamed from: b */
    public static final LifecycleCoroutineScope m52879b(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        return AbstractC2180w.m10425a(m52878a(view));
    }

    /* renamed from: c */
    public static final Activity m52880c(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        for (Context context = view.getContext(); context instanceof ContextWrapper; context = ((ContextWrapper) context).getBaseContext()) {
            if (context instanceof Activity) {
                return (Activity) context;
            }
        }
        return null;
    }

    /* renamed from: d */
    public static final Fragment m52881d(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        try {
            return FragmentManager.m9687o0(view);
        } catch (IllegalStateException e11) {
            Log.e("FindFragment", "no fragment found, view is attached = " + view.isAttachedToWindow(), e11);
            return null;
        }
    }

    /* renamed from: e */
    public static final InterfaceC2178v m52882e(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Fragment fragmentM52881d = m52881d(view);
        InterfaceC2178v interfaceC2178vM9551T2 = fragmentM52881d != null ? fragmentM52881d.m9551T2() : null;
        Intrinsics.checkNotNull(interfaceC2178vM9551T2);
        return interfaceC2178vM9551T2;
    }
}
