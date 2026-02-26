package com.google.firebase;

import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.text.TextUtils;
import androidx.collection.C1377a;
import androidx.core.os.AbstractC1598p;
import b00.ComponentCallbacks2C3138c;
import com.google.firebase.components.C11932c;
import com.google.firebase.components.C11936g;
import com.google.firebase.components.C11944o;
import com.google.firebase.components.C11950u;
import com.google.firebase.components.ComponentDiscoveryService;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import com.google.firebase.concurrent.UiExecutor;
import com.google.firebase.heartbeatinfo.C12099a;
import com.google.firebase.provider.FirebaseInitProvider;
import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import d00.AbstractC13904k;
import d00.AbstractC13910m;
import h40.InterfaceC15042c;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import k40.InterfaceC17676b;
import l50.AbstractC18872c;
import l50.C18871b;
import n00.AbstractC19269c;
import n00.AbstractC19281o;
import n00.AbstractC19282p;
import p030b2.AbstractC3269r;
import p40.C20056a;

/* renamed from: com.google.firebase.f */
/* loaded from: classes.dex */
public class C12096f {

    /* renamed from: k */
    public static final Object f36451k = new Object();

    /* renamed from: l */
    public static final Map f36452l = new C1377a();

    /* renamed from: a */
    public final Context f36453a;

    /* renamed from: b */
    public final String f36454b;

    /* renamed from: c */
    public final C12116m f36455c;

    /* renamed from: d */
    public final C11944o f36456d;

    /* renamed from: g */
    public final C11950u f36459g;

    /* renamed from: h */
    public final InterfaceC17676b f36460h;

    /* renamed from: e */
    public final AtomicBoolean f36457e = new AtomicBoolean(false);

    /* renamed from: f */
    public final AtomicBoolean f36458f = new AtomicBoolean();

    /* renamed from: i */
    public final List f36461i = new CopyOnWriteArrayList();

    /* renamed from: j */
    public final List f36462j = new CopyOnWriteArrayList();

    /* renamed from: com.google.firebase.f$a */
    public interface a {
        /* renamed from: a */
        void mo43448a(boolean z11);
    }

    /* renamed from: com.google.firebase.f$b */
    public static class b implements ComponentCallbacks2C3138c.a {

        /* renamed from: a */
        public static AtomicReference f36463a = new AtomicReference();

        /* renamed from: c */
        public static void m43507c(Context context) {
            if (AbstractC19281o.m61932a() && (context.getApplicationContext() instanceof Application)) {
                Application application = (Application) context.getApplicationContext();
                if (f36463a.get() == null) {
                    b bVar = new b();
                    if (AbstractC3269r.m14909a(f36463a, null, bVar)) {
                        ComponentCallbacks2C3138c.m14605c(application);
                        ComponentCallbacks2C3138c.m14604b().m14606a(bVar);
                    }
                }
            }
        }

