package mtopsdk.mtop.domain;

import ab0.C0172a;
import androidx.annotation.NonNull;
import anetwork.network.cache.RpcCache;
import java.io.Serializable;
import jb0.InterfaceC17481a;
import ya0.AbstractC23171c;

/* loaded from: classes6.dex */
public class ResponseSource implements Serializable {
    private String cacheBlock;
    private String cacheKey;
    public InterfaceC17481a cacheManager;
    public MtopResponse cacheResponse;
    public C0172a mtopContext;
    public String seqNo;
    public RpcCache rpcCache = null;
    public boolean requireConnection = true;

    public ResponseSource(@NonNull C0172a c0172a, @NonNull InterfaceC17481a interfaceC17481a) {
        this.mtopContext = c0172a;
        this.cacheManager = interfaceC17481a;
        this.seqNo = c0172a.f436h;
    }

    public String getCacheBlock() {
        if (AbstractC23171c.m73458e(this.cacheBlock)) {
            return this.cacheBlock;
        }
        String strMo57135b = this.cacheManager.mo57135b(this.mtopContext.f430b.getKey());
        this.cacheBlock = strMo57135b;
        return strMo57135b;
    }

    public String getCacheKey() {
        if (AbstractC23171c.m73458e(this.cacheKey)) {
            return this.cacheKey;
        }
        String strMo57134a = this.cacheManager.mo57134a(this.mtopContext);
        this.cacheKey = strMo57134a;
        return strMo57134a;
    }
}
