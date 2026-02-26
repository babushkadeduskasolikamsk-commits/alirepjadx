package p355k5;

import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import anet.channel.AbstractC3009b;
import anet.channel.AbstractC3018e;
import anet.channel.AbstractC3021h;
import anet.channel.session.TnetSpdySession;
import anet.channel.statist.QuicDetectStat;
import anet.channel.status.NetworkStatusHelper;
import anet.channel.strategy.AbstractC3052h;
import anet.channel.strategy.AbstractC3054j;
import anet.channel.strategy.C3045a;
import anet.channel.strategy.InterfaceC3046b;
import anet.channel.strategy.InterfaceC3047c;
import anet.channel.strategy.InterfaceC3049e;
import anet.channel.util.ALog;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.android.spdy.SpdyAgent;
import org.android.spdy.SpdySessionKind;
import org.android.spdy.SpdyVersion;
import p009a5.AbstractC0115a;
import p178e5.C14151a;
import p178e5.C14152b;
import p178e5.InterfaceC14153c;
import p544r5.AbstractC20664b;

/* renamed from: k5.a */
/* loaded from: classes.dex */
public abstract class AbstractC17677a {

    /* renamed from: a */
    public static String f52494a;

    /* renamed from: b */
    public static HashMap f52495b = new HashMap();

    /* renamed from: c */
    public static AtomicBoolean f52496c = new AtomicBoolean(false);

    /* renamed from: d */
    public static AtomicBoolean f52497d = new AtomicBoolean(false);

    /* renamed from: e */
    public static InterfaceC3047c f52498e = new a();

    /* renamed from: f */
    public static AtomicInteger f52499f = new AtomicInteger(1);

    /* renamed from: k5.a$a */
    public static class a implements InterfaceC3047c {
        @Override // anet.channel.strategy.InterfaceC3047c
        /* renamed from: a */
        public boolean mo14319a(InterfaceC3046b interfaceC3046b) {
            String str = interfaceC3046b.getProtocol().protocol;
            return "quic".equals(str) || "quicplain".equals(str);
        }
    }

    /* renamed from: k5.a$b */
    /* loaded from: classes3.dex */
    public static class b implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ List f52500a;

        /* renamed from: k5.a$b$a */
        public class a implements InterfaceC14153c {

            /* renamed from: a */
            public final /* synthetic */ InterfaceC3046b f52501a;

            public a(InterfaceC3046b interfaceC3046b) {
                this.f52501a = interfaceC3046b;
            }

            @Override // p178e5.InterfaceC14153c
            /* renamed from: a */
            public void mo14170a(AbstractC3021h abstractC3021h, int i11, C14152b c14152b) {
                C3045a c3045a = new C3045a();
                if (i11 == 1) {
                    c3045a.f11111a = true;
                }
                AbstractC3052h.m14339a().mo14329j(AbstractC17677a.f52494a, this.f52501a, c3045a);
                abstractC3021h.close(false);
                QuicDetectStat quicDetectStat = new QuicDetectStat(AbstractC17677a.f52494a, this.f52501a);
                quicDetectStat.ret = c3045a.f11111a ? 1 : 0;
                AbstractC0115a.m388b().mo392c(quicDetectStat);
            }
        }

