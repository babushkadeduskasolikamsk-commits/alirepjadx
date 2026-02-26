package anet.channel;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Build;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.text.TextUtils;
import anet.channel.entity.ConnType;
import anet.channel.session.C3034c;
import anet.channel.session.TnetSpdySession;
import anet.channel.statist.SessionConnStat;
import anet.channel.status.NetworkStatusHelper;
import anet.channel.strategy.AbstractC3052h;
import anet.channel.strategy.C3045a;
import anet.channel.strategy.InterfaceC3046b;
import anet.channel.util.ALog;
import com.taobao.accs.common.Constants;
import com.taobao.accs.utl.AdapterUtilityImpl;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import p009a5.AbstractC0115a;
import p178e5.AbstractC14154d;
import p178e5.C14151a;
import p178e5.C14152b;
import p178e5.InterfaceC14153c;
import p424n5.C19388a;
import p508q5.AbstractC20367b;
import p544r5.AbstractC20664b;
import p601s5.AbstractC21435h;
import p601s5.AbstractC21440m;
import p601s5.C21434g;

/* renamed from: anet.channel.m */
/* loaded from: classes.dex */
public class C3026m {

    /* renamed from: a */
    public String f11002a;

    /* renamed from: b */
    public String f11003b;

    /* renamed from: c */
    public SessionCenter f11004c;

    /* renamed from: d */
    public C3025l f11005d;

    /* renamed from: e */
    public C3024k f11006e;

    /* renamed from: g */
    public volatile AbstractC3021h f11008g;

    /* renamed from: h */
    public volatile Future f11009h;

    /* renamed from: f */
    public volatile boolean f11007f = false;

    /* renamed from: i */
    public volatile boolean f11010i = false;

    /* renamed from: j */
    public HashMap f11011j = new HashMap();

    /* renamed from: k */
    public SessionConnStat f11012k = null;

    /* renamed from: l */
    public Object f11013l = new Object();

    /* renamed from: anet.channel.m$a */
    public class a implements InterfaceC14153c {

        /* renamed from: a */
        public final /* synthetic */ f f11014a;

        /* renamed from: b */
        public final /* synthetic */ long f11015b;

        public a(f fVar, long j11) {
            this.f11014a = fVar;
            this.f11015b = j11;
        }

        @Override // p178e5.InterfaceC14153c
        /* renamed from: a */
        public void mo14170a(AbstractC3021h abstractC3021h, int i11, C14152b c14152b) {
            if (abstractC3021h == null) {
                return;
            }
            int i12 = c14152b == null ? 0 : c14152b.f41841b;
            String str = c14152b == null ? "" : c14152b.f41842c;
            if (i11 == 2) {
                ALog.m14357c("awcn.SessionRequest", null, abstractC3021h.mSeq, "Session", abstractC3021h, "EventType", Integer.valueOf(i11), "Event", c14152b);
                C3026m.this.m14246v(abstractC3021h, i12, str);
                if (C3026m.this.f11005d.m14220b(C3026m.this, abstractC3021h)) {
                    this.f11014a.mo14251a(abstractC3021h, this.f11015b, i11);
                    return;
                } else {
                    this.f11014a.mo14253c(abstractC3021h, this.f11015b, i11, i12);
                    return;
                }
            }
            if (i11 == 256) {
                ALog.m14357c("awcn.SessionRequest", null, abstractC3021h.mSeq, "Session", abstractC3021h, "EventType", Integer.valueOf(i11), "Event", c14152b);
                C3026m.this.m14246v(abstractC3021h, i12, str);
                this.f11014a.mo14253c(abstractC3021h, this.f11015b, i11, i12);
            } else {
                if (i11 != 512) {
                    return;
                }
                ALog.m14357c("awcn.SessionRequest", null, abstractC3021h.mSeq, "Session", abstractC3021h, "EventType", Integer.valueOf(i11), "Event", c14152b);
                C3026m.this.m14246v(abstractC3021h, 0, null);
                this.f11014a.mo14252b(abstractC3021h, this.f11015b);
            }
        }
    }

