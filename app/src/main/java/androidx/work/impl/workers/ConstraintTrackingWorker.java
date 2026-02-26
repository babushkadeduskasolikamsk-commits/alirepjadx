package androidx.work.impl.workers;

import android.content.Context;
import androidx.annotation.RestrictTo;
import androidx.work.AbstractC2994l;
import androidx.work.AbstractC2995m;
import androidx.work.WorkerParameters;
import androidx.work.impl.C2949e0;
import androidx.work.impl.utils.futures.C2986a;
import androidx.work.impl.workers.ConstraintTrackingWorker;
import com.google.common.util.concurrent.InterfaceFutureC11769o;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p543r4.C20655e;
import p543r4.InterfaceC20653c;
import p615t4.C21752n;
import p667v4.C22387u;
import p667v4.InterfaceC22388v;
import p769y4.AbstractC23135c;

@Metadata(m57990d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0013\u001a\u00020\r2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0015\u001a\u00020\r2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0016¢\u0006\u0004\b\u0015\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0016\u0010\u000fR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001b\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u001aR\u0016\u0010\u001f\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR8\u0010#\u001a&\u0012\f\u0012\n !*\u0004\u0018\u00010\n0\n !*\u0012\u0012\f\u0012\n !*\u0004\u0018\u00010\n0\n\u0018\u00010 0 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\"R(\u0010)\u001a\u0004\u0018\u00010\u00012\b\u0010$\u001a\u0004\u0018\u00010\u00018G@BX\u0086\u000e¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(¨\u0006*"}, m57991d2 = {"Landroidx/work/impl/workers/ConstraintTrackingWorker;", "Landroidx/work/l;", "Lr4/c;", "Landroid/content/Context;", "appContext", "Landroidx/work/WorkerParameters;", "workerParameters", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "Lcom/google/common/util/concurrent/o;", "Landroidx/work/l$a;", "startWork", "()Lcom/google/common/util/concurrent/o;", "", "onStopped", "()V", "", "Lv4/u;", "workSpecs", "f", "(Ljava/util/List;)V", "b", "d", "a", "Landroidx/work/WorkerParameters;", "", "Ljava/lang/Object;", "lock", "", "c", "Z", "areConstraintsUnmet", "Landroidx/work/impl/utils/futures/a;", "kotlin.jvm.PlatformType", "Landroidx/work/impl/utils/futures/a;", "future", "<set-?>", "e", "Landroidx/work/l;", "getDelegate", "()Landroidx/work/l;", "delegate", "work-runtime_release"}, m57992k = 1, m57993mv = {1, 7, 1}, m57995xi = 48)
@RestrictTo
/* loaded from: classes3.dex */
public final class ConstraintTrackingWorker extends AbstractC2994l implements InterfaceC20653c {

    /* renamed from: a, reason: from kotlin metadata */
    public final WorkerParameters workerParameters;

    /* renamed from: b, reason: from kotlin metadata */
    public final Object lock;

    /* renamed from: c, reason: from kotlin metadata */
    public volatile boolean areConstraintsUnmet;

    /* renamed from: d, reason: from kotlin metadata */
    public final C2986a future;

    /* renamed from: e, reason: from kotlin metadata */
    public AbstractC2994l delegate;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConstraintTrackingWorker(@NotNull Context appContext, @NotNull WorkerParameters workerParameters) {
        super(appContext, workerParameters);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(workerParameters, "workerParameters");
        this.workerParameters = workerParameters;
        this.lock = new Object();
        this.future = C2986a.m14013t();
    }

    /* renamed from: e */
    public static final void m14022e(ConstraintTrackingWorker this$0, InterfaceFutureC11769o innerFuture) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(innerFuture, "$innerFuture");
        synchronized (this$0.lock) {
            try {
                if (this$0.areConstraintsUnmet) {
                    C2986a future = this$0.future;
                    Intrinsics.checkNotNullExpressionValue(future, "future");
                    AbstractC23135c.m73260e(future);
                } else {
                    this$0.future.mo14005r(innerFuture);
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: g */
    public static final void m14023g(ConstraintTrackingWorker this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.m14024d();
    }

    @Override // p543r4.InterfaceC20653c
    /* renamed from: b */
    public void mo13861b(List workSpecs) {
        Intrinsics.checkNotNullParameter(workSpecs, "workSpecs");
        AbstractC2995m.m14047e().mo14050a(AbstractC23135c.f68607a, "Constraints changed for " + workSpecs);
        synchronized (this.lock) {
            this.areConstraintsUnmet = true;
            Unit unit = Unit.INSTANCE;
        }
    }

    /* renamed from: d */
    public final void m14024d() {
        if (this.future.isCancelled()) {
            return;
        }
        String strM13783k = getInputData().m13783k("androidx.work.impl.workers.ConstraintTrackingWorker.ARGUMENT_CLASS_NAME");
        AbstractC2995m abstractC2995mM14047e = AbstractC2995m.m14047e();
        Intrinsics.checkNotNullExpressionValue(abstractC2995mM14047e, "get()");
        if (strM13783k == null || strM13783k.length() == 0) {
            abstractC2995mM14047e.mo14052c(AbstractC23135c.f68607a, "No worker to delegate to.");
            C2986a future = this.future;
            Intrinsics.checkNotNullExpressionValue(future, "future");
            AbstractC23135c.m73259d(future);
            return;
        }
        AbstractC2994l abstractC2994lM14084b = getWorkerFactory().m14084b(getApplicationContext(), strM13783k, this.workerParameters);
        this.delegate = abstractC2994lM14084b;
        if (abstractC2994lM14084b == null) {
            abstractC2995mM14047e.mo14050a(AbstractC23135c.f68607a, "No worker to delegate to.");
            C2986a future2 = this.future;
            Intrinsics.checkNotNullExpressionValue(future2, "future");
            AbstractC23135c.m73259d(future2);
            return;
        }
        C2949e0 c2949e0M13893p = C2949e0.m13893p(getApplicationContext());
        Intrinsics.checkNotNullExpressionValue(c2949e0M13893p, "getInstance(applicationContext)");
        InterfaceC22388v interfaceC22388vMo13803k0 = c2949e0M13893p.m13907u().mo13803k0();
        String string = getId().toString();
        Intrinsics.checkNotNullExpressionValue(string, "id.toString()");
        C22387u c22387uMo71357h = interfaceC22388vMo13803k0.mo71357h(string);
        if (c22387uMo71357h == null) {
            C2986a future3 = this.future;
            Intrinsics.checkNotNullExpressionValue(future3, "future");
            AbstractC23135c.m73259d(future3);
            return;
        }
        C21752n c21752nM13906t = c2949e0M13893p.m13906t();
        Intrinsics.checkNotNullExpressionValue(c21752nM13906t, "workManagerImpl.trackers");
        C20655e c20655e = new C20655e(c21752nM13906t, this);
        c20655e.mo66095a(CollectionsKt.listOf(c22387uMo71357h));
        String string2 = getId().toString();
        Intrinsics.checkNotNullExpressionValue(string2, "id.toString()");
        if (!c20655e.m66098d(string2)) {
            abstractC2995mM14047e.mo14050a(AbstractC23135c.f68607a, "Constraints not met for delegate " + strM13783k + ". Requesting retry.");
            C2986a future4 = this.future;
            Intrinsics.checkNotNullExpressionValue(future4, "future");
            AbstractC23135c.m73260e(future4);
            return;
        }
        abstractC2995mM14047e.mo14050a(AbstractC23135c.f68607a, "Constraints met for delegate " + strM13783k);
        try {
            AbstractC2994l abstractC2994l = this.delegate;
            Intrinsics.checkNotNull(abstractC2994l);
            final InterfaceFutureC11769o interfaceFutureC11769oStartWork = abstractC2994l.startWork();
            Intrinsics.checkNotNullExpressionValue(interfaceFutureC11769oStartWork, "delegate!!.startWork()");
            interfaceFutureC11769oStartWork.mo5612b(new Runnable() { // from class: y4.b
                @Override // java.lang.Runnable
                public final void run() {
                    ConstraintTrackingWorker.m14022e(this.f68605a, interfaceFutureC11769oStartWork);
                }
            }, getBackgroundExecutor());
        } catch (Throwable th2) {
            abstractC2995mM14047e.mo14051b(AbstractC23135c.f68607a, "Delegated worker " + strM13783k + " threw exception in startWork.", th2);
            synchronized (this.lock) {
                try {
                    if (!this.areConstraintsUnmet) {
                        C2986a future5 = this.future;
                        Intrinsics.checkNotNullExpressionValue(future5, "future");
                        AbstractC23135c.m73259d(future5);
                    } else {
                        abstractC2995mM14047e.mo14050a(AbstractC23135c.f68607a, "Constraints were unmet, Retrying.");
                        C2986a future6 = this.future;
                        Intrinsics.checkNotNullExpressionValue(future6, "future");
                        AbstractC23135c.m73260e(future6);
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }
    }

    @Override // p543r4.InterfaceC20653c
    /* renamed from: f */
    public void mo13863f(List workSpecs) {
        Intrinsics.checkNotNullParameter(workSpecs, "workSpecs");
    }

    @Override // androidx.work.AbstractC2994l
    public void onStopped() {
        super.onStopped();
        AbstractC2994l abstractC2994l = this.delegate;
        if (abstractC2994l == null || abstractC2994l.isStopped()) {
            return;
        }
        abstractC2994l.stop();
    }

    @Override // androidx.work.AbstractC2994l
    public InterfaceFutureC11769o startWork() {
        getBackgroundExecutor().execute(new Runnable() { // from class: y4.a
            @Override // java.lang.Runnable
            public final void run() {
                ConstraintTrackingWorker.m14023g(this.f68604a);
            }
        });
        C2986a future = this.future;
        Intrinsics.checkNotNullExpressionValue(future, "future");
        return future;
    }
}
