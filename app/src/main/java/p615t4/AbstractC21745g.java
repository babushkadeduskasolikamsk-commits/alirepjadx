package p615t4;

import android.content.Context;
import androidx.work.AbstractC2995m;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import p543r4.InterfaceC20651a;
import p732x4.InterfaceC22905c;

/* renamed from: t4.g */
/* loaded from: classes.dex */
public abstract class AbstractC21745g {

    /* renamed from: a */
    public final InterfaceC22905c f64163a;

    /* renamed from: b */
    public final Context f64164b;

    /* renamed from: c */
    public final Object f64165c;

    /* renamed from: d */
    public final LinkedHashSet f64166d;

    /* renamed from: e */
    public Object f64167e;

    public AbstractC21745g(Context context, InterfaceC22905c taskExecutor) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(taskExecutor, "taskExecutor");
        this.f64163a = taskExecutor;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "context.applicationContext");
        this.f64164b = applicationContext;
        this.f64165c = new Object();
        this.f64166d = new LinkedHashSet();
    }

    /* renamed from: b */
    public static final void m69573b(List listenersList, AbstractC21745g this$0) {
        Intrinsics.checkNotNullParameter(listenersList, "$listenersList");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Iterator it = listenersList.iterator();
        while (it.hasNext()) {
            ((InterfaceC20651a) it.next()).mo66090a(this$0.f64167e);
        }
    }

    /* renamed from: c */
    public final void m69574c(InterfaceC20651a listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        synchronized (this.f64165c) {
            try {
                if (this.f64166d.add(listener)) {
                    if (this.f64166d.size() == 1) {
                        this.f64167e = mo69565e();
                        AbstractC2995m.m14047e().mo14050a(AbstractC21746h.f64168a, getClass().getSimpleName() + ": initial state = " + this.f64167e);
                        mo13885h();
                    }
                    listener.mo66090a(this.f64167e);
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: d */
    public final Context m69575d() {
        return this.f64164b;
    }

    /* renamed from: e */
    public abstract Object mo69565e();

    /* renamed from: f */
    public final void m69576f(InterfaceC20651a listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        synchronized (this.f64165c) {
            try {
                if (this.f64166d.remove(listener) && this.f64166d.isEmpty()) {
                    mo13886i();
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: g */
    public final void m69577g(Object obj) {
        synchronized (this.f64165c) {
            Object obj2 = this.f64167e;
            if (obj2 == null || !Intrinsics.areEqual(obj2, obj)) {
                this.f64167e = obj;
                final List list = CollectionsKt.toList(this.f64166d);
                this.f64163a.mo72562a().execute(new Runnable() { // from class: t4.f
                    @Override // java.lang.Runnable
                    public final void run() {
                        AbstractC21745g.m69573b(list, this);
                    }
                });
                Unit unit = Unit.INSTANCE;
            }
        }
    }

    /* renamed from: h */
    public abstract void mo13885h();

    /* renamed from: i */
    public abstract void mo13886i();
}
