package p343ju;

import android.content.Context;
import android.text.TextUtils;
import com.taobao.accs.AccsClientConfig;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import p343ju.C17546b;

/* renamed from: ju.a */
/* loaded from: classes.dex */
public class C17545a {

    /* renamed from: a */
    public C17546b f50678a;

    /* renamed from: b */
    public C17548d f50679b;

    /* renamed from: c */
    public volatile long f50680c = 0;

    /* renamed from: d */
    public ConcurrentLinkedQueue f50681d = new ConcurrentLinkedQueue();

    /* renamed from: e */
    public ScheduledThreadPoolExecutor f50682e = new ScheduledThreadPoolExecutor(1);

    /* renamed from: ju.a$a */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (System.currentTimeMillis() - C17545a.this.f50680c > 10000) {
                C17545a.this.m57313o();
            }
            C17545a.this.f50679b.m57327b(AccsClientConfig.DEFAULT_CONFIGTAG, C17545a.this.f50678a.m57323g());
            Collection<C17546b.a> collectionM57319c = C17545a.this.f50678a.m57319c();
            if (collectionM57319c == null || collectionM57319c.isEmpty()) {
                return;
            }
            for (C17546b.a aVar : collectionM57319c) {
                if (!aVar.f50697c) {
                    C17545a.this.f50679b.m57327b(aVar.f50695a, aVar.f50696b);
                }
            }
        }
    }

    /* renamed from: ju.a$b */
    /* loaded from: classes4.dex */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C17545a.this.m57313o();
        }
    }

    /* renamed from: ju.a$c */
    public static class c {

        /* renamed from: a */
        public String f50685a;

        /* renamed from: b */
        public String f50686b;

        /* renamed from: c */
        public byte[] f50687c;

        /* renamed from: d */
        public long f50688d;

        /* renamed from: e */
        public long f50689e;

        /* renamed from: a */
        public String m57314a() {
            return this.f50685a;
        }

        /* renamed from: b */
        public String m57315b() {
            return this.f50686b;
        }

        /* renamed from: c */
        public byte[] m57316c() {
            return this.f50687c;
        }
    }

    public C17545a(Context context, String str, int i11, long j11, long j12) {
        C17546b c17546b = new C17546b(str, i11, j11, j12);
        this.f50678a = c17546b;
        this.f50679b = new C17548d(context, c17546b);
        m57312n();
    }

    /* renamed from: d */
    public void m57302d() {
        this.f50682e.execute(new b());
    }

    /* renamed from: e */
    public c m57303e(String str) {
        return m57304f(AccsClientConfig.DEFAULT_CONFIGTAG, str);
    }

    /* renamed from: f */
    public c m57304f(String str, String str2) {
        C17546b.a aVar;
        if (this.f50681d.size() > 0) {
            Iterator it = this.f50681d.iterator();
            while (it.hasNext()) {
                c cVar = (c) it.next();
                if (TextUtils.equals(str, cVar.m57314a()) && TextUtils.equals(str2, cVar.m57315b())) {
                    return cVar;
                }
            }
        }
        c cVarM57326a = this.f50679b.m57326a(str, str2);
        if (cVarM57326a == null) {
            return null;
        }
        if (this.f50678a.m57323g() > 0 && (System.currentTimeMillis() - cVarM57326a.f50688d) / 1000 > this.f50678a.m57323g()) {
            return null;
        }
        Map mapM57320d = this.f50678a.m57320d();
        if (mapM57320d == null || (aVar = (C17546b.a) mapM57320d.get(str)) == null || !aVar.f50697c || (System.currentTimeMillis() - cVarM57326a.f50688d) / 1000 <= aVar.f50696b) {
            return cVarM57326a;
        }
        return null;
    }

    /* renamed from: g */
    public C17546b m57305g() {
        return this.f50678a;
    }

    /* renamed from: h */
    public c m57306h(String str, String str2, byte[] bArr) {
        c cVar = new c();
        cVar.f50685a = str;
        cVar.f50686b = str2;
        cVar.f50687c = bArr;
        cVar.f50688d = System.currentTimeMillis();
        return m57308j(cVar);
    }

    /* renamed from: i */
    public c m57307i(String str, byte[] bArr) {
        return m57306h(AccsClientConfig.DEFAULT_CONFIGTAG, str, bArr);
    }

    /* renamed from: j */
    public c m57308j(c cVar) {
        m57311m(cVar);
        this.f50681d.add(cVar);
        this.f50680c = System.currentTimeMillis();
        if (this.f50681d.size() > this.f50678a.m57321e()) {
            Iterator it = this.f50681d.iterator();
            ArrayList arrayList = new ArrayList();
            while (it.hasNext()) {
                arrayList.add((c) it.next());
            }
            this.f50679b.m57328c(arrayList);
            this.f50681d.removeAll(arrayList);
        }
        return cVar;
    }

    /* renamed from: k */
    public void m57309k(String str) {
        m57310l(AccsClientConfig.DEFAULT_CONFIGTAG, str);
    }

    /* renamed from: l */
    public void m57310l(String str, String str2) {
        if (this.f50681d.size() > 0) {
            Iterator it = this.f50681d.iterator();
            while (it.hasNext()) {
                c cVar = (c) it.next();
                if (TextUtils.equals(str, cVar.m57314a()) && TextUtils.equals(str2, cVar.m57315b())) {
                    it.remove();
                }
            }
        }
        this.f50679b.m57329d(str, str2);
    }

    /* renamed from: m */
    public final void m57311m(c cVar) {
        if (cVar == null || cVar.m57314a() == null || cVar.m57315b() == null) {
            return;
        }
        Iterator it = this.f50681d.iterator();
        while (it.hasNext()) {
            c cVar2 = (c) it.next();
            if (TextUtils.equals(cVar.f50685a, cVar2.m57314a()) && TextUtils.equals(cVar.f50686b, cVar2.m57315b())) {
                it.remove();
            }
        }
    }

    /* renamed from: n */
    public final void m57312n() {
        this.f50682e.scheduleWithFixedDelay(new a(), 5L, 5L, TimeUnit.MINUTES);
    }

    /* renamed from: o */
    public synchronized void m57313o() {
        try {
            if (this.f50681d.size() > 0) {
                Iterator it = this.f50681d.iterator();
                ArrayList arrayList = new ArrayList();
                while (it.hasNext()) {
                    arrayList.add((c) it.next());
                }
                this.f50681d.removeAll(arrayList);
                this.f50679b.m57328c(arrayList);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
