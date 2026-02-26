package nc;

import android.net.Uri;
import android.text.TextUtils;
import com.alibaba.p065ut.abtest.UTABTest;
import com.alibaba.p065ut.abtest.internal.bucketing.model.ExperimentGroup;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import mc.C19089b;
import p245gc.InterfaceC14810a;
import p315j$.util.concurrent.ConcurrentHashMap;
import p551rc.AbstractC20728d;
import p551rc.AbstractC20734j;
import p551rc.AbstractC20739o;
import p551rc.C20731g;

/* renamed from: nc.d */
/* loaded from: classes4.dex */
public class C19425d {

    /* renamed from: d */
    public static C19425d f57032d;

    /* renamed from: a */
    public C19423b f57033a;

    /* renamed from: b */
    public C19424c f57034b;

    /* renamed from: c */
    public ConcurrentHashMap f57035c = new ConcurrentHashMap();

    public C19425d() {
        C19424c c19424c = new C19424c();
        this.f57034b = c19424c;
        this.f57033a = new C19423b(c19424c);
    }

    /* renamed from: g */
    public static synchronized C19425d m62296g() {
        try {
            if (f57032d == null) {
                f57032d = new C19425d();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f57032d;
    }

    /* renamed from: a */
    public void m62297a(String str, String str2, InterfaceC14810a interfaceC14810a) {
        if (TextUtils.equals(str, UTABTest.COMPONENT_URI)) {
            return;
        }
        String strM66414b = AbstractC20739o.m66414b(str, str2);
        Set hashSet = (Set) this.f57035c.get(strM66414b);
        synchronized (this) {
            if (hashSet == null) {
                try {
                    hashSet = new HashSet();
                    this.f57035c.put(strM66414b, hashSet);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            hashSet.add(interfaceC14810a);
        }
    }

    /* renamed from: b */
    public void m62298b() {
        this.f57033a.m62285d();
    }

    /* renamed from: c */
    public String m62299c() {
        return C20731g.m66380a().m66383d("experimentDataSignature" + AbstractC20734j.m66398g(C19089b.m61191i().m61204n()), null);
    }

    /* renamed from: d */
    public long m62300d() {
        return C20731g.m66380a().m66381b("experimentDataVersion" + AbstractC20734j.m66398g(C19089b.m61191i().m61204n()), 0L);
    }

    /* renamed from: e */
    public List m62301e(Uri uri) {
        return this.f57033a.m62286e(uri);
    }

    /* renamed from: f */
    public List m62302f(String str) {
        return this.f57033a.m62287f(str);
    }

    /* renamed from: h */
    public void m62303h() {
        try {
            this.f57033a.m62289h();
        } catch (Throwable th2) {
            AbstractC20728d.m66351i("ExperimentManager", th2.getMessage(), th2);
        }
    }

    /* renamed from: i */
    public void m62304i(String str, String str2, InterfaceC14810a interfaceC14810a) {
        if (TextUtils.equals(str, UTABTest.COMPONENT_URI)) {
            return;
        }
        String strM66414b = AbstractC20739o.m66414b(str, str2);
        if (interfaceC14810a == null) {
            this.f57035c.remove(strM66414b);
            return;
        }
        Set set = (Set) this.f57035c.get(strM66414b);
        if (set != null) {
            synchronized (this) {
                set.remove(interfaceC14810a);
            }
        }
    }

    /* renamed from: j */
    public void m62305j(List list) {
        for (ExperimentGroup experimentGroup : AbstractC19422a.m62278d(list)) {
            this.f57033a.m62290i(experimentGroup);
            this.f57033a.m62284c(experimentGroup);
        }
    }

    /* renamed from: k */
    public synchronized void m62306k(List list, long j11, String str) {
        try {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("待转换实验分组数量");
            int size = 0;
            sb2.append(list == null ? 0 : list.size());
            sb2.append(", dataVersion=");
            sb2.append(j11);
            sb2.append(", dataSignature=");
            sb2.append(str);
            AbstractC20728d.m66348f("ExperimentManager", sb2.toString());
            List<ExperimentGroup> listM62278d = AbstractC19422a.m62278d(list);
            StringBuilder sb3 = new StringBuilder();
            sb3.append("待缓存实验分组数量");
            if (listM62278d != null) {
                size = listM62278d.size();
            }
            sb3.append(size);
            sb3.append(", dataVersion=");
            sb3.append(j11);
            sb3.append(", dataSignature=");
            sb3.append(str);
            AbstractC20728d.m66348f("ExperimentManager", sb3.toString());
            m62298b();
            this.f57034b.m64523h(null);
            if (listM62278d != null && !listM62278d.isEmpty()) {
                ArrayList arrayList = new ArrayList(listM62278d.size());
                for (ExperimentGroup experimentGroup : listM62278d) {
                    this.f57033a.m62284c(experimentGroup);
                    arrayList.add(AbstractC19422a.m62277c(experimentGroup));
                }
                this.f57034b.m64524i(arrayList);
                AbstractC20728d.m66348f("ExperimentManager", "待存储实验分组数量" + arrayList.size() + ", dataVersion=" + j11 + ", dataSignature=" + str);
            }
            m62308m(j11);
            m62307l(str);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: l */
    public final void m62307l(String str) {
        C20731g.m66380a().m66385f("experimentDataSignature" + AbstractC20734j.m66398g(C19089b.m61191i().m61204n()), str);
    }

    /* renamed from: m */
    public final void m62308m(long j11) {
        C20731g.m66380a().m66384e("experimentDataVersion" + AbstractC20734j.m66398g(C19089b.m61191i().m61204n()), j11);
    }
}
