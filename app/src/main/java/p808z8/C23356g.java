package p808z8;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.text.TextUtils;
import com.alibaba.p065ut.abtest.internal.bucketing.ExperimentGroupDO;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p315j$.util.DesugarCollections;
import p326j9.AbstractC17461k;
import p326j9.C17475y;
import p773y8.C23153a;

/* renamed from: z8.g */
/* loaded from: classes.dex */
public class C23356g {

    /* renamed from: d */
    public static C23356g f69539d;

    /* renamed from: c */
    public boolean f69542c = false;

    /* renamed from: a */
    public Map f69540a = DesugarCollections.synchronizedMap(new HashMap());

    /* renamed from: b */
    public Map f69541b = DesugarCollections.synchronizedMap(new HashMap());

    /* renamed from: z8.g$a */
    public class a extends BroadcastReceiver {

        /* renamed from: z8.g$a$a, reason: collision with other inner class name */
        /* loaded from: classes4.dex */
        public class RunnableC23872a implements Runnable {

            /* renamed from: a */
            public final /* synthetic */ Context f69544a;

            /* renamed from: b */
            public final /* synthetic */ Intent f69545b;

            public RunnableC23872a(Context context, Intent intent) {
                this.f69544a = context;
                this.f69545b = intent;
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    String packageName = this.f69544a.getPackageName();
                    if (TextUtils.isEmpty(packageName)) {
                        return;
                    }
                    String str = this.f69545b.getPackage();
                    if (!TextUtils.isEmpty(str) && packageName.equalsIgnoreCase(str)) {
                        C23356g.this.m73930b(this.f69545b.getStringExtra(ExperimentGroupDO.COLUMN_KEY), this.f69545b.getStringExtra("value"));
                    }
                } catch (Throwable th2) {
                    AbstractC17461k.m57051h("UTClientConfigMgr", th2, new Object[0]);
                }
            }
        }

        public a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            C17475y.m57107c().m57110f(new RunnableC23872a(context, intent));
        }
    }

    /* renamed from: z8.g$b */
    public interface b {
        String getKey();

        void onChange(String str);
    }

    /* renamed from: d */
    public static C23356g m73929d() {
        if (f69539d == null) {
            synchronized (C23356g.class) {
                try {
                    if (f69539d == null) {
                        f69539d = new C23356g();
                    }
                } finally {
                }
            }
        }
        return f69539d;
    }

    /* renamed from: b */
    public final synchronized void m73930b(String str, String str2) {
        AbstractC17461k.m57049f("UTClientConfigMgr", "dispatchConfig key", str, "value", str2);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f69540a.put(str, str2);
        List list = (List) this.f69541b.get(str);
        if (list != null) {
            for (int i11 = 0; i11 < list.size(); i11++) {
                ((b) list.get(i11)).onChange(str2);
            }
        }
    }

    /* renamed from: c */
    public synchronized String m73931c(String str) {
        return (String) this.f69540a.get(str);
    }

    /* renamed from: e */
    public synchronized void m73932e() {
        Context contextM73314b;
        if (this.f69542c) {
            return;
        }
        try {
            contextM73314b = C23153a.m73312c().m73314b();
        } catch (Throwable th2) {
            AbstractC17461k.m57062s("UTClientConfigMgr", th2, new Object[0]);
        }
        if (contextM73314b == null) {
            return;
        }
        contextM73314b.registerReceiver(new a(), new IntentFilter("com.alibaba.analytics.config.change"));
        this.f69542c = true;
        AbstractC17461k.m57049f("UTClientConfigMgr", "registerReceiver");
    }

    /* renamed from: f */
    public synchronized void m73933f(b bVar) {
        if (bVar != null) {
            try {
                if (!TextUtils.isEmpty(bVar.getKey())) {
                    String key = bVar.getKey();
                    if (this.f69540a.containsKey(key)) {
                        bVar.onChange((String) this.f69540a.get(key));
                    }
                    List arrayList = this.f69541b.get(key) == null ? new ArrayList() : (List) this.f69541b.get(key);
                    if (!arrayList.contains(bVar)) {
                        arrayList.add(bVar);
                    }
                    this.f69541b.put(key, arrayList);
                }
            } finally {
            }
        }
    }
}
