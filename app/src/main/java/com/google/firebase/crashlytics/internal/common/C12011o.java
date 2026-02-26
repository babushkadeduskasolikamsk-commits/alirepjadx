package com.google.firebase.crashlytics.internal.common;

import android.app.ActivityManager;
import android.app.ApplicationExitInfo;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.StatFs;
import android.util.Base64;
import com.adjust.sdk.Constants;
import com.alipay.alipaysecuritysdk.rds.constant.DictionaryKeys;
import com.google.android.gms.tasks.Task;
import com.google.firebase.crashlytics.internal.common.C11988c0;
import com.google.firebase.crashlytics.internal.concurrency.AbstractC12031b;
import com.google.firebase.crashlytics.internal.concurrency.CrashlyticsWorkers;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;
import com.google.firebase.crashlytics.internal.model.StaticSessionData;
import com.google.firebase.crashlytics.internal.settings.C12077d;
import com.google.firebase.crashlytics.internal.settings.InterfaceC12082i;
import com.taobao.tao.log.TLogInitializer;
import com.taobao.wireless.security.sdk.indiekit.IndieKitDefine;
import i10.AbstractC15274l;
import i10.C15270j;
import i10.InterfaceC15268i;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.InputStream;
import java.lang.Thread;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.SortedSet;
import java.util.concurrent.Callable;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;
import t30.C21734g;
import t30.InterfaceC21728a;
import t30.InterfaceC21735h;
import u30.InterfaceC21988a;
import w30.C22633c;
import w30.C22636f;
import w30.C22646p;
import y30.C23132g;

/* renamed from: com.google.firebase.crashlytics.internal.common.o */
/* loaded from: classes.dex */
public class C12011o {

    /* renamed from: t */
    public static final FilenameFilter f36275t = new FilenameFilter() { // from class: com.google.firebase.crashlytics.internal.common.n
        @Override // java.io.FilenameFilter
        public final boolean accept(File file, String str) {
            return str.startsWith(".ae");
        }
    };

    /* renamed from: u */
    public static final Charset f36276u = Charset.forName(Constants.ENCODING);

    /* renamed from: a */
    public final Context f36277a;

    /* renamed from: b */
    public final C11992e0 f36278b;

    /* renamed from: c */
    public final C12029z f36279c;

    /* renamed from: d */
    public final C22646p f36280d;

    /* renamed from: e */
    public final CrashlyticsWorkers f36281e;

    /* renamed from: f */
    public final C12000i0 f36282f;

    /* renamed from: g */
    public final C23132g f36283g;

    /* renamed from: h */
    public final C11983a f36284h;

    /* renamed from: i */
    public final C22636f f36285i;

    /* renamed from: j */
    public final InterfaceC21728a f36286j;

    /* renamed from: k */
    public final InterfaceC21988a f36287k;

    /* renamed from: l */
    public final C12005l f36288l;

    /* renamed from: m */
    public final C12018r0 f36289m;

    /* renamed from: n */
    public C11988c0 f36290n;

    /* renamed from: o */
    public InterfaceC12082i f36291o = null;

    /* renamed from: p */
    public final C15270j f36292p = new C15270j();

    /* renamed from: q */
    public final C15270j f36293q = new C15270j();

    /* renamed from: r */
    public final C15270j f36294r = new C15270j();

    /* renamed from: s */
    public final AtomicBoolean f36295s = new AtomicBoolean(false);

    /* renamed from: com.google.firebase.crashlytics.internal.common.o$a */
    public class a implements C11988c0.a {
        public a() {
        }

        @Override // com.google.firebase.crashlytics.internal.common.C11988c0.a
        /* renamed from: a */
        public void mo43180a(InterfaceC12082i interfaceC12082i, Thread thread, Throwable th2) throws Throwable {
            C12011o.this.m43283G(interfaceC12082i, thread, th2);
        }
    }

