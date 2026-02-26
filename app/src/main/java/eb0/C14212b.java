package eb0;

import ab0.C0172a;
import android.content.Context;
import bb0.InterfaceC3342a;
import bb0.InterfaceC3343b;
import java.util.List;
import java.util.Map;
import jb0.InterfaceC17481a;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.mtop.cache.domain.ApiCacheDo;
import mtopsdk.mtop.domain.MtopResponse;
import mtopsdk.mtop.domain.ResponseSource;
import nb0.C19421d;
import p315j$.util.concurrent.ConcurrentHashMap;
import ya0.AbstractC23169a;
import ya0.AbstractC23171c;
import za0.C23378a;

/* renamed from: eb0.b */
/* loaded from: classes3.dex */
public class C14212b implements InterfaceC3343b, InterfaceC3342a {

    /* renamed from: a */
    public static final Map f42024a = new ConcurrentHashMap(2);

    @Override // bb0.InterfaceC3342a
    /* renamed from: a */
    public String mo15106a(C0172a c0172a) {
        if (C19421d.m62241o().f57011a != null) {
            String key = c0172a.f430b.getKey();
            if (C19421d.m62241o().f57011a.contains(key)) {
                if (TBSdkLog.m61552j(TBSdkLog.LogEnable.InfoEnable)) {
                    TBSdkLog.m61551i("mtopsdk.CacheDuplexFilter", c0172a.f436h, "apiKey in degradeApiCacheList,apiKey=" + key);
                }
                return "CONTINUE";
            }
        }
        MtopResponse mtopResponse = c0172a.f431c;
        ResponseSource responseSource = c0172a.f438j;
        if (mtopResponse.isApiSuccess() && responseSource != null) {
            Map<String, List<String>> headerFields = mtopResponse.getHeaderFields();
            InterfaceC17481a interfaceC17481a = responseSource.cacheManager;
            if (interfaceC17481a.mo57139f(c0172a.f439k, headerFields)) {
                interfaceC17481a.mo57136c(responseSource.getCacheKey(), responseSource.getCacheBlock(), mtopResponse);
                m50271c(c0172a, mtopResponse, responseSource.getCacheBlock(), headerFields);
            }
        }
        return "CONTINUE";
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x003d  */
    @Override // bb0.InterfaceC3343b
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String mo15107b(ab0.C0172a r9) {
        /*
            Method dump skipped, instructions count: 245
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: eb0.C14212b.mo15107b(ab0.a):java.lang.String");
    }

    /* renamed from: c */
    public final void m50271c(C0172a c0172a, MtopResponse mtopResponse, String str, Map map) {
        String strM73452b = AbstractC23169a.m73452b(map, "cache-control");
        if (AbstractC23171c.m73456c(strM73452b)) {
            return;
        }
        C23378a c23378aM74001e = C23378a.m74001e();
        String api = mtopResponse.getApi();
        String v11 = mtopResponse.getV();
        String strM73455b = AbstractC23171c.m73455b(api, v11);
        ApiCacheDo apiCacheDoM74003d = c23378aM74001e.m74003d(strM73455b);
        Context context = c0172a.f429a.m61607h().f56980e;
        if (apiCacheDoM74003d != null) {
            if (strM73452b.equals(apiCacheDoM74003d.cacheControlHeader)) {
                return;
            }
            c23378aM74001e.m74006h(strM73452b, apiCacheDoM74003d);
            c23378aM74001e.m74008j(context, c0172a.f436h);
            return;
        }
        ApiCacheDo apiCacheDo = new ApiCacheDo(api, v11, str);
        c23378aM74001e.m74006h(strM73452b, apiCacheDo);
        c23378aM74001e.m74002c(strM73455b, apiCacheDo);
        c23378aM74001e.m74008j(context, c0172a.f436h);
    }

    @Override // bb0.InterfaceC3344c
    public String getName() {
        return "mtopsdk.CacheDuplexFilter";
    }
}
