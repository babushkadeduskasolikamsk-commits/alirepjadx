package androidx.work;

import android.os.Build;
import androidx.work.AbstractC3003u;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: androidx.work.n */
/* loaded from: classes.dex */
public final class C2996n extends AbstractC3003u {

    /* renamed from: e */
    public static final b f10880e = new b(null);

    /* renamed from: androidx.work.n$a */
    public static final class a extends AbstractC3003u.a {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Class workerClass) {
            super(workerClass);
            Intrinsics.checkNotNullParameter(workerClass, "workerClass");
            m14077g().f66481d = OverwritingInputMerger.class.getName();
        }

        @Override // androidx.work.AbstractC3003u.a
        /* renamed from: l, reason: merged with bridge method [inline-methods] */
        public C2996n mo14060b() {
            if (m14074c() && Build.VERSION.SDK_INT >= 23 && m14077g().f66487j.m13762h()) {
                throw new IllegalArgumentException("Cannot set backoff criteria on an idle mode job");
            }
            return new C2996n(this);
        }

        @Override // androidx.work.AbstractC3003u.a
        /* renamed from: m, reason: merged with bridge method [inline-methods] */
        public a mo14061f() {
            return this;
        }
    }

    /* renamed from: androidx.work.n$b */
    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final C2996n m14064a(Class workerClass) {
            Intrinsics.checkNotNullParameter(workerClass, "workerClass");
            return (C2996n) new a(workerClass).m14073a();
        }

        public b() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2996n(a builder) {
        super(builder.m14075d(), builder.m14077g(), builder.m14076e());
        Intrinsics.checkNotNullParameter(builder, "builder");
    }

    /* renamed from: e */
    public static final C2996n m14059e(Class cls) {
        return f10880e.m14064a(cls);
    }
}