    /* renamed from: anet.channel.m$b */
    public class b implements InterfaceC14153c {

        /* renamed from: a */
        public final /* synthetic */ AbstractC3021h f11017a;

        public b(AbstractC3021h abstractC3021h) {
            this.f11017a = abstractC3021h;
        }

        @Override // p178e5.InterfaceC14153c
        /* renamed from: a */
        public void mo14170a(AbstractC3021h abstractC3021h, int i11, C14152b c14152b) {
            ALog.m14357c("awcn.SessionRequest", "Receive session event", null, "eventType", Integer.valueOf(i11));
            C3045a c3045a = new C3045a();
            if (i11 == 512) {
                c3045a.f11111a = true;
            }
            if (C3026m.this.f11006e != null) {
                c3045a.f11113c = C3026m.this.f11006e.f10994c;
            }
            AbstractC3052h.m14339a().mo14329j(this.f11017a.getRealHost(), this.f11017a.getConnStrategy(), c3045a);
        }
    }

    /* renamed from: anet.channel.m$c */
    public class c implements ServiceConnection {

        /* renamed from: a */
        public final /* synthetic */ Intent f11019a;

        /* renamed from: b */
        public final /* synthetic */ Context f11020b;

        public c(Intent intent, Context context) {
            this.f11019a = intent;
            this.f11020b = context;
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            ALog.m14357c("awcn.SessionRequest", "onServiceConnected", null, new Object[0]);
            try {
                try {
                    Messenger messenger = new Messenger(iBinder);
                    Message message = new Message();
                    message.getData().putParcelable("intent", this.f11019a);
                    messenger.send(message);
                } catch (Exception e11) {
                    ALog.m14358d("awcn.SessionRequest", "onServiceConnected sendMessage error.", null, e11, new Object[0]);
                }
            } finally {
                this.f11020b.unbindService(this);
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            ALog.m14357c("awcn.SessionRequest", "onServiceDisconnected", null, new Object[0]);
            this.f11020b.unbindService(this);
        }
    }

    /* renamed from: anet.channel.m$d */
    public class d implements f {

        /* renamed from: a */
        public Context f11022a;

        /* renamed from: b */
        public List f11023b;

        /* renamed from: c */
        public C14151a f11024c;

        /* renamed from: d */
        public boolean f11025d = false;

        /* renamed from: anet.channel.m$d$a */
        /* loaded from: classes3.dex */
        public class a implements Runnable {

            /* renamed from: a */
            public final /* synthetic */ AbstractC3021h f11027a;

            public a(AbstractC3021h abstractC3021h) {
                this.f11027a = abstractC3021h;
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    d dVar = d.this;
                    C3026m.this.m14248x(dVar.f11022a, this.f11027a.getConnType().m14201e(), AbstractC21440m.m68851a(C3026m.this.f11004c.seqNum), null, 0L);
                } catch (Exception unused) {
                }
            }
        }

        public d(Context context, List list, C14151a c14151a) {
            this.f11022a = context;
            this.f11023b = list;
            this.f11024c = c14151a;
        }

        @Override // anet.channel.C3026m.f
        /* renamed from: a */
        public void mo14251a(AbstractC3021h abstractC3021h, long j11, int i11) {
            boolean zM14185i = AbstractC3018e.m14185i();
            ALog.m14357c("awcn.SessionRequest", "Connect Disconnect", this.f11024c.m50085h(), "session", abstractC3021h, Constants.KEY_HOST, C3026m.this.m14243s(), "appIsBg", Boolean.valueOf(zM14185i), "isHandleFinish", Boolean.valueOf(this.f11025d));
            C3026m.this.f11005d.m14224f(C3026m.this, abstractC3021h);
            if (this.f11025d) {
                return;
            }
            this.f11025d = true;
            if (abstractC3021h.autoReCreate) {
                if (zM14185i && (C3026m.this.f11006e == null || !C3026m.this.f11006e.f10994c || AbstractC3009b.m14102c())) {
                    ALog.m14359e("awcn.SessionRequest", "[onDisConnect]app background, don't Recreate", this.f11024c.m50085h(), "session", abstractC3021h);
                } else {
                    if (!NetworkStatusHelper.m14288m()) {
                        ALog.m14359e("awcn.SessionRequest", "[onDisConnect]no network, don't Recreate", this.f11024c.m50085h(), "session", abstractC3021h);
                        return;
                    }
                    try {
                        ALog.m14357c("awcn.SessionRequest", "session disconnected, try to recreate session", this.f11024c.m50085h(), new Object[0]);
                        AbstractC20664b.m66112h(new a(abstractC3021h), (long) (Math.random() * ((C3026m.this.f11006e == null || !C3026m.this.f11006e.f10994c) ? 10000 : AbstractC3009b.m14100a())), TimeUnit.MILLISECONDS);
                    } catch (Exception unused) {
                    }
                }
            }
        }

