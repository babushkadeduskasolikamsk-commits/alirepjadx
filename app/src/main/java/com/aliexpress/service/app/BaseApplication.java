package com.aliexpress.service.app;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.support.v4.media.AbstractC0272a;
import android.view.View;
import androidx.fragment.app.Fragment;
import java.util.ArrayList;
import java.util.List;
import s30.C21415i;

/* loaded from: classes.dex */
public class BaseApplication extends BaseCompatApplication {

    /* renamed from: f */
    public static List f25145f = new ArrayList();

    /* renamed from: a */
    public int f25146a = 0;

    /* renamed from: b */
    public final ArrayList f25147b = new ArrayList();

    /* renamed from: c */
    public final ArrayList f25148c = new ArrayList();

    /* renamed from: d */
    public final ArrayList f25149d = new ArrayList();

    /* renamed from: e */
    public final ArrayList f25150e = new ArrayList();

    /* renamed from: com.aliexpress.service.app.BaseApplication$a */
    public class C8157a implements Application.ActivityLifecycleCallbacks {
        public C8157a() {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
            BaseApplication.f25145f.add(activity);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            BaseApplication.f25145f.remove(activity);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
            BaseApplication.this.m30692C(true);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
            BaseApplication.this.m30692C(false);
        }
    }

    /* renamed from: com.aliexpress.service.app.BaseApplication$b */
    public interface InterfaceC8158b {
        /* renamed from: a */
        void mo30713a(Activity activity);

        /* renamed from: b */
        void mo30714b(Activity activity);
    }

    /* renamed from: com.aliexpress.service.app.BaseApplication$c */
    public interface InterfaceC8159c {
        /* renamed from: a */
        void mo29112a(Application application);

        /* renamed from: c */
        void mo29113c(Application application);
    }

    /* renamed from: f */
    public static List m30689f() {
        return f25145f;
    }

    /* renamed from: A */
    public void m30690A(InterfaceC8159c interfaceC8159c) {
        synchronized (this.f25147b) {
            this.f25147b.add(interfaceC8159c);
        }
    }

    /* renamed from: B */
    public void m30691B(InterfaceC8158b interfaceC8158b) {
        synchronized (this.f25148c) {
            this.f25148c.remove(interfaceC8158b);
        }
    }

    /* renamed from: C */
    public final void m30692C(boolean z11) {
        if (z11) {
            int i11 = this.f25146a;
            this.f25146a = i11 + 1;
            if (i11 == 0) {
                m30700n();
            }
        } else {
            int i12 = this.f25146a - 1;
            this.f25146a = i12;
            if (i12 == 0) {
                m30699m();
            }
        }
        if (this.f25146a < 0) {
            C21415i.m68740b().m68743e(new Throwable("mActivityVisibleCountLessZero"));
        }
    }

