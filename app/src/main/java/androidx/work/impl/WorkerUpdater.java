package androidx.work.impl;

import androidx.work.AbstractC3003u;
import androidx.work.C2922a;
import androidx.work.ExistingWorkPolicy;
import androidx.work.InterfaceC2997o;
import androidx.work.WorkInfo$State;
import androidx.work.WorkManager;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p667v4.C22387u;
import p667v4.InterfaceC22388v;
import p667v4.InterfaceC22392z;
import p697w4.AbstractC22650d;
import p697w4.RunnableC22649c;

/* loaded from: classes3.dex */
public abstract class WorkerUpdater {
    /* renamed from: c */
    public static final InterfaceC2997o m13821c(final C2949e0 c2949e0, final String name, final AbstractC3003u workRequest) {
        Intrinsics.checkNotNullParameter(c2949e0, "<this>");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(workRequest, "workRequest");
        final C2970o c2970o = new C2970o();
        final Function0<Unit> function0 = new Function0<Unit>() { // from class: androidx.work.impl.WorkerUpdater$enqueueUniquelyNamedPeriodic$enqueueNew$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                new RunnableC22649c(new C2989x(c2949e0, name, ExistingWorkPolicy.KEEP, CollectionsKt.listOf(workRequest)), c2970o).run();
            }
        };
        c2949e0.m13908v().mo72563b().execute(new Runnable() { // from class: androidx.work.impl.g0
            @Override // java.lang.Runnable
            public final void run() {
                WorkerUpdater.m13822d(c2949e0, name, c2970o, function0, workRequest);
            }
        });
        return c2970o;
    }

    /* renamed from: d */
    public static final void m13822d(C2949e0 this_enqueueUniquelyNamedPeriodic, String name, C2970o operation, Function0 enqueueNew, AbstractC3003u workRequest) {
        Intrinsics.checkNotNullParameter(this_enqueueUniquelyNamedPeriodic, "$this_enqueueUniquelyNamedPeriodic");
        Intrinsics.checkNotNullParameter(name, "$name");
        Intrinsics.checkNotNullParameter(operation, "$operation");
        Intrinsics.checkNotNullParameter(enqueueNew, "$enqueueNew");
        Intrinsics.checkNotNullParameter(workRequest, "$workRequest");
        InterfaceC22388v interfaceC22388vMo13803k0 = this_enqueueUniquelyNamedPeriodic.m13907u().mo13803k0();
        List listMo71364o = interfaceC22388vMo13803k0.mo71364o(name);
        if (listMo71364o.size() > 1) {
            m13823e(operation, "Can't apply UPDATE policy to the chains of work.");
            return;
        }
        C22387u.b bVar = (C22387u.b) CollectionsKt.firstOrNull(listMo71364o);
        if (bVar == null) {
            enqueueNew.invoke();
            return;
        }
        C22387u c22387uMo71357h = interfaceC22388vMo13803k0.mo71357h(bVar.f66498a);
        if (c22387uMo71357h == null) {
            operation.m13954a(new InterfaceC2997o.b.a(new IllegalStateException("WorkSpec with " + bVar.f66498a + ", that matches a name \"" + name + "\", wasn't found")));
            return;
        }
        if (!c22387uMo71357h.m71347j()) {
            m13823e(operation, "Can't update OneTimeWorker to Periodic Worker. Update operation must preserve worker's type.");
            return;
        }
        if (bVar.f66499b == WorkInfo$State.CANCELLED) {
            interfaceC22388vMo13803k0.mo71350a(bVar.f66498a);
            enqueueNew.invoke();
            return;
        }
        C22387u c22387uM71340e = C22387u.m71340e(workRequest.m14072d(), bVar.f66498a, null, null, null, null, null, 0L, 0L, 0L, null, 0, null, 0L, 0L, 0L, 0L, false, null, 0, 0, 1048574, null);
        try {
            C2973r processor = this_enqueueUniquelyNamedPeriodic.m13904r();
            Intrinsics.checkNotNullExpressionValue(processor, "processor");
            WorkDatabase workDatabase = this_enqueueUniquelyNamedPeriodic.m13907u();
            Intrinsics.checkNotNullExpressionValue(workDatabase, "workDatabase");
            C2922a configuration = this_enqueueUniquelyNamedPeriodic.m13902n();
            Intrinsics.checkNotNullExpressionValue(configuration, "configuration");
            List schedulers = this_enqueueUniquelyNamedPeriodic.m13905s();
            Intrinsics.checkNotNullExpressionValue(schedulers, "schedulers");
            m13824f(processor, workDatabase, configuration, schedulers, c22387uM71340e, workRequest.m14071c());
            operation.m13954a(InterfaceC2997o.f10881a);
        } catch (Throwable th2) {
            operation.m13954a(new InterfaceC2997o.b.a(th2));
        }
    }

    /* renamed from: e */
    public static final void m13823e(C2970o c2970o, String str) {
        c2970o.m13954a(new InterfaceC2997o.b.a(new UnsupportedOperationException(str)));
    }

    /* renamed from: f */
    public static final WorkManager.UpdateResult m13824f(C2973r c2973r, final WorkDatabase workDatabase, C2922a c2922a, final List list, final C22387u c22387u, final Set set) {
        final String str = c22387u.f66478a;
        final C22387u c22387uMo71357h = workDatabase.mo13803k0().mo71357h(str);
        if (c22387uMo71357h == null) {
            throw new IllegalArgumentException("Worker with " + str + " doesn't exist");
        }
        if (c22387uMo71357h.f66479b.isFinished()) {
            return WorkManager.UpdateResult.NOT_APPLIED;
        }
        if (c22387uMo71357h.m71347j() ^ c22387u.m71347j()) {
            WorkerUpdater$updateWorkImpl$type$1 workerUpdater$updateWorkImpl$type$1 = new Function1<C22387u, String>() { // from class: androidx.work.impl.WorkerUpdater$updateWorkImpl$type$1
                @Override // kotlin.jvm.functions.Function1
                @NotNull
                public final String invoke(@NotNull C22387u spec) {
                    Intrinsics.checkNotNullParameter(spec, "spec");
                    return spec.m71347j() ? "Periodic" : "OneTime";
                }
            };
            throw new UnsupportedOperationException("Can't update " + workerUpdater$updateWorkImpl$type$1.invoke((WorkerUpdater$updateWorkImpl$type$1) c22387uMo71357h) + " Worker to " + workerUpdater$updateWorkImpl$type$1.invoke((WorkerUpdater$updateWorkImpl$type$1) c22387u) + " Worker. Update operation must preserve worker's type.");
        }
        final boolean zM13964k = c2973r.m13964k(str);
        if (!zM13964k) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((InterfaceC2975t) it.next()).mo13974d(str);
            }
        }
        workDatabase.m12632Y(new Runnable() { // from class: androidx.work.impl.h0
            @Override // java.lang.Runnable
            public final void run() {
                WorkerUpdater.m13825g(workDatabase, c22387u, c22387uMo71357h, list, str, set, zM13964k);
            }
        });
        if (!zM13964k) {
            AbstractC2976u.m13977b(c2922a, workDatabase, list);
        }
        return zM13964k ? WorkManager.UpdateResult.APPLIED_FOR_NEXT_RUN : WorkManager.UpdateResult.APPLIED_IMMEDIATELY;
    }

    /* renamed from: g */
    public static final void m13825g(WorkDatabase workDatabase, C22387u newWorkSpec, C22387u oldWorkSpec, List schedulers, String workSpecId, Set tags, boolean z11) {
        Intrinsics.checkNotNullParameter(workDatabase, "$workDatabase");
        Intrinsics.checkNotNullParameter(newWorkSpec, "$newWorkSpec");
        Intrinsics.checkNotNullParameter(oldWorkSpec, "$oldWorkSpec");
        Intrinsics.checkNotNullParameter(schedulers, "$schedulers");
        Intrinsics.checkNotNullParameter(workSpecId, "$workSpecId");
        Intrinsics.checkNotNullParameter(tags, "$tags");
        InterfaceC22388v interfaceC22388vMo13803k0 = workDatabase.mo13803k0();
        InterfaceC22392z interfaceC22392zMo13804l0 = workDatabase.mo13804l0();
        interfaceC22388vMo13803k0.mo71359j(AbstractC22650d.m72178c(schedulers, C22387u.m71340e(newWorkSpec, null, oldWorkSpec.f66479b, null, null, null, null, 0L, 0L, 0L, null, oldWorkSpec.f66488k, null, 0L, oldWorkSpec.f66491n, 0L, 0L, false, null, 0, oldWorkSpec.m71343f() + 1, 515069, null)));
        interfaceC22392zMo13804l0.mo71283b(workSpecId);
        interfaceC22392zMo13804l0.mo71285d(workSpecId, tags);
        if (z11) {
            return;
        }
        interfaceC22388vMo13803k0.mo71363n(workSpecId, -1L);
        workDatabase.mo13802j0().mo71333a(workSpecId);
    }
}
