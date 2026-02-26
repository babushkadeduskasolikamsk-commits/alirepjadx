package androidx.paging;

import kotlin.Metadata;
import kotlin.Pair;

/* loaded from: classes3.dex */
public abstract class AccessorState {

    @Metadata(m57989bv = {1, 0, 3}, m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m57991d2 = {"Landroidx/paging/AccessorState$BlockState;", "", "(Ljava/lang/String;I)V", "UNBLOCKED", "COMPLETED", "REQUIRES_REFRESH", "paging-common"}, m57992k = 1, m57993mv = {1, 4, 2})
    public enum BlockState {
        UNBLOCKED,
        COMPLETED,
        REQUIRES_REFRESH
    }

    /* renamed from: androidx.paging.AccessorState$a */
    public static final class C2269a {
        /* renamed from: a */
        public abstract LoadType m10933a();
    }

    /* renamed from: a */
    public abstract boolean m10926a(LoadType loadType, C2354e1 c2354e1);

    /* renamed from: b */
    public abstract void m10927b();

    /* renamed from: c */
    public abstract void m10928c(LoadType loadType);

    /* renamed from: d */
    public abstract C2402r m10929d();

    /* renamed from: e */
    public abstract Pair m10930e();

    /* renamed from: f */
    public abstract C2354e1 m10931f();

    /* renamed from: g */
    public abstract void m10932g(LoadType loadType, BlockState blockState);
}
