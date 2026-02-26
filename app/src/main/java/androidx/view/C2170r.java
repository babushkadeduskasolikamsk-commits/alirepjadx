package androidx.view;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: androidx.lifecycle.r */
/* loaded from: classes.dex */
public final class C2170r {

    /* renamed from: a */
    public static final C2170r f7874a = new C2170r();

    /* renamed from: b */
    public static final AtomicBoolean f7875b = new AtomicBoolean(false);

    /* renamed from: androidx.lifecycle.r$a */
    public static final class a extends AbstractC2158l {
        @Override // androidx.view.AbstractC2158l, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(@NotNull Activity activity, @Nullable Bundle bundle) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            FragmentC2151h0.f7822b.m10364c(activity);
        }
    }

    /* renamed from: a */
    public static final void m10415a(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (f7875b.getAndSet(true)) {
            return;
        }
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type android.app.Application");
        ((Application) applicationContext).registerActivityLifecycleCallbacks(new a());
    }
}
