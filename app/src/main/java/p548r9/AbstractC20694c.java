package p548r9;

import android.app.Application;
import p605s9.C21480b;

/* renamed from: r9.c */
/* loaded from: classes.dex */
public abstract class AbstractC20694c {
    public static final <T extends AbstractC20694c> T getServiceInstance(Class<T> cls) {
        C20695d.m66198f().m66206h();
        T t11 = (T) C21480b.m68931a().m68932b(cls);
        if (t11 == null && C20695d.m66198f().m66204e() != null) {
            C20695d.m66198f().m66204e().mo29177a(cls.getName());
        }
        return t11;
    }

    @Deprecated
    public void doInit(Application application, C21480b c21480b) {
        init(application);
    }

    public final Application getApplication() {
        return C20695d.m66198f().m66202c();
    }

    public final C20696e getRuntimeContext() {
        return C20695d.m66198f().m66207i();
    }

    public abstract void init(Application application);
}
