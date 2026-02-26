package dc0;

import android.content.Context;
import com.p118ta.utdid2.device.UTDevice;
import ec0.InterfaceC14220a;
import gc0.AbstractC14811a;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import mtopsdk.common.util.AbstractC19211a;
import mtopsdk.common.util.AbstractC19213c;
import mtopsdk.common.util.C19214d;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.mtop.util.AbstractC19230d;
import mtopsdk.xstate.XStateService;
import nb0.C19421d;
import p315j$.util.concurrent.ConcurrentHashMap;
import ya0.AbstractC23171c;

/* renamed from: dc0.a */
/* loaded from: classes3.dex */
public abstract class AbstractC14009a {

    /* renamed from: b */
    public static AbstractC19211a f41517b;

    /* renamed from: a */
    public static final ConcurrentHashMap f41516a = new ConcurrentHashMap();

    /* renamed from: c */
    public static AtomicBoolean f41518c = new AtomicBoolean(false);

    /* renamed from: d */
    public static volatile AtomicBoolean f41519d = new AtomicBoolean(false);

    /* renamed from: e */
    public static Context f41520e = null;

    /* renamed from: dc0.a$a */
    public static class a extends AbstractC19211a {

        /* renamed from: dc0.a$a$a, reason: collision with other inner class name */
        /* loaded from: classes6.dex */
        public class RunnableC23706a implements Runnable {
            public RunnableC23706a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                AbstractC14009a.m49585k();
            }
        }

        public a(Class cls, Class cls2) {
            super(cls, cls2);
        }

