package p514qc;

import android.taobao.windvane.jsbridge.WVApiPlugin;
import android.taobao.windvane.jsbridge.WVPluginManager;
import android.text.TextUtils;
import com.alibaba.p065ut.abtest.UTABMethod;
import com.alibaba.p065ut.abtest.internal.bucketing.model.ExperimentGroup;
import com.alibaba.p065ut.abtest.internal.debug.Debug;
import com.alibaba.p065ut.abtest.internal.debug.DebugDO;
import com.alibaba.p065ut.abtest.internal.debug.DebugWindVanePlugin;
import com.alibaba.p065ut.abtest.pipeline.Response;
import com.p129ut.mini.internal.UTTeamWork;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import mc.C19089b;
import p315j$.util.concurrent.ConcurrentHashMap;
import p551rc.AbstractC20728d;
import p551rc.AbstractC20736l;
import p551rc.C20735k;
import p705wc.C22727d;
import tc.C21838c;
import vc.AbstractC22483a;

/* renamed from: qc.c */
/* loaded from: classes4.dex */
public class C20445c implements InterfaceC20444b {

    /* renamed from: e */
    public static BlockingQueue f60154e = new LinkedBlockingQueue();

    /* renamed from: f */
    public static AtomicBoolean f60155f = new AtomicBoolean(false);

    /* renamed from: a */
    public C20443a f60156a;

    /* renamed from: b */
    public ConcurrentHashMap f60157b = new ConcurrentHashMap();

    /* renamed from: c */
    public ConcurrentHashMap f60158c = new ConcurrentHashMap();

    /* renamed from: d */
    public int f60159d = 5;

    /* renamed from: qc.c$a */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                C20445c.this.m65398g();
            } catch (Exception e11) {
                AbstractC20728d.m66351i("DebugServiceImpl", e11.getMessage(), e11);
            }
            C20445c.f60155f.set(false);
        }
    }

    public C20445c() {
        try {
            WVPluginManager.registerPlugin(DebugWindVanePlugin.API_SERVER_NAME, (Class<? extends WVApiPlugin>) DebugWindVanePlugin.class);
        } catch (Throwable th2) {
            AbstractC20728d.m66351i("DebugServiceImpl", "注册WindVane失败", th2);
        }
    }

    @Override // p514qc.InterfaceC20444b
    /* renamed from: c */
    public void mo65392c(Debug debug) {
        if (debug == null || TextUtils.isEmpty(debug.f16334a) || TextUtils.isEmpty(debug.f16335b)) {
            return;
        }
        C19089b.m61191i().m61200j().mo69027g(1000, null);
        this.f60156a = new C20443a(debug.f16334a);
        AbstractC20728d.m66349g("DebugServiceImpl", "开启实时调试模式。");
        AbstractC20728d.m66349g("DebugServiceImpl", "当前环境：" + C19089b.m61191i().m61197f());
        AbstractC20728d.m66349g("DebugServiceImpl", "数据获取方式：" + C19089b.m61191i().m61194c());
        AbstractC20728d.m66349g("DebugServiceImpl", "数据版本：" + C19089b.m61191i().m61196e().mo52697e());
        AbstractC20728d.m66349g("DebugServiceImpl", "数据签名：" + C19089b.m61191i().m61196e().mo52702j());
        AbstractC20728d.m66349g("DebugServiceImpl", "UTDID：" + C20735k.m66399c().m66402d());
        AbstractC20728d.m66349g("DebugServiceImpl", "UserId：" + C19089b.m61191i().m61204n());
        AbstractC20728d.m66349g("DebugServiceImpl", "UserNick：" + C19089b.m61191i().m61205o());
        if (C19089b.m61191i().m61194c() == UTABMethod.Pull) {
            C19089b.m61191i().m61196e().mo52695c(true);
        } else {
            C19089b.m61191i().m61202l().mo72341e();
            C19089b.m61191i().m61202l().mo72337a(new C22727d.a().m72343a());
        }
        HashMap map = new HashMap();
        map.put("debug_api_url", "http://usertrack.alibaba-inc.com");
        map.put(DebugDO.COLUMN_DEBUG_KEY, debug.f16334a);
        map.put("debug_sampling_option", debug.f16335b);
        UTTeamWork.getInstance().turnOnRealTimeDebug(map);
    }

    @Override // p514qc.InterfaceC20444b
    /* renamed from: d */
    public void mo65393d(int i11, String str, String str2, String str3, String str4) {
        if (this.f60156a == null) {
            return;
        }
        try {
            C20446d c20446d = new C20446d();
            c20446d.m65406g(System.currentTimeMillis());
            c20446d.m65405f(str);
            c20446d.m65407h(str2);
            c20446d.m65404e("[" + i11 + "]" + str4);
            f60154e.offer(c20446d);
            if (f60155f.compareAndSet(false, true)) {
                AbstractC20736l.m66403a(new a());
            }
        } catch (Throwable th2) {
            AbstractC20728d.m66351i("DebugServiceImpl", th2.getMessage(), th2);
        }
    }

    @Override // p514qc.InterfaceC20444b
    /* renamed from: e */
    public boolean mo65394e(ExperimentGroup experimentGroup) {
        return this.f60157b.containsKey(Long.valueOf(experimentGroup.getId()));
    }

    @Override // p514qc.InterfaceC20444b
    /* renamed from: f */
    public Long mo65395f(long j11) {
        return (Long) this.f60158c.get(Long.valueOf(j11));
    }

    /* renamed from: g */
    public final synchronized void m65398g() {
        try {
            ArrayList arrayList = new ArrayList();
            boolean z11 = true;
            while (z11) {
                C20446d c20446d = (C20446d) f60154e.poll(2L, TimeUnit.SECONDS);
                if (c20446d != null) {
                    arrayList.add(c20446d);
                    if (arrayList.size() > this.f60159d) {
                        m65399h(arrayList);
                        arrayList.clear();
                    }
                } else {
                    z11 = false;
                }
            }
            if (arrayList.size() > 0) {
                m65399h(arrayList);
            }
        } catch (InterruptedException unused) {
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: h */
    public final void m65399h(List list) {
        C20443a c20443a = this.f60156a;
        C21838c c21838cM71765b = AbstractC22483a.m71765b(list, c20443a == null ? "" : c20443a.m65391a());
        Response responseMo69776a = C19089b.m61191i().m61201k().mo69776a(c21838cM71765b);
        if (responseMo69776a == null) {
            AbstractC20728d.m66355m("DebugServiceImpl", "Response is null, request=" + c21838cM71765b);
            return;
        }
        if (responseMo69776a.isSuccess()) {
            return;
        }
        AbstractC20728d.m66355m("DebugServiceImpl", "Response is failure, code=" + responseMo69776a.getCode() + ", message=" + responseMo69776a.getMessage() + ", httpCode=" + responseMo69776a.getHttpResponseCode() + ", request=" + c21838cM71765b);
    }
}
