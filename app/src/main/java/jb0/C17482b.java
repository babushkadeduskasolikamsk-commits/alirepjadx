package jb0;

import anetwork.network.cache.RpcCache;
import dc0.AbstractC14009a;
import java.util.List;
import java.util.Map;
import mtopsdk.common.util.AbstractC19213c;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.mtop.cache.domain.ApiCacheDo;
import mtopsdk.mtop.common.InterfaceC19218b;
import mtopsdk.mtop.domain.MtopResponse;
import nb0.AbstractC19420c;
import nb0.C19421d;
import p241g6.InterfaceC14758b;
import ya0.AbstractC23169a;
import ya0.AbstractC23171c;
import yb0.C23175a;
import za0.C23378a;

/* renamed from: jb0.b */
/* loaded from: classes6.dex */
public class C17482b implements InterfaceC17481a {

    /* renamed from: a */
    public InterfaceC14758b f50535a;

    public C17482b(InterfaceC14758b interfaceC14758b) {
        this.f50535a = interfaceC14758b;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:17:0x003c  */
    @Override // jb0.InterfaceC17481a
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String mo57134a(ab0.C0172a r13) {
        /*
            Method dump skipped, instructions count: 384
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: jb0.C17482b.mo57134a(ab0.a):java.lang.String");
    }

    @Override // jb0.InterfaceC17481a
    /* renamed from: b */
    public String mo57135b(String str) {
        ApiCacheDo apiCacheDoM74003d;
        String str2;
        return (AbstractC23171c.m73456c(str) || (apiCacheDoM74003d = C23378a.m74001e().m74003d(str)) == null || (str2 = apiCacheDoM74003d.blockName) == null) ? "" : str2;
    }

    @Override // jb0.InterfaceC17481a
    /* renamed from: c */
    public boolean mo57136c(String str, String str2, MtopResponse mtopResponse) {
        if (this.f50535a == null) {
            return false;
        }
        RpcCache rpcCache = new RpcCache();
        rpcCache.header = mtopResponse.getHeaderFields();
        rpcCache.body = mtopResponse.getBytedata();
        return this.f50535a.mo51919b(str, str2, m57141h(mtopResponse.getMtopStat() != null ? mtopResponse.getMtopStat().f56217V : "", rpcCache));
    }

    @Override // jb0.InterfaceC17481a
    /* renamed from: d */
    public boolean mo57137d(C23175a c23175a, InterfaceC19218b interfaceC19218b) {
        if (!C19421d.m62241o().m62243B()) {
            TBSdkLog.m61551i("mtopsdk.CacheManagerImpl", c23175a.f68793e, "[isNeedReadCache]GlobalCacheSwitch=false,Don't read local cache.");
            return false;
        }
        if (c23175a != null && "GET".equalsIgnoreCase(c23175a.f68790b)) {
            return !"no-cache".equalsIgnoreCase(c23175a.m73461a("cache-control"));
        }
        return false;
    }

    @Override // jb0.InterfaceC17481a
    /* renamed from: e */
    public RpcCache mo57138e(String str, String str2, String str3) {
        InterfaceC14758b interfaceC14758b = this.f50535a;
        if (interfaceC14758b == null) {
            return null;
        }
        RpcCache rpcCache = interfaceC14758b.get(str, str2);
        return rpcCache != null ? m57140g(str3, rpcCache) : rpcCache;
    }

    @Override // jb0.InterfaceC17481a
    /* renamed from: f */
    public boolean mo57139f(C23175a c23175a, Map map) {
        if (!C19421d.m62241o().m62243B()) {
            TBSdkLog.m61551i("mtopsdk.CacheManagerImpl", c23175a.f68793e, "[isNeedWriteCache]GlobalCacheSwitch=false,Don't write local cache.");
            return false;
        }
        if (!"GET".equalsIgnoreCase(c23175a.f68790b) || map == null) {
            return false;
        }
        String strM73452b = AbstractC23169a.m73452b(map, "cache-control");
        if (strM73452b != null && strM73452b.contains("no-cache")) {
            return false;
        }
        String strM73452b2 = AbstractC23169a.m73452b(map, "last-modified");
        String strM73452b3 = AbstractC23169a.m73452b(map, "MTOP-XETag");
        if (strM73452b3 == null) {
            strM73452b3 = AbstractC23169a.m73452b(map, "etag");
        }
        return (strM73452b == null && strM73452b2 == null && strM73452b3 == null) ? false : true;
    }

    /* renamed from: g */
    public final RpcCache m57140g(String str, RpcCache rpcCache) {
        if (rpcCache == null) {
            return rpcCache;
        }
        if (rpcCache.body == null) {
            rpcCache.cacheStatus = RpcCache.CacheStatus.TIMEOUT;
            return rpcCache;
        }
        String str2 = rpcCache.lastModified;
        if (str2 == null && rpcCache.etag == null) {
            if (rpcCache.offline) {
                rpcCache.cacheStatus = RpcCache.CacheStatus.NEED_UPDATE;
                return rpcCache;
            }
            rpcCache.cacheStatus = RpcCache.CacheStatus.TIMEOUT;
            return rpcCache;
        }
        if (AbstractC23171c.m73458e(str2)) {
            long j11 = rpcCache.cacheCreateTime;
            long j12 = rpcCache.maxAge;
            long jM62239a = AbstractC19420c.m62239a();
            if (jM62239a >= j11 && jM62239a <= j11 + j12) {
                rpcCache.cacheStatus = RpcCache.CacheStatus.FRESH;
            } else if (rpcCache.offline) {
                rpcCache.cacheStatus = RpcCache.CacheStatus.NEED_UPDATE;
            } else {
                rpcCache.cacheStatus = RpcCache.CacheStatus.TIMEOUT;
            }
            if (TBSdkLog.m61552j(TBSdkLog.LogEnable.InfoEnable)) {
                StringBuilder sb2 = new StringBuilder(128);
                sb2.append("[handleCacheValidation]cacheStatus=");
                sb2.append(rpcCache.cacheStatus);
                sb2.append(";lastModifiedStr=");
                sb2.append(rpcCache.lastModified);
                sb2.append(";lastModified=");
                sb2.append(j11);
                sb2.append(";maxAge=");
                sb2.append(j12);
                sb2.append(";currentTime=");
                sb2.append(jM62239a);
                sb2.append(";t_offset=");
                sb2.append(AbstractC14009a.m49576b());
                TBSdkLog.m61551i("mtopsdk.CacheManagerImpl", str, sb2.toString());
                return rpcCache;
            }
        } else if (AbstractC23171c.m73458e(rpcCache.etag)) {
            rpcCache.cacheStatus = RpcCache.CacheStatus.NEED_UPDATE;
        }
        return rpcCache;
    }

    /* renamed from: h */
    public final RpcCache m57141h(String str, RpcCache rpcCache) {
        Map<String, List<String>> map;
        if (rpcCache != null && (map = rpcCache.header) != null) {
            String strM73452b = AbstractC23169a.m73452b(map, "last-modified");
            String strM73452b2 = AbstractC23169a.m73452b(map, "cache-control");
            String strM73452b3 = AbstractC23169a.m73452b(map, "MTOP-XETag");
            if (strM73452b3 == null) {
                strM73452b3 = AbstractC23169a.m73452b(map, "etag");
            }
            if (strM73452b2 != null || strM73452b != null || strM73452b3 != null) {
                if (AbstractC23171c.m73458e(strM73452b2) && AbstractC23171c.m73458e(strM73452b)) {
                    rpcCache.lastModified = strM73452b;
                    rpcCache.cacheCreateTime = AbstractC19213c.m61569b(strM73452b);
                    String[] strArrSplit = strM73452b2.split(",");
                    if (strArrSplit != null) {
                        for (String str2 : strArrSplit) {
                            try {
                                if (str2.contains("max-age=")) {
                                    rpcCache.maxAge = Long.parseLong(str2.substring(8));
                                } else if ("of=on".equalsIgnoreCase(str2)) {
                                    rpcCache.offline = true;
                                }
                            } catch (Exception unused) {
                                TBSdkLog.m61560r("mtopsdk.CacheManagerImpl", str, "[handleResponseCacheFlag] parse cacheControlStr error." + strM73452b2);
                            }
                        }
                    }
                }
                if (AbstractC23171c.m73458e(strM73452b3)) {
                    rpcCache.etag = strM73452b3;
                }
            }
        }
        return rpcCache;
    }
}