    /* renamed from: com.google.firebase.crashlytics.internal.common.o$b */
    /* loaded from: classes5.dex */
    public class b implements Callable {

        /* renamed from: a */
        public final /* synthetic */ long f36297a;

        /* renamed from: b */
        public final /* synthetic */ Throwable f36298b;

        /* renamed from: c */
        public final /* synthetic */ Thread f36299c;

        /* renamed from: d */
        public final /* synthetic */ InterfaceC12082i f36300d;

        /* renamed from: e */
        public final /* synthetic */ boolean f36301e;

        /* renamed from: com.google.firebase.crashlytics.internal.common.o$b$a */
        public class a implements InterfaceC15268i {

            /* renamed from: a */
            public final /* synthetic */ String f36303a;

            public a(String str) {
                this.f36303a = str;
            }

            @Override // i10.InterfaceC15268i
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Task then(C12077d c12077d) {
                if (c12077d != null) {
                    return AbstractC15274l.m53188g(C12011o.this.m43288L(), C12011o.this.f36289m.m43338z(C12011o.this.f36281e.f36366a, b.this.f36301e ? this.f36303a : null));
                }
                C21734g.m69545f().m69555k("Received null app settings, cannot send reports at crash time.");
                return AbstractC15274l.m53186e(null);
            }
        }

        public b(long j11, Throwable th2, Thread thread, InterfaceC12082i interfaceC12082i, boolean z11) {
            this.f36297a = j11;
            this.f36298b = th2;
            this.f36299c = thread;
            this.f36300d = interfaceC12082i;
            this.f36301e = z11;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Task call() throws IOException {
            long jM43258E = C12011o.m43258E(this.f36297a);
            String strM43280A = C12011o.this.m43280A();
            if (strM43280A == null) {
                C21734g.m69545f().m69549d("Tried to write a fatal exception while no session was open.");
                return AbstractC15274l.m53186e(null);
            }
            C12011o.this.f36279c.m43366a();
            C12011o.this.f36289m.m43333u(this.f36298b, this.f36299c, strM43280A, jM43258E);
            C12011o.this.m43303v(this.f36297a);
            C12011o.this.m43300s(this.f36300d);
            C12011o.this.m43302u(new C11997h().m43215c(), Boolean.valueOf(this.f36301e));
            return !C12011o.this.f36278b.m43193d() ? AbstractC15274l.m53186e(null) : this.f36300d.mo43429a().mo37735s(C12011o.this.f36281e.f36366a, new a(strM43280A));
        }
    }

    /* renamed from: com.google.firebase.crashlytics.internal.common.o$c */
    /* loaded from: classes5.dex */
    public class c implements InterfaceC15268i {
        public c() {
        }

        @Override // i10.InterfaceC15268i
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Task then(Void r12) {
            return AbstractC15274l.m53186e(Boolean.TRUE);
        }
    }

    /* renamed from: com.google.firebase.crashlytics.internal.common.o$d */
    public class d implements InterfaceC15268i {

        /* renamed from: a */
        public final /* synthetic */ Task f36306a;

        /* renamed from: com.google.firebase.crashlytics.internal.common.o$d$a */
        public class a implements InterfaceC15268i {
            public a() {
            }

            @Override // i10.InterfaceC15268i
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Task then(C12077d c12077d) {
                if (c12077d == null) {
                    C21734g.m69545f().m69555k("Received null app settings at app startup. Cannot send cached reports");
                    return AbstractC15274l.m53186e(null);
                }
                C12011o.this.m43288L();
                C12011o.this.f36289m.m43337y(C12011o.this.f36281e.f36366a);
                C12011o.this.f36294r.m53171e(null);
                return AbstractC15274l.m53186e(null);
            }
        }

        public d(Task task) {
            this.f36306a = task;
        }

