package anet.channel.strategy;

import android.text.TextUtils;
import anet.channel.AbstractC3018e;
import anet.channel.status.NetworkStatusHelper;
import anet.channel.strategy.AbstractC3054j;
import anet.channel.strategy.utils.SerialLruCache;
import anet.channel.util.ALog;
import com.taobao.accs.common.Constants;
import java.io.Serializable;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import p315j$.util.concurrent.ConcurrentHashMap;
import p485p5.AbstractC20057a;
import p485p5.C20063g;
import p508q5.AbstractC20367b;
import p601s5.AbstractC21428a;

/* loaded from: classes.dex */
class StrategyTable implements Serializable {
    private static final int FRESH_TTL = 30000;
    private static final int MAX_HOST_COUNT_IN_ONCE_UPDATE = 40;
    private static final int MAX_HOST_SIZE = 256;
    private static final String TAG = "awcn.StrategyTable";
    protected static Comparator<StrategyCollection> comparator = new C3044a();
    private static final long serialVersionUID = 6044722613437834958L;
    protected volatile String clientIp;
    private volatile transient int configVersion;
    private HostLruCache hostStrategyMap;
    Map<String, Long> ipv6BlackList;
    protected String uniqueId;
    boolean enableQuic = false;
    protected transient boolean isChanged = false;

    public static class HostLruCache extends SerialLruCache<String, StrategyCollection> {
        private static final long serialVersionUID = -4001655685948369525L;

        public HostLruCache(int i11) {
            super(i11);
        }

        @Override // anet.channel.strategy.utils.SerialLruCache
        public boolean entryRemoved(Map.Entry<String, StrategyCollection> entry) {
            if (!entry.getValue().isFixed) {
                return true;
            }
            Iterator<Map.Entry<String, StrategyCollection>> it = entrySet().iterator();
            while (it.hasNext()) {
                if (!it.next().getValue().isFixed) {
                    it.remove();
                    return false;
                }
            }
            return false;
        }
    }

    /* renamed from: anet.channel.strategy.StrategyTable$a */
    public static class C3044a implements Comparator {
        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(StrategyCollection strategyCollection, StrategyCollection strategyCollection2) {
            return strategyCollection.ttl != strategyCollection2.ttl ? (int) (strategyCollection.ttl - strategyCollection2.ttl) : strategyCollection.host.compareTo(strategyCollection2.host);
        }
    }

    public StrategyTable(String str) {
        this.uniqueId = str;
        checkInit();
    }

