package vb0;

import com.alibaba.p065ut.abtest.internal.bucketing.ExperimentGroupDO;
import com.taobao.tao.remotebusiness.p122js.MtopJSBridge;
import java.util.HashMap;
import java.util.HashSet;
import java.util.concurrent.atomic.AtomicBoolean;
import mtopsdk.common.util.TBSdkLog;

/* renamed from: vb0.d */
/* loaded from: classes6.dex */
public class C22481d {

    /* renamed from: c */
    public static volatile AtomicBoolean f66806c = new AtomicBoolean(false);

    /* renamed from: a */
    public InterfaceC22479b f66807a;

    /* renamed from: b */
    public String f66808b = "";

    public C22481d(InterfaceC22479b interfaceC22479b) {
        this.f66807a = interfaceC22479b;
    }

    /* renamed from: a */
    public void m71762a(String str, HashMap map) {
        if (map == null) {
            return;
        }
        String str2 = (String) map.get("data_seq");
        this.f66808b = str2;
        if (this.f66807a == null) {
            TBSdkLog.m61547e("mtopsdk.PrefetchStatistics", str2, "[doPrefetchCommit]register MtopStats error, uploadStats=null");
            return;
        }
        int i11 = "TYPE_HIT".equals(str) ? 1 : "TYPE_MISS".equals(str) ? 2 : "TYPE_EXPIRE".equals(str) ? 3 : "TYPE_CLEAR".equals(str) ? 4 : "TYPE_MERGE".equals(str) ? 5 : 0;
        if (f66806c.compareAndSet(false, true)) {
            m71763b();
        }
        try {
            HashMap map2 = new HashMap();
            map2.put(MtopJSBridge.MtopJSParam.API, map.get("data_api"));
            map2.put("version", map.get("data_version"));
            map2.put(ExperimentGroupDO.COLUMN_KEY, map.get("data_key"));
            HashMap map3 = new HashMap();
            map3.put("time", Double.valueOf(Double.parseDouble((String) map.get("data_cost_time"))));
            map3.put("type", Double.valueOf(i11));
            this.f66807a.mo71756a("mtopsdk", "mtopPrefetch", map2, map3);
        } catch (Throwable th2) {
            TBSdkLog.m61547e("mtopsdk.PrefetchStatistics", this.f66808b, "[doPrefetchCommit] commit mtopStats error ---" + th2.toString());
        }
    }

    /* renamed from: b */
    public final void m71763b() {
        try {
            if (this.f66807a == null) {
                TBSdkLog.m61547e("mtopsdk.PrefetchStatistics", this.f66808b, "[registerPrefetchStats]register MtopStats error, uploadStats=null");
                return;
            }
            HashSet hashSet = new HashSet();
            hashSet.add(MtopJSBridge.MtopJSParam.API);
            hashSet.add("version");
            hashSet.add(ExperimentGroupDO.COLUMN_KEY);
            HashSet hashSet2 = new HashSet();
            hashSet2.add("time");
            hashSet2.add("type");
            InterfaceC22479b interfaceC22479b = this.f66807a;
            if (interfaceC22479b != null) {
                interfaceC22479b.mo71757b("mtopsdk", "mtopPrefetch", hashSet, hashSet2, false);
            }
        } catch (Throwable th2) {
            TBSdkLog.m61547e("mtopsdk.PrefetchStatistics", this.f66808b, "[registerPrefetchStats] register MtopStats error ---" + th2.toString());
        }
    }
}