        @Override // i10.InterfaceC15268i
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Task then(Boolean bool) {
            if (bool.booleanValue()) {
                C21734g.m69545f().m69547b("Sending cached crash reports...");
                C12011o.this.f36278b.m43192c(bool.booleanValue());
                return this.f36306a.mo37735s(C12011o.this.f36281e.f36366a, new a());
            }
            C21734g.m69545f().m69553i("Deleting cached crash reports...");
            C12011o.m43278q(C12011o.this.m43286J());
            C12011o.this.f36289m.m43336x();
            C12011o.this.f36294r.m53171e(null);
            return AbstractC15274l.m53186e(null);
        }
    }

    /* renamed from: com.google.firebase.crashlytics.internal.common.o$e */
    public class e implements Callable {

        /* renamed from: a */
        public final /* synthetic */ long f36309a;

        public e(long j11) {
            this.f36309a = j11;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void call() {
            Bundle bundle = new Bundle();
            bundle.putInt("fatal", 1);
            bundle.putLong(IndieKitDefine.SG_KEY_INDIE_KIT_TIMESTAMP, this.f36309a);
            C12011o.this.f36287k.mo68724a("_ae", bundle);
            return null;
        }
    }

    public C12011o(Context context, C12000i0 c12000i0, C11992e0 c11992e0, C23132g c23132g, C12029z c12029z, C11983a c11983a, C22646p c22646p, C22636f c22636f, C12018r0 c12018r0, InterfaceC21728a interfaceC21728a, InterfaceC21988a interfaceC21988a, C12005l c12005l, CrashlyticsWorkers crashlyticsWorkers) {
        this.f36277a = context;
        this.f36282f = c12000i0;
        this.f36278b = c11992e0;
        this.f36283g = c23132g;
        this.f36279c = c12029z;
        this.f36284h = c11983a;
        this.f36280d = c22646p;
        this.f36285i = c22636f;
        this.f36286j = interfaceC21728a;
        this.f36287k = interfaceC21988a;
        this.f36288l = c12005l;
        this.f36289m = c12018r0;
        this.f36281e = crashlyticsWorkers;
    }

    /* renamed from: B */
    public static long m43256B() {
        return m43258E(System.currentTimeMillis());
    }

    /* renamed from: C */
    public static List m43257C(InterfaceC21735h interfaceC21735h, String str, C23132g c23132g, byte[] bArr) {
        File fileM73253q = c23132g.m73253q(str, "user-data");
        File fileM73253q2 = c23132g.m73253q(str, "keys");
        File fileM73253q3 = c23132g.m73253q(str, "rollouts-state");
        ArrayList arrayList = new ArrayList();
        arrayList.add(new C11995g("logs_file", TLogInitializer.DEFAULT_DIR, bArr));
        arrayList.add(new C11996g0("crash_meta_file", "metadata", interfaceC21735h.mo69533d()));
        arrayList.add(new C11996g0("session_meta_file", "session", interfaceC21735h.mo69536g()));
        arrayList.add(new C11996g0("app_meta_file", "app", interfaceC21735h.mo69534e()));
        arrayList.add(new C11996g0("device_meta_file", "device", interfaceC21735h.mo69530a()));
        arrayList.add(new C11996g0("os_meta_file", com.taobao.accs.common.Constants.KEY_OS_VERSION, interfaceC21735h.mo69535f()));
        arrayList.add(m43260N(interfaceC21735h));
        arrayList.add(new C11996g0("user_meta_file", DictionaryKeys.V2_USER, fileM73253q));
        arrayList.add(new C11996g0("keys_file", "keys", fileM73253q2));
        arrayList.add(new C11996g0("rollouts_file", "rollouts", fileM73253q3));
        return arrayList;
    }

    /* renamed from: E */
    public static long m43258E(long j11) {
        return j11 / 1000;
    }

    /* renamed from: M */
    public static boolean m43259M(String str, File file, CrashlyticsReport.ApplicationExitInfo applicationExitInfo) {
        if (file == null || !file.exists()) {
            C21734g.m69545f().m69555k("No minidump data found for session " + str);
        }
        if (applicationExitInfo == null) {
            C21734g.m69545f().m69551g("No Tombstones data found for session " + str);
        }
        return (file == null || !file.exists()) && applicationExitInfo == null;
    }