        @Override // b00.ComponentCallbacks2C3138c.a
        /* renamed from: a */
        public void mo14610a(boolean z11) {
            synchronized (C12096f.f36451k) {
                try {
                    Iterator it = new ArrayList(C12096f.f36452l.values()).iterator();
                    while (it.hasNext()) {
                        C12096f c12096f = (C12096f) it.next();
                        if (c12096f.f36457e.get()) {
                            c12096f.m43505y(z11);
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    /* renamed from: com.google.firebase.f$c */
    /* loaded from: classes5.dex */
    public static class c extends BroadcastReceiver {

        /* renamed from: b */
        public static AtomicReference f36464b = new AtomicReference();

        /* renamed from: a */
        public final Context f36465a;

        public c(Context context) {
            this.f36465a = context;
        }

        /* renamed from: b */
        public static void m43509b(Context context) {
            if (f36464b.get() == null) {
                c cVar = new c(context);
                if (AbstractC3269r.m14909a(f36464b, null, cVar)) {
                    context.registerReceiver(cVar, new IntentFilter("android.intent.action.USER_UNLOCKED"));
                }
            }
        }

        /* renamed from: c */
        public void m43510c() {
            this.f36465a.unregisterReceiver(this);
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            synchronized (C12096f.f36451k) {
                try {
                    Iterator it = C12096f.f36452l.values().iterator();
                    while (it.hasNext()) {
                        ((C12096f) it.next()).m43502r();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            m43510c();
        }
    }

    public C12096f(final Context context, String str, C12116m c12116m) {
        this.f36453a = (Context) AbstractC13910m.m49335l(context);
        this.f36454b = AbstractC13910m.m49329f(str);
        this.f36455c = (C12116m) AbstractC13910m.m49335l(c12116m);
        AbstractC12157n abstractC12157nM44134b = FirebaseInitProvider.m44134b();
        AbstractC18872c.m60679b("Firebase");
        AbstractC18872c.m60679b("ComponentDiscovery");
        List listM43005b = C11936g.m43003c(context, ComponentDiscoveryService.class).m43005b();
        AbstractC18872c.m60678a();
        AbstractC18872c.m60679b("Runtime");
        C11944o.b bVarM43027f = C11944o.m43013m(UiExecutor.INSTANCE).m43025d(listM43005b).m43024c(new FirebaseCommonRegistrar()).m43024c(new ExecutorsRegistrar()).m43023b(C11932c.m42976q(context, Context.class, new Class[0])).m43023b(C11932c.m42976q(this, C12096f.class, new Class[0])).m43023b(C11932c.m42976q(c12116m, C12116m.class, new Class[0])).m43027f(new C18871b());
        if (AbstractC1598p.m7102a(context) && FirebaseInitProvider.m44135c()) {
            bVarM43027f.m43023b(C11932c.m42976q(abstractC12157nM44134b, AbstractC12157n.class, new Class[0]));
        }
        C11944o c11944oM43026e = bVarM43027f.m43026e();
        this.f36456d = c11944oM43026e;
        AbstractC18872c.m60678a();
        this.f36459g = new C11950u(new InterfaceC17676b() { // from class: com.google.firebase.d
            @Override // k40.InterfaceC17676b
            public final Object get() {
                return C12096f.m43482b(this.f36422a, context);
            }
        });
        this.f36460h = c11944oM43026e.mo42965g(C12099a.class);
        m43494g(new a() { // from class: com.google.firebase.e
            @Override // com.google.firebase.C12096f.a
            /* renamed from: a */
            public final void mo43448a(boolean z11) {
                C12096f.m43481a(this.f36424a, z11);
            }
        });
        AbstractC18872c.m60678a();
    }

    /* renamed from: a */
    public static /* synthetic */ void m43481a(C12096f c12096f, boolean z11) {
        if (z11) {
            c12096f.getClass();
        } else {
            ((C12099a) c12096f.f36460h.get()).m43519h();
        }
    }

    /* renamed from: b */
    public static /* synthetic */ C20056a m43482b(C12096f c12096f, Context context) {
        return new C20056a(context, c12096f.m43501q(), (InterfaceC15042c) c12096f.f36456d.mo42959a(InterfaceC15042c.class));
    }

    /* renamed from: k */
    public static List m43487k() {
        ArrayList arrayList = new ArrayList();
        synchronized (f36451k) {
            try {
                Iterator it = f36452l.values().iterator();
                while (it.hasNext()) {
                    arrayList.add(((C12096f) it.next()).m43499o());
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    /* renamed from: m */
    public static C12096f m43488m() {
        C12096f c12096f;
        synchronized (f36451k) {
            try {
                c12096f = (C12096f) f36452l.get("[DEFAULT]");
                if (c12096f == null) {
                    throw new IllegalStateException("Default FirebaseApp is not initialized in this process " + AbstractC19282p.m61942a() + ". Make sure to call FirebaseApp.initializeApp(Context) first.");
                }
                ((C12099a) c12096f.f36460h.get()).m43519h();
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return c12096f;
    }

    /* renamed from: n */
    public static C12096f m43489n(String str) {
        C12096f c12096f;
        String str2;
        synchronized (f36451k) {
            try {
                c12096f = (C12096f) f36452l.get(m43493x(str));
                if (c12096f == null) {
                    List listM43487k = m43487k();
                    if (listM43487k.isEmpty()) {
                        str2 = "";
                    } else {
                        str2 = "Available app names: " + TextUtils.join(AVFSCacheConstants.COMMA_SEP, listM43487k);
                    }
                    throw new IllegalStateException(String.format("FirebaseApp with name %s doesn't exist. %s", str, str2));
                }
                ((C12099a) c12096f.f36460h.get()).m43519h();
            } finally {
            }
        }
        return c12096f;
    }

    /* renamed from: s */
    public static C12096f m43490s(Context context) {
        synchronized (f36451k) {
            try {
                if (f36452l.containsKey("[DEFAULT]")) {
                    return m43488m();
                }
                C12116m c12116mM43626a = C12116m.m43626a(context);
                if (c12116mM43626a == null) {
                    return null;
                }
                return m43491t(context, c12116mM43626a);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: t */
    public static C12096f m43491t(Context context, C12116m c12116m) {
        return m43492u(context, c12116m, "[DEFAULT]");
    }

    /* renamed from: u */
    public static C12096f m43492u(Context context, C12116m c12116m, String str) {
        C12096f c12096f;
        b.m43507c(context);
        String strM43493x = m43493x(str);
        if (context.getApplicationContext() != null) {
            context = context.getApplicationContext();
        }
        synchronized (f36451k) {
            Map map = f36452l;
            AbstractC13910m.m49340q(!map.containsKey(strM43493x), "FirebaseApp name " + strM43493x + " already exists!");
            AbstractC13910m.m49336m(context, "Application context cannot be null.");
            c12096f = new C12096f(context, strM43493x, c12116m);
            map.put(strM43493x, c12096f);
        }
        c12096f.m43502r();
        return c12096f;
    }

    /* renamed from: x */
    public static String m43493x(String str) {
        return str.trim();
    }

    public boolean equals(Object obj) {
        if (obj instanceof C12096f) {
            return this.f36454b.equals(((C12096f) obj).m43499o());
        }
        return false;
    }

    /* renamed from: g */
    public void m43494g(a aVar) {
        m43496i();
        if (this.f36457e.get() && ComponentCallbacks2C3138c.m14604b().m14607d()) {
            aVar.mo43448a(true);
        }
        this.f36461i.add(aVar);
    }

    /* renamed from: h */
    public void m43495h(InterfaceC12097g interfaceC12097g) {
        m43496i();
        AbstractC13910m.m49335l(interfaceC12097g);
        this.f36462j.add(interfaceC12097g);
    }

    public int hashCode() {
        return this.f36454b.hashCode();
    }

    /* renamed from: i */
    public final void m43496i() {
        AbstractC13910m.m49340q(!this.f36458f.get(), "FirebaseApp was deleted");
    }

    /* renamed from: j */
    public Object m43497j(Class cls) {
        m43496i();
        return this.f36456d.mo42959a(cls);
    }

    /* renamed from: l */
    public Context m43498l() {
        m43496i();
        return this.f36453a;
    }

    /* renamed from: o */
    public String m43499o() {
        m43496i();
        return this.f36454b;
    }

    /* renamed from: p */
    public C12116m m43500p() {
        m43496i();
        return this.f36455c;
    }

    /* renamed from: q */
    public String m43501q() {
        return AbstractC19269c.m61912d(m43499o().getBytes(Charset.defaultCharset())) + "+" + AbstractC19269c.m61912d(m43500p().m43628c().getBytes(Charset.defaultCharset()));
    }

    /* renamed from: r */
    public final void m43502r() {
        if (!AbstractC1598p.m7102a(this.f36453a)) {
            m43499o();
            c.m43509b(this.f36453a);
        } else {
            m43499o();
            this.f36456d.m43017p(m43504w());
            ((C12099a) this.f36460h.get()).m43519h();
        }
    }

    public String toString() {
        return AbstractC13904k.m49315c(this).m49316a("name", this.f36454b).m49316a("options", this.f36455c).toString();
    }

    /* renamed from: v */
    public boolean m43503v() {
        m43496i();
        return ((C20056a) this.f36459g.get()).m64351b();
    }

    /* renamed from: w */
    public boolean m43504w() {
        return "[DEFAULT]".equals(m43499o());
    }

    /* renamed from: y */
    public final void m43505y(boolean z11) {
        Iterator it = this.f36461i.iterator();
        while (it.hasNext()) {
            ((a) it.next()).mo43448a(z11);
        }
    }
}
