package mtopsdk.mtop.intf;

import ab0.C0172a;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantLock;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.mtop.domain.MtopRequest;
import mtopsdk.mtop.util.AbstractC19230d;
import org.json.JSONObject;
import vb0.C22481d;
import ya0.AbstractC23171c;

/* renamed from: mtopsdk.mtop.intf.b */
/* loaded from: classes6.dex */
public class C19225b {

    /* renamed from: c */
    public long f56147c;

    /* renamed from: j */
    public C22481d f56154j;

    /* renamed from: a */
    public long f56145a = 5000;

    /* renamed from: b */
    public volatile long f56146b = 0;

    /* renamed from: d */
    public long f56148d = 0;

    /* renamed from: e */
    public AtomicBoolean f56149e = new AtomicBoolean(false);

    /* renamed from: f */
    public C0172a f56150f = null;

    /* renamed from: g */
    public ReentrantLock f56151g = new ReentrantLock();

    /* renamed from: h */
    public List f56152h = new ArrayList();

    /* renamed from: i */
    public e f56153i = null;

    /* renamed from: mtopsdk.mtop.intf.b$a */
    public static class a implements Runnable {

        /* renamed from: b */
        public final /* synthetic */ String f56156b;

        /* renamed from: c */
        public final /* synthetic */ HashMap f56157c;

        public a(String str, HashMap map) {
            this.f56156b = str;
            this.f56157c = map;
        }

        @Override // java.lang.Runnable
        public void run() {
            C19225b.this.m61632c();
            throw null;
        }
    }

    /* renamed from: mtopsdk.mtop.intf.b$b */
    public static class b {

        /* renamed from: a */
        public boolean f56158a = false;

        /* renamed from: b */
        public HashMap f56159b = new HashMap();

        /* renamed from: a */
        public HashMap m61638a() {
            return this.f56159b;
        }

        /* renamed from: b */
        public boolean m61639b() {
            return this.f56158a;
        }

        /* renamed from: c */
        public void m61640c(boolean z11) {
            this.f56158a = z11;
        }
    }

    /* renamed from: mtopsdk.mtop.intf.b$c */
    public static class c implements e {
        @Override // mtopsdk.mtop.intf.C19225b.e
        /* renamed from: a */
        public b mo61641a(MtopBuilder mtopBuilder, MtopBuilder mtopBuilder2) {
            b bVar = new b();
            bVar.m61640c(m61643c(mtopBuilder.getMtopContext().f430b, mtopBuilder2.getMtopContext().f430b, mtopBuilder2.getMtopPrefetch().f56152h));
            return bVar;
        }

        /* renamed from: b */
        public final boolean m61642b(String str, String str2, List list) {
            if (!AbstractC23171c.m73456c(str) && !AbstractC23171c.m73456c(str2)) {
                if (str.equals(str2)) {
                    return true;
                }
                try {
                    JSONObject jSONObject = new JSONObject(str);
                    JSONObject jSONObject2 = new JSONObject(str2);
                    HashMap map = new HashMap();
                    HashMap map2 = new HashMap();
                    Iterator<String> itKeys = jSONObject.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        if (AbstractC23171c.m73458e(next) && (list == null || !list.contains(next))) {
                            map.put(next, jSONObject.getString(next));
                        }
                    }
                    Iterator<String> itKeys2 = jSONObject2.keys();
                    while (itKeys2.hasNext()) {
                        String next2 = itKeys2.next();
                        if (AbstractC23171c.m73458e(next2) && (list == null || !list.contains(next2))) {
                            map2.put(next2, jSONObject2.getString(next2));
                        }
                    }
                    if (map.size() != map2.size()) {
                        return false;
                    }
                    for (String str3 : map.keySet()) {
                        if (AbstractC23171c.m73458e(str3) && !m61642b((String) map.get(str3), (String) map2.get(str3), list)) {
                            return false;
                        }
                    }
                    return true;
                } catch (Throwable unused) {
                }
            }
            return false;
        }

