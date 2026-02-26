package ru.mail.libverify.p570f;

import android.os.Message;
import android.text.TextUtils;
import hh0.AbstractC15131a;
import ih0.InterfaceC15398a;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicInteger;
import rf0.C20805a;
import rf0.InterfaceC20806b;
import rf0.InterfaceC20808d;
import ru.mail.libverify.p568c.InterfaceC21117b;
import ru.mail.libverify.p577l.C21150f;
import ru.mail.libverify.p582o0.AbstractC21222f;
import ru.mail.libverify.p584q0.AbstractC21235e;
import ru.mail.libverify.p584q0.EnumC21234a;
import ru.mail.libverify.storage.DecryptionError;
import ru.mail.verify.core.utils.json.JsonParseException;
import uf0.InterfaceC22226e;
import ug0.InterfaceC22243d;
import vg0.AbstractC22499a;
import xf0.InterfaceC22983a;

/* renamed from: ru.mail.libverify.f.c */
/* loaded from: classes6.dex */
public final class C21126c implements InterfaceC22243d, InterfaceC22226e {

    /* renamed from: a */
    public final InterfaceC21117b f62794a;

    /* renamed from: b */
    public final InterfaceC20808d f62795b;

    /* renamed from: c */
    public final C20805a f62796c;

    /* renamed from: d */
    public final InterfaceC15398a f62797d;

    /* renamed from: e */
    public final InterfaceC22983a f62798e;

    /* renamed from: g */
    public C21150f f62800g;

    /* renamed from: f */
    public c f62799f = c.NOT_ACTIVE;

    /* renamed from: h */
    public final AtomicInteger f62801h = new AtomicInteger(0);

    /* renamed from: ru.mail.libverify.f.c$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f62802a;

        /* renamed from: b */
        public static final /* synthetic */ int[] f62803b;

