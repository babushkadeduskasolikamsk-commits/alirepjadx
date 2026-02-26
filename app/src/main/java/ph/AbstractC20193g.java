package ph;

import com.aliexpress.aer.core.network.model.request.RequestBuilder;
import gh.AbstractC14852e;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: ph.g */
/* loaded from: classes.dex */
public abstract class AbstractC20193g {
    /* renamed from: e */
    public static final void m64668e(AbstractC14852e abstractC14852e, final Map headers) {
        Intrinsics.checkNotNullParameter(abstractC14852e, "<this>");
        Intrinsics.checkNotNullParameter(headers, "headers");
        abstractC14852e.m52098a(new Function1() { // from class: ph.e
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AbstractC20193g.m64670g(headers, (RequestBuilder) obj);
            }
        });
    }

    /* renamed from: f */
    public static final void m64669f(AbstractC14852e abstractC14852e, final Pair... headers) {
        Intrinsics.checkNotNullParameter(abstractC14852e, "<this>");
        Intrinsics.checkNotNullParameter(headers, "headers");
        abstractC14852e.m52098a(new Function1() { // from class: ph.c
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AbstractC20193g.m64671h(headers, (RequestBuilder) obj);
            }
        });
    }

    /* renamed from: g */
    public static final Unit m64670g(Map map, RequestBuilder configure) {
        Intrinsics.checkNotNullParameter(configure, "$this$configure");
        configure.headers(map);
        return Unit.INSTANCE;
    }

    /* renamed from: h */
    public static final Unit m64671h(Pair[] pairArr, RequestBuilder configure) {
        Intrinsics.checkNotNullParameter(configure, "$this$configure");
        configure.headers(MapsKt.toMap(pairArr));
        return Unit.INSTANCE;
    }

    /* renamed from: i */
    public static final void m64672i(AbstractC14852e abstractC14852e, final Map params) {
        Intrinsics.checkNotNullParameter(abstractC14852e, "<this>");
        Intrinsics.checkNotNullParameter(params, "params");
        abstractC14852e.m52098a(new Function1() { // from class: ph.d
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AbstractC20193g.m64674k(params, (RequestBuilder) obj);
            }
        });
    }

    /* renamed from: j */
    public static final void m64673j(AbstractC14852e abstractC14852e, final Pair... params) {
        Intrinsics.checkNotNullParameter(abstractC14852e, "<this>");
        Intrinsics.checkNotNullParameter(params, "params");
        abstractC14852e.m52098a(new Function1() { // from class: ph.f
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AbstractC20193g.m64675l(params, (RequestBuilder) obj);
            }
        });
    }

    /* renamed from: k */
    public static final Unit m64674k(Map map, RequestBuilder configure) {
        Intrinsics.checkNotNullParameter(configure, "$this$configure");
        configure.params(map);
        return Unit.INSTANCE;
    }

    /* renamed from: l */
    public static final Unit m64675l(Pair[] pairArr, RequestBuilder configure) {
        Intrinsics.checkNotNullParameter(configure, "$this$configure");
        configure.params(MapsKt.toMap(pairArr));
        return Unit.INSTANCE;
    }
}