        /* renamed from: c */
        public final boolean m61643c(MtopRequest mtopRequest, MtopRequest mtopRequest2, List list) {
            if (!AbstractC23171c.m73456c(mtopRequest.getKey()) && mtopRequest.getKey().equals(mtopRequest2.getKey()) && mtopRequest.isNeedEcode() == mtopRequest2.isNeedEcode() && mtopRequest.isNeedSession() == mtopRequest2.isNeedSession()) {
                return m61642b(mtopRequest.getData(), mtopRequest2.getData(), list);
            }
            return false;
        }
    }

    /* renamed from: mtopsdk.mtop.intf.b$d */
    public interface d {
    }

    /* renamed from: mtopsdk.mtop.intf.b$e */
    public interface e {
        /* renamed from: a */
        b mo61641a(MtopBuilder mtopBuilder, MtopBuilder mtopBuilder2);
    }

    public C19225b(C22481d c22481d) {
        this.f56147c = 0L;
        this.f56154j = c22481d;
        this.f56147c = System.currentTimeMillis();
    }

    /* renamed from: a */
    public static HashMap m61629a(String str, C0172a c0172a, C19225b c19225b, HashMap map) {
        if (c19225b == null || c0172a == null) {
            return null;
        }
        HashMap map2 = new HashMap();
        map2.put("data_seq", c0172a.f436h);
        map2.put("data_key", c0172a.f430b.getKey());
        map2.put("data_api", c0172a.f430b.getApiName());
        map2.put("data_version", c0172a.f430b.getVersion());
        long j11 = c19225b.f56148d;
        map2.put("data_cost_time", String.valueOf(j11 != 0 ? j11 - c19225b.f56146b : -1L));
        if ("TYPE_MISS".equals(str)) {
            map2.put("data_req_param", c0172a.f430b.getData());
        }
        if (map != null) {
            map2.putAll(map);
        }
        return map2;
    }

    /* renamed from: b */
    public static void m61630b(Mtop mtop) {
        if (mtop == null || mtop.m61610l().isEmpty() || 15000 >= System.currentTimeMillis() - mtop.f56129b) {
            return;
        }
        synchronized (C19225b.class) {
            try {
            } finally {
            }
            if (!mtop.m61610l().isEmpty()) {
                Iterator it = mtop.m61610l().keySet().iterator();
                while (it.hasNext()) {
                    MtopBuilder mtopBuilder = (MtopBuilder) mtop.m61610l().get((String) it.next());
                    if (mtopBuilder != null && System.currentTimeMillis() - mtopBuilder.getMtopPrefetch().f56146b > mtopBuilder.getMtopPrefetch().m61634e()) {
                        if (TBSdkLog.m61552j(TBSdkLog.LogEnable.DebugEnable)) {
                            TBSdkLog.m61544b("mtopsdk.MtopPrefetch", "clean prefetch cache " + mtopBuilder.request.getKey());
                        }
                        m61631f("TYPE_CLEAR", mtopBuilder.getMtopPrefetch(), mtopBuilder.mtopContext, null);
                        it.remove();
                    }
                }
            }
        }
    }

    /* renamed from: f */
    public static void m61631f(String str, C19225b c19225b, C0172a c0172a, HashMap map) {
        if (c19225b != null) {
            try {
                HashMap mapM61629a = m61629a(str, c0172a, c19225b, map);
                AbstractC19230d.m61686e(c19225b.new a(str, mapM61629a));
                C22481d c22481d = c19225b.f56154j;
                if (c22481d != null) {
                    c22481d.m71762a(str, mapM61629a);
                }
            } catch (Throwable th2) {
                TBSdkLog.m61546d("mtopsdk.MtopPrefetch", "onPrefetch Error" + th2.toString());
            }
        }
    }

    /* renamed from: c */
    public d m61632c() {
        return null;
    }

    /* renamed from: d */
    public e m61633d() {
        return this.f56153i;
    }

    /* renamed from: e */
    public long m61634e() {
        return this.f56145a;
    }

    /* renamed from: g */
    public void m61635g(d dVar) {
    }

    /* renamed from: h */
    public void m61636h(e eVar) {
        this.f56153i = eVar;
    }

    /* renamed from: i */
    public void m61637i(long j11) {
        this.f56145a = j11;
    }
}
