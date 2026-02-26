package androidx.view;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: androidx.activity.t */
/* loaded from: classes.dex */
public abstract class AbstractC0472t {

    /* renamed from: a */
    public boolean f1252a;

    /* renamed from: b */
    public final CopyOnWriteArrayList f1253b = new CopyOnWriteArrayList();

    /* renamed from: c */
    public Function0 f1254c;

    public AbstractC0472t(boolean z11) {
        this.f1252a = z11;
    }

    /* renamed from: a */
    public final void m1262a(InterfaceC0434c cancellable) {
        Intrinsics.checkNotNullParameter(cancellable, "cancellable");
        this.f1253b.add(cancellable);
    }

    /* renamed from: b */
    public final Function0 m1263b() {
        return this.f1254c;
    }

    /* renamed from: c */
    public void mo1264c() {
    }

    /* renamed from: d */
    public abstract void mo1265d();

    /* renamed from: e */
    public void mo1266e(BackEventCompat backEvent) {
        Intrinsics.checkNotNullParameter(backEvent, "backEvent");
    }

    /* renamed from: f */
    public void mo1267f(BackEventCompat backEvent) {
        Intrinsics.checkNotNullParameter(backEvent, "backEvent");
    }

    /* renamed from: g */
    public final boolean m1268g() {
        return this.f1252a;
    }

    /* renamed from: h */
    public final void m1269h() {
        Iterator it = this.f1253b.iterator();
        while (it.hasNext()) {
            ((InterfaceC0434c) it.next()).cancel();
        }
    }

    /* renamed from: i */
    public final void m1270i(InterfaceC0434c cancellable) {
        Intrinsics.checkNotNullParameter(cancellable, "cancellable");
        this.f1253b.remove(cancellable);
    }

    /* renamed from: j */
    public final void m1271j(boolean z11) {
        this.f1252a = z11;
        Function0 function0 = this.f1254c;
        if (function0 != null) {
            function0.invoke();
        }
    }

    /* renamed from: k */
    public final void m1272k(Function0 function0) {
        this.f1254c = function0;
    }
}
