package anet.channel.strategy;

import anet.channel.statist.PolicyVersionStat;
import anet.channel.strategy.AbstractC3054j;
import anet.channel.util.ALog;
import com.taobao.accs.common.Constants;
import java.io.Serializable;
import java.util.Collections;
import java.util.List;
import p009a5.AbstractC0115a;
import p485p5.AbstractC20059c;

/* loaded from: classes.dex */
class StrategyCollection implements Serializable {
    private static final long MAX_AVAILABLE_PERIOD = 172800000;
    private static final long serialVersionUID = 1454976454894208229L;
    volatile String cname;
    String host;
    private transient boolean isFirstUsed;
    boolean isFixed;
    private transient long lastAmdcRequestSend;
    StrategyList strategyList;
    volatile long ttl;
    int version;

    public StrategyCollection() {
        this.strategyList = null;
        this.ttl = 0L;
        this.cname = null;
        this.isFixed = false;
        this.version = 0;
        this.lastAmdcRequestSend = 0L;
        this.isFirstUsed = true;
    }

    public void checkInit() {
        if (System.currentTimeMillis() - this.ttl > MAX_AVAILABLE_PERIOD) {
            this.strategyList = null;
            return;
        }
        StrategyList strategyList = this.strategyList;
        if (strategyList != null) {
            strategyList.checkInit();
        }
    }

    public boolean isExpired() {
        return System.currentTimeMillis() > this.ttl;
    }

    public synchronized void notifyConnEvent(InterfaceC3046b interfaceC3046b, C3045a c3045a) {
        StrategyList strategyList = this.strategyList;
        if (strategyList != null) {
            strategyList.notifyConnEvent(interfaceC3046b, c3045a);
            if (!c3045a.f11111a && this.strategyList.shouldRefresh()) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (jCurrentTimeMillis - this.lastAmdcRequestSend > 60000) {
                    AbstractC3052h.m14339a().mo14324e(this.host);
                    this.lastAmdcRequestSend = jCurrentTimeMillis;
                }
            }
        }
    }

    public synchronized List<InterfaceC3046b> queryStrategyList() {
        if (this.strategyList == null) {
            return Collections.EMPTY_LIST;
        }
        if (this.isFirstUsed) {
            this.isFirstUsed = false;
            PolicyVersionStat policyVersionStat = new PolicyVersionStat(this.host, this.version);
            policyVersionStat.reportType = 0;
            AbstractC0115a.m388b().mo392c(policyVersionStat);
        }
        return this.strategyList.getStrategyList();
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(32);
        sb2.append("\nStrategyList = ");
        sb2.append(this.ttl);
        StrategyList strategyList = this.strategyList;
        if (strategyList != null) {
            sb2.append(strategyList.toString());
        } else if (this.cname != null) {
            sb2.append('[');
            sb2.append(this.host);
            sb2.append("=>");
            sb2.append(this.cname);
            sb2.append(']');
        } else {
            sb2.append("[]");
        }
        return sb2.toString();
    }

    public synchronized void update(AbstractC3054j.b bVar) {
        AbstractC3054j.e[] eVarArr;
        AbstractC3054j.a[] aVarArr;
        this.ttl = System.currentTimeMillis() + (bVar.f11139b * 1000);
        if (!bVar.f11138a.equalsIgnoreCase(this.host)) {
            ALog.m14359e("StrategyCollection", "update error!", null, Constants.KEY_HOST, this.host, "dnsInfo.host", bVar.f11138a);
            return;
        }
        int i11 = this.version;
        int i12 = bVar.f11149l;
        if (i11 != i12) {
            this.version = i12;
            PolicyVersionStat policyVersionStat = new PolicyVersionStat(this.host, i12);
            policyVersionStat.reportType = 1;
            AbstractC0115a.m388b().mo392c(policyVersionStat);
        }
        this.cname = bVar.f11141d;
        String[] strArr = bVar.f11143f;
        if ((strArr != null && strArr.length != 0 && (aVarArr = bVar.f11145h) != null && aVarArr.length != 0) || ((eVarArr = bVar.f11146i) != null && eVarArr.length != 0)) {
            if (this.strategyList == null) {
                this.strategyList = new StrategyList();
            }
            this.strategyList.update(bVar);
            return;
        }
        this.strategyList = null;
    }

    public StrategyCollection(String str) {
        this.strategyList = null;
        this.ttl = 0L;
        this.cname = null;
        this.isFixed = false;
        this.version = 0;
        this.lastAmdcRequestSend = 0L;
        this.isFirstUsed = true;
        this.host = str;
        this.isFixed = AbstractC20059c.m64366c(str);
    }
}
