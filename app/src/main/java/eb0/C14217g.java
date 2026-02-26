package eb0;

import ab0.C0172a;
import android.text.TextUtils;
import bb0.InterfaceC3342a;
import bb0.InterfaceC3343b;
import com.aliexpress.aer.core.network.shared.util.NetworkRequestError;
import com.taobao.analysis.abtest.ABTestCenter;
import com.taobao.tao.remotebusiness.MtopBusiness;
import com.taobao.tao.remotebusiness.p122js.MtopJSBridge;
import java.util.Map;
import java.util.concurrent.locks.ReentrantLock;
import mtopsdk.common.util.C19214d;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.mtop.common.InterfaceC19218b;
import mtopsdk.mtop.common.MtopCallback$MtopFinishListener;
import mtopsdk.mtop.common.MtopFinishEvent;
import mtopsdk.mtop.domain.MtopResponse;
import mtopsdk.mtop.intf.C19225b;
import mtopsdk.mtop.intf.Mtop;
import mtopsdk.mtop.intf.MtopBuilder;
import mtopsdk.mtop.util.AbstractC19228b;
import mtopsdk.mtop.util.C19231e;
import nb0.C19421d;
import ya0.AbstractC23169a;

/* renamed from: eb0.g */
/* loaded from: classes3.dex */
public class C14217g implements InterfaceC3343b, InterfaceC3342a {
    @Override // bb0.InterfaceC3342a
    /* renamed from: a */
    public String mo15106a(C0172a c0172a) {
        try {
        } catch (Throwable th2) {
            TBSdkLog.m61547e("mtopsdk.PrefetchDuplexFilter", c0172a.f436h, "checking after error " + th2);
        }
        if (m50273c() || c0172a.f432d.useCache) {
            return "CONTINUE";
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (c0172a.f443o.getMtopPrefetch() != null) {
            C19225b mtopPrefetch = c0172a.f443o.getMtopPrefetch();
            if (mtopPrefetch.f56149e.get()) {
                return "CONTINUE";
            }
            if (TBSdkLog.m61552j(TBSdkLog.LogEnable.DebugEnable)) {
                TBSdkLog.m61544b("mtopsdk.PrefetchDuplexFilter", c0172a.f436h + "save prefetch request and get response " + c0172a.f430b.getKey());
            }
            if (c0172a.f431c != null) {
                mtopPrefetch.f56146b = jCurrentTimeMillis;
                c0172a.f429a.f56129b = jCurrentTimeMillis;
                ReentrantLock reentrantLock = mtopPrefetch.f56151g;
                try {
                    reentrantLock.lock();
                    mtopPrefetch.f56149e.compareAndSet(false, true);
                    if (mtopPrefetch.f56150f != null) {
                        mtopPrefetch.f56148d = jCurrentTimeMillis;
                        C19225b.m61631f("TYPE_MERGE", mtopPrefetch, c0172a, null);
                        c0172a.f429a.m61610l().remove(c0172a.f430b.getKey());
                        C0172a c0172a2 = mtopPrefetch.f56150f;
                        c0172a.f433e = c0172a2.f433e;
                        c0172a.f443o = c0172a2.f443o;
                        c0172a.f435g.f56208P0 = true;
                    }
                    reentrantLock.unlock();
                } catch (Throwable th3) {
                    reentrantLock.unlock();
                    throw th3;
                }
            }
        }
        return "CONTINUE";
    }

    @Override // bb0.InterfaceC3343b
    /* renamed from: b */
    public String mo15107b(C0172a c0172a) {
        MtopBuilder mtopBuilder;
        try {
        } catch (Throwable th2) {
            TBSdkLog.m61548f("mtopsdk.PrefetchDuplexFilter", c0172a.f436h, "call prefetch filter before error,apiKey=" + c0172a.f430b.getKey(), th2);
        }
        if (m50273c()) {
            return "CONTINUE";
        }
        if (c0172a.f443o.getMtopPrefetch() != null) {
            c0172a.f429a.m61603b(c0172a.f443o, c0172a.f430b.getKey());
            return "CONTINUE";
        }
        if (!c0172a.f432d.useCache && !m50274d(c0172a.f430b.dataParams) && (mtopBuilder = (MtopBuilder) c0172a.f429a.m61610l().get(c0172a.f430b.getKey())) != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            C19225b.b bVarMo61641a = mtopBuilder.getMtopPrefetch().m61633d().mo61641a(c0172a.f443o, mtopBuilder);
            if (bVarMo61641a == null || !bVarMo61641a.m61639b()) {
                C19225b.m61631f("TYPE_MISS", mtopBuilder.getMtopPrefetch(), c0172a, bVarMo61641a != null ? bVarMo61641a.m61638a() : null);
                if (TBSdkLog.m61552j(TBSdkLog.LogEnable.DebugEnable)) {
                    TBSdkLog.m61544b("mtopsdk.PrefetchDuplexFilter", c0172a.f436h + "not hit, miss not the same request");
                }
                return "CONTINUE";
            }
            try {
                mtopBuilder.getMtopPrefetch().f56151g.lock();
                if (!mtopBuilder.getMtopPrefetch().f56149e.get() && mtopBuilder.getMtopPrefetch().f56150f == null) {
                    mtopBuilder.getMtopPrefetch().f56150f = c0172a;
                    mtopBuilder.getMtopPrefetch().f56151g.unlock();
                    return "STOP";
                }
                mtopBuilder.getMtopPrefetch().f56151g.unlock();
                if (jCurrentTimeMillis - mtopBuilder.getMtopPrefetch().f56146b > mtopBuilder.getMtopPrefetch().m61634e()) {
                    C19225b.m61631f("TYPE_EXPIRE", mtopBuilder.getMtopPrefetch(), c0172a, null);
                    c0172a.f429a.m61610l().remove(c0172a.f430b.getKey());
                    if (TBSdkLog.m61552j(TBSdkLog.LogEnable.DebugEnable)) {
                        TBSdkLog.m61544b("mtopsdk.PrefetchDuplexFilter", c0172a.f436h + "not hit, time expired");
                    }
                    return "CONTINUE";
                }
                C19231e c19231e = c0172a.f435g;
                MtopResponse mtopResponse = mtopBuilder.getMtopContext().f431c;
                mtopResponse.setMtopStat(c19231e);
                AbstractC19228b.m61673h(c19231e);
                c19231e.f56208P0 = true;
                MtopFinishEvent mtopFinishEvent = new MtopFinishEvent(mtopResponse);
                mtopFinishEvent.seqNo = c0172a.f436h;
                c19231e.f56225Z = AbstractC23169a.m73452b(mtopResponse.getHeaderFields(), "x-s-traceid");
                c19231e.f56232c0 = AbstractC23169a.m73452b(mtopResponse.getHeaderFields(), NetworkRequestError.EAGLEEYE_TRACE_ID);
                c19231e.f56258u = mtopResponse.getRetCode();
                c19231e.f56256t = mtopResponse.getResponseCode();
                c19231e.f56264x = mtopResponse.getMappingCode();
                c19231e.m61703s();
                InterfaceC19218b interfaceC19218b = c0172a.f433e;
                boolean z11 = c0172a.f443o instanceof MtopBusiness;
                if (!z11) {
                    AbstractC19228b.m61675j(c19231e);
                }
                if (TBSdkLog.m61552j(TBSdkLog.LogEnable.DebugEnable)) {
                    TBSdkLog.m61544b("mtopsdk.PrefetchDuplexFilter", c0172a.f436h + "hit cache");
                }
                if (interfaceC19218b instanceof MtopCallback$MtopFinishListener) {
                    ((MtopCallback$MtopFinishListener) interfaceC19218b).onFinished(mtopFinishEvent, c0172a.f432d.reqContext);
                }
                if (!z11) {
                    AbstractC19228b.m61674i(c0172a.f435g);
                    c19231e.m61691d();
                }
                mtopBuilder.getMtopPrefetch().f56148d = jCurrentTimeMillis;
                C19225b.m61631f("TYPE_HIT", mtopBuilder.getMtopPrefetch(), c0172a, null);
                c0172a.f429a.m61610l().remove(c0172a.f430b.getKey());
                return "STOP";
            } catch (Throwable th3) {
                mtopBuilder.getMtopPrefetch().f56151g.unlock();
                throw th3;
            }
        }
        return "CONTINUE";
    }

    /* renamed from: c */
    public final boolean m50273c() {
        if (C19214d.m61582a().f56060A && Mtop.f56126j) {
            return (ABTestCenter.isTBSpeedEdition("tsEnable") || ABTestCenter.isTBSpeedEdition("preUland")) ? false : true;
        }
        return true;
    }

    /* renamed from: d */
    public final boolean m50274d(Map map) {
        if (map == null || map.isEmpty() || !C19421d.m62241o().m62274z()) {
            return false;
        }
        return TextUtils.equals((CharSequence) map.get(MtopJSBridge.MtopJSParam.IGNORE_PREFETCH), MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES);
    }

    @Override // bb0.InterfaceC3344c
    public String getName() {
        return "mtopsdk.PrefetchDuplexFilter";
    }
}
