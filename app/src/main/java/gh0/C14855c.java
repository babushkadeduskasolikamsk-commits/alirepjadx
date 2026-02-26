package gh0;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import hh0.AbstractC15131a;
import hh0.InterfaceC15133c;
import java.lang.Thread;
import java.util.Map;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadPoolExecutor;
import jg0.InterfaceC17502a;
import jg0.InterfaceC17503b;
import jg0.InterfaceC17505d;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import lf0.AbstractC18921a;
import ru.mail.libverify.p572g0.EnumC21129n;
import ru.mail.libverify.p572g0.EnumC21130s;
import ru.mail.libverify.p588t.InterfaceC21267y;
import ru.mail.libverify.platform.core.PlatformCoreService;
import ru.mail.platform.libverify.sms.SmsRetrieverService;
import ru.mail.verify.core.gcm.GcmProcessService;
import ru.mail.verify.core.storage.InstanceConfig$PropertyType;
import ru.p590ok.tracer.lite.TracerLite;
import uf0.InterfaceC22237p;

/* renamed from: gh0.c */
/* loaded from: classes3.dex */
public final class C14855c {

    /* renamed from: b */
    public final Thread.UncaughtExceptionHandler f43928b;

    /* renamed from: c */
    public final e f43929c;

    /* renamed from: e */
    public PlatformCoreService f43931e;

    /* renamed from: a */
    public final d f43927a = new d();

    /* renamed from: d */
    public final a f43930d = new a(EnumC21130s.DEFAULT, EnumC21129n.DEFAULT, null);

    /* renamed from: gh0.c$a */
    public static final class a {

        /* renamed from: a */
        public volatile EnumC21130s f43932a;

        /* renamed from: b */
        public volatile EnumC21129n f43933b;

        public a(EnumC21130s enumC21130s, EnumC21129n enumC21129n, InterfaceC22237p interfaceC22237p) {
            this.f43932a = EnumC21130s.DEFAULT;
            this.f43933b = EnumC21129n.DEFAULT;
            this.f43932a = enumC21130s;
            this.f43933b = enumC21129n;
        }

        /* renamed from: a */
        public EnumC21129n m52116a() {
            return this.f43933b;
        }

        /* renamed from: b */
        public InterfaceC22237p m52117b() {
            return null;
        }

        /* renamed from: c */
        public EnumC21130s m52118c() {
            return this.f43932a;
        }
    }

    /* renamed from: gh0.c$b */
    public class b implements InterfaceC17503b {
        @Override // jg0.InterfaceC17503b
        /* renamed from: a */
        public final void mo52119a(String str, String str2) {
            AbstractC15131a.m52861j(str, str2);
        }

        @Override // jg0.InterfaceC17503b
        /* renamed from: d */
        public final void mo52120d(String str, String str2) {
            AbstractC15131a.m52853b(str, str2);
        }

        @Override // jg0.InterfaceC17503b
        /* renamed from: e */
        public final void mo52121e(String str, String str2) {
            AbstractC15131a.m52857f(str, str2);
        }

        @Override // jg0.InterfaceC17503b
        /* renamed from: e */
        public final void mo52122e(String str, String str2, Throwable th2) {
            AbstractC15131a.m52858g(str, str2, th2);
        }
    }

    /* renamed from: gh0.c$c */
    public class c implements InterfaceC17502a {
        @Override // jg0.InterfaceC17502a
        /* renamed from: a */
        public final void mo52123a(Context context) {
            if (AbstractC18921a.m60825h(context)) {
                GcmProcessService.m68364f(context);
            }
        }

        @Override // jg0.InterfaceC17502a
        /* renamed from: b */
        public final void mo52124b(Context context, String str, Map map) {
            if (TextUtils.equals(str, AbstractC18921a.m60824g(context)) && AbstractC18921a.m60825h(context)) {
                GcmProcessService.m68365g(context, str, map);
            }
        }
    }

    /* renamed from: gh0.c$d */
    public static class d {

        /* renamed from: a */
        public volatile Context f43934a;

        /* renamed from: b */
        public volatile boolean f43935b = false;

        /* renamed from: c */
        public final boolean m52127c() {
            return this.f43935b;
        }
    }

    /* renamed from: gh0.c$e */
    public final class e implements RejectedExecutionHandler {
        @Override // java.util.concurrent.RejectedExecutionHandler
        public final void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
            if (threadPoolExecutor.isShutdown() || threadPoolExecutor.isTerminating() || threadPoolExecutor.isTerminated()) {
                AbstractC15131a.m52855d("NotifyCore", "discard runnable %s on executor %s as it was shut down", runnable, threadPoolExecutor);
            } else {
                AbstractC15131a.m52858g("NotifyCore", "wrong libverify instance object state", new IllegalStateException(String.format("discard runnable %s on executor %s as it was shut down", runnable, threadPoolExecutor)));
                C14855c.m52103c(C14855c.this);
            }
        }

