package anet.channel.detect;

import android.text.TextUtils;
import android.util.Pair;
import anet.channel.AbstractC3009b;
import anet.channel.AbstractC3018e;
import anet.channel.statist.RequestStatistic;
import anet.channel.status.NetworkStatusHelper;
import anet.channel.strategy.AbstractC3052h;
import anet.channel.strategy.InterfaceC3046b;
import anet.channel.util.ALog;
import com.taobao.accs.common.Constants;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import org.android.netutil.NetUtils;
import org.android.netutil.PingEntry;
import org.android.netutil.PingResponse;
import org.android.netutil.PingTask;
import org.android.spdy.SpdyAgent;
import org.android.spdy.SpdyErrorException;
import org.android.spdy.SpdySessionKind;
import org.android.spdy.SpdyVersion;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p544r5.AbstractC20664b;

/* loaded from: classes.dex */
public class ExceptionDetector {

    /* renamed from: a */
    public long f10930a;

    /* renamed from: b */
    public String f10931b;

    /* renamed from: c */
    public String f10932c;

    /* renamed from: d */
    public String f10933d;

    /* renamed from: e */
    public LimitedQueue f10934e = new LimitedQueue(10);

    public class LimitedQueue<E> extends LinkedList<E> {
        private int limit;

        public LimitedQueue(int i11) {
            this.limit = i11;
        }

        @Override // java.util.LinkedList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List, java.util.Deque, java.util.Queue
        public boolean add(E e11) {
            boolean zAdd = super.add(e11);
            while (zAdd && size() > this.limit) {
                super.remove();
            }
            return zAdd;
        }
    }

    /* renamed from: anet.channel.detect.ExceptionDetector$a */
    public class C3012a implements NetworkStatusHelper.InterfaceC3036b {