    /* renamed from: N */
    public static InterfaceC12006l0 m43260N(InterfaceC21735h interfaceC21735h) {
        File fileMo69532c = interfaceC21735h.mo69532c();
        return (fileMo69532c == null || !fileMo69532c.exists()) ? new C11995g("minidump_file", "minidump", new byte[]{0}) : new C11996g0("minidump_file", "minidump", fileMo69532c);
    }

    /* renamed from: P */
    public static byte[] m43261P(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byte[] bArr = new byte[1024];
            while (true) {
                int i11 = inputStream.read(bArr);
                if (i11 == -1) {
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    byteArrayOutputStream.close();
                    return byteArray;
                }
                byteArrayOutputStream.write(bArr, 0, i11);
            }
        } catch (Throwable th2) {
            try {
                byteArrayOutputStream.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    /* renamed from: n */
    public static StaticSessionData.AppData m43275n(C12000i0 c12000i0, C11983a c11983a) {
        return StaticSessionData.AppData.create(c12000i0.m43227f(), c11983a.f36201f, c11983a.f36202g, c12000i0.mo43224a().mo43175c(), DeliveryMechanism.determineFrom(c11983a.f36199d).getId(), c11983a.f36203h);
    }

    /* renamed from: o */
    public static StaticSessionData.DeviceData m43276o(Context context) {
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        return StaticSessionData.DeviceData.create(CommonUtils.m43126k(), Build.MODEL, Runtime.getRuntime().availableProcessors(), CommonUtils.m43117b(context), statFs.getBlockCount() * statFs.getBlockSize(), CommonUtils.m43139x(), CommonUtils.m43127l(), Build.MANUFACTURER, Build.PRODUCT);
    }

    /* renamed from: p */
    public static StaticSessionData.OsData m43277p() {
        return StaticSessionData.OsData.create(Build.VERSION.RELEASE, Build.VERSION.CODENAME, CommonUtils.m43140y());
    }

    /* renamed from: q */
    public static void m43278q(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((File) it.next()).delete();
        }
    }

    /* renamed from: z */
    public static boolean m43279z() throws ClassNotFoundException {
        try {
            Class.forName("com.google.firebase.crash.FirebaseCrash");
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    /* renamed from: A */
    public final String m43280A() {
        SortedSet sortedSetM43329q = this.f36289m.m43329q();
        if (sortedSetM43329q.isEmpty()) {
            return null;
        }
        return (String) sortedSetM43329q.first();
    }

    /* renamed from: D */
    public final InputStream m43281D(String str) {
        ClassLoader classLoader = getClass().getClassLoader();
        if (classLoader != null) {
            return classLoader.getResourceAsStream(str);
        }
        C21734g.m69545f().m69555k("Couldn't get Class Loader");
        return null;
    }

    /* renamed from: F */
    public String m43282F() throws IOException {
        String strM43133r = CommonUtils.m43133r(this.f36277a);
        if (strM43133r != null) {
            C21734g.m69545f().m69547b("Read version control info from string resource");
            return Base64.encodeToString(strM43133r.getBytes(f36276u), 0);
        }
        InputStream inputStreamM43281D = m43281D("META-INF/version-control-info.textproto");
        if (inputStreamM43281D == null) {
            if (inputStreamM43281D != null) {
                inputStreamM43281D.close();
            }
            C21734g.m69545f().m69551g("No version control information found");
            return null;
        }
        try {
            C21734g.m69545f().m69547b("Read version control info from file");
            String strEncodeToString = Base64.encodeToString(m43261P(inputStreamM43281D), 0);
            inputStreamM43281D.close();
            return strEncodeToString;
        } catch (Throwable th2) {
            try {
                inputStreamM43281D.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    /* renamed from: G */
    public void m43283G(InterfaceC12082i interfaceC12082i, Thread thread, Throwable th2) throws Throwable {
        m43284H(interfaceC12082i, thread, th2, false);
    }

    /* renamed from: H */
    public synchronized void m43284H(InterfaceC12082i interfaceC12082i, Thread thread, Throwable th2, boolean z11) throws Throwable {
        try {
            try {
                C21734g.m69545f().m69547b("Handling uncaught exception \"" + th2 + "\" from thread " + thread.getName());
                Task taskM43396f = this.f36281e.f36366a.m43396f(new b(System.currentTimeMillis(), th2, thread, interfaceC12082i, z11));
                if (!z11) {
                    try {
                        try {
                            AbstractC12024u0.m43340b(taskM43396f);
                        } catch (Exception e11) {
                            C21734g.m69545f().m69550e("Error handling uncaught exception", e11);
                        }
                    } catch (TimeoutException unused) {
                        C21734g.m69545f().m69549d("Cannot send reports. Timed out while fetching settings.");
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
            throw th;
        }
    }

    /* renamed from: I */
    public boolean m43285I() {
        C11988c0 c11988c0 = this.f36290n;
        return c11988c0 != null && c11988c0.m43178a();
    }

    /* renamed from: J */
    public List m43286J() {
        return this.f36283g.m73244h(f36275t);
    }

    /* renamed from: K */
    public final Task m43287K(long j11) {
        if (m43279z()) {
            C21734g.m69545f().m69555k("Skipping logging Crashlytics event to Firebase, FirebaseCrash exists");
            return AbstractC15274l.m53186e(null);
        }
        C21734g.m69545f().m69547b("Logging app exception event to Firebase Analytics");
        return AbstractC15274l.m53184c(new ScheduledThreadPoolExecutor(1), new e(j11));
    }

    /* renamed from: L */
    public final Task m43288L() {
        ArrayList arrayList = new ArrayList();
        for (File file : m43286J()) {
            try {
                arrayList.add(m43287K(Long.parseLong(file.getName().substring(3))));
            } catch (NumberFormatException unused) {
                C21734g.m69545f().m69555k("Could not parse app exception timestamp from file " + file.getName());
            }
            file.delete();
        }
        return AbstractC15274l.m53187f(arrayList);
    }

    /* renamed from: O */
    public void m43289O(final String str) {
        this.f36281e.f36366a.m43395e(new Runnable() { // from class: com.google.firebase.crashlytics.internal.common.m
            @Override // java.lang.Runnable
            public final void run() {
                this.f36271a.m43302u(str, Boolean.FALSE);
            }
        });
    }

    /* renamed from: Q */
    public void m43290Q() {
        try {
            String strM43282F = m43282F();
            if (strM43282F != null) {
                m43292S("com.crashlytics.version-control-info", strM43282F);
                C21734g.m69545f().m69551g("Saved version control info");
            }
        } catch (IOException e11) {
            C21734g.m69545f().m69556l("Unable to save version control info", e11);
        }
    }

    /* renamed from: R */
    public void m43291R(String str, String str2) {
        try {
            this.f36280d.m72152n(str, str2);
        } catch (IllegalArgumentException e11) {
            Context context = this.f36277a;
            if (context != null && CommonUtils.m43137v(context)) {
                throw e11;
            }
            C21734g.m69545f().m69549d("Attempting to set custom attribute with null key, ignoring.");
        }
    }

    /* renamed from: S */
    public void m43292S(String str, String str2) {
        try {
            this.f36280d.m72153o(str, str2);
        } catch (IllegalArgumentException e11) {
            Context context = this.f36277a;
            if (context != null && CommonUtils.m43137v(context)) {
                throw e11;
            }
            C21734g.m69545f().m69549d("Attempting to set custom attribute with null key, ignoring.");
        }
    }

    /* renamed from: T */
    public void m43293T(String str) {
        this.f36280d.m72155q(str);
    }

    /* renamed from: U */
    public void m43294U(Task task) {
        if (this.f36289m.m43328p()) {
            C21734g.m69545f().m69553i("Crash reports are available to be sent.");
            m43295V().mo37735s(this.f36281e.f36366a, new d(task));
        } else {
            C21734g.m69545f().m69553i("No crash reports are available to be sent.");
            this.f36292p.m53171e(Boolean.FALSE);
        }
    }

    /* renamed from: V */
    public final Task m43295V() {
        if (this.f36278b.m43193d()) {
            C21734g.m69545f().m69547b("Automatic data collection is enabled. Allowing upload.");
            this.f36292p.m53171e(Boolean.FALSE);
            return AbstractC15274l.m53186e(Boolean.TRUE);
        }
        C21734g.m69545f().m69547b("Automatic data collection is disabled.");
        C21734g.m69545f().m69553i("Notifying that unsent reports are available.");
        this.f36292p.m53171e(Boolean.TRUE);
        Task taskMo37734r = this.f36278b.m43197j().mo37734r(new c());
        C21734g.m69545f().m69547b("Waiting for send/deleteUnsentReports to be called.");
        return AbstractC12031b.m43391b(taskMo37734r, this.f36293q.m53167a());
    }

    /* renamed from: W */
    public final void m43296W(String str) {
        int i11 = Build.VERSION.SDK_INT;
        if (i11 < 30) {
            C21734g.m69545f().m69553i("ANR feature enabled, but device is API " + i11);
            return;
        }
        List<ApplicationExitInfo> historicalProcessExitReasons = ((ActivityManager) this.f36277a.getSystemService("activity")).getHistoricalProcessExitReasons(null, 0, 0);
        if (historicalProcessExitReasons.size() != 0) {
            this.f36289m.m43335w(str, historicalProcessExitReasons, new C22636f(this.f36283g, str), C22646p.m72145k(str, this.f36283g, this.f36281e));
        } else {
            C21734g.m69545f().m69553i("No ApplicationExitInfo available. Session: " + str);
        }
    }

    /* renamed from: X */
    public void m43297X(Thread thread, Throwable th2, Map map) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (m43285I()) {
            return;
        }
        long jM43258E = m43258E(jCurrentTimeMillis);
        String strM43280A = m43280A();
        if (strM43280A == null) {
            C21734g.m69545f().m69555k("Tried to write a non-fatal exception while no session was open.");
        } else {
            this.f36289m.m43334v(th2, thread, new C22633c(strM43280A, jM43258E, map));
        }
    }

    /* renamed from: Y */
    public void m43298Y(long j11, String str) {
        if (m43285I()) {
            return;
        }
        this.f36285i.m72081g(j11, str);
    }

    /* renamed from: r */
    public boolean m43299r() {
        CrashlyticsWorkers.m43372c();
        if (!this.f36279c.m43368c()) {
            String strM43280A = m43280A();
            return strM43280A != null && this.f36286j.mo69527d(strM43280A);
        }
        C21734g.m69545f().m69553i("Found previous crash marker.");
        this.f36279c.m43369d();
        return true;
    }

    /* renamed from: s */
    public void m43300s(InterfaceC12082i interfaceC12082i) throws IOException {
        m43301t(false, interfaceC12082i, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: t */
    public final void m43301t(boolean z11, InterfaceC12082i interfaceC12082i, boolean z12) throws IOException {
        String str;
        CrashlyticsWorkers.m43372c();
        ArrayList arrayList = new ArrayList(this.f36289m.m43329q());
        if (arrayList.size() <= z11) {
            C21734g.m69545f().m69553i("No open sessions to be closed.");
            return;
        }
        String str2 = (String) arrayList.get(z11 ? 1 : 0);
        if (z12 && interfaceC12082i.mo43430b().f36388b.f36396b) {
            m43296W(str2);
        } else {
            C21734g.m69545f().m69553i("ANR feature disabled.");
        }
        if (z12 && this.f36286j.mo69527d(str2)) {
            m43305x(str2);
        }
        if (z11 != 0) {
            str = (String) arrayList.get(0);
        } else {
            this.f36288l.m43250e(null);
            str = null;
        }
        this.f36289m.m43326m(m43256B(), str);
    }

    /* renamed from: u */
    public final void m43302u(String str, Boolean bool) {
        long jM43256B = m43256B();
        C21734g.m69545f().m69547b("Opening a new session with ID " + str);
        this.f36286j.mo69526c(str, String.format(Locale.US, "Crashlytics Android SDK/%s", C12028y.m43351n()), jM43256B, StaticSessionData.create(m43275n(this.f36282f, this.f36284h), m43277p(), m43276o(this.f36277a)));
        if (bool.booleanValue() && str != null) {
            this.f36280d.m72154p(str);
        }
        this.f36285i.m72079e(str);
        this.f36288l.m43250e(str);
        this.f36289m.m43330r(str, jM43256B);
    }

    /* renamed from: v */
    public final void m43303v(long j11) throws IOException {
        try {
            if (this.f36283g.m73243g(".ae" + j11).createNewFile()) {
            } else {
                throw new IOException("Create new file failed.");
            }
        } catch (IOException e11) {
            C21734g.m69545f().m69556l("Could not create app exception marker file.", e11);
        }
    }

    /* renamed from: w */
    public void m43304w(String str, Thread.UncaughtExceptionHandler uncaughtExceptionHandler, InterfaceC12082i interfaceC12082i) {
        this.f36291o = interfaceC12082i;
        m43289O(str);
        C11988c0 c11988c0 = new C11988c0(new a(), interfaceC12082i, uncaughtExceptionHandler, this.f36286j);
        this.f36290n = c11988c0;
        Thread.setDefaultUncaughtExceptionHandler(c11988c0);
    }

    /* renamed from: x */
    public final void m43305x(String str) throws IOException {
        C21734g.m69545f().m69553i("Finalizing native report for session " + str);
        InterfaceC21735h interfaceC21735hMo69524a = this.f36286j.mo69524a(str);
        File fileMo69532c = interfaceC21735hMo69524a.mo69532c();
        CrashlyticsReport.ApplicationExitInfo applicationExitInfoMo69531b = interfaceC21735hMo69524a.mo69531b();
        if (m43259M(str, fileMo69532c, applicationExitInfoMo69531b)) {
            C21734g.m69545f().m69555k("No native core present");
            return;
        }
        long jLastModified = fileMo69532c.lastModified();
        C22636f c22636f = new C22636f(this.f36283g, str);
        File fileM73247k = this.f36283g.m73247k(str);
        if (!fileM73247k.isDirectory()) {
            C21734g.m69545f().m69555k("Couldn't create directory to store native session files, aborting.");
            return;
        }
        m43303v(jLastModified);
        List listM43257C = m43257C(interfaceC21735hMo69524a, str, this.f36283g, c22636f.m72076b());
        AbstractC12008m0.m43252b(fileM73247k, listM43257C);
        C21734g.m69545f().m69547b("CrashlyticsController#finalizePreviousNativeSession");
        this.f36289m.m43325l(str, listM43257C, applicationExitInfoMo69531b);
        c22636f.m72075a();
    }

    /* renamed from: y */
    public boolean m43306y(InterfaceC12082i interfaceC12082i) {
        CrashlyticsWorkers.m43372c();
        if (m43285I()) {
            C21734g.m69545f().m69555k("Skipping session finalization because a crash has already occurred.");
            return false;
        }
        C21734g.m69545f().m69553i("Finalizing previously open sessions.");
        try {
            m43301t(true, interfaceC12082i, true);
            C21734g.m69545f().m69553i("Closed all previously open sessions.");
            return true;
        } catch (Exception e11) {
            C21734g.m69545f().m69550e("Unable to finalize previously open sessions.", e11);
            return false;
        }
    }
}
