package p013a9;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ScheduledFuture;
import p315j$.util.DesugarCollections;
import p326j9.AbstractC17461k;
import p326j9.C17475y;
import p773y8.C23156d;

/* renamed from: a9.a */
/* loaded from: classes4.dex */
public class C0153a {

    /* renamed from: c */
    public static C0153a f325c;

    /* renamed from: d */
    public static Map f326d = DesugarCollections.synchronizedMap(new HashMap());

    /* renamed from: a */
    public ScheduledFuture f327a;

    /* renamed from: b */
    public Runnable f328b = new a();

    /* renamed from: a9.a$a */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C23156d.m73331o().m73373k() == null) {
                AbstractC17461k.m57063t("storeTask.run()", "context", null);
                return;
            }
            ArrayList arrayList = new ArrayList(C0153a.f326d.size());
            for (String str : C0153a.f326d.keySet()) {
                arrayList.add(new C0154b(str, (String) C0153a.f326d.get(str)));
            }
            C23156d.m73331o().m73375l().m15063b(C0154b.class);
            C23156d.m73331o().m73375l().m15078q(arrayList);
        }
    }

    public C0153a() {
        List listM15070i;
        if (C23156d.m73331o().m73373k() == null || (listM15070i = C23156d.m73331o().m73375l().m15070i(C0154b.class, null, null, -1)) == null) {
            return;
        }
        for (int i11 = 0; i11 < listM15070i.size(); i11++) {
            f326d.put(((C0154b) listM15070i.get(i11)).f330a, ((C0154b) listM15070i.get(i11)).f331b);
        }
    }

    /* renamed from: c */
    public static synchronized C0153a m487c() {
        try {
            if (f325c == null) {
                f325c = new C0153a();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f325c;
    }

    /* renamed from: b */
    public String m488b(String str) {
        String str2 = (String) f326d.get(str);
        return TextUtils.isEmpty(str2) ? "0" : str2;
    }

    /* renamed from: d */
    public void m489d(String str, String str2) {
        f326d.put(str, str2);
        this.f327a = C17475y.m57107c().m57108d(this.f327a, this.f328b, 10000L);
    }
}