        @Override // mtopsdk.common.util.AbstractC19211a
        /* renamed from: a */
        public void mo49586a() {
            AbstractC14009a.f41519d.compareAndSet(true, false);
            AbstractC19230d.m61686e(new RunnableC23706a());
        }
    }

    /* renamed from: a */
    public static boolean m49575a() {
        AbstractC19211a abstractC19211a = f41517b;
        if (abstractC19211a == null) {
            return false;
        }
        if (abstractC19211a.m61564c() != null) {
            return true;
        }
        f41517b.m61563b(f41520e);
        return false;
    }

    /* renamed from: b */
    public static String m49576b() {
        return m49577c("t_offset");
    }

    /* renamed from: c */
    public static String m49577c(String str) {
        return m49578d(null, str);
    }

    /* renamed from: d */
    public static String m49578d(String str, String str2) {
        if (AbstractC23171c.m73456c(str2)) {
            return null;
        }
        if (AbstractC23171c.m73458e(str)) {
            str2 = AbstractC23171c.m73454a(str, str2);
        }
        if (!m49575a() || !f41519d.get()) {
            if (TBSdkLog.m61552j(TBSdkLog.LogEnable.InfoEnable)) {
                TBSdkLog.m61550h("mtopsdk.XState", "[getValue]Attention :Use XState Local Mode: key:" + str2);
            }
            return (String) f41516a.get(str2);
        }
        try {
            return ((InterfaceC14220a) f41517b.m61564c()).getValue(str2);
        } catch (Exception e11) {
            TBSdkLog.m61549g("mtopsdk.XState", "[getValue] IXState.getValue(Key) failed,key:" + str2, e11);
            if (TBSdkLog.m61552j(TBSdkLog.LogEnable.InfoEnable)) {
                TBSdkLog.m61550h("mtopsdk.XState", "[getValue]Attention :Use XState Local Mode: key:" + str2);
            }
            return (String) f41516a.get(str2);
        }
    }

    /* renamed from: e */
    public static void m49579e(Context context) {
        if (context == null) {
            TBSdkLog.m61546d("mtopsdk.XState", "[init]init error,context is null");
            return;
        }
        if (f41518c.compareAndSet(false, true)) {
            f41520e = context.getApplicationContext();
            if (TBSdkLog.m61552j(TBSdkLog.LogEnable.InfoEnable)) {
                TBSdkLog.m61550h("mtopsdk.XState", "[init]XState init called");
            }
            m49580f(context);
            try {
                C19214d.m61582a().m61584c(context.getApplicationContext());
                if (C19421d.m62241o().m62248G()) {
                    String strM61573f = AbstractC19213c.m61573f(context);
                    if (!"com.taobao.taobao:widget".equals(strM61573f)) {
                        if ("com.taobao.taobao:widgetProvider".equals(strM61573f)) {
                        }
                    }
                    TBSdkLog.m61546d("mtopsdk.XState", "[widgetProcess] use local data, process=" + strM61573f);
                    return;
                }
            } catch (Throwable th2) {
                TBSdkLog.m61546d("mtopsdk.XState", "[widgetProcess] use local data error: " + th2.getMessage());
            }
            if (f41517b != null) {
                m49585k();
                return;
            }
            a aVar = new a(InterfaceC14220a.class, XStateService.class);
            f41517b = aVar;
            aVar.m61563b(context);
        }
    }

    /* renamed from: f */
    public static void m49580f(Context context) {
        String utdid;
        try {
            String strM52017d = AbstractC14811a.m52017d(context);
            if (strM52017d != null) {
                f41516a.put("ua", strM52017d);
            }
            ConcurrentHashMap concurrentHashMap = f41516a;
            if (concurrentHashMap.get("utdid") == null && (utdid = UTDevice.getUtdid(context)) != null) {
                concurrentHashMap.put("utdid", utdid);
            }
            concurrentHashMap.put("t_offset", "0");
        } catch (Throwable th2) {
            TBSdkLog.m61549g("mtopsdk.XState", "[initPhoneInfo]initPhoneInfo error", th2);
        }
    }

    /* renamed from: g */
    public static boolean m49581g() {
        String strM49577c = m49577c("AppBackground");
        if (strM49577c == null) {
            return false;
        }
        try {
            return Boolean.valueOf(strM49577c).booleanValue();
        } catch (Exception unused) {
            TBSdkLog.m61546d("mtopsdk.XState", "[isAppBackground] parse KEY_APP_BACKGROUND error");
            return false;
        }
    }

    /* renamed from: h */
    public static String m49582h(String str, String str2) {
        if (AbstractC23171c.m73456c(str2)) {
            return null;
        }
        if (AbstractC23171c.m73458e(str)) {
            str2 = AbstractC23171c.m73454a(str, str2);
        }
        if (m49575a() && f41519d.get()) {
            try {
                return ((InterfaceC14220a) f41517b.m61564c()).mo50279x0(str2);
            } catch (Exception e11) {
                TBSdkLog.m61549g("mtopsdk.XState", "[removeKey] IXState.removeKey(key) failed,key:" + str2, e11);
                if (TBSdkLog.m61552j(TBSdkLog.LogEnable.InfoEnable)) {
                    TBSdkLog.m61550h("mtopsdk.XState", "[removeKey]Attention :Use XState Local Mode: key:" + str2);
                }
                f41516a.remove(str2);
            }
        } else {
            if (TBSdkLog.m61552j(TBSdkLog.LogEnable.InfoEnable)) {
                TBSdkLog.m61550h("mtopsdk.XState", "[removeKey]Attention :Use XState Local Mode: key:" + str2);
            }
            f41516a.remove(str2);
        }
        return null;
    }

    /* renamed from: i */
    public static void m49583i(String str, String str2) {
        m49584j(null, str, str2);
    }

    /* renamed from: j */
    public static void m49584j(String str, String str2, String str3) {
        if (AbstractC23171c.m73456c(str2) || AbstractC23171c.m73456c(str3)) {
            return;
        }
        if (AbstractC23171c.m73458e(str)) {
            str2 = AbstractC23171c.m73454a(str, str2);
        }
        if (!m49575a() || !f41519d.get()) {
            if (TBSdkLog.m61552j(TBSdkLog.LogEnable.WarnEnable)) {
                TBSdkLog.m61550h("mtopsdk.XState", "[setValue]Attention :Use XState Local Mode: key:" + str2 + ",value:" + str3);
            }
            f41516a.put(str2, str3);
            return;
        }
        try {
            ((InterfaceC14220a) f41517b.m61564c()).mo50278m0(str2, str3);
        } catch (Exception e11) {
            TBSdkLog.m61549g("mtopsdk.XState", "[setValue] IXState.setValue(key,value) failed,key:" + str2 + ",value:" + str3, e11);
            if (TBSdkLog.m61552j(TBSdkLog.LogEnable.InfoEnable)) {
                TBSdkLog.m61550h("mtopsdk.XState", "[setValue]Attention :Use XState Local Mode: key:" + str2 + ",value:" + str3);
            }
            f41516a.put(str2, str3);
        }
    }

    /* renamed from: k */
    public static void m49585k() {
        if (m49575a()) {
            InterfaceC14220a interfaceC14220a = (InterfaceC14220a) f41517b.m61564c();
            try {
                interfaceC14220a.init();
                for (Map.Entry entry : f41516a.entrySet()) {
                    String str = (String) entry.getKey();
                    String str2 = (String) entry.getValue();
                    try {
                        interfaceC14220a.mo50278m0(str, str2);
                        if (TBSdkLog.m61552j(TBSdkLog.LogEnable.InfoEnable)) {
                            TBSdkLog.m61550h("mtopsdk.XState", "[syncToRemote] sync succeed, key:" + str + ",value:" + str2);
                        }
                    } catch (Exception e11) {
                        TBSdkLog.m61549g("mtopsdk.XState", "[syncToRemote] sync error, key:" + str + ",value:" + str2, e11);
                    }
                }
                f41519d.compareAndSet(false, true);
            } catch (Throwable th2) {
                TBSdkLog.m61549g("mtopsdk.XState", "syncToRemote error.", th2);
            }
        }
    }
}
