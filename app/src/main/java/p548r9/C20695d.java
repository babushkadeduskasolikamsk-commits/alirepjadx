package p548r9;

import android.app.Application;
import android.support.v4.media.AbstractC0272a;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import p605s9.AbstractC21482d;
import p605s9.C21480b;
import p605s9.InterfaceC21479a;

/* renamed from: r9.d */
/* loaded from: classes.dex */
public final class C20695d {

    /* renamed from: f */
    public static final C20695d f60899f = new C20695d();

    /* renamed from: g */
    public static final ArrayList f60900g = new ArrayList();

    /* renamed from: h */
    public static boolean f60901h = false;

    /* renamed from: c */
    public C20696e f60904c;

    /* renamed from: d */
    public a f60905d;

    /* renamed from: a */
    public final List f60902a = new ArrayList();

    /* renamed from: b */
    public Application f60903b = null;

    /* renamed from: e */
    public HashMap f60906e = new HashMap();

    /* renamed from: r9.d$a */
    public interface a {
        /* renamed from: a */
        void mo29177a(String str);
    }

    /* renamed from: r9.d$b */
    /* loaded from: classes4.dex */
    public interface b {
    }

    /* renamed from: f */
    public static C20695d m66198f() {
        return f60899f;
    }

    /* renamed from: l */
    public static void m66199l(String str, String str2) {
        AbstractC21482d.m68940d(str, str2);
        C21480b.m68931a().m68934d(str);
    }

    /* renamed from: a */
    public final void m66200a(Application application) {
        if (this.f60903b == null && application == null) {
            throw new IllegalStateException("please invoke method setApplicationContext first in your Application.onCreate first");
        }
        if (application != null) {
            this.f60903b = application;
        }
        if (this.f60904c == null) {
            this.f60904c = C20696e.m66213a();
        }
    }

    /* renamed from: b */
    public void m66201b(Application application) {
        m66200a(application);
        AbstractC21482d.m68939c(this.f60903b);
        m66209k();
    }

    /* renamed from: c */
    public Application m66202c() {
        return this.f60903b;
    }

    /* renamed from: d */
    public synchronized AbstractC20694c m66203d(String str) {
        return (AbstractC20694c) this.f60906e.get(str);
    }

    /* renamed from: e */
    public a m66204e() {
        return this.f60905d;
    }

    /* renamed from: g */
    public InterfaceC21479a m66205g() {
        return null;
    }

    /* renamed from: h */
    public b m66206h() {
        return null;
    }

    /* renamed from: i */
    public C20696e m66207i() {
        if (this.f60904c == null) {
            this.f60904c = C20696e.m66213a();
        }
        return this.f60904c;
    }

    /* renamed from: k */
    public final void m66209k() {
        ArrayList arrayListM68938b = AbstractC21482d.m68938b();
        if (arrayListM68938b != null && !arrayListM68938b.isEmpty()) {
            ArrayList arrayList = f60900g;
            synchronized (arrayList) {
                arrayList.addAll(arrayListM68938b);
            }
        }
        if (!f60901h) {
            ArrayList arrayList2 = f60900g;
            synchronized (arrayList2) {
                try {
                    Iterator it = arrayList2.iterator();
                    while (it.hasNext()) {
                        AbstractC0272a.m854a(it.next());
                        m66208j(null);
                    }
                } finally {
                }
            }
        }
        f60901h = true;
    }

    /* renamed from: m */
    public C20695d m66210m(Application application) {
        if (this.f60903b != null) {
            return this;
        }
        this.f60903b = application;
        return this;
    }

    /* renamed from: n */
    public void m66211n(a aVar) {
        this.f60905d = aVar;
    }

    /* renamed from: o */
    public C20695d m66212o(C20696e c20696e) {
        this.f60904c = c20696e;
        return this;
    }

    /* renamed from: j */
    public final void m66208j(AbstractC20692a abstractC20692a) {
    }
}
