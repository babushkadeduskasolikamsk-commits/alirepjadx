package p667v4;

import android.support.v4.media.AbstractC0272a;
import androidx.work.AbstractC2995m;
import androidx.work.BackoffPolicy;
import androidx.work.C2924c;
import androidx.work.C2926e;
import androidx.work.OutOfQuotaPolicy;
import androidx.work.WorkInfo$State;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import p005a1.AbstractC0051k;
import p632u0.InterfaceC21967a;
import p764y.C23082f;

/* renamed from: v4.u */
/* loaded from: classes.dex */
public final class C22387u {

    /* renamed from: u */
    public static final a f66475u = new a(null);

    /* renamed from: v */
    public static final String f66476v;

    /* renamed from: w */
    public static final InterfaceC21967a f66477w;

    /* renamed from: a */
    public final String f66478a;

    /* renamed from: b */
    public WorkInfo$State f66479b;

    /* renamed from: c */
    public String f66480c;

    /* renamed from: d */
    public String f66481d;

    /* renamed from: e */
    public C2926e f66482e;

    /* renamed from: f */
    public C2926e f66483f;

    /* renamed from: g */
    public long f66484g;

    /* renamed from: h */
    public long f66485h;

    /* renamed from: i */
    public long f66486i;

    /* renamed from: j */
    public C2924c f66487j;

    /* renamed from: k */
    public int f66488k;

    /* renamed from: l */
    public BackoffPolicy f66489l;

    /* renamed from: m */
    public long f66490m;

    /* renamed from: n */
    public long f66491n;

    /* renamed from: o */
    public long f66492o;

    /* renamed from: p */
    public long f66493p;

    /* renamed from: q */
    public boolean f66494q;

    /* renamed from: r */
    public OutOfQuotaPolicy f66495r;

    /* renamed from: s */
    public int f66496s;

    /* renamed from: t */
    public final int f66497t;

    /* renamed from: v4.u$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    /* renamed from: v4.u$b */
    public static final class b {

        /* renamed from: a */
        public String f66498a;

        /* renamed from: b */
        public WorkInfo$State f66499b;

        public b(String id2, WorkInfo$State state) {
            Intrinsics.checkNotNullParameter(id2, "id");
            Intrinsics.checkNotNullParameter(state, "state");
            this.f66498a = id2;
            this.f66499b = state;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return Intrinsics.areEqual(this.f66498a, bVar.f66498a) && this.f66499b == bVar.f66499b;
        }

        public int hashCode() {
            return (this.f66498a.hashCode() * 31) + this.f66499b.hashCode();
        }

        public String toString() {
            return "IdAndState(id=" + this.f66498a + ", state=" + this.f66499b + ')';
        }
    }

    static {
        String strM14049i = AbstractC2995m.m14049i("WorkSpec");
        Intrinsics.checkNotNullExpressionValue(strM14049i, "tagWithPrefix(\"WorkSpec\")");
        f66476v = strM14049i;
        f66477w = new InterfaceC21967a() { // from class: v4.t
            @Override // p632u0.InterfaceC21967a
            public final Object apply(Object obj) {
                return C22387u.m71339b((List) obj);
            }
        };
    }

