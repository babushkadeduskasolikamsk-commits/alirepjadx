package kb0;

import ab0.C0172a;
import android.os.Handler;
import anetwork.network.cache.RpcCache;
import hb0.AbstractC15092a;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.mtop.common.InterfaceC19218b;
import mtopsdk.mtop.common.MtopCacheEvent;
import mtopsdk.mtop.common.MtopCallback$MtopCacheListener;
import mtopsdk.mtop.domain.MtopResponse;
import mtopsdk.mtop.domain.ResponseSource;
import mtopsdk.mtop.util.C19231e;
import ya0.AbstractC23171c;
import yb0.C23175a;

/* renamed from: kb0.d */
/* loaded from: classes6.dex */
public class C17722d implements InterfaceC17724f {

    /* renamed from: kb0.d$a */
    public class a implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC19218b f52573a;

        /* renamed from: b */
        public final /* synthetic */ MtopCacheEvent f52574b;

        /* renamed from: c */
        public final /* synthetic */ Object f52575c;

        /* renamed from: d */
        public final /* synthetic */ String f52576d;

        public a(InterfaceC19218b interfaceC19218b, MtopCacheEvent mtopCacheEvent, Object obj, String str) {
            this.f52573a = interfaceC19218b;
            this.f52574b = mtopCacheEvent;
            this.f52575c = obj;
            this.f52576d = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                ((MtopCallback$MtopCacheListener) this.f52573a).onCached(this.f52574b, this.f52575c);
            } catch (Exception e11) {
                TBSdkLog.m61548f("mtopsdk.ExpiredCacheParser", this.f52576d, "do onCached callback error.", e11);
            }
        }
    }

    @Override // kb0.InterfaceC17724f
    /* renamed from: a */
    public void mo57693a(ResponseSource responseSource, Handler handler) {
        String str = responseSource.seqNo;
        if (TBSdkLog.m61552j(TBSdkLog.LogEnable.InfoEnable)) {
            TBSdkLog.m61551i("mtopsdk.ExpiredCacheParser", str, "[parse]ExpiredCacheParser parse called");
        }
        C0172a c0172a = responseSource.mtopContext;
        C19231e c19231e = c0172a.f435g;
        c19231e.f56248p = 2;
        c19231e.f56183D = c19231e.m61695j();
        RpcCache rpcCache = responseSource.rpcCache;
        MtopResponse mtopResponseM57692c = AbstractC17720b.m57692c(rpcCache, c0172a.f430b);
        mtopResponseM57692c.setSource(MtopResponse.ResponseSource.EXPIRED_CACHE);
        c19231e.f56185E = c19231e.m61695j();
        mtopResponseM57692c.setMtopStat(c19231e);
        InterfaceC19218b interfaceC19218b = c0172a.f433e;
        Object obj = c0172a.f432d.reqContext;
        if (interfaceC19218b instanceof MtopCallback$MtopCacheListener) {
            MtopCacheEvent mtopCacheEvent = new MtopCacheEvent(mtopResponseM57692c);
            mtopCacheEvent.seqNo = str;
            c19231e.f56181C = c19231e.m61695j();
            AbstractC17720b.m57690a(c19231e, mtopResponseM57692c);
            if (!c0172a.f432d.skipCacheCallback) {
                AbstractC15092a.m52689d(handler, new a(interfaceC19218b, mtopCacheEvent, obj, str), c0172a.f436h.hashCode());
            }
        }
        c19231e.f56248p = 3;
        C23175a c23175a = c0172a.f439k;
        if (c23175a != null) {
            if (AbstractC23171c.m73458e(rpcCache.lastModified)) {
                c23175a.m73462b("if-modified-since", rpcCache.lastModified);
            }
            if (AbstractC23171c.m73458e(rpcCache.etag)) {
                c23175a.m73462b("if-none-match", rpcCache.etag);
            }
        }
        responseSource.cacheResponse = mtopResponseM57692c;
    }
}