        public b(List list) {
            this.f52500a = list;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (AbstractC17677a.f52496c.compareAndSet(false, true)) {
                try {
                    SpdyAgent.getInstance(AbstractC3018e.m14179c(), SpdyVersion.SPDY3, SpdySessionKind.NONE_SESSION).InitializeSecurityStuff();
                } catch (Throwable th2) {
                    ALog.m14358d("awcn.QuicConnDetector", "tnet init quic error.", null, th2, new Object[0]);
                    AbstractC17677a.f52497d.set(true);
                    return;
                }
            }
            InterfaceC3046b interfaceC3046b = (InterfaceC3046b) this.f52500a.get(0);
            TnetSpdySession tnetSpdySession = new TnetSpdySession(AbstractC3018e.m14179c(), new C14151a("https://" + AbstractC17677a.f52494a, "QuicDetect" + AbstractC17677a.f52499f.getAndIncrement(), interfaceC3046b));
            tnetSpdySession.registerEventcb(257, new a(interfaceC3046b));
            tnetSpdySession.mSessionStat.isCommitted = true;
            tnetSpdySession.connect();
        }
    }

    /* renamed from: k5.a$c */
    public static class c implements NetworkStatusHelper.InterfaceC3036b {
        @Override // anet.channel.status.NetworkStatusHelper.InterfaceC3036b
        /* renamed from: d */
        public void mo14090d(NetworkStatusHelper.NetworkStatus networkStatus) {
            AbstractC17677a.m57598g(networkStatus);
        }
    }

    /* renamed from: k5.a$d */
    public static class d implements InterfaceC3049e {

        /* renamed from: a */
        public final /* synthetic */ SharedPreferences f52503a;

        public d(SharedPreferences sharedPreferences) {
            this.f52503a = sharedPreferences;
        }

        @Override // anet.channel.strategy.InterfaceC3049e
        /* renamed from: c */
        public void mo14089c(AbstractC3054j.d dVar) {
            String str;
            if (dVar == null || dVar.f11153b == null) {
                return;
            }
            int i11 = 0;
            loop0: while (true) {
                AbstractC3054j.b[] bVarArr = dVar.f11153b;
                if (i11 >= bVarArr.length) {
                    return;
                }
                AbstractC3054j.b bVar = bVarArr[i11];
                str = bVar.f11138a;
                AbstractC3054j.a[] aVarArr = bVar.f11145h;
                if (aVarArr != null && aVarArr.length > 0) {
                    for (AbstractC3054j.a aVar : aVarArr) {
                        String str2 = aVar.f11131b;
                        if ("quic".equals(str2) || "quicplain".equals(str2)) {
                            break loop0;
                        }
                    }
                }
                i11++;
            }
            if (!str.equals(AbstractC17677a.f52494a)) {
                String unused = AbstractC17677a.f52494a = str;
                SharedPreferences.Editor editorEdit = this.f52503a.edit();
                editorEdit.putString("quic_detector_host", AbstractC17677a.f52494a);
                editorEdit.apply();
            }
            AbstractC17677a.m57598g(NetworkStatusHelper.m14283h());
        }
    }

    /* renamed from: f */
    public static void m57597f() {
        ALog.m14359e("awcn.QuicConnDetector", "registerListener", null, new Object[0]);
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(AbstractC3018e.m14179c());
        f52494a = defaultSharedPreferences.getString("quic_detector_host", "");
        NetworkStatusHelper.m14276a(new c());
        AbstractC3052h.m14339a().mo14327h(new d(defaultSharedPreferences));
    }

    /* renamed from: g */
    public static void m57598g(NetworkStatusHelper.NetworkStatus networkStatus) {
        if (!AbstractC3009b.m14112m()) {
            ALog.m14360f("awcn.QuicConnDetector", "startDetect", null, "quic global config close.");
            return;
        }
        if (f52497d.get()) {
            ALog.m14359e("awcn.QuicConnDetector", "tnet exception.", null, new Object[0]);
            return;
        }
        if (NetworkStatusHelper.m14288m()) {
            if (TextUtils.isEmpty(f52494a)) {
                ALog.m14359e("awcn.QuicConnDetector", "startDetect", null, "host is null");
                return;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            Long l11 = (Long) f52495b.get(networkStatus.getType());
            if (l11 == null || l11.longValue() + 1800000 <= jCurrentTimeMillis) {
                List listMo14322c = AbstractC3052h.m14339a().mo14322c(f52494a, f52498e);
                if (listMo14322c.isEmpty()) {
                    ALog.m14359e("awcn.QuicConnDetector", "startDetect", null, "quic strategy is null.");
                } else {
                    f52495b.put(networkStatus.getType(), Long.valueOf(jCurrentTimeMillis));
                    AbstractC20664b.m66110f(new b(listMo14322c), AbstractC20664b.c.f60847c);
                }
            }
        }
    }
}
