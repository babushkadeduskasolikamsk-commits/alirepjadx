package p010a6;

import android.os.RemoteException;
import anet.channel.AbstractC3018e;
import anet.channel.detect.AbstractC3017c;
import anet.channel.statist.RequestMonitor;
import anet.channel.statist.RequestStatistic;
import anet.channel.status.NetworkStatusHelper;
import anet.channel.util.ALog;
import anetwork.channel.aidl.DefaultFinishEvent;
import anetwork.channel.aidl.DefaultProgressEvent;
import anetwork.channel.aidl.InterfaceC3069e;
import anetwork.channel.aidl.ParcelableHeader;
import anetwork.channel.stat.AbstractC3076b;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONObject;
import p009a5.AbstractC0115a;
import p033b5.C3288a;
import p052c6.InterfaceC3614a;
import p240g5.AbstractC14749a;
import p240g5.C14751c;
import p508q5.AbstractC20367b;
import p668v5.BinderC22399f;
import p733x5.AbstractC22916b;

/* renamed from: a6.c */
/* loaded from: classes3.dex */
public class C0122c implements InterfaceC3614a {

    /* renamed from: a */
    public InterfaceC3069e f235a;

    /* renamed from: b */
    public String f236b;

    /* renamed from: c */
    public BinderC22399f f237c = null;

    /* renamed from: d */
    public boolean f238d;

    /* renamed from: e */
    public C0123d f239e;

    /* renamed from: a6.c$a */
    public class a implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC3069e f240a;

        /* renamed from: b */
        public final /* synthetic */ int f241b;

        /* renamed from: c */
        public final /* synthetic */ Map f242c;

