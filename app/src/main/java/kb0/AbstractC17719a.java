package kb0;

import anetwork.network.cache.RpcCache;

/* renamed from: kb0.a */
/* loaded from: classes6.dex */
public abstract class AbstractC17719a {

    /* renamed from: kb0.a$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f52572a;

        static {
            int[] iArr = new int[RpcCache.CacheStatus.values().length];
            f52572a = iArr;
            try {
                iArr[RpcCache.CacheStatus.FRESH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f52572a[RpcCache.CacheStatus.NEED_UPDATE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* renamed from: a */
    public static InterfaceC17724f m57689a(RpcCache.CacheStatus cacheStatus) {
        if (cacheStatus == null) {
            return new C17721c();
        }
        int i11 = a.f52572a[cacheStatus.ordinal()];
        return i11 != 1 ? i11 != 2 ? new C17721c() : new C17722d() : new C17723e();
    }
}
