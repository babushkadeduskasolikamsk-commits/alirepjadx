package kb0;

import ab0.C0172a;
import android.os.Handler;
import hb0.AbstractC15092a;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.mtop.common.InterfaceC19218b;
import mtopsdk.mtop.common.MtopCacheEvent;
import mtopsdk.mtop.common.MtopCallback$MtopCacheListener;
import mtopsdk.mtop.common.MtopNetworkProp;
import mtopsdk.mtop.domain.MtopRequest;
import mtopsdk.mtop.domain.MtopResponse;
import mtopsdk.mtop.domain.ResponseSource;
import mtopsdk.mtop.util.C19231e;

/* renamed from: kb0.e */
/* loaded from: classes6.dex */
public class C17723e implements InterfaceC17724f {

    /* renamed from: kb0.e$a */
    public class a implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC19218b f52578a;

        /* renamed from: b */
        public final /* synthetic */ MtopCacheEvent f52579b;

        /* renamed from: c */
        public final /* synthetic */ Object f52580c;

        /* renamed from: d */
        public final /* synthetic */ String f52581d;

        public a(InterfaceC19218b interfaceC19218b, MtopCacheEvent mtopCacheEvent, Object obj, String str) {
            this.f52578a = interfaceC19218b;
            this.f52579b = mtopCacheEvent;
            this.f52580c = obj;
            this.f52581d = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                ((MtopCallback$MtopCacheListener) this.f52578a).onCached(this.f52579b, this.f52580c);
            } catch (Exception e11) {
                TBSdkLog.m61548f("mtopsdk.FreshCacheParser", this.f52581d, "do onCached callback error.", e11);
            }
        }
    }

    @Override // kb0.InterfaceC17724f
    /* renamed from: a */
    public void mo57693a(ResponseSource responseSource, Handler handler) {
        String str = responseSource.seqNo;
        if (TBSdkLog.m61552j(TBSdkLog.LogEnable.InfoEnable)) {
            TBSdkLog.m61551i("mtopsdk.FreshCacheParser", str, "[parse]FreshCacheParser parse called");
        }
        responseSource.requireConnection = false;
        C0172a c0172a = responseSource.mtopContext;
        MtopRequest mtopRequest = c0172a.f430b;
        C19231e c19231e = c0172a.f435g;
        c19231e.f56248p = 1;
        c19231e.f56183D = c19231e.m61695j();
        MtopResponse mtopResponseM57692c = AbstractC17720b.m57692c(responseSource.rpcCache, mtopRequest);
        mtopResponseM57692c.setSource(MtopResponse.ResponseSource.FRESH_CACHE);
        c19231e.f56185E = c19231e.m61695j();
        mtopResponseM57692c.setMtopStat(c19231e);
        responseSource.cacheResponse = mtopResponseM57692c;
        c19231e.f56181C = c19231e.m61695j();
        MtopNetworkProp mtopNetworkProp = c0172a.f432d;
        if (mtopNetworkProp.forceRefreshCache) {
            responseSource.requireConnection = true;
            InterfaceC19218b interfaceC19218b = c0172a.f433e;
            if (interfaceC19218b instanceof MtopCallback$MtopCacheListener) {
                Object obj = mtopNetworkProp.reqContext;
                MtopCacheEvent mtopCacheEvent = new MtopCacheEvent(mtopResponseM57692c);
                mtopCacheEvent.seqNo = str;
                AbstractC17720b.m57690a(c19231e, mtopResponseM57692c);
                if (!c0172a.f432d.skipCacheCallback) {
                    AbstractC15092a.m52689d(handler, new a(interfaceC19218b, mtopCacheEvent, obj, str), c0172a.f436h.hashCode());
                }
                c19231e.f56248p = 3;
            }
        }
    }
}