        public e() {
        }
    }

    /* renamed from: gh0.c$f */
    public final class f implements Thread.UncaughtExceptionHandler {
        @Override // java.lang.Thread.UncaughtExceptionHandler
        public final void uncaughtException(Thread thread, Throwable th2) {
            AbstractC15131a.m52860i("NotifyCore", th2, "FATAL ERROR due to notify unhandled exception in thread %s (%d)", thread.getName(), Long.valueOf(thread.getId()));
            C14855c.m52103c(C14855c.this);
        }

        public f() {
        }
    }

    public C14855c() {
        this.f43928b = new f();
        this.f43929c = new e();
    }

    /* renamed from: c */
    public static /* bridge */ /* synthetic */ InterfaceC14857e m52103c(C14855c c14855c) {
        c14855c.getClass();
        return null;
    }

    /* renamed from: e */
    public static /* synthetic */ Unit m52104e(InterfaceC21267y interfaceC21267y, TracerLite.C21289a.a aVar) {
        String strM68393l = "https://clientapi.mail.ru/tracer";
        try {
            strM68393l = interfaceC21267y.getNetwork().mo67729b("https://clientapi.mail.ru/tracer", null, true).mo68245b().m68393l();
        } catch (Exception unused) {
        }
        aVar.m68457f(strM68393l);
        return null;
    }

    /* renamed from: g */
    public static TracerLite m52105g(Context context, final InterfaceC21267y interfaceC21267y) {
        TracerLite tracerLite = new TracerLite(context, "ru.mail.libverify", TracerLite.C21289a.f63187e.m68458a(new Function1() { // from class: gh0.b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C14855c.m52104e(interfaceC21267y, (TracerLite.C21289a.a) obj);
            }
        }));
        Pair[] pairArr = {TuplesKt.m57998to("applicationName", interfaceC21267y.getApplicationName()), TuplesKt.m57998to("applicationVersion", interfaceC21267y.getStringProperty(InstanceConfig$PropertyType.APP_VERSION)), TuplesKt.m57998to("libverifyBuild", "291"), TuplesKt.m57998to("libverifyLocale", interfaceC21267y.getCurrentLocale().getCountry())};
        for (int i11 = 0; i11 < 4; i11++) {
            Pair pair = pairArr[i11];
            tracerLite.m68447l((String) pair.getFirst(), String.valueOf(pair.getSecond()));
        }
        return tracerLite;
    }

    /* renamed from: d */
    public final Context m52107d() {
        return this.f43927a.f43934a;
    }

    /* renamed from: f */
    public final PlatformCoreService m52108f(Context context) {
        PlatformCoreService platformCoreService;
        if (this.f43931e == null) {
            String[] strArr = {"ru.mail.libverify.platform.firebase.FirebaseCoreService", "ru.mail.libverify.platform.huawei.HuaweiCoreService"};
            PlatformCoreService platformCoreService2 = null;
            int i11 = 0;
            while (true) {
                if (i11 >= 2) {
                    break;
                }
                String str = strArr[i11];
                try {
                    try {
                        platformCoreService = (PlatformCoreService) Class.forName(str).newInstance();
                        if (platformCoreService != null && platformCoreService2 == null) {
                            platformCoreService2 = platformCoreService;
                        }
                    } catch (IllegalAccessException e11) {
                        e11.printStackTrace();
                    } catch (InstantiationException e12) {
                        e12.printStackTrace();
                    }
                } catch (ClassNotFoundException e13) {
                    e13.printStackTrace();
                }
                if (platformCoreService != null && platformCoreService.isServiceAvailable(context, null)) {
                    AbstractC15131a.m52859h("NotifyCore", "Platform %s initialized", str);
                    platformCoreService2 = platformCoreService;
                    break;
                }
                i11++;
            }
            this.f43931e = platformCoreService2;
            if (platformCoreService2 == null) {
                AbstractC15131a.m52857f("NotifyCore", "platform service is not defined");
            }
            m52109i(this.f43931e);
        }
        return this.f43931e;
    }

    /* renamed from: i */
    public final void m52109i(PlatformCoreService platformCoreService) {
        this.f43931e = platformCoreService;
        if (platformCoreService == null) {
            return;
        }
        platformCoreService.setLog(new b());
        platformCoreService.setInternalFactory(new c());
        platformCoreService.setSmsRetrieverService(new InterfaceC17505d() { // from class: gh0.a
            @Override // jg0.InterfaceC17505d
            /* renamed from: a */
            public final void mo52100a(Context context, Intent intent) {
                SmsRetrieverService.m68362f(context, intent);
            }
        });
    }

    /* renamed from: j */
    public final a m52110j() {
        return this.f43930d;
    }

    /* renamed from: k */
    public final void m52111k(Context context) {
        this.f43927a.f43934a = context;
    }

    /* renamed from: l */
    public final RejectedExecutionHandler m52112l() {
        return this.f43929c;
    }

    /* renamed from: m */
    public final InterfaceC15133c m52113m() {
        return null;
    }

    /* renamed from: n */
    public final d m52114n() {
        return this.f43927a;
    }

    /* renamed from: o */
    public final Thread.UncaughtExceptionHandler m52115o() {
        return this.f43928b;
    }
}
