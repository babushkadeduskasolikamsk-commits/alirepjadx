package androidx.view;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import androidx.annotation.RequiresApi;
import androidx.view.FragmentC2151h0;
import androidx.view.Lifecycle;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: androidx.lifecycle.g0 */
/* loaded from: classes.dex */
public final class C2149g0 implements InterfaceC2178v {

    /* renamed from: i */
    public static final b f7810i = new b(null);

    /* renamed from: j */
    public static final C2149g0 f7811j = new C2149g0();

    /* renamed from: a */
    public int f7812a;

    /* renamed from: b */
    public int f7813b;

    /* renamed from: e */
    public Handler f7816e;

    /* renamed from: c */
    public boolean f7814c = true;

    /* renamed from: d */
    public boolean f7815d = true;

    /* renamed from: f */
    public final C2182x f7817f = new C2182x(this);

    /* renamed from: g */
    public final Runnable f7818g = new Runnable() { // from class: androidx.lifecycle.f0
        @Override // java.lang.Runnable
        public final void run() {
            C2149g0.m10338i(this.f7808a);
        }
    };

    /* renamed from: h */
    public final FragmentC2151h0.a f7819h = new d();

    /* renamed from: androidx.lifecycle.g0$a */
    public static final class a {

        /* renamed from: a */
        public static final a f7820a = new a();

        /* renamed from: a */
        public static final void m10347a(Activity activity, Application.ActivityLifecycleCallbacks callback) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(callback, "callback");
            activity.registerActivityLifecycleCallbacks(callback);
        }
    }

    /* renamed from: androidx.lifecycle.g0$b */
    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final InterfaceC2178v m10348a() {
            return C2149g0.f7811j;
        }

        /* renamed from: b */
        public final void m10349b(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            C2149g0.f7811j.m10344h(context);
        }

        public b() {
        }
    }

    /* renamed from: androidx.lifecycle.g0$c */
    public static final class c extends AbstractC2158l {

        /* renamed from: androidx.lifecycle.g0$c$a */
        public static final class a extends AbstractC2158l {
            final /* synthetic */ C2149g0 this$0;

            public a(C2149g0 c2149g0) {
                this.this$0 = c2149g0;
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityPostResumed(@NotNull Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                this.this$0.m10341e();
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityPostStarted(@NotNull Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                this.this$0.m10342f();
            }
        }

        public c() {
        }

        @Override // androidx.view.AbstractC2158l, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(@NotNull Activity activity, @Nullable Bundle bundle) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            if (Build.VERSION.SDK_INT < 29) {
                FragmentC2151h0.f7822b.m10363b(activity).m10361f(C2149g0.this.f7819h);
            }
        }

        @Override // androidx.view.AbstractC2158l, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(@NotNull Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            C2149g0.this.m10340d();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        @RequiresApi
        public void onActivityPreCreated(@NotNull Activity activity, @Nullable Bundle bundle) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            a.m10347a(activity, new a(C2149g0.this));
        }

        @Override // androidx.view.AbstractC2158l, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(@NotNull Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            C2149g0.this.m10343g();
        }
    }

    /* renamed from: androidx.lifecycle.g0$d */
    public static final class d implements FragmentC2151h0.a {
        public d() {
        }

        @Override // androidx.view.FragmentC2151h0.a
        public void onCreate() {
        }

        @Override // androidx.view.FragmentC2151h0.a
        public void onResume() {
            C2149g0.this.m10341e();
        }

        @Override // androidx.view.FragmentC2151h0.a
        public void onStart() {
            C2149g0.this.m10342f();
        }
    }

    /* renamed from: i */
    public static final void m10338i(C2149g0 this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.m10345j();
        this$0.m10346k();
    }

    /* renamed from: l */
    public static final InterfaceC2178v m10339l() {
        return f7810i.m10348a();
    }

    @Override // androidx.view.InterfaceC2178v
    /* renamed from: U1 */
    public Lifecycle mo1133U1() {
        return this.f7817f;
    }

    /* renamed from: d */
    public final void m10340d() {
        int i11 = this.f7813b - 1;
        this.f7813b = i11;
        if (i11 == 0) {
            Handler handler = this.f7816e;
            Intrinsics.checkNotNull(handler);
            handler.postDelayed(this.f7818g, 700L);
        }
    }

    /* renamed from: e */
    public final void m10341e() {
        int i11 = this.f7813b + 1;
        this.f7813b = i11;
        if (i11 == 1) {
            if (this.f7814c) {
                this.f7817f.m10431i(Lifecycle.Event.ON_RESUME);
                this.f7814c = false;
            } else {
                Handler handler = this.f7816e;
                Intrinsics.checkNotNull(handler);
                handler.removeCallbacks(this.f7818g);
            }
        }
    }

    /* renamed from: f */
    public final void m10342f() {
        int i11 = this.f7812a + 1;
        this.f7812a = i11;
        if (i11 == 1 && this.f7815d) {
            this.f7817f.m10431i(Lifecycle.Event.ON_START);
            this.f7815d = false;
        }
    }

    /* renamed from: g */
    public final void m10343g() {
        this.f7812a--;
        m10346k();
    }

    /* renamed from: h */
    public final void m10344h(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f7816e = new Handler();
        this.f7817f.m10431i(Lifecycle.Event.ON_CREATE);
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type android.app.Application");
        ((Application) applicationContext).registerActivityLifecycleCallbacks(new c());
    }

    /* renamed from: j */
    public final void m10345j() {
        if (this.f7813b == 0) {
            this.f7814c = true;
            this.f7817f.m10431i(Lifecycle.Event.ON_PAUSE);
        }
    }

    /* renamed from: k */
    public final void m10346k() {
        if (this.f7812a == 0 && this.f7814c) {
            this.f7817f.m10431i(Lifecycle.Event.ON_STOP);
            this.f7815d = true;
        }
    }
}
