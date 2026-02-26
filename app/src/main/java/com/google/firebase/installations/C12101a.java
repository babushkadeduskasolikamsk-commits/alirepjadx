package com.google.firebase.installations;

import android.support.v4.media.AbstractC0272a;
import android.text.TextUtils;
import com.google.android.gms.tasks.Task;
import com.google.firebase.C12096f;
import com.google.firebase.components.C11950u;
import com.google.firebase.installations.C12101a;
import com.google.firebase.installations.FirebaseInstallationsException;
import com.google.firebase.installations.local.AbstractC12103b;
import com.google.firebase.installations.local.PersistedInstallation;
import com.google.firebase.installations.remote.C12108c;
import com.google.firebase.installations.remote.InstallationResponse;
import com.google.firebase.installations.remote.TokenResult;
import d00.AbstractC13910m;
import i10.AbstractC15274l;
import i10.C15270j;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
import k40.InterfaceC17676b;
import l40.C18853b;
import l40.C18860i;
import l40.C18861j;
import l40.C18863l;
import l40.C18865n;
import l40.InterfaceC18858g;
import l40.InterfaceC18864m;
import m40.C19034a;

/* renamed from: com.google.firebase.installations.a */
/* loaded from: classes.dex */
public class C12101a implements InterfaceC18858g {

    /* renamed from: m */
    public static final Object f36471m = new Object();

    /* renamed from: n */
    public static final ThreadFactory f36472n = new a();

    /* renamed from: a */
    public final C12096f f36473a;

    /* renamed from: b */
    public final C12108c f36474b;

    /* renamed from: c */
    public final PersistedInstallation f36475c;

    /* renamed from: d */
    public final C18865n f36476d;

    /* renamed from: e */
    public final C11950u f36477e;

    /* renamed from: f */
    public final C18863l f36478f;

    /* renamed from: g */
    public final Object f36479g;

    /* renamed from: h */
    public final ExecutorService f36480h;

    /* renamed from: i */
    public final Executor f36481i;

    /* renamed from: j */
    public String f36482j;

    /* renamed from: k */
    public Set f36483k;

    /* renamed from: l */
    public final List f36484l;

    /* renamed from: com.google.firebase.installations.a$a */
    public class a implements ThreadFactory {

