package anet.channel.strategy;

import android.text.TextUtils;
import anet.channel.strategy.AbstractC3054j;
import anet.channel.strategy.utils.SerialLruCache;
import anet.channel.util.ALog;
import com.taobao.orange.OConstant;
import java.io.Serializable;
import java.util.Map;
import java.util.TreeMap;
import p315j$.util.concurrent.ConcurrentHashMap;
import p508q5.AbstractC20367b;

/* loaded from: classes.dex */
class StrategyConfig implements Serializable {
    public static final String NO_RESULT = "No_Result";
    private static final long serialVersionUID = -7798500032935529499L;
    private SerialLruCache<String, String> schemeMap = null;
    private Map<String, String> unitMap = null;
    private transient StrategyInfoHolder holder = null;

    public void checkInit() {
        if (this.schemeMap == null) {
            this.schemeMap = new SerialLruCache<>(256);
        }
        if (this.unitMap == null) {
            this.unitMap = new ConcurrentHashMap();
        }
    }

    public String getSafeAislesByHost(String str) {
        String str2;
        if (TextUtils.isEmpty(str) || !AbstractC20367b.m65193a(str)) {
            return null;
        }
        synchronized (this.schemeMap) {
            try {
                str2 = this.schemeMap.get(str);
                if (str2 == null) {
                    this.schemeMap.put(str, NO_RESULT);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (str2 == null) {
            this.holder.m14309c().sendAmdcRequest(str, false);
            return str2;
        }
        if (NO_RESULT.equals(str2)) {
            return null;
        }
        return str2;
    }

    public String getUnitByHost(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return this.unitMap.get(str);
    }

    public void setHolder(StrategyInfoHolder strategyInfoHolder) {
        this.holder = strategyInfoHolder;
    }

    public void update(AbstractC3054j.d dVar) {
        if (dVar.f11153b == null) {
            return;
        }
        synchronized (this) {
            TreeMap treeMap = null;
            int i11 = 0;
            while (true) {
                try {
                    AbstractC3054j.b[] bVarArr = dVar.f11153b;
                    if (i11 >= bVarArr.length) {
                        break;
                    }
                    AbstractC3054j.b bVar = bVarArr[i11];
                    if (bVar.f11147j) {
                        this.schemeMap.remove(bVar.f11138a);
                    } else if (bVar.f11141d != null) {
                        if (treeMap == null) {
                            treeMap = new TreeMap();
                        }
                        treeMap.put(bVar.f11138a, bVar.f11141d);
                    } else {
                        if (OConstant.HTTP.equalsIgnoreCase(bVar.f11140c) || "https".equalsIgnoreCase(bVar.f11140c)) {
                            this.schemeMap.put(bVar.f11138a, bVar.f11140c);
                        } else {
                            this.schemeMap.put(bVar.f11138a, NO_RESULT);
                        }
                        if (TextUtils.isEmpty(bVar.f11142e)) {
                            this.unitMap.remove(bVar.f11138a);
                        } else {
                            this.unitMap.put(bVar.f11138a, bVar.f11142e);
                        }
                    }
                    i11++;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            if (treeMap != null) {
                for (Map.Entry entry : treeMap.entrySet()) {
                    String str = (String) entry.getValue();
                    if (this.schemeMap.containsKey(str)) {
                        this.schemeMap.put(entry.getKey(), this.schemeMap.get(str));
                    } else {
                        this.schemeMap.put(entry.getKey(), NO_RESULT);
                    }
                }
            }
        }
        if (ALog.m14361g(1)) {
            ALog.m14357c("awcn.StrategyConfig", "", null, "SchemeMap", this.schemeMap.toString());
            ALog.m14357c("awcn.StrategyConfig", "", null, "UnitMap", this.unitMap.toString());
        }
    }
}
