package anet.channel.strategy;

import android.text.TextUtils;
import anet.channel.AbstractC3009b;
import anet.channel.statist.StrategyStatObject;
import anet.channel.status.NetworkStatusHelper;
import anet.channel.strategy.AbstractC3054j;
import anet.channel.strategy.utils.SerialLruCache;
import anet.channel.util.ALog;
import java.io.File;
import java.io.Serializable;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import p009a5.AbstractC0115a;
import p485p5.AbstractC20057a;
import p508q5.AbstractC20366a;
import p601s5.AbstractC21441n;

/* loaded from: classes.dex */
public class StrategyInfoHolder implements NetworkStatusHelper.InterfaceC3036b {

    /* renamed from: a */
    public Map f11094a = new LruStrategyMap();

    /* renamed from: b */
    public volatile StrategyConfig f11095b = null;

    /* renamed from: c */
    public final C3050f f11096c = new C3050f();

    /* renamed from: d */
    public final StrategyTable f11097d = new StrategyTable("Unknown");

    /* renamed from: e */
    public final Set f11098e = new HashSet();

    /* renamed from: f */
    public volatile String f11099f = "";

    public static class LruStrategyMap extends SerialLruCache<String, StrategyTable> {
        private static final long serialVersionUID = 1866478394612290927L;

        /* renamed from: anet.channel.strategy.StrategyInfoHolder$LruStrategyMap$a */
        /* loaded from: classes3.dex */
        public class RunnableC3038a implements Runnable {

            /* renamed from: a */
            public final /* synthetic */ Map.Entry f11100a;

            public RunnableC3038a(Map.Entry entry) {
                this.f11100a = entry;
            }

            @Override // java.lang.Runnable
            public void run() {
                StrategyTable strategyTable = (StrategyTable) this.f11100a.getValue();
                if (strategyTable.isChanged) {
                    StrategyStatObject strategyStatObject = new StrategyStatObject(1);
                    strategyStatObject.writeStrategyFileId = strategyTable.uniqueId;
                    AbstractC3055k.m14348f((Serializable) this.f11100a.getValue(), strategyTable.uniqueId, strategyStatObject);
                    strategyTable.isChanged = false;
                }
            }
        }

        public LruStrategyMap() {
            super(3);
        }

        @Override // anet.channel.strategy.utils.SerialLruCache
        public boolean entryRemoved(Map.Entry<String, StrategyTable> entry) {
            AbstractC20366a.m65192d(new RunnableC3038a(entry));
            return true;
        }
    }

    /* renamed from: anet.channel.strategy.StrategyInfoHolder$a */
    public class RunnableC3039a implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ String f11102a;