        static {
            int[] iArr = new int[EnumC21234a.values().length];
            f62803b = iArr;
            try {
                iArr[EnumC21234a.FETCHER_EXECUTOR_MESSAGE_RECEIVED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f62803b[EnumC21234a.FETCHER_EXECUTOR_SERVER_INFO_RECEIVED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f62803b[EnumC21234a.FETCHER_EXECUTOR_FETCHER_STOPPED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f62803b[EnumC21234a.FETCHER_EXECUTOR_FETCHER_STARTED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f62803b[EnumC21234a.FETCHER_EXECUTOR_UPDATE_CACHE_HEADERS.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f62803b[EnumC21234a.FETCHER_MANAGER_UPDATE_FETCHER_INFO_INTERNAL.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f62803b[EnumC21234a.FETCHER_EXECUTOR_UPDATE_FETCHER_INFO.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f62803b[EnumC21234a.API_RESET.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f62803b[EnumC21234a.VERIFY_API_RESET.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            int[] iArr2 = new int[c.values().length];
            f62802a = iArr2;
            try {
                iArr2[c.NOT_ACTIVE.ordinal()] = 1;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f62802a[c.SUSPENDED_TEMPORARY.ordinal()] = 2;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f62802a[c.SUSPENDED_OTHER_SERVICE.ordinal()] = 3;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f62802a[c.ACTIVE.ordinal()] = 4;
            } catch (NoSuchFieldError unused13) {
            }
        }
    }

    /* renamed from: ru.mail.libverify.f.c$b */
    public class b implements InterfaceC20806b {
        /* renamed from: a */
        public final InterfaceC20808d m67881a() {
            return C21126c.this.f62795b;
        }

        /* renamed from: b */
        public final void m67882b(Long l11) {
            synchronized (C21126c.this) {
                try {
                    C21150f c21150f = C21126c.this.f62800g;
                    if (c21150f != null) {
                        c21150f.m68001c(l11);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        /* renamed from: c */
        public final void m67883c(String str) {
            synchronized (C21126c.this) {
                try {
                    C21150f c21150f = C21126c.this.f62800g;
                    if (c21150f != null) {
                        c21150f.m68002d(str);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        /* renamed from: d */
        public final long m67884d() {
            synchronized (C21126c.this) {
                try {
                    C21126c.this.m67880z();
                    if (!C21126c.this.m67879y()) {
                        return 0L;
                    }
                    long jMo72843b = C21126c.this.f62798e.mo72843b() - C21126c.this.f62800g.m68006h();
                    if (jMo72843b > C21126c.this.f62800g.m68005g()) {
                        return 0L;
                    }
                    return C21126c.this.f62800g.m68005g() - jMo72843b;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        /* renamed from: e */
        public final String m67885e() {
            String strM68007i;
            synchronized (C21126c.this) {
                try {
                    C21126c.this.m67880z();
                    strM68007i = C21126c.this.m67879y() ? C21126c.this.f62800g.m68007i() : null;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return strM68007i;
        }

        /* renamed from: f */
        public final String m67886f() {
            synchronized (C21126c.this) {
                try {
                    C21126c.this.m67880z();
                    if (C21126c.this.m67879y()) {
                        C21150f c21150f = C21126c.this.f62800g;
                        return c21150f != null ? c21150f.m67999a() : null;
                    }
                    AbstractC15131a.m52853b("FetcherManager", "no valid fetcher info to get ETag");
                    return null;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        /* renamed from: g */
        public final long m67887g() {
            synchronized (C21126c.this) {
                try {
                    C21126c.this.m67880z();
                    if (!C21126c.this.m67879y()) {
                        AbstractC15131a.m52853b("FetcherManager", "no valid fetcher info to get timestamp");
                        return 0L;
                    }
                    C21150f c21150f = C21126c.this.f62800g;
                    if (c21150f != null && c21150f.m68003e() != 0) {
                        return C21126c.this.f62800g.m68003e();
                    }
                    AbstractC15131a.m52853b("FetcherManager", "no last modified timestamp, use current time");
                    return C21126c.this.f62800g.m68006h();
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        /* renamed from: h */
        public final boolean m67888h() {
            boolean z11;
            synchronized (C21126c.this) {
                try {
                    z11 = C21126c.this.m67879y() && C21126c.this.f62799f != c.SUSPENDED_OTHER_SERVICE;
                } finally {
                }
            }
            return z11;
        }

        public b() {
        }
    }

    /* renamed from: ru.mail.libverify.f.c$c */
    public enum c {
        NOT_ACTIVE,
        SUSPENDED_TEMPORARY,
        SUSPENDED_OTHER_SERVICE,
        ACTIVE
    }

    public C21126c(InterfaceC21117b interfaceC21117b, InterfaceC20808d interfaceC20808d) {
        this.f62794a = interfaceC21117b;
        this.f62795b = interfaceC20808d;
        this.f62797d = interfaceC21117b.mo67724b();
        this.f62796c = new C20805a(interfaceC21117b.mo67727e(), new b(), interfaceC21117b);
        this.f62798e = interfaceC21117b.mo67727e().getTimeProvider();
    }

    /* renamed from: s */
    private synchronized void m67860s(String str) {
        if (str == null) {
            return;
        }
        m67880z();
        if (this.f62800g == null) {
            AbstractC15131a.m52857f("FetcherManager", "failed to update last eTag (there is no saved info)");
            return;
        }
        AbstractC15131a.m52855d("FetcherManager", "update fetcher info eTag %s", str);
        this.f62800g.m68002d(str);
        m67868l(this.f62800g);
    }

    /* renamed from: v */
    private void m67861v() {
        boolean zM67870n;
        c cVar = c.NOT_ACTIVE;
        synchronized (this) {
            zM67870n = m67870n(cVar, null, false);
        }
        AbstractC15131a.m52863l("FetcherManager", "deactivate fetcher, publish = %s", Boolean.valueOf(zM67870n));
        this.f62797d.mo53461a(AbstractC21235e.m68295a(EnumC21234a.FETCHER_MANAGER_FETCHER_STOPPED, Boolean.valueOf(zM67870n)));
    }

    /* renamed from: A */
    public final void m67862A() {
        boolean zM67870n;
        AbstractC15131a.m52861j("FetcherManager", "pause fetcher");
        InterfaceC15398a interfaceC15398a = this.f62797d;
        EnumC21234a enumC21234a = EnumC21234a.FETCHER_MANAGER_FETCHER_STOPPED;
        c cVar = c.SUSPENDED_TEMPORARY;
        synchronized (this) {
            zM67870n = m67870n(cVar, null, false);
        }
        interfaceC15398a.mo53461a(AbstractC21235e.m68295a(enumC21234a, Boolean.valueOf(zM67870n)));
    }

    /* renamed from: B */
    public final void m67863B() {
        AbstractC15131a.m52861j("FetcherManager", "reset and stop fetcher");
        m67874r(null);
        m67867k(null, false);
    }

    /* renamed from: C */
    public final synchronized void m67864C() {
        AbstractC15131a.m52861j("FetcherManager", "run fetcher with check");
        m67880z();
        m67874r(this.f62800g);
        m67867k(null, false);
    }

    @Override // uf0.InterfaceC22226e
    /* renamed from: a */
    public final void mo711a() {
        this.f62797d.mo53462b(Arrays.asList(EnumC21234a.FETCHER_EXECUTOR_MESSAGE_RECEIVED, EnumC21234a.FETCHER_EXECUTOR_SERVER_INFO_RECEIVED, EnumC21234a.FETCHER_EXECUTOR_FETCHER_STOPPED, EnumC21234a.FETCHER_EXECUTOR_FETCHER_STARTED, EnumC21234a.FETCHER_EXECUTOR_UPDATE_CACHE_HEADERS, EnumC21234a.FETCHER_MANAGER_UPDATE_FETCHER_INFO_INTERNAL, EnumC21234a.FETCHER_EXECUTOR_UPDATE_FETCHER_INFO, EnumC21234a.API_RESET, EnumC21234a.VERIFY_API_RESET), this);
        m67864C();
    }

    @Override // ug0.InterfaceC22243d
    public final boolean handleMessage(Message message) {
        switch (a.f62803b[AbstractC21235e.m68299e(message, "FetcherManager", AbstractC21235e.b.NORMAL).ordinal()]) {
            case 1:
                String str = (String) AbstractC21235e.m68298d(message, 0);
                String str2 = (String) AbstractC21235e.m68298d(message, 1);
                try {
                    AbstractC15131a.m52861j("FetcherManager", "message received from fetcher");
                    this.f62797d.mo53461a(AbstractC21235e.m68295a(EnumC21234a.FETCHER_MANAGER_MESSAGE_RECEIVED, this.f62794a.mo67727e().decryptServerMessage(str, str2)));
                } catch (DecryptionError e11) {
                    AbstractC21222f.m68250c("FetcherManager", "fetcher message decryption error", e11);
                    m67863B();
                } catch (Exception e12) {
                    AbstractC21222f.m68250c("FetcherManager", "unexpected error during fetcher message decryption", e12);
                    m67863B();
                }
                return true;
            case 2:
                AbstractC15131a.m52861j("FetcherManager", "server info received from fetcher");
                this.f62797d.mo53461a(AbstractC21235e.m68295a(EnumC21234a.FETCHER_MANAGER_SERVER_INFO_RECEIVED, AbstractC21235e.m68297c(message)));
                return true;
            case 3:
                this.f62797d.mo53461a(AbstractC21235e.m68295a(EnumC21234a.FETCHER_MANAGER_FETCHER_STOPPED, Boolean.valueOf(m67869m(c.SUSPENDED_TEMPORARY))));
                return true;
            case 4:
                this.f62797d.mo53461a(AbstractC21235e.m68295a(EnumC21234a.FETCHER_MANAGER_FETCHER_STARTED, Boolean.valueOf(m67869m(c.ACTIVE))));
                return true;
            case 5:
                Long l11 = (Long) AbstractC21235e.m68298d(message, 0);
                synchronized (this) {
                    if (l11 != null) {
                        try {
                            m67880z();
                            if (this.f62800g == null) {
                                AbstractC15131a.m52857f("FetcherManager", "failed to update last modified time (there is no saved info)");
                            } else {
                                AbstractC15131a.m52855d("FetcherManager", "update fetcher info last modified %d", l11);
                                this.f62800g.m68001c(l11);
                                m67868l(this.f62800g);
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                }
                m67860s((String) AbstractC21235e.m68298d(message, 1));
                return true;
            case 6:
                Object obj = message.obj;
                m67875t((C21150f) (obj != null ? obj : null));
                return true;
            case 7:
                Object obj2 = message.obj;
                C21150f c21150f = (C21150f) (obj2 != null ? obj2 : null);
                if (c21150f == null) {
                    AbstractC15131a.m52853b("FetcherManager", "empty fetcher info has been skipped");
                } else {
                    m67875t(c21150f);
                }
                return true;
            case 8:
            case 9:
                m67863B();
                return true;
            default:
                return false;
        }
    }

    /* renamed from: i */
    public final void m67865i(Long l11) {
        C21150f c21150f = this.f62800g;
        if (c21150f != null) {
            c21150f.m68001c(l11);
        }
    }

    /* renamed from: j */
    public final void m67866j(String str) {
        if (TextUtils.equals(str, this.f62794a.mo67727e().getContext().getPackageName())) {
            AbstractC15131a.m52859h("FetcherManager", "package name %s matches with local", str);
            return;
        }
        AbstractC15131a.m52863l("FetcherManager", "remote fetcher from %s started", str);
        boolean zM67870n = m67870n(c.SUSPENDED_OTHER_SERVICE, str, false);
        AbstractC15131a.m52863l("FetcherManager", "activate fetcher, publish = %s, package = %s", Boolean.valueOf(zM67870n), str);
        this.f62797d.mo53461a(AbstractC21235e.m68295a(EnumC21234a.FETCHER_MANAGER_FETCHER_STOPPED, Boolean.valueOf(zM67870n)));
    }

    /* renamed from: k */
    public final void m67867k(String str, boolean z11) {
        c cVar = c.ACTIVE;
        boolean zM67870n = m67870n(cVar, str, z11);
        AbstractC15131a.m52863l("FetcherManager", "activate fetcher, publish = %s, package = %s", Boolean.valueOf(zM67870n), str);
        if (this.f62799f == cVar) {
            this.f62797d.mo53461a(AbstractC21235e.m68295a(EnumC21234a.FETCHER_MANAGER_FETCHER_STARTED, Boolean.valueOf(zM67870n)));
        } else {
            this.f62797d.mo53461a(AbstractC21235e.m68295a(EnumC21234a.FETCHER_MANAGER_FETCHER_STOPPED, Boolean.valueOf(zM67870n)));
        }
    }

    /* renamed from: l */
    public final void m67868l(C21150f c21150f) {
        if (c21150f == null) {
            this.f62794a.mo67725c().removeValue("fetcher_manager_info").removeValue("fetcher_state").commit();
            return;
        }
        try {
            this.f62794a.mo67725c().mo50320d("fetcher_manager_info", AbstractC22499a.m71810q(c21150f)).mo50320d("fetcher_state", this.f62799f.toString()).commit();
        } catch (JsonParseException e11) {
            AbstractC21222f.m68250c("FetcherManager", "failed to save fetcher info", e11);
        }
    }

    /* renamed from: m */
    public final synchronized boolean m67869m(c cVar) {
        return m67870n(cVar, null, false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:81:0x0164, code lost:
    
        if (r0 != ru.mail.libverify.p570f.C21126c.c.NOT_ACTIVE) goto L82;
     */
    /* renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final synchronized boolean m67870n(ru.mail.libverify.p570f.C21126c.c r7, java.lang.String r8, boolean r9) {
        /*
            Method dump skipped, instructions count: 396
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.mail.libverify.p570f.C21126c.m67870n(ru.mail.libverify.f.c$c, java.lang.String, boolean):boolean");
    }

    /* renamed from: o */
    public final void m67871o(String str) {
        if (TextUtils.equals(str, this.f62794a.mo67727e().getContext().getPackageName())) {
            AbstractC15131a.m52859h("FetcherManager", "package name %s matches with local", str);
        } else {
            AbstractC15131a.m52863l("FetcherManager", "remote fetcher from %s stopped", str);
            m67867k(str, false);
        }
    }

    /* renamed from: p */
    public final void m67872p(C21150f c21150f) {
        if (c21150f == null) {
            AbstractC15131a.m52853b("FetcherManager", "empty fetcher info has been skipped");
        } else {
            this.f62794a.mo67723a().sendMessage(AbstractC21235e.m68295a(EnumC21234a.FETCHER_MANAGER_UPDATE_FETCHER_INFO_INTERNAL, c21150f));
        }
    }

    /* renamed from: q */
    public final void m67873q(String str) {
        C21150f c21150f = this.f62800g;
        if (c21150f != null) {
            c21150f.m68002d(str);
        }
    }

    /* renamed from: r */
    public final synchronized boolean m67874r(C21150f c21150f) {
        try {
            m67880z();
            C21150f c21150f2 = this.f62800g;
            if (c21150f2 != null && c21150f != null) {
                if (c21150f.m68003e() == 0) {
                    c21150f.m68001c(Long.valueOf(c21150f2.m68003e()));
                }
                if (c21150f.m67999a() == null) {
                    c21150f.m68002d(c21150f2.m67999a());
                }
            }
            this.f62800g = c21150f;
            m67868l(c21150f);
            AbstractC15131a.m52863l("FetcherManager", "fetcher info updated %s -> %s", c21150f2, this.f62800g);
            if (c21150f2 != null) {
                if (!c21150f2.equals(this.f62800g)) {
                    return true;
                }
            }
            return false;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: t */
    public final synchronized void m67875t(C21150f c21150f) {
        try {
            AbstractC15131a.m52861j("FetcherManager", "update fetcher info started");
            if (m67874r(c21150f)) {
                m67861v();
            }
            m67867k(null, true);
            AbstractC15131a.m52861j("FetcherManager", "update fetcher info completed");
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: u */
    public final synchronized void m67876u() {
        AbstractC15131a.m52861j("FetcherManager", "check and activate fetcher");
        m67867k(null, true);
    }

    /* renamed from: w */
    public final String m67877w() {
        C21150f c21150f = this.f62800g;
        if (c21150f == null) {
            return null;
        }
        return c21150f.m67999a();
    }

    /* renamed from: x */
    public final Long m67878x() {
        C21150f c21150f = this.f62800g;
        if (c21150f == null) {
            return null;
        }
        return Long.valueOf(c21150f.m68003e());
    }

    /* renamed from: y */
    public final synchronized boolean m67879y() {
        m67880z();
        C21150f c21150f = this.f62800g;
        if (c21150f != null && c21150f.m68004f() == C21150f.b.ENABLED && !TextUtils.isEmpty(this.f62800g.m68007i())) {
            if (this.f62800g.m68005g() >= 0) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: z */
    public final void m67880z() {
        if (this.f62800g != null) {
            return;
        }
        String value = this.f62794a.mo67725c().getValue("fetcher_manager_info");
        if (TextUtils.isEmpty(value)) {
            return;
        }
        String value2 = this.f62794a.mo67725c().getValue("fetcher_state");
        if (!TextUtils.isEmpty(value2)) {
            this.f62799f = c.valueOf(value2);
        }
        try {
            C21150f c21150f = (C21150f) AbstractC22499a.m71794a(value, C21150f.class);
            this.f62800g = c21150f;
            AbstractC15131a.m52863l("FetcherManager", "fetcher info loaded %s state %s", c21150f, this.f62799f);
        } catch (JsonParseException e11) {
            this.f62799f = c.NOT_ACTIVE;
            this.f62794a.mo67725c().removeValue("fetcher_manager_info").removeValue("fetcher_state").commit();
            AbstractC21222f.m68250c("FetcherManager", "failed to load fetcher state", e11);
        }
    }
}
