package p177e4;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import androidx.startup.InitializationProvider;
import androidx.startup.StartupException;
import androidx.tracing.AbstractC2819a;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* renamed from: e4.a */
/* loaded from: classes.dex */
public final class C14141a {

    /* renamed from: d */
    public static volatile C14141a f41825d;

    /* renamed from: e */
    public static final Object f41826e = new Object();

    /* renamed from: c */
    public final Context f41829c;

    /* renamed from: b */
    public final Set f41828b = new HashSet();

    /* renamed from: a */
    public final Map f41827a = new HashMap();

    public C14141a(Context context) {
        this.f41829c = context.getApplicationContext();
    }

    /* renamed from: e */
    public static C14141a m50063e(Context context) {
        if (f41825d == null) {
            synchronized (f41826e) {
                try {
                    if (f41825d == null) {
                        f41825d = new C14141a(context);
                    }
                } finally {
                }
            }
        }
        return f41825d;
    }

    /* renamed from: a */
    public void m50064a() {
        try {
            try {
                AbstractC2819a.m13256c("Startup");
                m50065b(this.f41829c.getPackageManager().getProviderInfo(new ComponentName(this.f41829c.getPackageName(), InitializationProvider.class.getName()), 128).metaData);
            } catch (PackageManager.NameNotFoundException e11) {
                throw new StartupException(e11);
            }
        } finally {
            AbstractC2819a.m13259f();
        }
    }

    /* renamed from: b */
    public void m50065b(Bundle bundle) throws ClassNotFoundException {
        String string = this.f41829c.getString(AbstractC14143c.f41830a);
        if (bundle != null) {
            try {
                HashSet hashSet = new HashSet();
                for (String str : bundle.keySet()) {
                    if (string.equals(bundle.getString(str, null))) {
                        Class<?> cls = Class.forName(str);
                        if (InterfaceC14142b.class.isAssignableFrom(cls)) {
                            this.f41828b.add(cls);
                        }
                    }
                }
                Iterator it = this.f41828b.iterator();
                while (it.hasNext()) {
                    m50067d((Class) it.next(), hashSet);
                }
            } catch (ClassNotFoundException e11) {
                throw new StartupException(e11);
            }
        }
    }

    /* renamed from: c */
    public Object m50066c(Class cls) {
        Object objM50067d;
        synchronized (f41826e) {
            try {
                objM50067d = this.f41827a.get(cls);
                if (objM50067d == null) {
                    objM50067d = m50067d(cls, new HashSet());
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return objM50067d;
    }

    /* renamed from: d */
    public final Object m50067d(Class cls, Set set) {
        Object objMo9203a;
        if (AbstractC2819a.m13261h()) {
            try {
                AbstractC2819a.m13256c(cls.getSimpleName());
            } catch (Throwable th2) {
                AbstractC2819a.m13259f();
                throw th2;
            }
        }
        if (set.contains(cls)) {
            throw new IllegalStateException(String.format("Cannot initialize %s. Cycle detected.", cls.getName()));
        }
        if (this.f41827a.containsKey(cls)) {
            objMo9203a = this.f41827a.get(cls);
        } else {
            set.add(cls);
            try {
                InterfaceC14142b interfaceC14142b = (InterfaceC14142b) cls.getDeclaredConstructor(null).newInstance(null);
                List<Class> listMo9204b = interfaceC14142b.mo9204b();
                if (!listMo9204b.isEmpty()) {
                    for (Class cls2 : listMo9204b) {
                        if (!this.f41827a.containsKey(cls2)) {
                            m50067d(cls2, set);
                        }
                    }
                }
                objMo9203a = interfaceC14142b.mo9203a(this.f41829c);
                set.remove(cls);
                this.f41827a.put(cls, objMo9203a);
            } catch (Throwable th3) {
                throw new StartupException(th3);
            }
        }
        AbstractC2819a.m13259f();
        return objMo9203a;
    }

    /* renamed from: f */
    public Object m50068f(Class cls) {
        return m50066c(cls);
    }

    /* renamed from: g */
    public boolean m50069g(Class cls) {
        return this.f41828b.contains(cls);
    }
}