        @Override // anet.channel.C3026m.f
        /* renamed from: b */
        public void mo14252b(AbstractC3021h abstractC3021h, long j11) {
            ALog.m14357c("awcn.SessionRequest", "Connect Success", this.f11024c.m50085h(), "session", abstractC3021h, Constants.KEY_HOST, C3026m.this.m14243s());
            try {
                try {
                    if (C3026m.this.f11010i) {
                        C3026m.this.f11010i = false;
                        abstractC3021h.close(false);
                    } else {
                        C3026m.this.f11005d.m14219a(C3026m.this, abstractC3021h);
                        C3026m.this.m14237m(abstractC3021h);
                        synchronized (C3026m.this.f11011j) {
                            try {
                                for (Map.Entry entry : C3026m.this.f11011j.entrySet()) {
                                    g gVar = (g) entry.getValue();
                                    if (gVar.f11032b.compareAndSet(false, true)) {
                                        AbstractC20664b.m66105a(gVar);
                                        ((InterfaceC3023j) entry.getKey()).mo14217b(abstractC3021h);
                                    }
                                }
                                C3026m.this.f11011j.clear();
                            } finally {
                            }
                        }
                    }
                } catch (Exception e11) {
                    ALog.m14358d("awcn.SessionRequest", "[onSuccess]:", this.f11024c.m50085h(), e11, new Object[0]);
                }
            } finally {
                C3026m.this.m14239o();
            }
        }

        @Override // anet.channel.C3026m.f
        /* renamed from: c */
        public void mo14253c(AbstractC3021h abstractC3021h, long j11, int i11, int i12) throws JSONException {
            if (ALog.m14361g(1)) {
                ALog.m14357c("awcn.SessionRequest", "Connect failed", this.f11024c.m50085h(), "session", abstractC3021h, Constants.KEY_HOST, C3026m.this.m14243s(), "isHandleFinish", Boolean.valueOf(this.f11025d));
            }
            if (C3026m.this.f11010i) {
                C3026m.this.f11010i = false;
                return;
            }
            if (this.f11025d) {
                return;
            }
            this.f11025d = true;
            C3026m.this.f11005d.m14224f(C3026m.this, abstractC3021h);
            if (!abstractC3021h.tryNextWhenFail || !NetworkStatusHelper.m14288m() || this.f11023b.isEmpty()) {
                C3026m.this.m14239o();
                C3026m.this.m14236l(abstractC3021h, i11, i12);
                synchronized (C3026m.this.f11011j) {
                    try {
                        for (Map.Entry entry : C3026m.this.f11011j.entrySet()) {
                            g gVar = (g) entry.getValue();
                            if (gVar.f11032b.compareAndSet(false, true)) {
                                AbstractC20664b.m66105a(gVar);
                                ((InterfaceC3023j) entry.getKey()).mo14216a();
                            }
                        }
                        C3026m.this.f11011j.clear();
                    } finally {
                    }
                }
                return;
            }
            if (ALog.m14361g(1)) {
                ALog.m14357c("awcn.SessionRequest", "use next connInfo to create session", this.f11024c.m50085h(), Constants.KEY_HOST, C3026m.this.m14243s());
            }
            C14151a c14151a = this.f11024c;
            if (c14151a.f41838d == c14151a.f41839e && (i12 == -2003 || i12 == -2410)) {
                ListIterator listIterator = this.f11023b.listIterator();
                while (listIterator.hasNext()) {
                    if (abstractC3021h.getIp().equals(((C14151a) listIterator.next()).f41835a.getIp())) {
                        listIterator.remove();
                    }
                }
            }
            if (AbstractC20367b.m65196d(abstractC3021h.getIp())) {
                ListIterator listIterator2 = this.f11023b.listIterator();
                while (listIterator2.hasNext()) {
                    if (AbstractC20367b.m65196d(((C14151a) listIterator2.next()).f41835a.getIp())) {
                        listIterator2.remove();
                    }
                }
            }
            if (!this.f11023b.isEmpty()) {
                C14151a c14151a2 = (C14151a) this.f11023b.remove(0);
                C3026m c3026m = C3026m.this;
                Context context = this.f11022a;
                c3026m.m14238n(context, c14151a2, c3026m.new d(context, this.f11023b, c14151a2), c14151a2.m50085h());
                return;
            }
            C3026m.this.m14239o();
            C3026m.this.m14236l(abstractC3021h, i11, i12);
            synchronized (C3026m.this.f11011j) {
                try {
                    for (Map.Entry entry2 : C3026m.this.f11011j.entrySet()) {
                        g gVar2 = (g) entry2.getValue();
                        if (gVar2.f11032b.compareAndSet(false, true)) {
                            AbstractC20664b.m66105a(gVar2);
                            ((InterfaceC3023j) entry2.getKey()).mo14216a();
                        }
                    }
                    C3026m.this.f11011j.clear();
                } finally {
                }
            }
        }
    }

