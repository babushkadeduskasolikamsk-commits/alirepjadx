package ru.mail.libverify.api;

import android.text.TextUtils;
import hh0.AbstractC15131a;
import ih0.InterfaceC15398a;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedList;
import p315j$.util.concurrent.ConcurrentHashMap;
import ru.mail.libverify.api.C21094q;
import ru.mail.libverify.api.VerificationApi;
import ru.mail.libverify.p568c.InterfaceC21117b;
import ru.mail.libverify.p582o0.AbstractC21222f;
import ru.mail.libverify.p582o0.AbstractC21229m;
import ru.mail.libverify.p584q0.AbstractC21235e;
import ru.mail.libverify.p584q0.EnumC21234a;
import vg0.AbstractC22499a;
import xf0.InterfaceC22983a;

/* renamed from: ru.mail.libverify.api.o */
/* loaded from: classes6.dex */
public final class C21088o {

    /* renamed from: a */
    public volatile ConcurrentHashMap f62533a;

    /* renamed from: f */
    public final InterfaceC21117b f62538f;

    /* renamed from: g */
    public final InterfaceC15398a f62539g;

    /* renamed from: h */
    public final C21094q.k f62540h;

    /* renamed from: j */
    public final InterfaceC22983a f62542j;

    /* renamed from: b */
    public volatile ConcurrentHashMap f62534b = new ConcurrentHashMap();

    /* renamed from: c */
    public final LinkedList f62535c = new LinkedList();

    /* renamed from: d */
    public final ConcurrentHashMap f62536d = new ConcurrentHashMap();

    /* renamed from: e */
    public final ConcurrentHashMap f62537e = new ConcurrentHashMap();

    /* renamed from: i */
    public final Runnable f62541i = new a();