        public RunnableC3039a(String str) {
            this.f11102a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                ALog.m14360f("awcn.StrategyInfoHolder", "start loading strategy files", null, new Object[0]);
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (AbstractC3009b.m14104e()) {
                    ALog.m14360f("awcn.StrategyInfoHolder", "load strategy async", null, new Object[0]);
                    if (!TextUtils.isEmpty(this.f11102a)) {
                        StrategyInfoHolder.this.m14312g(this.f11102a, true);
                    }
                    StrategyConfig strategyConfig = (StrategyConfig) AbstractC3055k.m14350h("StrategyConfig", null);
                    if (strategyConfig != null) {
                        strategyConfig.checkInit();
                        strategyConfig.setHolder(StrategyInfoHolder.this);
                        synchronized (StrategyInfoHolder.this) {
                            StrategyInfoHolder.this.f11095b = strategyConfig;
                        }
                    }
                }
                File[] fileArrM14345c = AbstractC3055k.m14345c();
                if (fileArrM14345c == null) {
                    return;
                }
                int i11 = 0;
                for (int i12 = 0; i12 < fileArrM14345c.length && i11 < 2; i12++) {
                    File file = fileArrM14345c[i12];
                    if (!file.isDirectory()) {
                        String name = file.getName();
                        if (!name.equals(this.f11102a) && !name.startsWith("StrategyConfig")) {
                            StrategyInfoHolder.this.m14312g(name, false);
                            i11++;
                        }
                    }
                }
                ALog.m14360f("awcn.StrategyInfoHolder", "end loading strategy files", null, "total cost", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: anet.channel.strategy.StrategyInfoHolder$b */
    public class RunnableC3040b implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ String f11104a;

        public RunnableC3040b(String str) {
            this.f11104a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            StrategyInfoHolder.this.m14312g(this.f11104a, true);
        }
    }

    public StrategyInfoHolder() {
        try {
            m14311f();
            m14313i();
            m14307a();
        } catch (Throwable unused) {
            m14307a();
        }
    }

    /* renamed from: h */
    public static StrategyInfoHolder m14306h() {
        return new StrategyInfoHolder();
    }

    /* renamed from: a */
    public final void m14307a() {
        Iterator it = this.f11094a.entrySet().iterator();
        while (it.hasNext()) {
            ((StrategyTable) ((Map.Entry) it.next()).getValue()).checkInit();
        }
        synchronized (this) {
            try {
                if (this.f11095b == null) {
                    StrategyConfig strategyConfig = new StrategyConfig();
                    strategyConfig.checkInit();
                    strategyConfig.setHolder(this);
                    this.f11095b = strategyConfig;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: b */
    public void m14308b() {
        NetworkStatusHelper.m14293r(this);
    }

    /* renamed from: c */
    public StrategyTable m14309c() {
        StrategyTable strategyTable;
        StrategyTable strategyTable2 = this.f11097d;
        String str = this.f11099f;
        if (TextUtils.isEmpty(str)) {
            return strategyTable2;
        }
        synchronized (this.f11094a) {
            strategyTable = (StrategyTable) this.f11094a.get(str);
            if (strategyTable == null) {
                strategyTable = new StrategyTable(str);
                this.f11094a.put(str, strategyTable);
            }
        }
        return strategyTable;
    }

    @Override // anet.channel.status.NetworkStatusHelper.InterfaceC3036b
    /* renamed from: d */
    public void mo14090d(NetworkStatusHelper.NetworkStatus networkStatus) {
        this.f11099f = m14310e(networkStatus);
        String str = this.f11099f;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        synchronized (this.f11094a) {
            try {
                if (!this.f11094a.containsKey(str)) {
                    AbstractC20366a.m65192d(new RunnableC3040b(str));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: e */
    public final String m14310e(NetworkStatusHelper.NetworkStatus networkStatus) {
        if (networkStatus.isWifi()) {
            String strM68859h = AbstractC21441n.m68859h(NetworkStatusHelper.m14285j());
            return "WIFI$" + (TextUtils.isEmpty(strM68859h) ? "" : strM68859h);
        }
        if (!networkStatus.isMobile()) {
            return "";
        }
        return networkStatus.getType() + "$" + NetworkStatusHelper.m14277b();
    }

    /* renamed from: f */
    public final void m14311f() {
        NetworkStatusHelper.m14276a(this);
        this.f11099f = m14310e(NetworkStatusHelper.m14283h());
    }

    /* renamed from: g */
    public void m14312g(String str, boolean z11) {
        StrategyStatObject strategyStatObject;
        synchronized (this.f11098e) {
            if (this.f11098e.contains(str)) {
                return;
            }
            this.f11098e.add(str);
            if (z11) {
                strategyStatObject = new StrategyStatObject(0);
                strategyStatObject.readStrategyFileId = str;
            } else {
                strategyStatObject = null;
            }
            StrategyTable strategyTable = (StrategyTable) AbstractC3055k.m14350h(str, strategyStatObject);
            if (strategyTable != null) {
                strategyTable.checkInit();
                synchronized (this.f11094a) {
                    this.f11094a.put(strategyTable.uniqueId, strategyTable);
                }
            }
            synchronized (this.f11098e) {
                this.f11098e.remove(str);
            }
            if (z11) {
                strategyStatObject.isSucceed = strategyTable != null ? 1 : 0;
                AbstractC0115a.m388b().mo392c(strategyStatObject);
            }
        }
    }

    /* renamed from: i */
    public final void m14313i() {
        ALog.m14360f("awcn.StrategyInfoHolder", "restore", null, new Object[0]);
        String str = this.f11099f;
        if (!AbstractC3009b.m14104e()) {
            if (!TextUtils.isEmpty(str)) {
                m14312g(str, true);
            }
            this.f11095b = (StrategyConfig) AbstractC3055k.m14350h("StrategyConfig", null);
            if (this.f11095b != null) {
                this.f11095b.checkInit();
                this.f11095b.setHolder(this);
            }
        }
        AbstractC20366a.m65192d(new RunnableC3039a(str));
    }

    /* renamed from: j */
    public void m14314j() {
        synchronized (this) {
            try {
                for (StrategyTable strategyTable : this.f11094a.values()) {
                    if (strategyTable.isChanged) {
                        StrategyStatObject strategyStatObject = new StrategyStatObject(1);
                        String str = strategyTable.uniqueId;
                        strategyStatObject.writeStrategyFileId = str;
                        AbstractC3055k.m14348f(strategyTable, str, strategyStatObject);
                        strategyTable.isChanged = false;
                    }
                }
                AbstractC3055k.m14348f(this.f11095b, "StrategyConfig", null);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: k */
    public void m14315k(AbstractC3054j.d dVar) {
        int i11 = dVar.f11158g;
        if (i11 != 0) {
            AbstractC20057a.m64360g(i11, dVar.f11159h);
        }
        m14309c().update(dVar);
        this.f11095b.update(dVar);
    }
}
