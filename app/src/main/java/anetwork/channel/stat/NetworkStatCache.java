package anetwork.channel.stat;

import anetwork.channel.statist.StatisticData;
import java.util.LinkedHashMap;
import java.util.Map;
import p315j$.util.DesugarCollections;
import p601s5.AbstractC21441n;

/* loaded from: classes3.dex */
public class NetworkStatCache implements InterfaceC3075a {

    /* renamed from: a */
    public Map f11222a;

    /* renamed from: anetwork.channel.stat.NetworkStatCache$a */
    public static class C3074a {

        /* renamed from: a */
        public static NetworkStatCache f11223a = new NetworkStatCache();
    }

    /* renamed from: b */
    public static NetworkStatCache m14437b() {
        return C3074a.f11223a;
    }

    @Override // anetwork.channel.stat.InterfaceC3075a
    /* renamed from: a */
    public void mo14438a(String str, StatisticData statisticData) {
        if (AbstractC21441n.m68857f(str)) {
            return;
        }
        StringBuilder sb2 = new StringBuilder(48);
        sb2.append("{\"oneWayTime\" : ");
        sb2.append(statisticData.oneWayTime_ANet);
        sb2.append(", \"totalSize\" : ");
        sb2.append(statisticData.totalSize);
        sb2.append("}");
        this.f11222a.put(str, sb2.toString());
    }

    @Override // anetwork.channel.stat.InterfaceC3075a
    public String get(String str) {
        return (String) this.f11222a.get(str);
    }

    public NetworkStatCache() {
        this.f11222a = DesugarCollections.synchronizedMap(new LinkedHashMap<String, String>() { // from class: anetwork.channel.stat.NetworkStatCache.1
            @Override // java.util.LinkedHashMap
            public boolean removeEldestEntry(Map.Entry<String, String> entry) {
                return size() > 100;
            }
        });
    }
}
