package cf;

import com.p129ut.mini.UTAnalytics;
import com.p129ut.mini.UTTracker;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import p186ef.AbstractC14229b;
import p645ue.AbstractC22211b;

/* renamed from: cf.c */
/* loaded from: classes.dex */
public final class C3677c {

    /* renamed from: a */
    public static final C3677c f12547a = new C3677c();

    /* renamed from: b */
    public static final Lazy f12548b = LazyKt.lazy(new Function0() { // from class: cf.b
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return C3677c.m15905d();
        }
    });

    /* renamed from: d */
    public static final UTTracker m15905d() {
        return UTAnalytics.getInstance().getDefaultTracker();
    }

    /* renamed from: b */
    public final UTTracker m15906b() {
        return (UTTracker) f12548b.getValue();
    }

    /* renamed from: c */
    public final void m15907c(C3675a event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Map<String, String> mapMutableMapOf = MapsKt.mutableMapOf(TuplesKt.m57998to("ARG1", event.m15895a()), TuplesKt.m57998to("EVENTID", event.m15898d()), TuplesKt.m57998to("PAGE", event.m15896b()));
        mapMutableMapOf.putAll(AbstractC22211b.m70842a(event.m15897c()));
        try {
            Result.Companion companion = Result.INSTANCE;
            m15906b().send(mapMutableMapOf);
            Result.m74317constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m74317constructorimpl(ResultKt.createFailure(th2));
        }
    }

    /* renamed from: e */
    public final void m15908e(Map params) {
        Intrinsics.checkNotNullParameter(params, "params");
        String strM50294c = AbstractC14229b.m50294c(params);
        if (strM50294c == null) {
            return;
        }
        m15906b().updateNextPageUtparamCnt(strM50294c);
    }

    /* renamed from: f */
    public final void m15909f(Map params) {
        Intrinsics.checkNotNullParameter(params, "params");
        String strM50294c = AbstractC14229b.m50294c(params);
        if (strM50294c == null) {
            return;
        }
        m15906b().updateNextPageUtparam(strM50294c);
    }
}
