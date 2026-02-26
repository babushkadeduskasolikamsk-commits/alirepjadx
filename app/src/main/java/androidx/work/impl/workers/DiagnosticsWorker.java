package androidx.work.impl.workers;

import android.content.Context;
import androidx.work.AbstractC2994l;
import androidx.work.AbstractC2995m;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import androidx.work.impl.C2949e0;
import androidx.work.impl.WorkDatabase;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p667v4.InterfaceC22376j;
import p667v4.InterfaceC22381o;
import p667v4.InterfaceC22388v;
import p667v4.InterfaceC22392z;
import p769y4.AbstractC23136d;

@Metadata(m57990d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m57991d2 = {"Landroidx/work/impl/workers/DiagnosticsWorker;", "Landroidx/work/Worker;", "Landroid/content/Context;", "context", "Landroidx/work/WorkerParameters;", "parameters", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "Landroidx/work/l$a;", "doWork", "()Landroidx/work/l$a;", "work-runtime_release"}, m57992k = 1, m57993mv = {1, 7, 1}, m57995xi = 48)
/* loaded from: classes3.dex */
public final class DiagnosticsWorker extends Worker {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiagnosticsWorker(@NotNull Context context, @NotNull WorkerParameters parameters) {
        super(context, parameters);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parameters, "parameters");
    }

    @Override // androidx.work.Worker
    public AbstractC2994l.a doWork() {
        C2949e0 c2949e0M13893p = C2949e0.m13893p(getApplicationContext());
        Intrinsics.checkNotNullExpressionValue(c2949e0M13893p, "getInstance(applicationContext)");
        WorkDatabase workDatabaseM13907u = c2949e0M13893p.m13907u();
        Intrinsics.checkNotNullExpressionValue(workDatabaseM13907u, "workManager.workDatabase");
        InterfaceC22388v interfaceC22388vMo13803k0 = workDatabaseM13907u.mo13803k0();
        InterfaceC22381o interfaceC22381oMo13801i0 = workDatabaseM13907u.mo13801i0();
        InterfaceC22392z interfaceC22392zMo13804l0 = workDatabaseM13907u.mo13804l0();
        InterfaceC22376j interfaceC22376jMo13800h0 = workDatabaseM13907u.mo13800h0();
        List listMo71352c = interfaceC22388vMo13803k0.mo71352c(System.currentTimeMillis() - TimeUnit.DAYS.toMillis(1L));
        List listMo71368s = interfaceC22388vMo13803k0.mo71368s();
        List listMo71361l = interfaceC22388vMo13803k0.mo71361l(200);
        if (!listMo71352c.isEmpty()) {
            AbstractC2995m.m14047e().mo14054f(AbstractC23136d.f68608a, "Recently completed work:\n\n");
            AbstractC2995m.m14047e().mo14054f(AbstractC23136d.f68608a, AbstractC23136d.m73264d(interfaceC22381oMo13801i0, interfaceC22392zMo13804l0, interfaceC22376jMo13800h0, listMo71352c));
        }
        if (!listMo71368s.isEmpty()) {
            AbstractC2995m.m14047e().mo14054f(AbstractC23136d.f68608a, "Running work:\n\n");
            AbstractC2995m.m14047e().mo14054f(AbstractC23136d.f68608a, AbstractC23136d.m73264d(interfaceC22381oMo13801i0, interfaceC22392zMo13804l0, interfaceC22376jMo13800h0, listMo71368s));
        }
        if (!listMo71361l.isEmpty()) {
            AbstractC2995m.m14047e().mo14054f(AbstractC23136d.f68608a, "Enqueued work:\n\n");
            AbstractC2995m.m14047e().mo14054f(AbstractC23136d.f68608a, AbstractC23136d.m73264d(interfaceC22381oMo13801i0, interfaceC22392zMo13804l0, interfaceC22376jMo13800h0, listMo71361l));
        }
        AbstractC2994l.a aVarM14043c = AbstractC2994l.a.m14043c();
        Intrinsics.checkNotNullExpressionValue(aVarM14043c, "success()");
        return aVarM14043c;
    }
}