        /* renamed from: anet.channel.detect.ExceptionDetector$a$a */
        /* loaded from: classes3.dex */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                ExceptionDetector.this.f10934e.clear();
                ExceptionDetector.this.f10930a = 0L;
            }
        }

        public C3012a() {
        }

        @Override // anet.channel.status.NetworkStatusHelper.InterfaceC3036b
        /* renamed from: d */
        public void mo14090d(NetworkStatusHelper.NetworkStatus networkStatus) {
            AbstractC20664b.m66108d(new a());
        }
    }

    /* renamed from: anet.channel.detect.ExceptionDetector$b */
    /* loaded from: classes3.dex */
    public class RunnableC3013b implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ RequestStatistic f10937a;

        public RunnableC3013b(RequestStatistic requestStatistic) {
            this.f10937a = requestStatistic;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                RequestStatistic requestStatistic = this.f10937a;
                if (requestStatistic == null) {
                    return;
                }
                if (!TextUtils.isEmpty(requestStatistic.f11063ip) && this.f10937a.ret == 0) {
                    if ("guide-acs.m.taobao.com".equalsIgnoreCase(this.f10937a.host)) {
                        ExceptionDetector.this.f10931b = this.f10937a.f11063ip;
                    } else if ("msgacs.m.taobao.com".equalsIgnoreCase(this.f10937a.host)) {
                        ExceptionDetector.this.f10932c = this.f10937a.f11063ip;
                    } else if ("gw.alicdn.com".equalsIgnoreCase(this.f10937a.host)) {
                        ExceptionDetector.this.f10933d = this.f10937a.f11063ip;
                    }
                }
                if (!TextUtils.isEmpty(this.f10937a.url)) {
                    ExceptionDetector.this.f10934e.add(Pair.create(this.f10937a.url, Integer.valueOf(this.f10937a.statusCode)));
                }
                if (ExceptionDetector.this.m14157m()) {
                    ExceptionDetector.this.m14154j();
                }
            } catch (Throwable th2) {
                ALog.m14358d("anet.ExceptionDetector", "network detect fail.", null, th2, new Object[0]);
            }
        }
    }

    /* renamed from: anet.channel.detect.ExceptionDetector$c */
    /* loaded from: classes3.dex */
    public class C3014c {

        /* renamed from: a */
        public String f10939a;

        /* renamed from: b */
        public String f10940b;

        /* renamed from: c */
        public String f10941c;

        /* renamed from: d */
        public Future f10942d;

        /* renamed from: e */
        public Future f10943e;

        /* renamed from: f */
        public Future f10944f;

        public C3014c() {
        }

        public /* synthetic */ C3014c(ExceptionDetector exceptionDetector, C3012a c3012a) {
            this();
        }
    }

    /* renamed from: h */
    public final C3014c m14152h(String str, String str2) {
        C3014c c3014c = new C3014c(this, null);
        c3014c.f10939a = str;
        try {
            c3014c.f10940b = InetAddress.getByName(str).getHostAddress();
        } catch (UnknownHostException unused) {
        }
        if (TextUtils.isEmpty(str2)) {
            List listMo14325f = AbstractC3052h.m14339a().mo14325f(str);
            if (listMo14325f != null && !listMo14325f.isEmpty()) {
                c3014c.f10941c = ((InterfaceC3046b) listMo14325f.get(0)).getIp();
            }
        } else {
            c3014c.f10941c = str2;
        }
        String str3 = !TextUtils.isEmpty(c3014c.f10941c) ? c3014c.f10941c : c3014c.f10940b;
        if (!TextUtils.isEmpty(str3)) {
            c3014c.f10942d = new PingTask(str3, 1000, 3, 0, 0).launch();
            c3014c.f10943e = new PingTask(str3, 1000, 3, 1172, 0).launch();
            c3014c.f10944f = new PingTask(str3, 1000, 3, 1432, 0).launch();
        }
        return c3014c;
    }

    /* renamed from: i */
    public void m14153i(RequestStatistic requestStatistic) {
        if (AbstractC3009b.m14110k()) {
            AbstractC20664b.m66108d(new RunnableC3013b(requestStatistic));
        } else {
            ALog.m14359e("anet.ExceptionDetector", "network detect closed.", null, new Object[0]);
        }
    }

    /* renamed from: j */
    public final void m14154j() throws JSONException, SpdyErrorException, UnsatisfiedLinkError {
        ALog.m14359e("anet.ExceptionDetector", "network detect start.", null, new Object[0]);
        SpdyAgent.getInstance(AbstractC3018e.m14179c(), SpdyVersion.SPDY3, SpdySessionKind.NONE_SESSION);
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        NetworkStatusHelper.NetworkStatus networkStatusM14283h = NetworkStatusHelper.m14283h();
        jSONObject2.put("status", networkStatusM14283h.getType());
        jSONObject2.put("subType", NetworkStatusHelper.m14279d());
        if (networkStatusM14283h != NetworkStatusHelper.NetworkStatus.NO) {
            if (networkStatusM14283h.isMobile()) {
                jSONObject2.put("apn", NetworkStatusHelper.m14277b());
                jSONObject2.put("carrier", NetworkStatusHelper.m14278c());
            } else {
                jSONObject2.put("bssid", NetworkStatusHelper.m14285j());
                jSONObject2.put("ssid", NetworkStatusHelper.m14287l());
            }
            jSONObject2.put("proxy", NetworkStatusHelper.m14280e());
        }
        jSONObject.put("NetworkInfo", jSONObject2);
        String defaultGateway = networkStatusM14283h.isWifi() ? NetUtils.getDefaultGateway("114.114.114.114") : NetUtils.getPreferNextHop("114.114.114.114", 2);
        Future<PingResponse> futureLaunch = !TextUtils.isEmpty(defaultGateway) ? new PingTask(defaultGateway, 1000, 3, 0, 0).launch() : null;
        C3014c c3014cM14152h = m14152h("guide-acs.m.taobao.com", this.f10931b);
        C3014c c3014cM14152h2 = m14152h("gw.alicdn.com", this.f10933d);
        C3014c c3014cM14152h3 = m14152h("msgacs.m.taobao.com", this.f10932c);
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("nextHop", defaultGateway);
        jSONObject3.put("ping", m14155k(futureLaunch));
        jSONObject.put("LocalDetect", jSONObject3);
        JSONArray jSONArray = new JSONArray();
        jSONArray.put(m14156l(c3014cM14152h));
        jSONArray.put(m14156l(c3014cM14152h2));
        jSONArray.put(m14156l(c3014cM14152h3));
        jSONObject.put("InternetDetect", jSONArray);
        JSONObject jSONObject4 = new JSONObject();
        Iterator<E> it = this.f10934e.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            jSONObject4.put((String) pair.first, pair.second);
        }
        jSONObject.put("BizDetect", jSONObject4);
        this.f10934e.clear();
        ALog.m14359e("anet.ExceptionDetector", "network detect result: " + jSONObject.toString(), null, new Object[0]);
    }

    /* renamed from: k */
    public final JSONObject m14155k(Future future) throws JSONException {
        PingResponse pingResponse;
        JSONObject jSONObject = new JSONObject();
        if (future != null) {
            try {
                pingResponse = (PingResponse) future.get();
            } catch (Exception unused) {
                pingResponse = null;
            }
            if (pingResponse != null) {
                jSONObject.put("errCode", pingResponse.getErrcode());
                JSONArray jSONArray = new JSONArray();
                for (PingEntry pingEntry : pingResponse.getResults()) {
                    jSONArray.put("seq=" + pingEntry.seq + ",hop=" + pingEntry.hop + ",rtt=" + pingEntry.rtt);
                }
                jSONObject.put("response", jSONArray);
                return jSONObject;
            }
        }
        return jSONObject;
    }

    /* renamed from: l */
    public final JSONObject m14156l(C3014c c3014c) throws ExecutionException, JSONException, InterruptedException {
        JSONObject jSONObject = new JSONObject();
        if (c3014c != null && c3014c.f10942d != null) {
            jSONObject.put(Constants.KEY_HOST, c3014c.f10939a);
            jSONObject.put("currentIp", c3014c.f10941c);
            jSONObject.put("localIp", c3014c.f10940b);
            jSONObject.put("ping", m14155k(c3014c.f10942d));
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("1200", m14155k(c3014c.f10943e));
            jSONObject2.put("1460", m14155k(c3014c.f10944f));
            jSONObject.put("MTU", jSONObject2);
            if ("guide-acs.m.taobao.com".equals(c3014c.f10939a)) {
                ArrayList arrayListM14159o = m14159o(!TextUtils.isEmpty(c3014c.f10941c) ? c3014c.f10941c : c3014c.f10940b, 5);
                JSONObject jSONObject3 = new JSONObject();
                int i11 = 0;
                while (i11 < arrayListM14159o.size()) {
                    int i12 = i11 + 1;
                    jSONObject3.put(String.valueOf(i12), arrayListM14159o.get(i11));
                    i11 = i12;
                }
                jSONObject.put("traceRoute", jSONObject3);
            }
        }
        return jSONObject;
    }

    /* renamed from: m */
    public final boolean m14157m() {
        if (this.f10934e.size() != 10) {
            return false;
        }
        if (NetworkStatusHelper.m14283h() == NetworkStatusHelper.NetworkStatus.NO) {
            ALog.m14359e("anet.ExceptionDetector", "no network", null, new Object[0]);
            return false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis < this.f10930a) {
            return false;
        }
        Iterator<E> it = this.f10934e.iterator();
        int i11 = 0;
        while (it.hasNext()) {
            int iIntValue = ((Integer) ((Pair) it.next()).second).intValue();
            if (iIntValue == -202 || iIntValue == -400 || iIntValue == -401 || iIntValue == -405 || iIntValue == -406) {
                i11++;
            }
        }
        boolean z11 = i11 * 2 > 10;
        if (z11) {
            this.f10930a = jCurrentTimeMillis + 1800000;
        }
        return z11;
    }

    /* renamed from: n */
    public void m14158n() {
        NetworkStatusHelper.m14276a(new C3012a());
    }

    /* renamed from: o */
    public final ArrayList m14159o(String str, int i11) throws ExecutionException, InterruptedException {
        PingResponse pingResponse;
        ArrayList arrayList = new ArrayList();
        if (!TextUtils.isEmpty(str)) {
            int i12 = 0;
            while (i12 < i11) {
                int i13 = i12 + 1;
                String str2 = str;
                try {
                    pingResponse = new PingTask(str2, 0, 1, 0, i13).launch().get();
                } catch (Exception unused) {
                    pingResponse = null;
                }
                StringBuilder sb2 = new StringBuilder();
                if (pingResponse != null) {
                    String lastHopIPStr = pingResponse.getLastHopIPStr();
                    double d11 = pingResponse.getResults()[0].rtt;
                    int errcode = pingResponse.getErrcode();
                    if (TextUtils.isEmpty(lastHopIPStr)) {
                        lastHopIPStr = "*";
                    }
                    sb2.append("hop=");
                    sb2.append(lastHopIPStr);
                    sb2.append(",rtt=");
                    sb2.append(d11);
                    sb2.append(",errCode=");
                    sb2.append(errcode);
                }
                arrayList.add(sb2.toString());
                str = str2;
                i12 = i13;
            }
        }
        return arrayList;
    }
}