        public a(InterfaceC3069e interfaceC3069e, int i11, Map map) {
            this.f240a = interfaceC3069e;
            this.f241b = i11;
            this.f242c = map;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f240a.mo14425v0(this.f241b, new ParcelableHeader(this.f241b, this.f242c));
            } catch (RemoteException unused) {
            }
        }
    }

    /* renamed from: a6.c$b */
    public class b implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ int f244a;

        /* renamed from: b */
        public final /* synthetic */ C3288a f245b;

        /* renamed from: c */
        public final /* synthetic */ int f246c;

        /* renamed from: d */
        public final /* synthetic */ InterfaceC3069e f247d;

        public b(int i11, C3288a c3288a, int i12, InterfaceC3069e interfaceC3069e) {
            this.f244a = i11;
            this.f245b = c3288a;
            this.f246c = i12;
            this.f247d = interfaceC3069e;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (!C0122c.this.f238d) {
                    this.f247d.mo14424X0(new DefaultProgressEvent(this.f244a, this.f245b.m14935e(), this.f246c, this.f245b.m14934c()));
                    return;
                }
                try {
                    if (C0122c.this.f237c != null) {
                        C0122c.this.f237c.m71392D2(this.f245b);
                        return;
                    }
                    C0122c.this.f237c = new BinderC22399f();
                    C0122c.this.f237c.m71390B2(C0122c.this.f239e, this.f246c);
                    C0122c.this.f237c.m71392D2(this.f245b);
                    this.f247d.mo14421B(C0122c.this.f237c);
                } catch (Exception unused) {
                    if (C0122c.this.f237c != null) {
                        C0122c.this.f237c.close();
                    }
                }
            } catch (RemoteException unused2) {
            }
        }
    }

    /* renamed from: a6.c$c */
    public class c implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ DefaultFinishEvent f249a;

        /* renamed from: b */
        public final /* synthetic */ InterfaceC3069e f250b;

        public c(DefaultFinishEvent defaultFinishEvent, InterfaceC3069e interfaceC3069e) {
            this.f249a = defaultFinishEvent;
            this.f250b = interfaceC3069e;
        }

        @Override // java.lang.Runnable
        public void run() {
            DefaultFinishEvent defaultFinishEvent = this.f249a;
            String strOptString = null;
            if (defaultFinishEvent != null) {
                defaultFinishEvent.m14375c(null);
            }
            try {
                long jCurrentTimeMillis = System.currentTimeMillis();
                RequestStatistic requestStatistic = this.f249a.f11178e;
                if (requestStatistic != null) {
                    requestStatistic.rspCbStart = jCurrentTimeMillis;
                    requestStatistic.lastProcessTime = jCurrentTimeMillis - requestStatistic.rspEnd;
                    requestStatistic.oneWayTime = requestStatistic.retryCostTime + (jCurrentTimeMillis - requestStatistic.start);
                    this.f249a.mo14376i().filledBy(requestStatistic);
                }
                this.f250b.mo14422F(this.f249a);
                if (requestStatistic != null) {
                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                    requestStatistic.rspCbEnd = jCurrentTimeMillis2;
                    requestStatistic.callbackTime = jCurrentTimeMillis2 - jCurrentTimeMillis;
                    AbstractC14749a.m51904a().mo51907b(requestStatistic.traceId, requestStatistic);
                }
                if (C0122c.this.f237c != null) {
                    C0122c.this.f237c.m71393E2();
                }
                if (requestStatistic != null) {
                    ALog.m14359e("anet.Repeater", "[traceId:" + requestStatistic.traceId + "]end, " + requestStatistic.toString(), C0122c.this.f236b, new Object[0]);
                    CopyOnWriteArrayList copyOnWriteArrayListM14178b = AbstractC3018e.m14178b();
                    if (copyOnWriteArrayListM14178b != null) {
                        int size = copyOnWriteArrayListM14178b.size();
                        for (int i11 = 0; i11 < size - 1; i11 += 2) {
                            requestStatistic.putExtra((String) copyOnWriteArrayListM14178b.get(i11), copyOnWriteArrayListM14178b.get(i11 + 1));
                        }
                    }
                    if (AbstractC3018e.m14185i()) {
                        requestStatistic.putExtra("restrictBg", Integer.valueOf(NetworkStatusHelper.m14281f()));
                    }
                    C14751c c14751cMo51906a = AbstractC14749a.m51904a().mo51906a();
                    if (c14751cMo51906a != null) {
                        ALog.m14360f("anet.Repeater", c14751cMo51906a.toString(), C0122c.this.f236b, new Object[0]);
                        long j11 = requestStatistic.start;
                        long j12 = c14751cMo51906a.f43636c;
                        requestStatistic.sinceInitTime = j11 - j12;
                        int i12 = c14751cMo51906a.f43634a;
                        requestStatistic.startType = i12;
                        if (i12 != 1) {
                            requestStatistic.sinceLastLaunchTime = j12 - c14751cMo51906a.f43637d;
                        }
                        requestStatistic.deviceLevel = c14751cMo51906a.f43638e;
                        requestStatistic.isFromExternal = c14751cMo51906a.f43635b ? 1 : 0;
                        requestStatistic.speedBucket = c14751cMo51906a.f43639f;
                        requestStatistic.abTestBucket = c14751cMo51906a.f43640g;
                    }
                    requestStatistic.serializeTransferTime = requestStatistic.reqServiceTransmissionEnd - requestStatistic.netReqStart;
                    requestStatistic.userInfo = C0122c.this.f239e.m408e("RequestUserInfo");
                    AbstractC0115a.m388b().mo392c(requestStatistic);
                    if (AbstractC22916b.m72615n(requestStatistic)) {
                        AbstractC0115a.m388b().mo392c(new RequestMonitor(requestStatistic));
                    }
                    try {
                        String str = requestStatistic.f11063ip;
                        JSONObject jSONObject = requestStatistic.extra;
                        if (jSONObject != null) {
                            strOptString = jSONObject.optString("firstIp");
                        }
                        if (AbstractC20367b.m65196d(str) || AbstractC20367b.m65196d(strOptString)) {
                            AbstractC0115a.m388b().mo392c(new RequestMonitor(requestStatistic));
                        }
                    } catch (Exception unused) {
                    }
                    AbstractC3076b.m14439a().mo14438a(C0122c.this.f239e.m409f(), this.f249a.mo14376i());
                    AbstractC3017c.m14175a(requestStatistic);
                }
            } catch (Throwable unused2) {
            }
        }
    }

    public C0122c(InterfaceC3069e interfaceC3069e, C0123d c0123d) {
        this.f238d = false;
        this.f235a = interfaceC3069e;
        this.f239e = c0123d;
        if (interfaceC3069e != null) {
            try {
                if ((interfaceC3069e.mo14423X() & 8) != 0) {
                    this.f238d = true;
                }
            } catch (RemoteException unused) {
            }
        }
    }

    /* renamed from: f */
    public final void m402f(Runnable runnable) {
        if (this.f239e.m416m()) {
            runnable.run();
        } else {
            String str = this.f236b;
            AbstractC0121b.m396b(str != null ? str.hashCode() : hashCode(), runnable);
        }
    }

    /* renamed from: g */
    public void m403g(String str) {
        this.f236b = str;
    }

    @Override // p052c6.InterfaceC3614a
    public void onDataReceiveSize(int i11, int i12, C3288a c3288a) {
        InterfaceC3069e interfaceC3069e = this.f235a;
        if (interfaceC3069e != null) {
            m402f(new b(i11, c3288a, i12, interfaceC3069e));
        }
    }

    @Override // p052c6.InterfaceC3614a
    public void onFinish(DefaultFinishEvent defaultFinishEvent) {
        if (ALog.m14361g(2)) {
            ALog.m14360f("anet.Repeater", "[onFinish] ", this.f236b, new Object[0]);
        }
        InterfaceC3069e interfaceC3069e = this.f235a;
        if (interfaceC3069e != null) {
            c cVar = new c(defaultFinishEvent, interfaceC3069e);
            RequestStatistic requestStatistic = defaultFinishEvent.f11178e;
            if (requestStatistic != null) {
                requestStatistic.rspCbDispatch = System.currentTimeMillis();
            }
            m402f(cVar);
        }
        this.f235a = null;
    }

    @Override // p052c6.InterfaceC3614a
    public void onResponseCode(int i11, Map map) {
        if (ALog.m14361g(2)) {
            ALog.m14360f("anet.Repeater", "[onResponseCode]", this.f236b, new Object[0]);
        }
        InterfaceC3069e interfaceC3069e = this.f235a;
        if (interfaceC3069e != null) {
            m402f(new a(interfaceC3069e, i11, map));
        }
    }
}