    public C22387u(String id2, WorkInfo$State state, String workerClassName, String str, C2926e input, C2926e output, long j11, long j12, long j13, C2924c constraints, int i11, BackoffPolicy backoffPolicy, long j14, long j15, long j16, long j17, boolean z11, OutOfQuotaPolicy outOfQuotaPolicy, int i12, int i13) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(workerClassName, "workerClassName");
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(output, "output");
        Intrinsics.checkNotNullParameter(constraints, "constraints");
        Intrinsics.checkNotNullParameter(backoffPolicy, "backoffPolicy");
        Intrinsics.checkNotNullParameter(outOfQuotaPolicy, "outOfQuotaPolicy");
        this.f66478a = id2;
        this.f66479b = state;
        this.f66480c = workerClassName;
        this.f66481d = str;
        this.f66482e = input;
        this.f66483f = output;
        this.f66484g = j11;
        this.f66485h = j12;
        this.f66486i = j13;
        this.f66487j = constraints;
        this.f66488k = i11;
        this.f66489l = backoffPolicy;
        this.f66490m = j14;
        this.f66491n = j15;
        this.f66492o = j16;
        this.f66493p = j17;
        this.f66494q = z11;
        this.f66495r = outOfQuotaPolicy;
        this.f66496s = i12;
        this.f66497t = i13;
    }

    /* renamed from: b */
    public static final List m71339b(List list) {
        if (list == null) {
            return null;
        }
        List list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator it = list2.iterator();
        if (!it.hasNext()) {
            return arrayList;
        }
        AbstractC0272a.m854a(it.next());
        throw null;
    }

    /* renamed from: e */
    public static /* synthetic */ C22387u m71340e(C22387u c22387u, String str, WorkInfo$State workInfo$State, String str2, String str3, C2926e c2926e, C2926e c2926e2, long j11, long j12, long j13, C2924c c2924c, int i11, BackoffPolicy backoffPolicy, long j14, long j15, long j16, long j17, boolean z11, OutOfQuotaPolicy outOfQuotaPolicy, int i12, int i13, int i14, Object obj) {
        int i15;
        OutOfQuotaPolicy outOfQuotaPolicy2;
        String str4 = (i14 & 1) != 0 ? c22387u.f66478a : str;
        WorkInfo$State workInfo$State2 = (i14 & 2) != 0 ? c22387u.f66479b : workInfo$State;
        String str5 = (i14 & 4) != 0 ? c22387u.f66480c : str2;
        String str6 = (i14 & 8) != 0 ? c22387u.f66481d : str3;
        C2926e c2926e3 = (i14 & 16) != 0 ? c22387u.f66482e : c2926e;
        C2926e c2926e4 = (i14 & 32) != 0 ? c22387u.f66483f : c2926e2;
        long j18 = (i14 & 64) != 0 ? c22387u.f66484g : j11;
        long j19 = (i14 & 128) != 0 ? c22387u.f66485h : j12;
        long j21 = (i14 & 256) != 0 ? c22387u.f66486i : j13;
        C2924c c2924c2 = (i14 & 512) != 0 ? c22387u.f66487j : c2924c;
        int i16 = (i14 & 1024) != 0 ? c22387u.f66488k : i11;
        String str7 = str4;
        BackoffPolicy backoffPolicy2 = (i14 & 2048) != 0 ? c22387u.f66489l : backoffPolicy;
        WorkInfo$State workInfo$State3 = workInfo$State2;
        long j22 = (i14 & 4096) != 0 ? c22387u.f66490m : j14;
        long j23 = (i14 & 8192) != 0 ? c22387u.f66491n : j15;
        long j24 = (i14 & 16384) != 0 ? c22387u.f66492o : j16;
        long j25 = (i14 & 32768) != 0 ? c22387u.f66493p : j17;
        boolean z12 = (i14 & 65536) != 0 ? c22387u.f66494q : z11;
        long j26 = j25;
        OutOfQuotaPolicy outOfQuotaPolicy3 = (i14 & 131072) != 0 ? c22387u.f66495r : outOfQuotaPolicy;
        int i17 = (i14 & 262144) != 0 ? c22387u.f66496s : i12;
        if ((i14 & 524288) != 0) {
            outOfQuotaPolicy2 = outOfQuotaPolicy3;
            i15 = c22387u.f66497t;
        } else {
            i15 = i13;
            outOfQuotaPolicy2 = outOfQuotaPolicy3;
        }
        return c22387u.m71342d(str7, workInfo$State3, str5, str6, c2926e3, c2926e4, j18, j19, j21, c2924c2, i16, backoffPolicy2, j22, j23, j24, j26, z12, outOfQuotaPolicy2, i17, i15);
    }

    /* renamed from: c */
    public final long m71341c() {
        if (m71346i()) {
            return this.f66491n + RangesKt.coerceAtMost(this.f66489l == BackoffPolicy.LINEAR ? this.f66490m * this.f66488k : (long) Math.scalb(this.f66490m, this.f66488k - 1), 18000000L);
        }
        if (!m71347j()) {
            long jCurrentTimeMillis = this.f66491n;
            if (jCurrentTimeMillis == 0) {
                jCurrentTimeMillis = System.currentTimeMillis();
            }
            return jCurrentTimeMillis + this.f66484g;
        }
        int i11 = this.f66496s;
        long j11 = this.f66491n;
        if (i11 == 0) {
            j11 += this.f66484g;
        }
        long j12 = this.f66486i;
        long j13 = this.f66485h;
        if (j12 != j13) {
            return j11 + j13 + (i11 == 0 ? (-1) * j12 : 0L);
        }
        return j11 + (i11 != 0 ? j13 : 0L);
    }

    /* renamed from: d */
    public final C22387u m71342d(String id2, WorkInfo$State state, String workerClassName, String str, C2926e input, C2926e output, long j11, long j12, long j13, C2924c constraints, int i11, BackoffPolicy backoffPolicy, long j14, long j15, long j16, long j17, boolean z11, OutOfQuotaPolicy outOfQuotaPolicy, int i12, int i13) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(workerClassName, "workerClassName");
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(output, "output");
        Intrinsics.checkNotNullParameter(constraints, "constraints");
        Intrinsics.checkNotNullParameter(backoffPolicy, "backoffPolicy");
        Intrinsics.checkNotNullParameter(outOfQuotaPolicy, "outOfQuotaPolicy");
        return new C22387u(id2, state, workerClassName, str, input, output, j11, j12, j13, constraints, i11, backoffPolicy, j14, j15, j16, j17, z11, outOfQuotaPolicy, i12, i13);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C22387u)) {
            return false;
        }
        C22387u c22387u = (C22387u) obj;
        return Intrinsics.areEqual(this.f66478a, c22387u.f66478a) && this.f66479b == c22387u.f66479b && Intrinsics.areEqual(this.f66480c, c22387u.f66480c) && Intrinsics.areEqual(this.f66481d, c22387u.f66481d) && Intrinsics.areEqual(this.f66482e, c22387u.f66482e) && Intrinsics.areEqual(this.f66483f, c22387u.f66483f) && this.f66484g == c22387u.f66484g && this.f66485h == c22387u.f66485h && this.f66486i == c22387u.f66486i && Intrinsics.areEqual(this.f66487j, c22387u.f66487j) && this.f66488k == c22387u.f66488k && this.f66489l == c22387u.f66489l && this.f66490m == c22387u.f66490m && this.f66491n == c22387u.f66491n && this.f66492o == c22387u.f66492o && this.f66493p == c22387u.f66493p && this.f66494q == c22387u.f66494q && this.f66495r == c22387u.f66495r && this.f66496s == c22387u.f66496s && this.f66497t == c22387u.f66497t;
    }

    /* renamed from: f */
    public final int m71343f() {
        return this.f66497t;
    }

    /* renamed from: g */
    public final int m71344g() {
        return this.f66496s;
    }

    /* renamed from: h */
    public final boolean m71345h() {
        return !Intrinsics.areEqual(C2924c.f10593j, this.f66487j);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        int iHashCode = ((((this.f66478a.hashCode() * 31) + this.f66479b.hashCode()) * 31) + this.f66480c.hashCode()) * 31;
        String str = this.f66481d;
        int iHashCode2 = (((((((((((((((((((((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.f66482e.hashCode()) * 31) + this.f66483f.hashCode()) * 31) + AbstractC0051k.m126a(this.f66484g)) * 31) + AbstractC0051k.m126a(this.f66485h)) * 31) + AbstractC0051k.m126a(this.f66486i)) * 31) + this.f66487j.hashCode()) * 31) + this.f66488k) * 31) + this.f66489l.hashCode()) * 31) + AbstractC0051k.m126a(this.f66490m)) * 31) + AbstractC0051k.m126a(this.f66491n)) * 31) + AbstractC0051k.m126a(this.f66492o)) * 31) + AbstractC0051k.m126a(this.f66493p)) * 31;
        boolean z11 = this.f66494q;
        int i11 = z11;
        if (z11 != 0) {
            i11 = 1;
        }
        return ((((((iHashCode2 + i11) * 31) + this.f66495r.hashCode()) * 31) + this.f66496s) * 31) + this.f66497t;
    }

    /* renamed from: i */
    public final boolean m71346i() {
        return this.f66479b == WorkInfo$State.ENQUEUED && this.f66488k > 0;
    }

    /* renamed from: j */
    public final boolean m71347j() {
        return this.f66485h != 0;
    }

    /* renamed from: k */
    public final void m71348k(long j11) {
        if (j11 < 900000) {
            AbstractC2995m.m14047e().mo14057k(f66476v, "Interval duration lesser than minimum allowed value; Changed to 900000");
        }
        m71349l(RangesKt.coerceAtLeast(j11, 900000L), RangesKt.coerceAtLeast(j11, 900000L));
    }

    /* renamed from: l */
    public final void m71349l(long j11, long j12) {
        if (j11 < 900000) {
            AbstractC2995m.m14047e().mo14057k(f66476v, "Interval duration lesser than minimum allowed value; Changed to 900000");
        }
        this.f66485h = RangesKt.coerceAtLeast(j11, 900000L);
        if (j12 < C23082f.UPDATE_MAX_AGE) {
            AbstractC2995m.m14047e().mo14057k(f66476v, "Flex duration lesser than minimum allowed value; Changed to 300000");
        }
        if (j12 > this.f66485h) {
            AbstractC2995m.m14047e().mo14057k(f66476v, "Flex duration greater than interval duration; Changed to " + j11);
        }
        this.f66486i = RangesKt.coerceIn(j12, C23082f.UPDATE_MAX_AGE, this.f66485h);
    }

    public String toString() {
        return "{WorkSpec: " + this.f66478a + '}';
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C22387u(String str, WorkInfo$State workInfo$State, String str2, String str3, C2926e c2926e, C2926e c2926e2, long j11, long j12, long j13, C2924c c2924c, int i11, BackoffPolicy backoffPolicy, long j14, long j15, long j16, long j17, boolean z11, OutOfQuotaPolicy outOfQuotaPolicy, int i12, int i13, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        C2926e c2926e3;
        C2926e c2926e4;
        WorkInfo$State workInfo$State2 = (i14 & 2) != 0 ? WorkInfo$State.ENQUEUED : workInfo$State;
        String str4 = (i14 & 8) != 0 ? null : str3;
        if ((i14 & 16) != 0) {
            C2926e EMPTY = C2926e.f10614c;
            Intrinsics.checkNotNullExpressionValue(EMPTY, "EMPTY");
            c2926e3 = EMPTY;
        } else {
            c2926e3 = c2926e;
        }
        if ((i14 & 32) != 0) {
            C2926e EMPTY2 = C2926e.f10614c;
            Intrinsics.checkNotNullExpressionValue(EMPTY2, "EMPTY");
            c2926e4 = EMPTY2;
        } else {
            c2926e4 = c2926e2;
        }
        this(str, workInfo$State2, str2, str4, c2926e3, c2926e4, (i14 & 64) != 0 ? 0L : j11, (i14 & 128) != 0 ? 0L : j12, (i14 & 256) != 0 ? 0L : j13, (i14 & 512) != 0 ? C2924c.f10593j : c2924c, (i14 & 1024) != 0 ? 0 : i11, (i14 & 2048) != 0 ? BackoffPolicy.EXPONENTIAL : backoffPolicy, (i14 & 4096) != 0 ? 30000L : j14, (i14 & 8192) != 0 ? 0L : j15, (i14 & 16384) != 0 ? 0L : j16, (32768 & i14) != 0 ? -1L : j17, (65536 & i14) != 0 ? false : z11, (131072 & i14) != 0 ? OutOfQuotaPolicy.RUN_AS_NON_EXPEDITED_WORK_REQUEST : outOfQuotaPolicy, (262144 & i14) != 0 ? 0 : i12, (i14 & 524288) != 0 ? 0 : i13);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C22387u(String id2, String workerClassName_) {
        this(id2, null, workerClassName_, null, null, null, 0L, 0L, 0L, null, 0, null, 0L, 0L, 0L, 0L, false, null, 0, 0, 1048570, null);
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(workerClassName_, "workerClassName_");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C22387u(String newId, C22387u other) {
        this(newId, other.f66479b, other.f66480c, other.f66481d, new C2926e(other.f66482e), new C2926e(other.f66483f), other.f66484g, other.f66485h, other.f66486i, new C2924c(other.f66487j), other.f66488k, other.f66489l, other.f66490m, other.f66491n, other.f66492o, other.f66493p, other.f66494q, other.f66495r, other.f66496s, 0, 524288, null);
        Intrinsics.checkNotNullParameter(newId, "newId");
        Intrinsics.checkNotNullParameter(other, "other");
    }
}
