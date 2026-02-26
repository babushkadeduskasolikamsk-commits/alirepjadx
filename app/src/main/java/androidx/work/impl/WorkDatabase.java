package androidx.work.impl;

import android.content.Context;
import androidx.annotation.RestrictTo;
import androidx.room.C2696r;
import androidx.room.Database;
import androidx.room.RoomDatabase;
import androidx.room.TypeConverters;
import androidx.sqlite.p023db.framework.C2801i;
import androidx.work.impl.WorkDatabase;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p050c4.InterfaceC3595e;
import p667v4.InterfaceC22367b;
import p667v4.InterfaceC22371e;
import p667v4.InterfaceC22376j;
import p667v4.InterfaceC22381o;
import p667v4.InterfaceC22384r;
import p667v4.InterfaceC22388v;
import p667v4.InterfaceC22392z;

@TypeConverters
@Metadata(m57990d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b'\u0018\u0000 \u00192\u00020\u0001:\u0001\u001aB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH&¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH&¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H&¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H&¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H&¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u001b"}, m57991d2 = {"Landroidx/work/impl/WorkDatabase;", "Landroidx/room/RoomDatabase;", "<init>", "()V", "Lv4/v;", "k0", "()Lv4/v;", "Lv4/b;", "f0", "()Lv4/b;", "Lv4/z;", "l0", "()Lv4/z;", "Lv4/j;", "h0", "()Lv4/j;", "Lv4/o;", "i0", "()Lv4/o;", "Lv4/r;", "j0", "()Lv4/r;", "Lv4/e;", "g0", "()Lv4/e;", "p", "a", "work-runtime_release"}, m57992k = 1, m57993mv = {1, 7, 1}, m57995xi = 48)
@Database
@RestrictTo
/* loaded from: classes.dex */
public abstract class WorkDatabase extends RoomDatabase {

    /* renamed from: p, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: androidx.work.impl.WorkDatabase$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: c */
        public static final InterfaceC3595e m13806c(Context context, InterfaceC3595e.b configuration) {
            Intrinsics.checkNotNullParameter(context, "$context");
            Intrinsics.checkNotNullParameter(configuration, "configuration");
            InterfaceC3595e.b.a aVarM15695a = InterfaceC3595e.b.f12358f.m15695a(context);
            aVarM15695a.m15693d(configuration.f12360b).m15692c(configuration.f12361c).m15694e(true).m15690a(true);
            return new C2801i().mo12983a(aVarM15695a.m15691b());
        }

        /* renamed from: b */
        public final WorkDatabase m13807b(final Context context, Executor queryExecutor, boolean z11) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(queryExecutor, "queryExecutor");
            return (WorkDatabase) (z11 ? C2696r.m12916b(context, WorkDatabase.class).m12652c() : C2696r.m12915a(context, WorkDatabase.class, "androidx.work.workdb").m12656g(new InterfaceC3595e.c() { // from class: androidx.work.impl.y
                @Override // p050c4.InterfaceC3595e.c
                /* renamed from: a */
                public final InterfaceC3595e mo12983a(InterfaceC3595e.b bVar) {
                    return WorkDatabase.Companion.m13806c(context, bVar);
                }
            })).m12657h(queryExecutor).m12650a(C2944c.f10687a).m12651b(C2962i.f10751c).m12651b(new C2974s(context, 2, 3)).m12651b(C2964j.f10754c).m12651b(C2966k.f10788c).m12651b(new C2974s(context, 5, 6)).m12651b(C2967l.f10789c).m12651b(C2968m.f10790c).m12651b(C2969n.f10791c).m12651b(new C2951f0(context)).m12651b(new C2974s(context, 10, 11)).m12651b(C2950f.f10707c).m12651b(C2958g.f10737c).m12651b(C2960h.f10743c).m12654e().m12653d();
        }

        public Companion() {
        }
    }

    /* renamed from: e0 */
    public static final WorkDatabase m13797e0(Context context, Executor executor, boolean z11) {
        return INSTANCE.m13807b(context, executor, z11);
    }

    /* renamed from: f0 */
    public abstract InterfaceC22367b mo13798f0();

    /* renamed from: g0 */
    public abstract InterfaceC22371e mo13799g0();

    /* renamed from: h0 */
    public abstract InterfaceC22376j mo13800h0();

    /* renamed from: i0 */
    public abstract InterfaceC22381o mo13801i0();

    /* renamed from: j0 */
    public abstract InterfaceC22384r mo13802j0();

    /* renamed from: k0 */
    public abstract InterfaceC22388v mo13803k0();

    /* renamed from: l0 */
    public abstract InterfaceC22392z mo13804l0();
}
