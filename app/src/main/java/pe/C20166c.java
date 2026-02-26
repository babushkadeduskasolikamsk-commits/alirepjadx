package pe;

import com.aliexpress.aer.core.analytics.C4824o;
import com.aliexpress.aer.core.analytics.C4825p;
import com.alipay.alipaysecuritysdk.rds.constant.DictionaryKeys;
import java.util.Map;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p645ue.AbstractC22211b;

/* renamed from: pe.c */
/* loaded from: classes.dex */
public final class C20166c extends AbstractC20164a {

    @NotNull
    public static final a Companion = new a(null);

    @NotNull
    private final Map<String, Object> params;

    /* renamed from: pe.c$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final Map<String, Object> withDefaultParams(Map<String, ? extends Object> map) {
            Map<String, Object> mutableMap = MapsKt.toMutableMap(map);
            AbstractC22211b.m70845d(mutableMap, "actionTimeMs", Long.valueOf(System.currentTimeMillis()));
            C4825p c4825p = C4825p.f17293a;
            mutableMap.put(DictionaryKeys.V2_PAGENAME, c4825p.m20159m(mutableMap));
            AbstractC22211b.m70845d(mutableMap, "pageId", C4824o.f17287a.m20143p());
            mutableMap.put("spm", C4825p.m20148r(c4825p, mutableMap, null, null, 6, null));
            mutableMap.put("pageArea", c4825p.m20157k(mutableMap));
            return mutableMap;
        }

        @NotNull
        public final C20166c build(@NotNull Map<String, ? extends Object> data) {
            Intrinsics.checkNotNullParameter(data, "data");
            return new C20166c(withDefaultParams(data));
        }

        private a() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20166c(@NotNull Map<String, ? extends Object> params) {
        super(null);
        Intrinsics.checkNotNullParameter(params, "params");
        this.params = params;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C20166c) && Intrinsics.areEqual(this.params, ((C20166c) obj).params);
    }

    @NotNull
    public final Map<String, Object> getParams() {
        return this.params;
    }

    public int hashCode() {
        return this.params.hashCode();
    }

    @NotNull
    public String toString() {
        return "MonetizationAnalyticsEvent(params=" + this.params + ")";
    }
}
