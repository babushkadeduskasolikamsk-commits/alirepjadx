package p697w4;

import androidx.work.impl.WorkDatabase;
import java.util.concurrent.Callable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: w4.h */
/* loaded from: classes.dex */
public final class C22654h {

    /* renamed from: a */
    public final WorkDatabase f67352a;

    public C22654h(WorkDatabase workDatabase) {
        Intrinsics.checkNotNullParameter(workDatabase, "workDatabase");
        this.f67352a = workDatabase;
    }

    /* renamed from: d */
    public static final Integer m72182d(C22654h this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        return Integer.valueOf(AbstractC22655i.m72189d(this$0.f67352a, "next_alarm_manager_id"));
    }

    /* renamed from: f */
    public static final Integer m72183f(C22654h this$0, int i11, int i12) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        int iM72189d = AbstractC22655i.m72189d(this$0.f67352a, "next_job_scheduler_id");
        if (i11 > iM72189d || iM72189d > i12) {
            AbstractC22655i.m72190e(this$0.f67352a, "next_job_scheduler_id", i11 + 1);
        } else {
            i11 = iM72189d;
        }
        return Integer.valueOf(i11);
    }

    /* renamed from: c */
    public final int m72184c() {
        Object objM12630W = this.f67352a.m12630W(new Callable() { // from class: w4.f
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return C22654h.m72182d(this.f67348a);
            }
        });
        Intrinsics.checkNotNullExpressionValue(objM12630W, "workDatabase.runInTransa…ANAGER_ID_KEY)\n        })");
        return ((Number) objM12630W).intValue();
    }

    /* renamed from: e */
    public final int m72185e(final int i11, final int i12) {
        Object objM12630W = this.f67352a.m12630W(new Callable() { // from class: w4.g
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return C22654h.m72183f(this.f67349a, i11, i12);
            }
        });
        Intrinsics.checkNotNullExpressionValue(objM12630W, "workDatabase.runInTransa…            id\n        })");
        return ((Number) objM12630W).intValue();
    }
}
