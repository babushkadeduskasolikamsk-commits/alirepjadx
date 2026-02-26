package androidx.work;

import android.os.Build;
import androidx.work.AbstractC3003u;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: androidx.work.p */
/* loaded from: classes3.dex */
public final class C2998p extends AbstractC3003u {

    /* renamed from: e */
    public static final b f10884e = new b(null);

    /* renamed from: androidx.work.p$a */
    public static final class a extends AbstractC3003u.a {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Class workerClass, long j11, TimeUnit repeatIntervalTimeUnit) {
            super(workerClass);
            Intrinsics.checkNotNullParameter(workerClass, "workerClass");
            Intrinsics.checkNotNullParameter(repeatIntervalTimeUnit, "repeatIntervalTimeUnit");
            m14077g().m71348k(repeatIntervalTimeUnit.toMillis(j11));
        }

        @Override // androidx.work.AbstractC3003u.a
        /* renamed from: l, reason: merged with bridge method [inline-methods] */
        public C2998p mo14060b() {
            if (m14074c() && Build.VERSION.SDK_INT >= 23 && m14077g().f66487j.m13762h()) {
                throw new IllegalArgumentException("Cannot set backoff criteria on an idle mode job");
            }
            if (m14077g().f66494q) {
                throw new IllegalArgumentException("PeriodicWorkRequests cannot be expedited");
            }
            return new C2998p(this);
        }

        @Override // androidx.work.AbstractC3003u.a
        /* renamed from: m, reason: merged with bridge method [inline-methods] */
        public a mo14061f() {
            return this;
        }
    }

    /* renamed from: androidx.work.p$b */
    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public b() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2998p(a builder) {
        super(builder.m14075d(), builder.m14077g(), builder.m14076e());
        Intrinsics.checkNotNullParameter(builder, "builder");
    }
}