    /* renamed from: anet.channel.m$e */
    public class e implements Runnable {

        /* renamed from: a */
        public String f11029a;

        public e(String str) {
            this.f11029a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C3026m.this.f11007f) {
                ALog.m14359e("awcn.SessionRequest", "Connecting timeout!!! reset status!", this.f11029a, new Object[0]);
                SessionConnStat sessionConnStat = C3026m.this.f11012k;
                sessionConnStat.ret = 2;
                sessionConnStat.totalTime = System.currentTimeMillis() - C3026m.this.f11012k.start;
                if (C3026m.this.f11008g != null) {
                    C3026m.this.f11008g.tryNextWhenFail = false;
                    C3026m.this.f11008g.close();
                    C3026m c3026m = C3026m.this;
                    c3026m.f11012k.syncValueFromSession(c3026m.f11008g);
                }
                AbstractC0115a.m388b().mo392c(C3026m.this.f11012k);
                C3026m.this.m14247w(false);
            }
        }
    }

    /* renamed from: anet.channel.m$f */
    public interface f {
        /* renamed from: a */
        void mo14251a(AbstractC3021h abstractC3021h, long j11, int i11);

        /* renamed from: b */
        void mo14252b(AbstractC3021h abstractC3021h, long j11);

        /* renamed from: c */
        void mo14253c(AbstractC3021h abstractC3021h, long j11, int i11, int i12);
    }

    /* renamed from: anet.channel.m$g */
    /* loaded from: classes3.dex */
    public class g implements Runnable {

        /* renamed from: a */
        public InterfaceC3023j f11031a;

        /* renamed from: b */
        public AtomicBoolean f11032b = new AtomicBoolean(false);

        public g(InterfaceC3023j interfaceC3023j) {
            this.f11031a = null;
            this.f11031a = interfaceC3023j;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f11032b.compareAndSet(false, true)) {
                ALog.m14359e("awcn.SessionRequest", "get session timeout", null, new Object[0]);
                synchronized (C3026m.this.f11011j) {
                    C3026m.this.f11011j.remove(this.f11031a);
                }
                this.f11031a.mo14216a();
            }
        }
    }

    public C3026m(String str, SessionCenter sessionCenter) {
        this.f11002a = str;
        String strSubstring = str.substring(str.indexOf("://") + 3);
        this.f11003b = strSubstring;
        this.f11004c = sessionCenter;
        this.f11006e = sessionCenter.attributeManager.m14211b(strSubstring);
        this.f11005d = sessionCenter.sessionPool;
    }

    /* renamed from: j */
    public void m14234j(long j11) {
        ALog.m14357c("awcn.SessionRequest", "[await]", null, "timeoutMs", Long.valueOf(j11));
        if (j11 <= 0) {
            return;
        }
        synchronized (this.f11013l) {
            try {
                long jCurrentTimeMillis = System.currentTimeMillis() + j11;
                while (this.f11007f) {
                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                    if (jCurrentTimeMillis2 >= jCurrentTimeMillis) {
                        break;
                    } else {
                        this.f11013l.wait(jCurrentTimeMillis - jCurrentTimeMillis2);
                    }
                }
                if (this.f11007f) {
                    throw new TimeoutException();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: k */
    public void m14235k(boolean z11) {
        ALog.m14357c("awcn.SessionRequest", "closeSessions", this.f11004c.seqNum, Constants.KEY_HOST, this.f11002a, "autoCreate", Boolean.valueOf(z11));
        if (!z11 && this.f11008g != null) {
            this.f11008g.tryNextWhenFail = false;
            this.f11008g.close(false);
        }
        List<AbstractC3021h> listM14223e = this.f11005d.m14223e(this);
        if (listM14223e != null) {
            for (AbstractC3021h abstractC3021h : listM14223e) {
                if (abstractC3021h != null) {
                    abstractC3021h.close(z11);
                }
            }
        }
    }

    /* renamed from: l */
    public final void m14236l(AbstractC3021h abstractC3021h, int i11, int i12) {
        if (256 != i11 || i12 == -2613 || i12 == -2601) {
            return;
        }
        C19388a c19388a = new C19388a();
        c19388a.f56880e = "networkPrefer";
        c19388a.f56881f = "policy";
        c19388a.f56877b = this.f11002a;
        c19388a.f56878c = String.valueOf(i12);
        c19388a.f56876a = false;
        AbstractC0115a.m388b().mo390a(c19388a);
        SessionConnStat sessionConnStat = this.f11012k;
        sessionConnStat.ret = 0;
        sessionConnStat.appendErrorTrace(i12);
        this.f11012k.errorCode = String.valueOf(i12);
        this.f11012k.totalTime = System.currentTimeMillis() - this.f11012k.start;
        this.f11012k.syncValueFromSession(abstractC3021h);
        AbstractC0115a.m388b().mo392c(this.f11012k);
    }

    /* renamed from: m */
    public final void m14237m(AbstractC3021h abstractC3021h) {
        C19388a c19388a = new C19388a();
        c19388a.f56880e = "networkPrefer";
        c19388a.f56881f = "policy";
        c19388a.f56877b = this.f11002a;
        c19388a.f56876a = true;
        AbstractC0115a.m388b().mo390a(c19388a);
        this.f11012k.syncValueFromSession(abstractC3021h);
        SessionConnStat sessionConnStat = this.f11012k;
        sessionConnStat.ret = 1;
        sessionConnStat.totalTime = System.currentTimeMillis() - this.f11012k.start;
        AbstractC0115a.m388b().mo392c(this.f11012k);
    }

    /* renamed from: n */
    public final void m14238n(Context context, C14151a c14151a, f fVar, String str) throws JSONException {
        ConnType connTypeM50078a = c14151a.m50078a();
        if (context == null || connTypeM50078a.m14204h()) {
            this.f11008g = new C3034c(context, c14151a);
        } else {
            TnetSpdySession tnetSpdySession = new TnetSpdySession(context, c14151a);
            tnetSpdySession.initConfig(this.f11004c.config);
            tnetSpdySession.initSessionInfo(this.f11006e);
            tnetSpdySession.setTnetPublicKey(this.f11004c.attributeManager.m14210a(this.f11003b));
            this.f11008g = tnetSpdySession;
        }
        ALog.m14360f("awcn.SessionRequest", "create connection...", str, "Host", m14243s(), "Type", c14151a.m50078a(), "IP", c14151a.m50082e(), "Port", Integer.valueOf(c14151a.m50083f()), "heartbeat", Integer.valueOf(c14151a.m50080c()), "session", this.f11008g);
        m14245u(this.f11008g, fVar, System.currentTimeMillis(), str);
        this.f11008g.connect();
        SessionConnStat sessionConnStat = this.f11012k;
        sessionConnStat.retryTimes++;
        sessionConnStat.startConnect = System.currentTimeMillis();
        SessionConnStat sessionConnStat2 = this.f11012k;
        if (sessionConnStat2.retryTimes == 0) {
            sessionConnStat2.putExtra("firstIp", c14151a.m50082e());
        }
    }

    /* renamed from: o */
    public final void m14239o() {
        m14247w(false);
        synchronized (this.f11013l) {
            this.f11013l.notifyAll();
        }
    }

    /* renamed from: p */
    public final List m14240p(int i11, String str) {
        List listMo14325f = Collections.EMPTY_LIST;
        try {
            C21434g c21434gM68817g = C21434g.m68817g(m14243s());
            if (c21434gM68817g == null) {
                return listMo14325f;
            }
            listMo14325f = AbstractC3052h.m14339a().mo14325f(c21434gM68817g.m68821d());
            if (!listMo14325f.isEmpty()) {
                boolean zEqualsIgnoreCase = "https".equalsIgnoreCase(c21434gM68817g.m68826j());
                boolean zM68843m = AbstractC21435h.m68843m();
                ListIterator listIterator = listMo14325f.listIterator();
                while (listIterator.hasNext()) {
                    InterfaceC3046b interfaceC3046b = (InterfaceC3046b) listIterator.next();
                    ConnType connTypeM14197l = ConnType.m14197l(interfaceC3046b.getProtocol());
                    if (connTypeM14197l != null) {
                        if (connTypeM14197l.m14207k() == zEqualsIgnoreCase && (i11 == AbstractC14154d.f41845c || connTypeM14197l.m14201e() == i11)) {
                            if (zM68843m && AbstractC20367b.m65196d(interfaceC3046b.getIp())) {
                                listIterator.remove();
                            }
                        }
                        listIterator.remove();
                    }
                }
            }
            if (ALog.m14361g(1)) {
                ALog.m14357c("awcn.SessionRequest", "[getAvailStrategy]", str, "strategies", listMo14325f);
            }
            return listMo14325f;
        } catch (Throwable th2) {
            ALog.m14358d("awcn.SessionRequest", "", str, th2, new Object[0]);
            return listMo14325f;
        }
    }

    /* renamed from: q */
    public final List m14241q(List list, String str) {
        if (list.isEmpty()) {
            return Collections.EMPTY_LIST;
        }
        ArrayList arrayList = new ArrayList();
        int i11 = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            InterfaceC3046b interfaceC3046b = (InterfaceC3046b) list.get(i12);
            int retryTimes = interfaceC3046b.getRetryTimes();
            for (int i13 = 0; i13 <= retryTimes; i13++) {
                i11++;
                C14151a c14151a = new C14151a(m14243s(), str + "_" + i11, interfaceC3046b);
                c14151a.f41838d = i13;
                c14151a.f41839e = retryTimes;
                arrayList.add(c14151a);
            }
        }
        return arrayList;
    }

    /* renamed from: r */
    public int m14242r() {
        AbstractC3021h abstractC3021h = this.f11008g;
        if (abstractC3021h != null) {
            return abstractC3021h.mConnType.m14201e();
        }
        return -1;
    }

    /* renamed from: s */
    public String m14243s() {
        return this.f11002a;
    }

    /* renamed from: t */
    public void m14244t(String str) {
        ALog.m14357c("awcn.SessionRequest", "reCreateSession", str, Constants.KEY_HOST, this.f11002a);
        m14235k(true);
    }

    /* renamed from: u */
    public final void m14245u(AbstractC3021h abstractC3021h, f fVar, long j11, String str) {
        if (fVar == null) {
            return;
        }
        abstractC3021h.registerEventcb(4095, new a(fVar, j11));
        abstractC3021h.registerEventcb(1792, new b(abstractC3021h));
    }

    /* renamed from: v */
    public final void m14246v(AbstractC3021h abstractC3021h, int i11, String str) {
        C3024k c3024k;
        Context contextM14179c = AbstractC3018e.m14179c();
        if (contextM14179c == null || (c3024k = this.f11006e) == null || !c3024k.f10994c) {
            return;
        }
        try {
            Intent intent = new Intent(Constants.ACTION_RECEIVE);
            intent.setPackage(contextM14179c.getPackageName());
            intent.setClassName(contextM14179c, AdapterUtilityImpl.msgService);
            intent.putExtra("command", 103);
            intent.putExtra(Constants.KEY_HOST, abstractC3021h.getHost());
            intent.putExtra(Constants.KEY_CENTER_HOST, true);
            boolean zIsAvailable = abstractC3021h.isAvailable();
            if (!zIsAvailable) {
                intent.putExtra("errorCode", i11);
                intent.putExtra(Constants.KEY_ERROR_DETAIL, str);
            }
            intent.putExtra(Constants.KEY_CONNECT_AVAILABLE, zIsAvailable);
            intent.putExtra(Constants.KEY_TYPE_INAPP, true);
            if (Build.VERSION.SDK_INT >= 26) {
                contextM14179c.bindService(intent, new c(intent, contextM14179c), 1);
            } else {
                contextM14179c.startService(intent);
            }
        } catch (Throwable th2) {
            ALog.m14358d("awcn.SessionRequest", "sendConnectInfoBroadCastToAccs", null, th2, new Object[0]);
        }
    }

    /* renamed from: w */
    public void m14247w(boolean z11) {
        this.f11007f = z11;
        if (z11) {
            return;
        }
        if (this.f11009h != null) {
            this.f11009h.cancel(true);
            this.f11009h = null;
        }
        this.f11008g = null;
    }

    /* renamed from: x */
    public synchronized void m14248x(Context context, int i11, String str, InterfaceC3023j interfaceC3023j, long j11) {
        AbstractC3021h abstractC3021hM14222d = this.f11005d.m14222d(this, i11);
        if (abstractC3021hM14222d != null) {
            ALog.m14357c("awcn.SessionRequest", "Available Session exist!!!", str, new Object[0]);
            if (interfaceC3023j != null) {
                interfaceC3023j.mo14217b(abstractC3021hM14222d);
            }
            return;
        }
        String strM68851a = TextUtils.isEmpty(str) ? AbstractC21440m.m68851a(null) : str;
        ALog.m14357c("awcn.SessionRequest", "SessionRequest start", strM68851a, Constants.KEY_HOST, this.f11002a, "type", Integer.valueOf(i11));
        if (this.f11007f) {
            ALog.m14357c("awcn.SessionRequest", "session connecting", strM68851a, Constants.KEY_HOST, m14243s());
            if (interfaceC3023j != null) {
                if (m14242r() == i11) {
                    g gVar = new g(interfaceC3023j);
                    synchronized (this.f11011j) {
                        this.f11011j.put(interfaceC3023j, gVar);
                    }
                    AbstractC20664b.m66112h(gVar, j11, TimeUnit.MILLISECONDS);
                } else {
                    interfaceC3023j.mo14216a();
                }
            }
            return;
        }
        m14247w(true);
        this.f11009h = AbstractC20664b.m66112h(new e(strM68851a), 45L, TimeUnit.SECONDS);
        SessionConnStat sessionConnStat = new SessionConnStat();
        this.f11012k = sessionConnStat;
        sessionConnStat.start = System.currentTimeMillis();
        if (!NetworkStatusHelper.m14288m()) {
            if (ALog.m14361g(1)) {
                ALog.m14357c("awcn.SessionRequest", "network is not available, can't create session", strM68851a, "isConnected", Boolean.valueOf(NetworkStatusHelper.m14288m()));
            }
            m14239o();
            throw new RuntimeException("no network");
        }
        List listM14240p = m14240p(i11, strM68851a);
        if (listM14240p.isEmpty()) {
            ALog.m14360f("awcn.SessionRequest", "no avalible strategy, can't create session", strM68851a, Constants.KEY_HOST, this.f11002a, "type", Integer.valueOf(i11));
            m14239o();
            throw new NoAvailStrategyException("no avalible strategy");
        }
        List listM14241q = m14241q(listM14240p, strM68851a);
        try {
            C14151a c14151a = (C14151a) listM14241q.remove(0);
            m14238n(context, c14151a, new d(context, listM14241q, c14151a), c14151a.m50085h());
            if (interfaceC3023j != null) {
                g gVar2 = new g(interfaceC3023j);
                synchronized (this.f11011j) {
                    this.f11011j.put(interfaceC3023j, gVar2);
                }
                AbstractC20664b.m66112h(gVar2, j11, TimeUnit.MILLISECONDS);
            }
        } catch (Throwable unused) {
            m14239o();
        }
        return;
    }

    /* renamed from: y */
    public synchronized void m14249y(Context context, int i11, String str, InterfaceC3023j interfaceC3023j, long j11) {
        AbstractC3021h abstractC3021hM14222d = this.f11005d.m14222d(this, i11);
        if (abstractC3021hM14222d != null) {
            ALog.m14357c("awcn.SessionRequest", "Available Session exist!!!", str, new Object[0]);
            interfaceC3023j.mo14217b(abstractC3021hM14222d);
            return;
        }
        String strM68851a = TextUtils.isEmpty(str) ? AbstractC21440m.m68851a(null) : str;
        ALog.m14357c("awcn.SessionRequest", "SessionRequest start", strM68851a, Constants.KEY_HOST, this.f11002a, "type", Integer.valueOf(i11));
        if (this.f11007f) {
            ALog.m14357c("awcn.SessionRequest", "session connecting", strM68851a, Constants.KEY_HOST, m14243s());
            if (m14242r() == i11) {
                g gVar = new g(interfaceC3023j);
                synchronized (this.f11011j) {
                    this.f11011j.put(interfaceC3023j, gVar);
                }
                AbstractC20664b.m66112h(gVar, j11, TimeUnit.MILLISECONDS);
            } else {
                interfaceC3023j.mo14216a();
            }
            return;
        }
        m14247w(true);
        this.f11009h = AbstractC20664b.m66112h(new e(strM68851a), 45L, TimeUnit.SECONDS);
        SessionConnStat sessionConnStat = new SessionConnStat();
        this.f11012k = sessionConnStat;
        sessionConnStat.start = System.currentTimeMillis();
        if (!NetworkStatusHelper.m14288m()) {
            if (ALog.m14361g(1)) {
                ALog.m14357c("awcn.SessionRequest", "network is not available, can't create session", strM68851a, "isConnected", Boolean.valueOf(NetworkStatusHelper.m14288m()));
            }
            m14239o();
            throw new RuntimeException("no network");
        }
        List listM14240p = m14240p(i11, strM68851a);
        if (listM14240p.isEmpty()) {
            ALog.m14360f("awcn.SessionRequest", "no avalible strategy, can't create session", strM68851a, Constants.KEY_HOST, this.f11002a, "type", Integer.valueOf(i11));
            m14239o();
            throw new NoAvailStrategyException("no avalible strategy");
        }
        List listM14241q = m14241q(listM14240p, strM68851a);
        try {
            C14151a c14151a = (C14151a) listM14241q.remove(0);
            m14238n(context, c14151a, new d(context, listM14241q, c14151a), c14151a.m50085h());
            g gVar2 = new g(interfaceC3023j);
            synchronized (this.f11011j) {
                this.f11011j.put(interfaceC3023j, gVar2);
            }
            AbstractC20664b.m66112h(gVar2, j11, TimeUnit.MILLISECONDS);
        } catch (Throwable unused) {
            m14239o();
        }
        return;
    }
}