        /* renamed from: a */
        public final AtomicInteger f36485a = new AtomicInteger(1);

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(runnable, String.format("firebase-installations-executor-%d", Integer.valueOf(this.f36485a.getAndIncrement())));
        }
    }

    /* renamed from: com.google.firebase.installations.a$b */
    public static /* synthetic */ class b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f36486a;

        /* renamed from: b */
        public static final /* synthetic */ int[] f36487b;

        static {
            int[] iArr = new int[TokenResult.ResponseCode.values().length];
            f36487b = iArr;
            try {
                iArr[TokenResult.ResponseCode.OK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f36487b[TokenResult.ResponseCode.BAD_CONFIG.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f36487b[TokenResult.ResponseCode.AUTH_ERROR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[InstallationResponse.ResponseCode.values().length];
            f36486a = iArr2;
            try {
                iArr2[InstallationResponse.ResponseCode.OK.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f36486a[InstallationResponse.ResponseCode.BAD_CONFIG.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public C12101a(final C12096f c12096f, InterfaceC17676b interfaceC17676b, ExecutorService executorService, Executor executor) {
        this(executorService, executor, c12096f, new C12108c(c12096f.m43498l(), interfaceC17676b), new PersistedInstallation(c12096f), C18865n.m60594c(), new C11950u(new InterfaceC17676b() { // from class: l40.c
            @Override // k40.InterfaceC17676b
            public final Object get() {
                return C12101a.m43525e(c12096f);
            }
        }), new C18863l());
    }

    /* renamed from: e */
    public static /* synthetic */ C19034a m43525e(C12096f c12096f) {
        return new C19034a(c12096f);
    }

    /* renamed from: p */
    public static C12101a m43526p() {
        return m43527q(C12096f.m43488m());
    }

    /* renamed from: q */
    public static C12101a m43527q(C12096f c12096f) {
        AbstractC13910m.m49325b(c12096f != null, "Null is not a valid value of FirebaseApp.");
        return (C12101a) c12096f.m43497j(InterfaceC18858g.class);
    }

    /* renamed from: A */
    public final synchronized void m43528A(String str) {
        this.f36482j = str;
    }

    /* renamed from: B */
    public final synchronized void m43529B(AbstractC12103b abstractC12103b, AbstractC12103b abstractC12103b2) {
        if (this.f36483k.size() != 0 && !TextUtils.equals(abstractC12103b.mo43556d(), abstractC12103b2.mo43556d())) {
            Iterator it = this.f36483k.iterator();
            if (it.hasNext()) {
                AbstractC0272a.m854a(it.next());
                abstractC12103b2.mo43556d();
                throw null;
            }
        }
    }

    @Override // l40.InterfaceC18858g
    /* renamed from: a */
    public Task mo43530a(final boolean z11) {
        m43545v();
        Task taskM43531f = m43531f();
        this.f36480h.execute(new Runnable() { // from class: l40.e
            @Override // java.lang.Runnable
            public final void run() {
                this.f54994a.m43535j(z11);
            }
        });
        return taskM43531f;
    }

    /* renamed from: f */
    public final Task m43531f() {
        C15270j c15270j = new C15270j();
        m43533h(new C18860i(this.f36476d, c15270j));
        return c15270j.m53167a();
    }

    /* renamed from: g */
    public final Task m43532g() {
        C15270j c15270j = new C15270j();
        m43533h(new C18861j(c15270j));
        return c15270j.m53167a();
    }

    @Override // l40.InterfaceC18858g
    public Task getId() {
        m43545v();
        String strM43539n = m43539n();
        if (strM43539n != null) {
            return AbstractC15274l.m53186e(strM43539n);
        }
        Task taskM43532g = m43532g();
        this.f36480h.execute(new Runnable() { // from class: l40.d
            @Override // java.lang.Runnable
            public final void run() {
                this.f54993a.m43535j(false);
            }
        });
        return taskM43532g;
    }

    /* renamed from: h */
    public final void m43533h(InterfaceC18864m interfaceC18864m) {
        synchronized (this.f36479g) {
            this.f36484l.add(interfaceC18864m);
        }
    }

    /* renamed from: i */
    public final void m43534i(boolean z11) {
        AbstractC12103b abstractC12103bM43547x;
        AbstractC12103b abstractC12103bM43541r = m43541r();
        try {
            if (abstractC12103bM43541r.m43571i() || abstractC12103bM43541r.m43574l()) {
                abstractC12103bM43547x = m43547x(abstractC12103bM43541r);
            } else {
                if (!z11 && !this.f36476d.m60601f(abstractC12103bM43541r)) {
                    return;
                }
                abstractC12103bM43547x = m43536k(abstractC12103bM43541r);
            }
            m43544u(abstractC12103bM43547x);
            m43529B(abstractC12103bM43541r, abstractC12103bM43547x);
            if (abstractC12103bM43547x.m43573k()) {
                m43528A(abstractC12103bM43547x.mo43556d());
            }
            if (abstractC12103bM43547x.m43571i()) {
                m43548y(new FirebaseInstallationsException(FirebaseInstallationsException.Status.BAD_CONFIG));
            } else if (abstractC12103bM43547x.m43572j()) {
                m43548y(new IOException("Installation ID could not be validated with the Firebase servers (maybe it was deleted). Firebase Installations will need to create a new Installation ID and auth token. Please retry your last request."));
            } else {
                m43549z(abstractC12103bM43547x);
            }
        } catch (FirebaseInstallationsException e11) {
            m43548y(e11);
        }
    }

    /* renamed from: j */
    public final void m43535j(final boolean z11) {
        AbstractC12103b abstractC12103bM43542s = m43542s();
        if (z11) {
            abstractC12103bM43542s = abstractC12103bM43542s.m43577p();
        }
        m43549z(abstractC12103bM43542s);
        this.f36481i.execute(new Runnable() { // from class: l40.f
            @Override // java.lang.Runnable
            public final void run() {
                this.f54996a.m43534i(z11);
            }
        });
    }

    /* renamed from: k */
    public final AbstractC12103b m43536k(AbstractC12103b abstractC12103b) throws FirebaseInstallationsException {
        TokenResult tokenResultM43613e = this.f36474b.m43613e(m43537l(), abstractC12103b.mo43556d(), m43543t(), abstractC12103b.mo43558f());
        int i11 = b.f36487b[tokenResultM43613e.mo43595b().ordinal()];
        if (i11 == 1) {
            return abstractC12103b.m43576o(tokenResultM43613e.mo43596c(), tokenResultM43613e.mo43597d(), this.f36476d.m60599b());
        }
        if (i11 == 2) {
            return abstractC12103b.m43578q("BAD CONFIG");
        }
        if (i11 != 3) {
            throw new FirebaseInstallationsException("Firebase Installations Service is unavailable. Please try again later.", FirebaseInstallationsException.Status.UNAVAILABLE);
        }
        m43528A(null);
        return abstractC12103b.m43579r();
    }

    /* renamed from: l */
    public String m43537l() {
        return this.f36473a.m43500p().m43627b();
    }

    /* renamed from: m */
    public String m43538m() {
        return this.f36473a.m43500p().m43628c();
    }

    /* renamed from: n */
    public final synchronized String m43539n() {
        return this.f36482j;
    }

    /* renamed from: o */
    public final C19034a m43540o() {
        return (C19034a) this.f36477e.get();
    }

    /* JADX WARN: Finally extract failed */
    /* renamed from: r */
    public final AbstractC12103b m43541r() {
        AbstractC12103b abstractC12103bM43553d;
        synchronized (f36471m) {
            try {
                C18853b c18853bM60586a = C18853b.m60586a(this.f36473a.m43498l(), "generatefid.lock");
                try {
                    abstractC12103bM43553d = this.f36475c.m43553d();
                    if (c18853bM60586a != null) {
                        c18853bM60586a.m60587b();
                    }
                } catch (Throwable th2) {
                    if (c18853bM60586a != null) {
                        c18853bM60586a.m60587b();
                    }
                    throw th2;
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
        return abstractC12103bM43553d;
    }

    /* JADX WARN: Finally extract failed */
    /* renamed from: s */
    public final AbstractC12103b m43542s() {
        AbstractC12103b abstractC12103bM43553d;
        synchronized (f36471m) {
            try {
                C18853b c18853bM60586a = C18853b.m60586a(this.f36473a.m43498l(), "generatefid.lock");
                try {
                    abstractC12103bM43553d = this.f36475c.m43553d();
                    if (abstractC12103bM43553d.m43572j()) {
                        abstractC12103bM43553d = this.f36475c.m43551b(abstractC12103bM43553d.m43581t(m43546w(abstractC12103bM43553d)));
                    }
                    if (c18853bM60586a != null) {
                        c18853bM60586a.m60587b();
                    }
                } catch (Throwable th2) {
                    if (c18853bM60586a != null) {
                        c18853bM60586a.m60587b();
                    }
                    throw th2;
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
        return abstractC12103bM43553d;
    }

    /* renamed from: t */
    public String m43543t() {
        return this.f36473a.m43500p().m43630e();
    }

    /* JADX WARN: Finally extract failed */
    /* renamed from: u */
    public final void m43544u(AbstractC12103b abstractC12103b) {
        synchronized (f36471m) {
            try {
                C18853b c18853bM60586a = C18853b.m60586a(this.f36473a.m43498l(), "generatefid.lock");
                try {
                    this.f36475c.m43551b(abstractC12103b);
                    if (c18853bM60586a != null) {
                        c18853bM60586a.m60587b();
                    }
                } catch (Throwable th2) {
                    if (c18853bM60586a != null) {
                        c18853bM60586a.m60587b();
                    }
                    throw th2;
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    /* renamed from: v */
    public final void m43545v() {
        AbstractC13910m.m49330g(m43538m(), "Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        AbstractC13910m.m49330g(m43543t(), "Please set your Project ID. A valid Firebase Project ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        AbstractC13910m.m49330g(m43537l(), "Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.");
        AbstractC13910m.m49325b(C18865n.m60597h(m43538m()), "Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        AbstractC13910m.m49325b(C18865n.m60596g(m43537l()), "Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.");
    }

    /* renamed from: w */
    public final String m43546w(AbstractC12103b abstractC12103b) {
        if ((!this.f36473a.m43499o().equals("CHIME_ANDROID_SDK") && !this.f36473a.m43504w()) || !abstractC12103b.m43575m()) {
            return this.f36478f.m60593a();
        }
        String strM61033f = m43540o().m61033f();
        return TextUtils.isEmpty(strM61033f) ? this.f36478f.m60593a() : strM61033f;
    }

    /* renamed from: x */
    public final AbstractC12103b m43547x(AbstractC12103b abstractC12103b) throws FirebaseInstallationsException {
        InstallationResponse installationResponseM43612d = this.f36474b.m43612d(m43537l(), abstractC12103b.mo43556d(), m43543t(), m43538m(), (abstractC12103b.mo43556d() == null || abstractC12103b.mo43556d().length() != 11) ? null : m43540o().m61036i());
        int i11 = b.f36486a[installationResponseM43612d.mo43586e().ordinal()];
        if (i11 == 1) {
            return abstractC12103b.m43580s(installationResponseM43612d.mo43584c(), installationResponseM43612d.mo43585d(), this.f36476d.m60599b(), installationResponseM43612d.mo43583b().mo43596c(), installationResponseM43612d.mo43583b().mo43597d());
        }
        if (i11 == 2) {
            return abstractC12103b.m43578q("BAD CONFIG");
        }
        throw new FirebaseInstallationsException("Firebase Installations Service is unavailable. Please try again later.", FirebaseInstallationsException.Status.UNAVAILABLE);
    }

    /* renamed from: y */
    public final void m43548y(Exception exc) {
        synchronized (this.f36479g) {
            try {
                Iterator it = this.f36484l.iterator();
                while (it.hasNext()) {
                    if (((InterfaceC18864m) it.next()).mo60588a(exc)) {
                        it.remove();
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: z */
    public final void m43549z(AbstractC12103b abstractC12103b) {
        synchronized (this.f36479g) {
            try {
                Iterator it = this.f36484l.iterator();
                while (it.hasNext()) {
                    if (((InterfaceC18864m) it.next()).mo60589b(abstractC12103b)) {
                        it.remove();
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public C12101a(ExecutorService executorService, Executor executor, C12096f c12096f, C12108c c12108c, PersistedInstallation persistedInstallation, C18865n c18865n, C11950u c11950u, C18863l c18863l) {
        this.f36479g = new Object();
        this.f36483k = new HashSet();
        this.f36484l = new ArrayList();
        this.f36473a = c12096f;
        this.f36474b = c12108c;
        this.f36475c = persistedInstallation;
        this.f36476d = c18865n;
        this.f36477e = c11950u;
        this.f36478f = c18863l;
        this.f36480h = executorService;
        this.f36481i = executor;
    }
}
