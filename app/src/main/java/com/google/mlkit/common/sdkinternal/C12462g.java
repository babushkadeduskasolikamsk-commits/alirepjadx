package com.google.mlkit.common.sdkinternal;

import android.content.Context;
import com.google.firebase.components.C11932c;
import com.google.firebase.components.C11936g;
import com.google.firebase.components.C11944o;
import com.google.mlkit.common.internal.MlKitComponentDiscoveryService;
import d00.AbstractC13910m;
import i10.AbstractC15272k;

/* renamed from: com.google.mlkit.common.sdkinternal.g */
/* loaded from: classes.dex */
public class C12462g {

    /* renamed from: b */
    public static final Object f37440b = new Object();

    /* renamed from: c */
    public static C12462g f37441c;

    /* renamed from: a */
    public C11944o f37442a;

    /* renamed from: c */
    public static C12462g m44890c() {
        C12462g c12462g;
        synchronized (f37440b) {
            AbstractC13910m.m49340q(f37441c != null, "MlKitContext has not been initialized");
            c12462g = (C12462g) AbstractC13910m.m49335l(f37441c);
        }
        return c12462g;
    }

    /* renamed from: d */
    public static C12462g m44891d(Context context) {
        C12462g c12462g;
        synchronized (f37440b) {
            AbstractC13910m.m49340q(f37441c == null, "MlKitContext is already initialized");
            C12462g c12462g2 = new C12462g();
            f37441c = c12462g2;
            Context contextM44892e = m44892e(context);
            C11944o c11944oM43026e = C11944o.m43013m(AbstractC15272k.f45188a).m43025d(C11936g.m43003c(contextM44892e, MlKitComponentDiscoveryService.class).m43005b()).m43023b(C11932c.m42976q(contextM44892e, Context.class, new Class[0])).m43023b(C11932c.m42976q(c12462g2, C12462g.class, new Class[0])).m43026e();
            c12462g2.f37442a = c11944oM43026e;
            c11944oM43026e.m43017p(true);
            c12462g = f37441c;
        }
        return c12462g;
    }

    /* renamed from: e */
    public static Context m44892e(Context context) {
        Context applicationContext = context.getApplicationContext();
        return applicationContext != null ? applicationContext : context;
    }

    /* renamed from: a */
    public Object m44893a(Class cls) {
        AbstractC13910m.m49340q(f37441c == this, "MlKitContext has been deleted");
        AbstractC13910m.m49335l(this.f37442a);
        return this.f37442a.mo42959a(cls);
    }

    /* renamed from: b */
    public Context m44894b() {
        return (Context) m44893a(Context.class);
    }
}
