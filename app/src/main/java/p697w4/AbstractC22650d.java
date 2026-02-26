package p697w4;

import android.os.Build;
import androidx.work.C2924c;
import androidx.work.C2926e;
import androidx.work.impl.InterfaceC2975t;
import androidx.work.impl.workers.ConstraintTrackingWorker;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import p667v4.C22387u;

/* renamed from: w4.d */
/* loaded from: classes.dex */
public abstract class AbstractC22650d {
    /* renamed from: a */
    public static final C22387u m72176a(C22387u workSpec) throws Throwable {
        Intrinsics.checkNotNullParameter(workSpec, "workSpec");
        C2924c c2924c = workSpec.f66487j;
        String str = workSpec.f66480c;
        if (Intrinsics.areEqual(str, ConstraintTrackingWorker.class.getName()) || !(c2924c.m13760f() || c2924c.m13763i())) {
            return workSpec;
        }
        C2926e c2926eM13785a = new C2926e.a().m13787c(workSpec.f66482e).m13791g("androidx.work.impl.workers.ConstraintTrackingWorker.ARGUMENT_CLASS_NAME", str).m13785a();
        Intrinsics.checkNotNullExpressionValue(c2926eM13785a, "Builder().putAll(workSpe…ame)\n            .build()");
        String name = ConstraintTrackingWorker.class.getName();
        Intrinsics.checkNotNullExpressionValue(name, "name");
        return C22387u.m71340e(workSpec, null, null, name, null, c2926eM13785a, null, 0L, 0L, 0L, null, 0, null, 0L, 0L, 0L, 0L, false, null, 0, 0, 1048555, null);
    }

    /* renamed from: b */
    public static final boolean m72177b(List list, String str) throws ClassNotFoundException {
        Class<?> cls;
        List list2;
        try {
            cls = Class.forName(str);
            list2 = list;
        } catch (ClassNotFoundException unused) {
        }
        if ((list2 instanceof Collection) && list2.isEmpty()) {
            return false;
        }
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            if (cls.isAssignableFrom(((InterfaceC2975t) it.next()).getClass())) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: c */
    public static final C22387u m72178c(List schedulers, C22387u workSpec) {
        Intrinsics.checkNotNullParameter(schedulers, "schedulers");
        Intrinsics.checkNotNullParameter(workSpec, "workSpec");
        int i11 = Build.VERSION.SDK_INT;
        return (23 > i11 || i11 >= 26) ? (i11 > 22 || !m72177b(schedulers, "androidx.work.impl.background.gcm.GcmScheduler")) ? workSpec : m72176a(workSpec) : m72176a(workSpec);
    }
}
