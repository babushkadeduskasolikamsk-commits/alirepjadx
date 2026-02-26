package a60;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import java.util.HashSet;
import java.util.Set;

/* renamed from: a60.a */
/* loaded from: classes5.dex */
public class C0126a {

    /* renamed from: a */
    public final a f278a;

    /* renamed from: a60.a$a */
    public static class a {

        /* renamed from: a */
        public final Set f279a = new HashSet();

        /* renamed from: b */
        public final Application f280b;

        /* renamed from: a60.a$a$a, reason: collision with other inner class name */
        public class C23489a implements Application.ActivityLifecycleCallbacks {

            /* renamed from: a */
            public final /* synthetic */ b f281a;

            public C23489a(b bVar) {
                this.f281a = bVar;
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityCreated(Activity activity, Bundle bundle) {
                this.f281a.m447a(activity, bundle);
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityDestroyed(Activity activity) {
                this.f281a.m448b(activity);
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityPaused(Activity activity) {
                this.f281a.m449c(activity);
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityResumed(Activity activity) {
                this.f281a.m450d(activity);
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
                this.f281a.m451e(activity, bundle);
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityStarted(Activity activity) {
                this.f281a.mo452f(activity);
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityStopped(Activity activity) {
                this.f281a.m453g(activity);
            }
        }

        public a(Application application) {
            this.f280b = application;
        }

        /* renamed from: b */
        public final boolean m446b(b bVar) {
            if (this.f280b == null) {
                return false;
            }
            C23489a c23489a = new C23489a(bVar);
            this.f280b.registerActivityLifecycleCallbacks(c23489a);
            this.f279a.add(c23489a);
            return true;
        }
    }

    public C0126a(Context context) {
        this.f278a = new a((Application) context.getApplicationContext());
    }

    /* renamed from: a */
    public boolean m444a(b bVar) {
        a aVar = this.f278a;
        return aVar != null && aVar.m446b(bVar);
    }

    /* renamed from: a60.a$b */
    public static abstract class b {
        /* renamed from: f */
        public abstract void mo452f(Activity activity);

        /* renamed from: b */
        public void m448b(Activity activity) {
        }

        /* renamed from: c */
        public void m449c(Activity activity) {
        }

        /* renamed from: d */
        public void m450d(Activity activity) {
        }

        /* renamed from: g */
        public void m453g(Activity activity) {
        }

        /* renamed from: a */
        public void m447a(Activity activity, Bundle bundle) {
        }

        /* renamed from: e */
        public void m451e(Activity activity, Bundle bundle) {
        }
    }
}
