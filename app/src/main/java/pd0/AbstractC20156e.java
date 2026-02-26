package pd0;

import android.app.Application;
import android.os.Handler;
import android.os.Looper;
import androidx.view.ComponentActivity;
import androidx.view.result.AbstractC0467d;
import androidx.view.result.InterfaceC0464a;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;
import p350k0.AbstractC17618a;
import pd0.AbstractC20156e;

/* renamed from: pd0.e */
/* loaded from: classes6.dex */
public abstract class AbstractC20156e {

    /* renamed from: a */
    public static final Handler f59111a = new Handler(Looper.getMainLooper());

    /* renamed from: pd0.e$a */
    public static final class a implements InterfaceC0464a {

        /* renamed from: a */
        public final /* synthetic */ Application f59112a;

        /* renamed from: b */
        public final /* synthetic */ C20162k f59113b;

        /* renamed from: c */
        public final /* synthetic */ C20161j f59114c;

        /* renamed from: d */
        public final /* synthetic */ InterfaceC0464a f59115d;

        /* renamed from: e */
        public final /* synthetic */ C20160i f59116e;

        public a(Application application, C20162k c20162k, C20161j c20161j, InterfaceC0464a interfaceC0464a, C20160i c20160i) {
            this.f59112a = application;
            this.f59113b = c20162k;
            this.f59114c = c20161j;
            this.f59115d = interfaceC0464a;
            this.f59116e = c20160i;
        }

        /* renamed from: c */
        public static final void m64606c(C20160i c20160i) {
            AbstractC0467d abstractC0467dM64612a = c20160i.m64612a();
            if (abstractC0467dM64612a != null) {
                abstractC0467dM64612a.mo1243c();
            }
        }

        @Override // androidx.view.result.InterfaceC0464a
        /* renamed from: a */
        public void mo1255a(Object obj) {
            Handler handler = AbstractC20156e.f59111a;
            final C20160i c20160i = this.f59116e;
            handler.post(new Runnable() { // from class: pd0.d
                @Override // java.lang.Runnable
                public final void run() {
                    AbstractC20156e.a.m64606c(c20160i);
                }
            });
            this.f59112a.unregisterActivityLifecycleCallbacks(this.f59113b);
            this.f59112a.unregisterActivityLifecycleCallbacks(this.f59114c);
            this.f59115d.mo1255a(obj);
        }
    }

    /* renamed from: c */
    public static final String m64601c(String str) {
        return "core:activity:safe_activity_result_callback_id_" + str;
    }

    /* renamed from: d */
    public static final AbstractC0467d m64602d(ComponentActivity componentActivity, String key, AbstractC17618a contract, InterfaceC0464a callback) {
        Intrinsics.checkNotNullParameter(componentActivity, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(contract, "contract");
        Intrinsics.checkNotNullParameter(callback, "callback");
        return m64603e(new WeakReference(componentActivity), key, contract, callback);
    }

    /* renamed from: e */
    public static final AbstractC0467d m64603e(WeakReference weakReference, String str, AbstractC17618a abstractC17618a, InterfaceC0464a interfaceC0464a) {
        Application application = m64604f(weakReference).getApplication();
        C20160i c20160i = new C20160i(null, 1, null);
        C20159h c20159h = new C20159h(null, 1, null);
        C20162k c20162k = new C20162k(str, abstractC17618a, c20160i, c20159h);
        application.registerActivityLifecycleCallbacks(c20162k);
        C20161j c20161j = new C20161j(str, m64604f(weakReference), c20159h);
        application.registerActivityLifecycleCallbacks(c20161j);
        a aVar = new a(application, c20162k, c20161j, interfaceC0464a, c20160i);
        c20159h.m64611c(aVar);
        AbstractC0467d abstractC0467dM1239j = m64604f(weakReference).mo1154x().m1239j(str, abstractC17618a, aVar);
        c20160i.m64613b(abstractC0467dM1239j);
        Intrinsics.checkNotNullExpressionValue(abstractC0467dM1239j, "also(...)");
        return abstractC0467dM1239j;
    }

    /* renamed from: f */
    public static final ComponentActivity m64604f(WeakReference weakReference) {
        Object obj = weakReference.get();
        if (obj != null) {
            return (ComponentActivity) obj;
        }
        throw new IllegalArgumentException("Required value was null.");
    }
}
