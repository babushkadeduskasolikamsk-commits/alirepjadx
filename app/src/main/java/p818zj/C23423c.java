package p818zj;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.Toast;
import com.aliexpress.aer.kernel.design.toast.AerToastView;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import p365kj.AbstractC17780d;
import p365kj.AbstractC17781e;

/* renamed from: zj.c */
/* loaded from: classes4.dex */
public final class C23423c {

    /* renamed from: a */
    public static final C23423c f69808a = new C23423c();

    /* renamed from: zj.c$a */
    public static final class a implements Application.ActivityLifecycleCallbacks {

        /* renamed from: a */
        public final /* synthetic */ Toast f69809a;

        /* renamed from: b */
        public final /* synthetic */ Application f69810b;

        public a(Toast toast, Application application) {
            this.f69809a = toast;
            this.f69810b = application;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
            Intrinsics.checkNotNullParameter(activity, "activity");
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
            this.f69809a.show();
            this.f69810b.unregisterActivityLifecycleCallbacks(this);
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

    /* renamed from: e */
    public static /* synthetic */ void m74133e(C23423c c23423c, Context context, int i11, boolean z11, int i12, Object obj) {
        if ((i12 & 4) != 0) {
            z11 = true;
        }
        c23423c.m74139c(context, i11, z11);
    }

    /* renamed from: f */
    public static /* synthetic */ void m74134f(C23423c c23423c, Context context, CharSequence charSequence, boolean z11, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            z11 = true;
        }
        c23423c.m74140d(context, charSequence, z11);
    }

    /* renamed from: j */
    public static /* synthetic */ void m74135j(C23423c c23423c, Context context, int i11, int i12, boolean z11, int i13, Object obj) {
        if ((i13 & 4) != 0) {
            i12 = AbstractC17781e.f52838n;
        }
        if ((i13 & 8) != 0) {
            z11 = true;
        }
        c23423c.m74141g(context, i11, i12, z11);
    }

    /* renamed from: k */
    public static /* synthetic */ void m74136k(C23423c c23423c, Context context, CharSequence charSequence, int i11, boolean z11, int i12, Object obj) {
        if ((i12 & 4) != 0) {
            i11 = AbstractC17781e.f52838n;
        }
        if ((i12 & 8) != 0) {
            z11 = true;
        }
        c23423c.m74143i(context, charSequence, i11, z11);
    }

    /* renamed from: l */
    public static final void m74137l(Context context, int i11, CharSequence charSequence, boolean z11) {
        AerToastView aerToastView = new AerToastView(context, null, 0, 0, 14, null);
        aerToastView.setBackgroundResource(i11);
        aerToastView.setText(charSequence);
        Toast toast = new Toast(context);
        toast.setView(aerToastView);
        toast.setDuration(z11 ? 1 : 0);
        toast.setGravity(48, 0, context.getResources().getDimensionPixelOffset(AbstractC17780d.f52810k));
        f69808a.m74142h(context, toast);
    }

    /* renamed from: m */
    public static final Unit m74138m(Application application, a aVar) {
        application.unregisterActivityLifecycleCallbacks(aVar);
        return Unit.INSTANCE;
    }

    /* renamed from: c */
    public final void m74139c(Context context, int i11, boolean z11) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = context.getString(i11);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        m74140d(context, string, z11);
    }

    /* renamed from: d */
    public final void m74140d(Context context, CharSequence text, boolean z11) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(text, "text");
        m74143i(context, text, AbstractC17781e.f52839o, z11);
    }

    /* renamed from: g */
    public final void m74141g(Context context, int i11, int i12, boolean z11) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = context.getString(i11);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        m74143i(context, string, i12, z11);
    }

    /* renamed from: h */
    public final void m74142h(Context context, Toast toast) {
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type android.app.Application");
        final Application application = (Application) applicationContext;
        final a aVar = new a(toast, application);
        View view = toast.getView();
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.aliexpress.aer.kernel.design.toast.AerToastView");
        ((AerToastView) view).setOnAttachedToWindowListener$core_design_release(new Function0() { // from class: zj.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C23423c.m74138m(application, aVar);
            }
        });
        application.registerActivityLifecycleCallbacks(aVar);
        toast.show();
    }

    /* renamed from: i */
    public final void m74143i(final Context context, final CharSequence text, final int i11, final boolean z11) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(text, "text");
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: zj.a
            @Override // java.lang.Runnable
            public final void run() {
                C23423c.m74137l(context, i11, text, z11);
            }
        });
    }
}
