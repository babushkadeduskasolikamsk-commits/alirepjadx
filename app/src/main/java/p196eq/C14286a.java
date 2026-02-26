package p196eq;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.os.Looper;
import android.support.v4.media.AbstractC0272a;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import p564rr.AbstractC20867d;

/* renamed from: eq.a */
/* loaded from: classes.dex */
public final class C14286a {

    /* renamed from: e */
    public static final C14286a f42204e = new C14286a();

    /* renamed from: a */
    public final ArrayList f42205a;

    /* renamed from: b */
    public final List f42206b;

    /* renamed from: c */
    public final List f42207c;

    /* renamed from: d */
    public a f42208d;

    /* renamed from: eq.a$a */
    public static abstract class a {
        /* renamed from: a */
        public static a m50434a(Application application, C14286a c14286a) {
            return new C23715a(application, c14286a);
        }

        /* renamed from: b */
        public abstract void mo50435b();

        public a() {
        }

        /* renamed from: eq.a$a$a, reason: collision with other inner class name */
        public static class C23715a extends a {

            /* renamed from: a */
            public final Application f42209a;

            /* renamed from: b */
            public final C14286a f42210b;

            /* renamed from: c */
            public final Application.ActivityLifecycleCallbacks f42211c;

            public C23715a(Application application, C14286a c14286a) {
                super();
                this.f42211c = new C23716a();
                this.f42209a = application;
                this.f42210b = c14286a;
            }

            @Override // p196eq.C14286a.a
            /* renamed from: b */
            public void mo50435b() {
                this.f42209a.registerActivityLifecycleCallbacks(this.f42211c);
            }

            /* renamed from: eq.a$a$a$a, reason: collision with other inner class name */
            public class C23716a implements Application.ActivityLifecycleCallbacks {
                public C23716a() {
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityCreated(Activity activity, Bundle bundle) {
                    C23715a.this.f42210b.m50430a(activity);
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityDestroyed(Activity activity) {
                    C23715a.this.f42210b.m50432d(activity);
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityPaused(Activity activity) {
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityResumed(Activity activity) {
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityStarted(Activity activity) {
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityStopped(Activity activity) {
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
                }
            }
        }
    }

    public C14286a() {
        ArrayList arrayList = new ArrayList();
        this.f42205a = arrayList;
        this.f42206b = Collections.unmodifiableList(arrayList);
        this.f42207c = new CopyOnWriteArrayList();
    }

    /* renamed from: c */
    public static C14286a m50428c() {
        return f42204e;
    }

    /* renamed from: e */
    public static boolean m50429e(ArrayList arrayList, Object obj) {
        int size = arrayList.size();
        for (int i11 = 0; i11 < size; i11++) {
            if (((WeakReference) arrayList.get(i11)).get() == obj) {
                arrayList.remove(i11);
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    public void m50430a(Activity activity) {
        AbstractC20867d.m66758b(activity);
        AbstractC20867d.m66757a(Looper.myLooper() == Looper.getMainLooper());
        this.f42205a.add(new WeakReference(activity));
        Iterator it = this.f42207c.iterator();
        if (it.hasNext()) {
            AbstractC0272a.m854a(it.next());
            throw null;
        }
    }

    /* renamed from: b */
    public boolean m50431b(Application application) {
        a aVarM50434a;
        if (this.f42208d != null || (aVarM50434a = a.m50434a(application, this)) == null) {
            return false;
        }
        aVarM50434a.mo50435b();
        this.f42208d = aVarM50434a;
        return true;
    }

    /* renamed from: d */
    public void m50432d(Activity activity) {
        AbstractC20867d.m66758b(activity);
        AbstractC20867d.m66757a(Looper.myLooper() == Looper.getMainLooper());
        if (m50429e(this.f42205a, activity)) {
            Iterator it = this.f42207c.iterator();
            if (it.hasNext()) {
                AbstractC0272a.m854a(it.next());
                throw null;
            }
        }
    }

    /* renamed from: f */
    public Activity m50433f() {
        if (this.f42206b.isEmpty()) {
            return null;
        }
        for (int size = this.f42206b.size() - 1; size >= 0; size--) {
            Activity activity = (Activity) ((WeakReference) this.f42206b.get(size)).get();
            if (activity != null) {
                return activity;
            }
        }
        return null;
    }
}
