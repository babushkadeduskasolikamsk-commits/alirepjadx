package androidx.work;

import android.os.Build;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.LongCompanionObject;
import p667v4.C22387u;

/* renamed from: androidx.work.u */
/* loaded from: classes.dex */
public abstract class AbstractC3003u {

    /* renamed from: d */
    public static final b f10886d = new b(null);

    /* renamed from: a */
    public final UUID f10887a;

    /* renamed from: b */
    public final C22387u f10888b;

    /* renamed from: c */
    public final Set f10889c;

    /* renamed from: androidx.work.u$a */
    public static abstract class a {

        /* renamed from: a */
        public final Class f10890a;

        /* renamed from: b */
        public boolean f10891b;

        /* renamed from: c */
        public UUID f10892c;

        /* renamed from: d */
        public C22387u f10893d;

        /* renamed from: e */
        public final Set f10894e;

        public a(Class workerClass) {
            Intrinsics.checkNotNullParameter(workerClass, "workerClass");
            this.f10890a = workerClass;
            UUID uuidRandomUUID = UUID.randomUUID();
            Intrinsics.checkNotNullExpressionValue(uuidRandomUUID, "randomUUID()");
            this.f10892c = uuidRandomUUID;
            String string = this.f10892c.toString();
            Intrinsics.checkNotNullExpressionValue(string, "id.toString()");
            String name = workerClass.getName();
            Intrinsics.checkNotNullExpressionValue(name, "workerClass.name");
            this.f10893d = new C22387u(string, name);
            String name2 = workerClass.getName();
            Intrinsics.checkNotNullExpressionValue(name2, "workerClass.name");
            this.f10894e = SetsKt.mutableSetOf(name2);
        }

        /* renamed from: a */
        public final AbstractC3003u m14073a() {
            AbstractC3003u abstractC3003uMo14060b = mo14060b();
            C2924c c2924c = this.f10893d.f66487j;
            int i11 = Build.VERSION.SDK_INT;
            boolean z11 = (i11 >= 24 && c2924c.m13759e()) || c2924c.m13760f() || c2924c.m13761g() || (i11 >= 23 && c2924c.m13762h());
            C22387u c22387u = this.f10893d;
            if (c22387u.f66494q) {
                if (z11) {
                    throw new IllegalArgumentException("Expedited jobs only support network and storage constraints");
                }
                if (c22387u.f66484g > 0) {
                    throw new IllegalArgumentException("Expedited jobs cannot be delayed");
                }
            }
            UUID uuidRandomUUID = UUID.randomUUID();
            Intrinsics.checkNotNullExpressionValue(uuidRandomUUID, "randomUUID()");
            m14079i(uuidRandomUUID);
            return abstractC3003uMo14060b;
        }

        /* renamed from: b */
        public abstract AbstractC3003u mo14060b();

        /* renamed from: c */
        public final boolean m14074c() {
            return this.f10891b;
        }

        /* renamed from: d */
        public final UUID m14075d() {
            return this.f10892c;
        }

        /* renamed from: e */
        public final Set m14076e() {
            return this.f10894e;
        }

        /* renamed from: f */
        public abstract a mo14061f();

        /* renamed from: g */
        public final C22387u m14077g() {
            return this.f10893d;
        }

        /* renamed from: h */
        public final a m14078h(C2924c constraints) {
            Intrinsics.checkNotNullParameter(constraints, "constraints");
            this.f10893d.f66487j = constraints;
            return mo14061f();
        }

        /* renamed from: i */
        public final a m14079i(UUID id2) {
            Intrinsics.checkNotNullParameter(id2, "id");
            this.f10892c = id2;
            String string = id2.toString();
            Intrinsics.checkNotNullExpressionValue(string, "id.toString()");
            this.f10893d = new C22387u(string, this.f10893d);
            return mo14061f();
        }

        /* renamed from: j */
        public a m14080j(long j11, TimeUnit timeUnit) {
            Intrinsics.checkNotNullParameter(timeUnit, "timeUnit");
            this.f10893d.f66484g = timeUnit.toMillis(j11);
            if (LongCompanionObject.MAX_VALUE - System.currentTimeMillis() > this.f10893d.f66484g) {
                return mo14061f();
            }
            throw new IllegalArgumentException("The given initial delay is too large and will cause an overflow!");
        }

        /* renamed from: k */
        public final a m14081k(C2926e inputData) {
            Intrinsics.checkNotNullParameter(inputData, "inputData");
            this.f10893d.f66482e = inputData;
            return mo14061f();
        }
    }

    /* renamed from: androidx.work.u$b */
    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public b() {
        }
    }

    public AbstractC3003u(UUID id2, C22387u workSpec, Set tags) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(workSpec, "workSpec");
        Intrinsics.checkNotNullParameter(tags, "tags");
        this.f10887a = id2;
        this.f10888b = workSpec;
        this.f10889c = tags;
    }

    /* renamed from: a */
    public UUID m14069a() {
        return this.f10887a;
    }

    /* renamed from: b */
    public final String m14070b() {
        String string = m14069a().toString();
        Intrinsics.checkNotNullExpressionValue(string, "id.toString()");
        return string;
    }

    /* renamed from: c */
    public final Set m14071c() {
        return this.f10889c;
    }

    /* renamed from: d */
    public final C22387u m14072d() {
        return this.f10888b;
    }
}