    /* renamed from: g */
    public final Object[] m30693g() {
        Object[] array;
        synchronized (this.f25148c) {
            try {
                array = this.f25148c.size() > 0 ? this.f25148c.toArray() : null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return array;
    }

    /* renamed from: h */
    public final Object[] m30694h() {
        Object[] array;
        synchronized (this.f25147b) {
            try {
                array = this.f25147b.size() > 0 ? this.f25147b.toArray() : null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return array;
    }

    /* renamed from: i */
    public final Object[] m30695i() {
        Object[] array;
        synchronized (this.f25149d) {
            try {
                array = this.f25149d.size() > 0 ? this.f25149d.toArray() : null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return array;
    }

    /* renamed from: j */
    public final Object[] m30696j() {
        Object[] array;
        synchronized (this.f25150e) {
            try {
                array = this.f25150e.size() > 0 ? this.f25150e.toArray() : null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return array;
    }

    /* renamed from: k */
    public void m30697k(Activity activity) {
        Object[] objArrM30693g = m30693g();
        if (objArrM30693g != null) {
            for (Object obj : objArrM30693g) {
                ((InterfaceC8158b) obj).mo30714b(activity);
            }
        }
    }

    /* renamed from: l */
    public void m30698l(Activity activity) {
        Object[] objArrM30693g = m30693g();
        if (objArrM30693g != null) {
            for (Object obj : objArrM30693g) {
                ((InterfaceC8158b) obj).mo30713a(activity);
            }
        }
    }

    /* renamed from: m */
    public final void m30699m() {
        Object[] objArrM30694h = m30694h();
        if (objArrM30694h != null) {
            for (Object obj : objArrM30694h) {
                ((InterfaceC8159c) obj).mo29112a(this);
            }
        }
    }

    /* renamed from: n */
    public final void m30700n() {
        Object[] objArrM30694h = m30694h();
        if (objArrM30694h != null) {
            for (Object obj : objArrM30694h) {
                ((InterfaceC8159c) obj).mo29113c(this);
            }
        }
    }

    /* renamed from: o */
    public void m30701o(Fragment fragment, Activity activity) {
        Object[] objArrM30695i = m30695i();
        if (objArrM30695i == null || objArrM30695i.length <= 0) {
            return;
        }
        AbstractC0272a.m854a(objArrM30695i[0]);
        throw null;
    }

    @Override // com.aliexpress.service.app.BaseCompatApplication, ru.aliexpress.buyer.core.app.CoreApplication, android.app.Application
    public void onCreate() {
        super.onCreate();
        registerActivityLifecycleCallbacks(new C8157a());
    }

    /* renamed from: p */
    public void m30702p(Fragment fragment, Bundle bundle) {
        Object[] objArrM30695i = m30695i();
        if (objArrM30695i == null || objArrM30695i.length <= 0) {
            return;
        }
        AbstractC0272a.m854a(objArrM30695i[0]);
        throw null;
    }

    /* renamed from: q */
    public void m30703q(Fragment fragment) {
        Object[] objArrM30695i = m30695i();
        if (objArrM30695i == null || objArrM30695i.length <= 0) {
            return;
        }
        AbstractC0272a.m854a(objArrM30695i[0]);
        throw null;
    }

    /* renamed from: r */
    public void m30704r(Fragment fragment) {
        Object[] objArrM30695i = m30695i();
        if (objArrM30695i == null || objArrM30695i.length <= 0) {
            return;
        }
        AbstractC0272a.m854a(objArrM30695i[0]);
        throw null;
    }

    /* renamed from: s */
    public void m30705s(Fragment fragment) {
        Object[] objArrM30695i = m30695i();
        if (objArrM30695i == null || objArrM30695i.length <= 0) {
            return;
        }
        AbstractC0272a.m854a(objArrM30695i[0]);
        throw null;
    }

    /* renamed from: t */
    public void m30706t(Fragment fragment) {
        Object[] objArrM30695i = m30695i();
        if (objArrM30695i == null || objArrM30695i.length <= 0) {
            return;
        }
        AbstractC0272a.m854a(objArrM30695i[0]);
        throw null;
    }

    /* renamed from: u */
    public void m30707u(Fragment fragment, Bundle bundle) {
        Object[] objArrM30695i = m30695i();
        if (objArrM30695i == null || objArrM30695i.length <= 0) {
            return;
        }
        AbstractC0272a.m854a(objArrM30695i[0]);
        throw null;
    }

    /* renamed from: v */
    public void m30708v(Fragment fragment) {
        Object[] objArrM30695i = m30695i();
        if (objArrM30695i == null || objArrM30695i.length <= 0) {
            return;
        }
        AbstractC0272a.m854a(objArrM30695i[0]);
        throw null;
    }

    /* renamed from: w */
    public void m30709w(Fragment fragment) {
        Object[] objArrM30695i = m30695i();
        if (objArrM30695i == null || objArrM30695i.length <= 0) {
            return;
        }
        AbstractC0272a.m854a(objArrM30695i[0]);
        throw null;
    }

    /* renamed from: x */
    public void m30710x(Fragment fragment, View view, Bundle bundle) {
        Object[] objArrM30696j = m30696j();
        if (objArrM30696j == null || objArrM30696j.length <= 0) {
            return;
        }
        AbstractC0272a.m854a(objArrM30696j[0]);
        throw null;
    }

    /* renamed from: y */
    public boolean m30711y() {
        return this.f25146a > 0;
    }

    /* renamed from: z */
    public void m30712z(InterfaceC8158b interfaceC8158b) {
        synchronized (this.f25148c) {
            this.f25148c.add(interfaceC8158b);
        }
    }
}