    /* renamed from: ru.mail.libverify.api.o$a */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            C21088o.this.m67527n();
        }
    }

    /* renamed from: ru.mail.libverify.api.o$b */
    public static /* synthetic */ class b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f62544a;

        static {
            int[] iArr = new int[c.values().length];
            f62544a = iArr;
            try {
                iArr[c.ALL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f62544a[c.ALL_HASHED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f62544a[c.TEMPORARY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f62544a[c.NOT_TEMPORARY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* renamed from: ru.mail.libverify.api.o$c */
    public enum c {
        ALL,
        ALL_HASHED,
        TEMPORARY,
        NOT_TEMPORARY
    }

    public C21088o(InterfaceC21117b interfaceC21117b, C21094q.k kVar) {
        this.f62538f = interfaceC21117b;
        C21094q.h hVar = (C21094q.h) interfaceC21117b;
        this.f62539g = hVar.mo67724b();
        this.f62540h = kVar;
        this.f62542j = hVar.mo67727e().getTimeProvider();
    }

    /* renamed from: b */
    public final ArrayList m67515b(c cVar) {
        ArrayList arrayList;
        m67525l();
        ArrayList arrayList2 = new ArrayList();
        int i11 = b.f62544a[cVar.ordinal()];
        if (i11 == 1 || i11 == 2) {
            arrayList = new ArrayList(this.f62533a.values());
            arrayList.addAll(this.f62536d.values());
        } else if (i11 == 3) {
            arrayList = new ArrayList(this.f62536d.values());
        } else {
            if (i11 != 4) {
                throw new IllegalArgumentException();
            }
            arrayList = new ArrayList(this.f62533a.values());
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((C21090o1) it.next()).m67572I0());
        }
        return arrayList2;
    }

    /* renamed from: c */
    public final C21090o1 m67516c(String str, c cVar) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        m67525l();
        int i11 = b.f62544a[cVar.ordinal()];
        if (i11 == 1) {
            C21090o1 c21090o1 = (C21090o1) this.f62533a.get(str);
            return c21090o1 == null ? (C21090o1) this.f62536d.get(str) : c21090o1;
        }
        if (i11 == 2) {
            C21090o1 c21090o12 = (C21090o1) this.f62534b.get(str);
            return c21090o12 == null ? (C21090o1) this.f62537e.get(str) : c21090o12;
        }
        if (i11 == 3) {
            return (C21090o1) this.f62536d.get(str);
        }
        if (i11 == 4) {
            return (C21090o1) this.f62533a.get(str);
        }
        throw new IllegalArgumentException();
    }

    /* renamed from: d */
    public final void m67517d() {
        if (this.f62533a == null) {
            return;
        }
        Iterator it = this.f62533a.values().iterator();
        while (it.hasNext()) {
            ((C21090o1) it.next()).m67603Y();
        }
        this.f62536d.clear();
        this.f62537e.clear();
        this.f62535c.clear();
        this.f62535c.addAll(this.f62533a.values());
        this.f62533a.clear();
        this.f62534b.clear();
        m67527n();
    }

    /* renamed from: e */
    public final void m67518e(String str, C21090o1 c21090o1) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        m67525l();
        C21090o1 c21090o12 = (C21090o1) this.f62533a.put(str, c21090o1);
        this.f62534b.put(AbstractC21229m.m68292v(str), c21090o1);
        if (c21090o12 == null) {
            AbstractC15131a.m52863l("SessionContainer", "session with id = %s added", str);
            this.f62539g.mo53461a(AbstractC21235e.m68295a(EnumC21234a.SESSION_CONTAINER_ADDED_SESSION, c21090o1));
            ((C21094q.h) this.f62538f).mo67723a().removeCallbacks(this.f62541i);
            ((C21094q.h) this.f62538f).mo67723a().postDelayed(this.f62541i, 300L);
        }
    }

    /* renamed from: f */
    public final boolean m67519f(String str) {
        c cVar = c.ALL;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        m67525l();
        int i11 = b.f62544a[cVar.ordinal()];
        if (i11 == 1) {
            return this.f62533a.containsKey(str) || this.f62536d.containsKey(str);
        }
        if (i11 == 2) {
            return this.f62534b.containsKey(str) || this.f62537e.containsKey(str);
        }
        if (i11 == 3) {
            return this.f62536d.containsKey(str);
        }
        if (i11 == 4) {
            return this.f62533a.containsKey(str);
        }
        throw new IllegalArgumentException();
    }

    /* renamed from: g */
    public final Collection m67520g(c cVar) {
        m67525l();
        int i11 = b.f62544a[cVar.ordinal()];
        if (i11 == 1 || i11 == 2) {
            ArrayList arrayList = new ArrayList(this.f62533a.values());
            arrayList.addAll(this.f62536d.values());
            return arrayList;
        }
        if (i11 == 3) {
            return this.f62536d.values();
        }
        if (i11 == 4) {
            return this.f62533a.values();
        }
        throw new IllegalArgumentException();
    }

    /* renamed from: h */
    public final void m67521h(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        m67525l();
        String strM68292v = AbstractC21229m.m68292v(str);
        C21090o1 c21090o1 = (C21090o1) this.f62533a.remove(str);
        this.f62534b.remove(strM68292v);
        if (c21090o1 != null) {
            AbstractC15131a.m52863l("SessionContainer", "session with id = %s marked as temporary", str);
            this.f62536d.put(str, c21090o1);
            this.f62537e.put(strM68292v, c21090o1);
            this.f62535c.add(c21090o1);
            ((C21094q.h) this.f62538f).mo67723a().removeCallbacks(this.f62541i);
            ((C21094q.h) this.f62538f).mo67723a().postDelayed(this.f62541i, 300L);
        }
    }

    /* renamed from: i */
    public final boolean m67522i() {
        m67525l();
        Iterator it = new ArrayList(this.f62533a.values()).iterator();
        while (it.hasNext()) {
            if (((C21090o1) it.next()).m67582N0().m67427l() != VerificationApi.VerificationState.FINAL) {
                return true;
            }
        }
        Iterator it2 = new ArrayList(this.f62536d.values()).iterator();
        while (it2.hasNext()) {
            if (((C21090o1) it2.next()).m67582N0().m67427l() != VerificationApi.VerificationState.FINAL) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: j */
    public final C21090o1 m67523j(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        m67525l();
        String strM68292v = AbstractC21229m.m68292v(str);
        C21090o1 c21090o1 = (C21090o1) this.f62533a.remove(str);
        this.f62534b.remove(strM68292v);
        if (c21090o1 == null) {
            c21090o1 = (C21090o1) this.f62536d.remove(str);
            this.f62537e.remove(strM68292v);
        }
        if (c21090o1 != null) {
            AbstractC15131a.m52863l("SessionContainer", "session with id = %s removed", str);
            this.f62535c.add(c21090o1);
            ((C21094q.h) this.f62538f).mo67723a().removeCallbacks(this.f62541i);
            ((C21094q.h) this.f62538f).mo67723a().postDelayed(this.f62541i, 300L);
        }
        return c21090o1;
    }

    /* renamed from: k */
    public final boolean m67524k() {
        m67525l();
        return this.f62533a.isEmpty() && this.f62536d.isEmpty();
    }

    /* renamed from: l */
    public final void m67525l() {
        if (this.f62533a == null) {
            synchronized (this) {
                try {
                    if (this.f62533a == null) {
                        this.f62533a = new ConcurrentHashMap();
                        this.f62534b.clear();
                        String value = ((C21094q.h) this.f62538f).mo67725c().getValue("api_verification_sessions_data");
                        if (!TextUtils.isEmpty(value)) {
                            for (String str : AbstractC22499a.m71805l(value, String.class)) {
                                if (!TextUtils.isEmpty(str)) {
                                    C21090o1 c21090o1M67728a = this.f62540h.m67728a(str);
                                    long jMo72843b = this.f62542j.mo72843b() - c21090o1M67728a.m67584O0();
                                    if (jMo72843b < 0 || jMo72843b > 43200000) {
                                        this.f62539g.mo53461a(AbstractC21235e.m68295a(EnumC21234a.SESSION_CONTAINER_REMOVED_SESSION, c21090o1M67728a));
                                    } else {
                                        this.f62533a.put(c21090o1M67728a.m67572I0(), c21090o1M67728a);
                                        this.f62534b.put(AbstractC21229m.m68292v(c21090o1M67728a.m67572I0()), c21090o1M67728a);
                                        this.f62539g.mo53461a(AbstractC21235e.m68295a(EnumC21234a.SESSION_CONTAINER_ADDED_SESSION, c21090o1M67728a));
                                    }
                                }
                            }
                        }
                    }
                } catch (Throwable th2) {
                    m67517d();
                    AbstractC21222f.m68250c("SessionContainer", "Failed to read saved sessions", th2);
                } finally {
                }
            }
        }
    }

    /* renamed from: m */
    public final boolean m67526m(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        m67525l();
        boolean zContainsKey = this.f62533a.containsKey(str);
        if (zContainsKey) {
            AbstractC15131a.m52863l("SessionContainer", "session with id = %s touched", str);
            ((C21094q.h) this.f62538f).mo67723a().removeCallbacks(this.f62541i);
            ((C21094q.h) this.f62538f).mo67723a().postDelayed(this.f62541i, 300L);
        }
        return zContainsKey;
    }

    /* renamed from: n */
    public final void m67527n() {
        if (this.f62533a == null) {
            return;
        }
        try {
            if (this.f62533a.isEmpty()) {
                ((C21094q.h) this.f62538f).mo67725c().mo50320d("api_verification_sessions_data", "").commit();
            } else {
                ArrayList arrayList = new ArrayList();
                Iterator it = this.f62533a.values().iterator();
                while (it.hasNext()) {
                    arrayList.add(((C21090o1) it.next()).m67576K0());
                }
                ((C21094q.h) this.f62538f).mo67725c().mo50320d("api_verification_sessions_data", AbstractC22499a.m71810q(arrayList)).commit();
            }
        } catch (Exception e11) {
            AbstractC21222f.m68250c("SessionContainer", "Failed to save sessions", e11);
        }
        Iterator it2 = this.f62535c.iterator();
        while (it2.hasNext()) {
            C21090o1 c21090o1 = (C21090o1) it2.next();
            if (!this.f62536d.containsKey(c21090o1.m67572I0())) {
                this.f62539g.mo53461a(AbstractC21235e.m68295a(EnumC21234a.SESSION_CONTAINER_REMOVED_SESSION, c21090o1));
            }
        }
        this.f62535c.clear();
    }

    /* renamed from: o */
    public final int m67528o() {
        m67525l();
        return this.f62536d.size() + this.f62533a.size();
    }
}
