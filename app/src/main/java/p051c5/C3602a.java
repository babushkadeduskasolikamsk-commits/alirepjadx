package p051c5;

import android.taobao.windvane.jsbridge.api.WVFile;
import anet.channel.util.ALog;
import anetwork.channel.cache.Cache;
import com.taobao.alivfssdk.cache.AVFSCache;
import com.taobao.alivfssdk.cache.AVFSCacheConfig;
import com.taobao.alivfssdk.cache.AVFSCacheManager;
import com.taobao.alivfssdk.cache.IAVFSCache;
import p601s5.AbstractC21441n;

/* renamed from: c5.a */
/* loaded from: classes3.dex */
public class C3602a implements Cache {

    /* renamed from: a */
    public static boolean f12369a = true;

    /* renamed from: b */
    public static Object f12370b;

    /* renamed from: c */
    public static Object f12371c;

    /* renamed from: d */
    public static Object f12372d;

    static {
        try {
            f12370b = new a();
            f12371c = new b();
            f12372d = new c();
        } catch (ClassNotFoundException unused) {
            f12369a = false;
            ALog.m14365k("anet.AVFSCacheImpl", "no alivfs sdk!", null, new Object[0]);
        }
    }

    @Override // anetwork.channel.cache.Cache
    /* renamed from: a */
    public void mo14431a(String str, Cache.Entry entry) {
        if (f12369a) {
            try {
                IAVFSCache iAVFSCacheM15697b = m15697b();
                if (iAVFSCacheM15697b != null) {
                    iAVFSCacheM15697b.setObjectForKey(AbstractC21441n.m68859h(str), entry, (IAVFSCache.OnObjectSetCallback) f12370b);
                }
            } catch (Exception e11) {
                ALog.m14358d("anet.AVFSCacheImpl", "put cache failed", null, e11, new Object[0]);
            }
        }
    }

    /* renamed from: b */
    public final IAVFSCache m15697b() {
        AVFSCache aVFSCacheCacheForModule = AVFSCacheManager.getInstance().cacheForModule("networksdk.httpcache");
        if (aVFSCacheCacheForModule != null) {
            return aVFSCacheCacheForModule.getFileCache();
        }
        return null;
    }

    /* renamed from: c */
    public void m15698c() {
        AVFSCache aVFSCacheCacheForModule;
        if (f12369a && (aVFSCacheCacheForModule = AVFSCacheManager.getInstance().cacheForModule("networksdk.httpcache")) != null) {
            AVFSCacheConfig aVFSCacheConfig = new AVFSCacheConfig();
            aVFSCacheConfig.limitSize = Long.valueOf(WVFile.FILE_MAX_SIZE);
            aVFSCacheConfig.fileMemMaxSize = 1048576L;
            aVFSCacheCacheForModule.moduleConfig(aVFSCacheConfig);
        }
    }

    @Override // anetwork.channel.cache.Cache
    public void clear() {
        if (f12369a) {
            try {
                IAVFSCache iAVFSCacheM15697b = m15697b();
                if (iAVFSCacheM15697b != null) {
                    iAVFSCacheM15697b.removeAllObject((IAVFSCache.OnAllObjectRemoveCallback) f12372d);
                }
            } catch (Exception e11) {
                ALog.m14358d("anet.AVFSCacheImpl", "clear cache failed", null, e11, new Object[0]);
            }
        }
    }

    @Override // anetwork.channel.cache.Cache
    public Cache.Entry get(String str) {
        if (!f12369a) {
            return null;
        }
        try {
            IAVFSCache iAVFSCacheM15697b = m15697b();
            if (iAVFSCacheM15697b != null) {
                return (Cache.Entry) iAVFSCacheM15697b.objectForKey(AbstractC21441n.m68859h(str));
            }
        } catch (Exception e11) {
            ALog.m14358d("anet.AVFSCacheImpl", "get cache failed", null, e11, new Object[0]);
        }
        return null;
    }

    @Override // anetwork.channel.cache.Cache
    public void remove(String str) {
        if (f12369a) {
            try {
                IAVFSCache iAVFSCacheM15697b = m15697b();
                if (iAVFSCacheM15697b != null) {
                    iAVFSCacheM15697b.removeObjectForKey(AbstractC21441n.m68859h(str), (IAVFSCache.OnObjectRemoveCallback) f12371c);
                }
            } catch (Exception e11) {
                ALog.m14358d("anet.AVFSCacheImpl", "remove cache failed", null, e11, new Object[0]);
            }
        }
    }

    /* renamed from: c5.a$c */
    public static class c implements IAVFSCache.OnAllObjectRemoveCallback {
        @Override // com.taobao.alivfssdk.cache.IAVFSCache.OnAllObjectRemoveCallback
        public void onAllObjectRemoveCallback(boolean z11) {
        }
    }

    /* renamed from: c5.a$a */
    public static class a implements IAVFSCache.OnObjectSetCallback {
        @Override // com.taobao.alivfssdk.cache.IAVFSCache.OnObjectSetCallback
        public void onObjectSetCallback(String str, boolean z11) {
        }
    }

    /* renamed from: c5.a$b */
    public static class b implements IAVFSCache.OnObjectRemoveCallback {
        @Override // com.taobao.alivfssdk.cache.IAVFSCache.OnObjectRemoveCallback
        public void onObjectRemoveCallback(String str, boolean z11) {
        }
    }
}
