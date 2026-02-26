package ea0;

import ea0.C14208h;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: ea0.g */
/* loaded from: classes3.dex */
public final class C14207g {

    /* renamed from: b */
    public static final a f41981b = new a(null);

    /* renamed from: a */
    public final Map f41982a;

    /* renamed from: ea0.g$a */
    public static final class a implements C14208h.a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Override // ea0.C14208h.a
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public C14207g mo50244a(C14207g c14207g) {
            C14207g c14207g2 = new C14207g(null);
            if (c14207g != null) {
                c14207g2.m50240a().putAll(c14207g.m50240a());
            }
            return c14207g2;
        }

        public a() {
        }
    }

    public /* synthetic */ C14207g(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* renamed from: a */
    public final Map m50240a() {
        return this.f41982a;
    }

    /* renamed from: b */
    public final void m50241b(String key, Number value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        this.f41982a.put(key, value);
    }

    /* renamed from: c */
    public final void m50242c(String key, String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        this.f41982a.put(key, value);
    }

    /* renamed from: d */
    public final void m50243d(String key, boolean z11) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.f41982a.put(key, Boolean.valueOf(z11));
    }

    public C14207g() {
        this.f41982a = new LinkedHashMap();
    }
}