    private void checkInitHost() {
        TreeSet treeSet;
        try {
            if (C20063g.m64379f().m64385g(this.uniqueId)) {
                synchronized (this.hostStrategyMap) {
                    try {
                        treeSet = null;
                        for (String str : C20063g.m64379f().m64384e()) {
                            if (!this.hostStrategyMap.containsKey(str)) {
                                this.hostStrategyMap.put(str, new StrategyCollection(str));
                                if (treeSet == null) {
                                    treeSet = new TreeSet();
                                }
                                treeSet.add(str);
                            }
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                if (treeSet != null) {
                    sendAmdcRequest(treeSet);
                }
            }
        } catch (Exception e11) {
            ALog.m14358d(TAG, "checkInitHost failed", this.uniqueId, e11, new Object[0]);
        }
    }

    private void fillUpdateHosts(Set<String> set) {
        TreeSet treeSet = new TreeSet(comparator);
        synchronized (this.hostStrategyMap) {
            treeSet.addAll(this.hostStrategyMap.values());
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        Iterator it = treeSet.iterator();
        while (it.hasNext()) {
            StrategyCollection strategyCollection = (StrategyCollection) it.next();
            if (!strategyCollection.isExpired() || set.size() >= 40) {
                return;
            }
            strategyCollection.ttl = 30000 + jCurrentTimeMillis;
            set.add(strategyCollection.host);
        }
    }

    private void initStrategy() {
        if (C20063g.m64379f().m64385g(this.uniqueId)) {
            for (String str : C20063g.m64379f().m64384e()) {
                this.hostStrategyMap.put(str, new StrategyCollection(str));
            }
        }
    }

    private void sendAmdcRequest(String str) {
        TreeSet treeSet = new TreeSet();
        treeSet.add(str);
        sendAmdcRequest(treeSet);
    }

    public void checkInit() {
        if (this.hostStrategyMap == null) {
            this.hostStrategyMap = new HostLruCache(256);
            initStrategy();
        }
        Iterator<StrategyCollection> it = this.hostStrategyMap.values().iterator();
        while (it.hasNext()) {
            it.next().checkInit();
        }
        ALog.m14360f(TAG, "strategy map", null, "size", Integer.valueOf(this.hostStrategyMap.size()));
        this.configVersion = AbstractC3018e.m14186j() ? 0 : -1;
        if (this.ipv6BlackList == null) {
            this.ipv6BlackList = new ConcurrentHashMap();
        }
    }

    public String getCnameByHost(String str) {
        StrategyCollection strategyCollection;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        synchronized (this.hostStrategyMap) {
            strategyCollection = this.hostStrategyMap.get(str);
        }
        if (strategyCollection != null && strategyCollection.isExpired() && AbstractC20057a.m64354a() == 0) {
            sendAmdcRequest(str);
        }
        if (strategyCollection != null) {
            return strategyCollection.cname;
        }
        return null;
    }

    public boolean isHostInIpv6BlackList(String str, long j11) {
        Long l11 = this.ipv6BlackList.get(str);
        if (l11 == null) {
            return false;
        }
        if (l11.longValue() + j11 >= System.currentTimeMillis()) {
            return true;
        }
        this.ipv6BlackList.remove(str);
        return false;
    }

    public void notifyConnEvent(String str, InterfaceC3046b interfaceC3046b, C3045a c3045a) {
        StrategyCollection strategyCollection;
        if (ALog.m14361g(1)) {
            ALog.m14357c(TAG, "[notifyConnEvent]", null, "Host", str, "IConnStrategy", interfaceC3046b, "ConnEvent", c3045a);
        }
        String str2 = interfaceC3046b.getProtocol().protocol;
        if ("quic".equals(str2) || "quicplain".equals(str2)) {
            boolean z11 = c3045a.f11111a;
            this.enableQuic = z11;
            ALog.m14359e(TAG, "enbale quic", null, "uniqueId", this.uniqueId, "enable", Boolean.valueOf(z11));
        }
        if (!c3045a.f11111a && AbstractC20367b.m65196d(interfaceC3046b.getIp())) {
            this.ipv6BlackList.put(str, Long.valueOf(System.currentTimeMillis()));
            ALog.m14359e(TAG, "disable ipv6", null, "uniqueId", this.uniqueId, Constants.KEY_HOST, str);
        }
        synchronized (this.hostStrategyMap) {
            strategyCollection = this.hostStrategyMap.get(str);
        }
        if (strategyCollection != null) {
            strategyCollection.notifyConnEvent(interfaceC3046b, c3045a);
        }
    }

    public List<InterfaceC3046b> queryByHost(String str) {
        StrategyCollection strategyCollection;
        if (TextUtils.isEmpty(str) || !AbstractC20367b.m65193a(str)) {
            return Collections.EMPTY_LIST;
        }
        checkInitHost();
        synchronized (this.hostStrategyMap) {
            try {
                strategyCollection = this.hostStrategyMap.get(str);
                if (strategyCollection == null) {
                    strategyCollection = new StrategyCollection(str);
                    this.hostStrategyMap.put(str, strategyCollection);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (strategyCollection.ttl == 0 || (strategyCollection.isExpired() && AbstractC20057a.m64354a() == 0)) {
            sendAmdcRequest(str);
        }
        return strategyCollection.queryStrategyList();
    }

    public void update(AbstractC3054j.d dVar) {
        AbstractC3054j.b[] bVarArr;
        String str;
        ALog.m14360f(TAG, "update strategyTable with httpDns response", this.uniqueId, new Object[0]);
        try {
            this.clientIp = dVar.f11152a;
            this.configVersion = dVar.f11157f;
            bVarArr = dVar.f11153b;
        } catch (Throwable th2) {
            ALog.m14358d(TAG, "fail to update strategyTable", this.uniqueId, th2, new Object[0]);
        }
        if (bVarArr == null) {
            return;
        }
        synchronized (this.hostStrategyMap) {
            for (AbstractC3054j.b bVar : bVarArr) {
                try {
                    if (bVar != null && (str = bVar.f11138a) != null) {
                        if (bVar.f11147j) {
                            this.hostStrategyMap.remove(str);
                        } else {
                            StrategyCollection strategyCollection = this.hostStrategyMap.get(str);
                            if (strategyCollection == null) {
                                strategyCollection = new StrategyCollection(bVar.f11138a);
                                this.hostStrategyMap.put(bVar.f11138a, strategyCollection);
                            }
                            strategyCollection.update(bVar);
                        }
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }
        this.isChanged = true;
        if (ALog.m14361g(1)) {
            StringBuilder sb2 = new StringBuilder("uniqueId : ");
            sb2.append(this.uniqueId);
            sb2.append("\n-------------------------domains:------------------------------------");
            ALog.m14357c(TAG, sb2.toString(), null, new Object[0]);
            synchronized (this.hostStrategyMap) {
                try {
                    for (Map.Entry<String, StrategyCollection> entry : this.hostStrategyMap.entrySet()) {
                        sb2.setLength(0);
                        sb2.append(entry.getKey());
                        sb2.append(" = ");
                        sb2.append(entry.getValue().toString());
                        ALog.m14357c(TAG, sb2.toString(), null, new Object[0]);
                    }
                } finally {
                }
            }
        }
    }

    public void sendAmdcRequest(String str, boolean z11) {
        StrategyCollection strategyCollection;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        synchronized (this.hostStrategyMap) {
            try {
                strategyCollection = this.hostStrategyMap.get(str);
                if (strategyCollection == null) {
                    strategyCollection = new StrategyCollection(str);
                    this.hostStrategyMap.put(str, strategyCollection);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (z11 || strategyCollection.ttl == 0 || (strategyCollection.isExpired() && AbstractC20057a.m64354a() == 0)) {
            sendAmdcRequest(str);
        }
    }

    private void sendAmdcRequest(Set<String> set) {
        if (set == null || set.isEmpty()) {
            return;
        }
        if ((AbstractC3018e.m14185i() && AbstractC21428a.f63445b > 0) || !NetworkStatusHelper.m14288m()) {
            ALog.m14360f(TAG, "app in background or no network", this.uniqueId, new Object[0]);
            return;
        }
        int iM64354a = AbstractC20057a.m64354a();
        if (iM64354a == 3) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        synchronized (this.hostStrategyMap) {
            try {
                Iterator<String> it = set.iterator();
                while (it.hasNext()) {
                    StrategyCollection strategyCollection = this.hostStrategyMap.get(it.next());
                    if (strategyCollection != null) {
                        strategyCollection.ttl = 30000 + jCurrentTimeMillis;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (iM64354a == 0) {
            fillUpdateHosts(set);
        }
        C20063g.m64379f().m64386h(set, this.configVersion);
    }
}
