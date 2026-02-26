package kb0;

import android.os.Handler;
import anetwork.network.cache.RpcCache;
import hb0.AbstractC15092a;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.mtop.domain.MtopRequest;
import mtopsdk.mtop.domain.MtopResponse;
import mtopsdk.mtop.domain.ResponseSource;
import mtopsdk.mtop.util.C19231e;
import ya0.AbstractC23169a;

/* renamed from: kb0.b */
/* loaded from: classes6.dex */
public abstract class AbstractC17720b {
    /* renamed from: a */
    public static void m57690a(C19231e c19231e, MtopResponse mtopResponse) {
        C19231e c19231e2;
        if (c19231e == null || mtopResponse == null) {
            return;
        }
        try {
            c19231e2 = (C19231e) c19231e.clone();
        } catch (Exception e11) {
            if (TBSdkLog.m61552j(TBSdkLog.LogEnable.ErrorEnable)) {
                TBSdkLog.m61548f("mtopsdk.CacheStatusHandler", c19231e.f56217V, "[finishMtopStatisticsOnCache] clone MtopStatistics error.", e11);
            }
            c19231e2 = null;
        }
        if (c19231e2 != null) {
            mtopResponse.setMtopStat(c19231e2);
            c19231e2.f56225Z = AbstractC23169a.m73452b(mtopResponse.getHeaderFields(), "x-s-traceid");
            c19231e2.f56256t = mtopResponse.getResponseCode();
            c19231e2.f56258u = mtopResponse.getRetCode();
            c19231e2.m61703s();
        }
    }

    /* renamed from: b */
    public static void m57691b(ResponseSource responseSource, Handler handler) {
        if (responseSource == null) {
            return;
        }
        RpcCache rpcCache = responseSource.rpcCache;
        if (rpcCache != null) {
            AbstractC17719a.m57689a(rpcCache.cacheStatus).mo57693a(responseSource, handler);
        } else {
            TBSdkLog.m61551i("mtopsdk.CacheStatusHandler", responseSource.seqNo, "[handleCacheStatus]Didn't  hit local cache ");
        }
    }

    /* renamed from: c */
    public static MtopResponse m57692c(RpcCache rpcCache, MtopRequest mtopRequest) {
        MtopResponse mtopResponse = new MtopResponse();
        mtopResponse.setApi(mtopRequest.getApiName());
        mtopResponse.setV(mtopRequest.getVersion());
        mtopResponse.setBytedata(rpcCache.body);
        mtopResponse.setHeaderFields(rpcCache.header);
        mtopResponse.setResponseCode(200);
        AbstractC15092a.m52688c(mtopResponse);
        return mtopResponse;
    }
}
