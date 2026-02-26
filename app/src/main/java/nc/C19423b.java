package nc;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import com.alibaba.p065ut.abtest.internal.bucketing.ExperimentGroupDO;
import com.alibaba.p065ut.abtest.internal.bucketing.model.ExperimentGroup;
import com.alibaba.p065ut.abtest.internal.bucketing.model.ExperimentType;
import com.taobao.orange.OConstant;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p315j$.util.concurrent.ConcurrentHashMap;
import p491pc.C20135f;
import p491pc.C20136g;
import p551rc.AbstractC20725a;
import p551rc.AbstractC20728d;
import p551rc.AbstractC20733i;
import p551rc.AbstractC20736l;
import p551rc.C20729e;
import p740xc.AbstractC22967g;

/* renamed from: nc.b */
/* loaded from: classes4.dex */
public class C19423b {

    /* renamed from: a */
    public C20729e f57023a = new C20729e(260);

    /* renamed from: b */
    public C20729e f57024b = new C20729e(150);

    /* renamed from: c */
    public Map f57025c = new HashMap();

    /* renamed from: d */
    public ConcurrentHashMap f57026d = new ConcurrentHashMap();

    /* renamed from: e */
    public final Object f57027e = new Object();

    /* renamed from: f */
    public final Object f57028f = new Object();

    /* renamed from: g */
    public C19424c f57029g;

    /* renamed from: nc.b$a */
    public class a implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ String f57030a;

