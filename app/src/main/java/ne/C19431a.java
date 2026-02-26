package ne;

import com.p117my.tracker.MyTracker;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p364kf.C17759a;
import s30.C21415i;

/* renamed from: ne.a */
/* loaded from: classes4.dex */
public final class C19431a {

    /* renamed from: c */
    public static final a f57043c = new a(null);

    /* renamed from: a */
    public final String f57044a;

    /* renamed from: b */
    public final Map f57045b;

    /* renamed from: ne.a$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final C19431a m62327a(Map parameters) {
            Intrinsics.checkNotNullParameter(parameters, "parameters");
            Object obj = parameters.get("mt_event_name");
            return new C19431a(obj != null ? obj.toString() : null, m62328b(parameters), null);
        }

        /* renamed from: b */
        public final Map m62328b(Map map) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Object obj = map.get("mt_params");
            Map map2 = obj instanceof Map ? (Map) obj : null;
            if (map2 != null) {
                for (Map.Entry entry : map2.entrySet()) {
                    linkedHashMap.put(String.valueOf(entry.getKey()), String.valueOf(entry.getValue()));
                }
            }
            return linkedHashMap;
        }

        public a() {
        }
    }

    public /* synthetic */ C19431a(String str, Map map, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, map);
    }

    /* renamed from: a */
    public final Object m62326a() {
        Object objM74317constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            if (C17759a.m57873y()) {
                MyTracker.trackEvent(this.f57044a, this.f57045b);
                MyTracker.flush();
            }
            objM74317constructorimpl = Result.m74317constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM74317constructorimpl = Result.m74317constructorimpl(ResultKt.createFailure(th2));
        }
        Throwable thM74320exceptionOrNullimpl = Result.m74320exceptionOrNullimpl(objM74317constructorimpl);
        if (thM74320exceptionOrNullimpl != null) {
            C21415i.m68740b().m68743e(thM74320exceptionOrNullimpl);
        }
        return objM74317constructorimpl;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!Intrinsics.areEqual(C19431a.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.aliexpress.aer.core.analytics.aer.event.MyTrackerAnalyticsEvent");
        C19431a c19431a = (C19431a) obj;
        return Intrinsics.areEqual(this.f57044a, c19431a.f57044a) && Intrinsics.areEqual(this.f57045b, c19431a.f57045b);
    }

    public int hashCode() {
        String str = this.f57044a;
        return ((str != null ? str.hashCode() : 0) * 31) + this.f57045b.hashCode();
    }

    public C19431a(String str, Map map) {
        this.f57044a = str;
        this.f57045b = map;
    }
}
