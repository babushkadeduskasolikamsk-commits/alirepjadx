package androidx.window.layout;

import android.app.Activity;
import androidx.core.util.InterfaceC1607b;
import androidx.window.extensions.layout.WindowLayoutComponent;
import androidx.window.extensions.layout.WindowLayoutInfo;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.locks.ReentrantLock;
import java.util.function.Consumer;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import p315j$.util.function.Consumer$CC;

/* renamed from: androidx.window.layout.h */
/* loaded from: classes3.dex */
public final class C2898h implements InterfaceC2904n {

    /* renamed from: a */
    public final WindowLayoutComponent f10494a;

    /* renamed from: b */
    public final ReentrantLock f10495b;

    /* renamed from: c */
    public final Map f10496c;

    /* renamed from: d */
    public final Map f10497d;

    /* renamed from: androidx.window.layout.h$a */
    /* loaded from: classes.dex */
    public static final class a implements Consumer {

        /* renamed from: a */
        public final Activity f10498a;

        /* renamed from: b */
        public final ReentrantLock f10499b;

        /* renamed from: c */
        public C2909s f10500c;

        /* renamed from: d */
        public final Set f10501d;

        public a(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            this.f10498a = activity;
            this.f10499b = new ReentrantLock();
            this.f10501d = new LinkedHashSet();
        }

        @Override // java.util.function.Consumer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(WindowLayoutInfo value) {
            Intrinsics.checkNotNullParameter(value, "value");
            ReentrantLock reentrantLock = this.f10499b;
            reentrantLock.lock();
            try {
                this.f10500c = C2899i.f10502a.m13659b(this.f10498a, value);
                Iterator it = this.f10501d.iterator();
                while (it.hasNext()) {
                    ((InterfaceC1607b) it.next()).accept(this.f10500c);
                }
                Unit unit = Unit.INSTANCE;
                reentrantLock.unlock();
            } catch (Throwable th2) {
                reentrantLock.unlock();
                throw th2;
            }
        }

        public /* synthetic */ Consumer andThen(Consumer consumer) {
            return Consumer$CC.$default$andThen(this, consumer);
        }

        /* renamed from: b */
        public final void m13655b(InterfaceC1607b listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            ReentrantLock reentrantLock = this.f10499b;
            reentrantLock.lock();
            try {
                C2909s c2909s = this.f10500c;
                if (c2909s != null) {
                    listener.accept(c2909s);
                }
                this.f10501d.add(listener);
            } finally {
                reentrantLock.unlock();
            }
        }

        /* renamed from: c */
        public final boolean m13656c() {
            return this.f10501d.isEmpty();
        }

        /* renamed from: d */
        public final void m13657d(InterfaceC1607b listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            ReentrantLock reentrantLock = this.f10499b;
            reentrantLock.lock();
            try {
                this.f10501d.remove(listener);
            } finally {
                reentrantLock.unlock();
            }
        }
    }

    public C2898h(WindowLayoutComponent component) {
        Intrinsics.checkNotNullParameter(component, "component");
        this.f10494a = component;
        this.f10495b = new ReentrantLock();
        this.f10496c = new LinkedHashMap();
        this.f10497d = new LinkedHashMap();
    }

    @Override // androidx.window.layout.InterfaceC2904n
    /* renamed from: a */
    public void mo13652a(Activity activity, Executor executor, InterfaceC1607b callback) {
        Unit unit;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(executor, "executor");
        Intrinsics.checkNotNullParameter(callback, "callback");
        ReentrantLock reentrantLock = this.f10495b;
        reentrantLock.lock();
        try {
            a aVar = (a) this.f10496c.get(activity);
            if (aVar == null) {
                unit = null;
            } else {
                aVar.m13655b(callback);
                this.f10497d.put(callback, activity);
                unit = Unit.INSTANCE;
            }
            if (unit == null) {
                a aVar2 = new a(activity);
                this.f10496c.put(activity, aVar2);
                this.f10497d.put(callback, activity);
                aVar2.m13655b(callback);
                this.f10494a.addWindowLayoutInfoListener(activity, aVar2);
            }
            Unit unit2 = Unit.INSTANCE;
            reentrantLock.unlock();
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    @Override // androidx.window.layout.InterfaceC2904n
    /* renamed from: b */
    public void mo13653b(InterfaceC1607b callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        ReentrantLock reentrantLock = this.f10495b;
        reentrantLock.lock();
        try {
            Activity activity = (Activity) this.f10497d.get(callback);
            if (activity == null) {
                reentrantLock.unlock();
                return;
            }
            a aVar = (a) this.f10496c.get(activity);
            if (aVar == null) {
                reentrantLock.unlock();
                return;
            }
            aVar.m13657d(callback);
            if (aVar.m13656c()) {
                this.f10494a.removeWindowLayoutInfoListener(aVar);
            }
            Unit unit = Unit.INSTANCE;
            reentrantLock.unlock();
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }
}