        public a(String str) {
            this.f57030a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                C20136g c20136g = new C20136g();
                c20136g.m64547e(new C20135f("key=?", this.f57030a), new C20135f[0]);
                ArrayList arrayListM64525j = C19423b.this.f57029g.m64525j(null, null, 0, 0, c20136g);
                if (arrayListM64525j == null || arrayListM64525j.isEmpty()) {
                    C19423b.this.f57024b.m66365e(this.f57030a, Boolean.TRUE);
                    return;
                }
                Iterator it = arrayListM64525j.iterator();
                while (it.hasNext()) {
                    C19423b.this.m62284c(AbstractC19422a.m62276b((ExperimentGroupDO) it.next()));
                }
            } catch (Throwable th2) {
                AbstractC20728d.m66351i("ExperimentCache", th2.getMessage(), th2);
            }
        }
    }

    public C19423b(C19424c c19424c) {
        this.f57029g = c19424c;
    }

    /* renamed from: c */
    public void m62284c(ExperimentGroup experimentGroup) {
        if (experimentGroup == null) {
            return;
        }
        if (experimentGroup.getType() == ExperimentType.AbComponent) {
            synchronized (this.f57027e) {
                try {
                    List arrayList = (List) this.f57023a.m66364d(experimentGroup.getKey());
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                        this.f57023a.m66365e(experimentGroup.getKey(), arrayList);
                    }
                    arrayList.add(experimentGroup);
                } finally {
                }
            }
        } else if (experimentGroup.getType() == ExperimentType.AbUri || experimentGroup.getType() == ExperimentType.Redirect) {
            if (experimentGroup.getUri() == null) {
                experimentGroup.setUri(AbstractC22967g.m72816g(experimentGroup.getKey()));
            }
            if (experimentGroup.getUri() != null) {
                String strM62288g = m62288g(experimentGroup.getUri());
                synchronized (this.f57028f) {
                    try {
                        C19426e c19426e = (C19426e) this.f57025c.get(strM62288g);
                        if (c19426e == null) {
                            c19426e = new C19426e();
                            this.f57025c.put(strM62288g, c19426e);
                        }
                        c19426e.m62314f(experimentGroup.getUri(), experimentGroup);
                    } finally {
                    }
                }
            }
        }
        this.f57026d.put(Long.valueOf(experimentGroup.getId()), Long.valueOf(experimentGroup.getExperimentId()));
    }

    /* renamed from: d */
    public void m62285d() {
        this.f57023a.m66363c();
        this.f57026d.clear();
        synchronized (this.f57028f) {
            this.f57025c.clear();
        }
    }

    /* renamed from: e */
    public List m62286e(Uri uri) {
        if (uri == null) {
            return null;
        }
        String strM62288g = m62288g(uri);
        synchronized (this.f57028f) {
            try {
                C19426e c19426e = (C19426e) this.f57025c.get(strM62288g);
                if (c19426e == null) {
                    return null;
                }
                return c19426e.m62312d(uri);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: f */
    public List m62287f(String str) {
        List list = (List) this.f57023a.m66364d(str);
        if (list != null && !list.isEmpty()) {
            return list;
        }
        if (this.f57024b.m66364d(str) != null) {
            return null;
        }
        AbstractC20736l.m66403a(new a(str));
        return list;
    }

    /* renamed from: g */
    public String m62288g(Uri uri) {
        String scheme = uri.getScheme();
        if (TextUtils.isEmpty(scheme) || scheme.startsWith(OConstant.HTTP)) {
            scheme = OConstant.HTTP;
        }
        return scheme + StringUtils.PROCESS_POSTFIX_DELIMITER + uri.getAuthority();
    }

    /* renamed from: h */
    public void m62289h() {
        try {
            C20136g c20136g = new C20136g();
            c20136g.m64547e(new C20135f("end_time>?", Long.valueOf(AbstractC20733i.m66391a())), new C20135f[0]);
            C20136g c20136g2 = new C20136g();
            c20136g2.m64548f(new C20135f("type=?", Integer.valueOf(ExperimentType.AbUri.getValue())), new C20135f("type=?", Integer.valueOf(ExperimentType.Redirect.getValue())), new C20135f[0]);
            c20136g.m64547e(c20136g2.m64546b(), new C20135f[0]);
            ArrayList arrayListM64525j = this.f57029g.m64525j(null, "id ASC", 0, 0, c20136g);
            if (arrayListM64525j != null && !arrayListM64525j.isEmpty()) {
                Iterator it = arrayListM64525j.iterator();
                while (it.hasNext()) {
                    m62284c(AbstractC19422a.m62276b((ExperimentGroupDO) it.next()));
                }
            }
            C20136g c20136g3 = new C20136g();
            c20136g3.m64547e(new C20135f("end_time>?", Long.valueOf(AbstractC20733i.m66391a())), new C20135f[0]);
            c20136g3.m64547e(new C20135f("type=?", Integer.valueOf(ExperimentType.AbComponent.getValue())), new C20135f[0]);
            ArrayList arrayListM64525j2 = this.f57029g.m64525j(null, null, 0, 260, c20136g3);
            if (arrayListM64525j2 == null || arrayListM64525j2.isEmpty()) {
                return;
            }
            Iterator it2 = arrayListM64525j2.iterator();
            while (it2.hasNext()) {
                m62284c(AbstractC19422a.m62276b((ExperimentGroupDO) it2.next()));
            }
        } catch (Throwable th2) {
            AbstractC20725a.m66328c("ServiceAlarm", "ExperimentCache.initialize", th2.getMessage(), Log.getStackTraceString(th2));
            AbstractC20728d.m66351i("ExperimentCache", "initialize", th2);
        }
    }

    /* renamed from: i */
    public ExperimentGroup m62290i(ExperimentGroup experimentGroup) {
        if (experimentGroup == null) {
            return null;
        }
        this.f57026d.remove(Long.valueOf(experimentGroup.getId()));
        if (experimentGroup.getType() == ExperimentType.AbComponent) {
            synchronized (this.f57027e) {
                try {
                    List list = (List) this.f57023a.m66364d(experimentGroup.getKey());
                    if (list == null) {
                        return null;
                    }
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        ExperimentGroup experimentGroup2 = (ExperimentGroup) it.next();
                        if (experimentGroup2.getId() == experimentGroup.getId()) {
                            it.remove();
                            return experimentGroup2;
                        }
                    }
                } finally {
                }
            }
        } else if (experimentGroup.getType() == ExperimentType.AbUri || experimentGroup.getType() == ExperimentType.Redirect) {
            if (experimentGroup.getUri() == null) {
                experimentGroup.setUri(AbstractC22967g.m72816g(experimentGroup.getKey()));
            }
            if (experimentGroup.getUri() != null) {
                String strM62288g = m62288g(experimentGroup.getUri());
                synchronized (this.f57028f) {
                    try {
                        C19426e c19426e = (C19426e) this.f57025c.get(strM62288g);
                        if (c19426e == null) {
                            return null;
                        }
                        return c19426e.m62315g(experimentGroup);
                    } finally {
                    }
                }
            }
        }
        return null;
    }
}
