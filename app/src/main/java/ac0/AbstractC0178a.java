package ac0;

import android.text.TextUtils;
import anetwork.channel.statist.StatisticData;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import mtopsdk.network.domain.NetworkStats;
import mtopsdk.network.domain.ParcelableRequestBodyImpl;
import mtopsdk.network.impl.ParcelableRequestBodyEntry;
import p010a6.C0120a;
import p010a6.C0124e;
import p616t5.InterfaceC21766l;
import ya0.AbstractC23171c;
import yb0.C23175a;

/* renamed from: ac0.a */
/* loaded from: classes6.dex */
public abstract class AbstractC0178a {
    /* renamed from: a */
    public static NetworkStats m597a(StatisticData statisticData) {
        if (statisticData == null) {
            return null;
        }
        NetworkStats networkStats = new NetworkStats();
        networkStats.resultCode = statisticData.resultCode;
        networkStats.isRequestSuccess = statisticData.isRequestSuccess;
        networkStats.host = statisticData.host;
        networkStats.ip_port = statisticData.ip_port;
        networkStats.connectionType = statisticData.connectionType;
        networkStats.isSSL = statisticData.isSSL;
        networkStats.oneWayTime_ANet = statisticData.oneWayTime_ANet;
        networkStats.processTime = statisticData.processTime;
        networkStats.firstDataTime = statisticData.firstDataTime;
        networkStats.sendWaitTime = statisticData.sendBeforeTime;
        networkStats.recDataTime = statisticData.recDataTime;
        networkStats.sendSize = statisticData.sendSize;
        networkStats.recvSize = statisticData.totalSize;
        networkStats.serverRT = statisticData.serverRT;
        networkStats.dataSpeed = statisticData.dataSpeed;
        networkStats.retryTimes = statisticData.retryTime;
        return networkStats;
    }

    /* renamed from: b */
    public static InterfaceC21766l m598b(C23175a c23175a) {
        C0124e c0124e = new C0124e(c23175a.f68789a);
        c0124e.mo424d(c23175a.f68793e);
        c0124e.mo443w(c23175a.f68796h);
        c0124e.mo423c(c23175a.f68794f);
        c0124e.mo438r(c23175a.f68795g);
        if (TextUtils.isEmpty(c23175a.f68798j)) {
            c0124e.mo436p(c23175a.f68797i);
        } else {
            c0124e.mo434n(c23175a.f68798j);
        }
        c0124e.mo426f("f-pTraceId", c23175a.f68800l);
        c0124e.setMethod(c23175a.f68790b);
        c0124e.mo442v(m599c(c23175a.f68791c));
        c0124e.mo426f("APPKEY", c23175a.f68799k);
        c0124e.mo426f("AuthCode", c23175a.f68801m);
        c0124e.mo429i(c23175a.f68807s);
        if (!TextUtils.isEmpty(c23175a.f68805q)) {
            c0124e.mo426f("f-traceId", c23175a.f68805q);
        }
        Map map = c23175a.f68806r;
        if (map != null && !map.isEmpty()) {
            c0124e.setTraceContext(c23175a.f68806r);
        }
        int i11 = c23175a.f68802n;
        if (i11 == 0) {
            c0124e.mo426f("ENVIRONMENT", "online");
        } else if (i11 == 1) {
            c0124e.mo426f("ENVIRONMENT", "pre");
        } else if (i11 == 2) {
            c0124e.mo426f("ENVIRONMENT", "test");
        }
        if ("POST".equalsIgnoreCase(c23175a.f68790b)) {
            ParcelableRequestBodyImpl parcelableRequestBodyImpl = (ParcelableRequestBodyImpl) c23175a.f68792d;
            c0124e.mo435o(new ParcelableRequestBodyEntry(parcelableRequestBodyImpl));
            c0124e.addHeader("Content-Type", parcelableRequestBodyImpl.m61709b());
            long jMo61708a = parcelableRequestBodyImpl.mo61708a();
            if (jMo61708a > 0) {
                c0124e.addHeader("Content-Length", String.valueOf(jMo61708a));
            }
        }
        return c0124e;
    }

    /* renamed from: c */
    public static List m599c(Map map) {
        if (map == null || map.size() < 1) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : map.entrySet()) {
            if (entry != null && AbstractC23171c.m73458e((String) entry.getKey())) {
                arrayList.add(new C0120a((String) entry.getKey(), (String) entry.getValue()));
            }
        }
        return arrayList;
    }
}
