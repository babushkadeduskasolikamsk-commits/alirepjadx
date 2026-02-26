package androidx.window.layout;

import android.app.Activity;
import android.content.Context;
import androidx.core.util.InterfaceC1607b;
import androidx.window.core.Version;
import androidx.window.layout.C2902l;
import androidx.window.layout.InterfaceC2897g;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p252h.AbstractC14982b;

/* renamed from: androidx.window.layout.l */
/* loaded from: classes3.dex */
public final class C2902l implements InterfaceC2904n {

    /* renamed from: d */
    public static volatile C2902l f10520d;

    /* renamed from: a */
    public InterfaceC2897g f10522a;

    /* renamed from: b */
    public final CopyOnWriteArrayList f10523b = new CopyOnWriteArrayList();

    /* renamed from: c */
    public static final a f10519c = new a(null);

    /* renamed from: e */
    public static final ReentrantLock f10521e = new ReentrantLock();

    /* renamed from: androidx.window.layout.l$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final C2902l m13676a(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            if (C2902l.f10520d == null) {
                ReentrantLock reentrantLock = C2902l.f10521e;
                reentrantLock.lock();
                try {
                    if (C2902l.f10520d == null) {
                        C2902l.f10520d = new C2902l(C2902l.f10519c.m13677b(context));
                    }
                    Unit unit = Unit.INSTANCE;
                    reentrantLock.unlock();
                } catch (Throwable th2) {
                    reentrantLock.unlock();
                    throw th2;
                }
            }
            C2902l c2902l = C2902l.f10520d;
            Intrinsics.checkNotNull(c2902l);
            return c2902l;
        }

        /* renamed from: b */
        public final InterfaceC2897g m13677b(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            try {
                if (m13678c(SidecarCompat.f10467f.m13639c())) {
                    SidecarCompat sidecarCompat = new SidecarCompat(context);
                    if (sidecarCompat.m13636l()) {
                        return sidecarCompat;
                    }
                    return null;
                }
            } catch (Throwable unused) {
            }
            return null;
        }

        /* renamed from: c */
        public final boolean m13678c(Version version) {
            return version != null && version.compareTo(Version.f10434f.m13582a()) >= 0;
        }

        public a() {
        }
    }

    /* renamed from: androidx.window.layout.l$b */
    public final class b implements InterfaceC2897g.a {

        /* renamed from: a */
        public final /* synthetic */ C2902l f10524a;

        public b(C2902l this$0) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            this.f10524a = this$0;
        }

        @Override // androidx.window.layout.InterfaceC2897g.a
        /* renamed from: a */
        public void mo13640a(Activity activity, C2909s newLayout) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(newLayout, "newLayout");
            Iterator it = this.f10524a.m13674h().iterator();
            while (it.hasNext()) {
                c cVar = (c) it.next();
                if (Intrinsics.areEqual(cVar.m13682d(), activity)) {
                    cVar.m13681b(newLayout);
                }
            }
        }
    }

    /* renamed from: androidx.window.layout.l$c */
    public static final class c {

        /* renamed from: a */
        public final Activity f10525a;

        /* renamed from: b */
        public final Executor f10526b;

        /* renamed from: c */
        public final InterfaceC1607b f10527c;

        /* renamed from: d */
        public C2909s f10528d;

        public c(Activity activity, Executor executor, InterfaceC1607b callback) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(executor, "executor");
            Intrinsics.checkNotNullParameter(callback, "callback");
            this.f10525a = activity;
            this.f10526b = executor;
            this.f10527c = callback;
        }

        /* renamed from: c */
        public static final void m13680c(c this$0, C2909s newLayoutInfo) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(newLayoutInfo, "$newLayoutInfo");
            this$0.f10527c.accept(newLayoutInfo);
        }

        /* renamed from: b */
        public final void m13681b(final C2909s newLayoutInfo) {
            Intrinsics.checkNotNullParameter(newLayoutInfo, "newLayoutInfo");
            this.f10528d = newLayoutInfo;
            this.f10526b.execute(new Runnable() { // from class: androidx.window.layout.m
                @Override // java.lang.Runnable
                public final void run() {
                    C2902l.c.m13680c(this.f10529a, newLayoutInfo);
                }
            });
        }

        /* renamed from: d */
        public final Activity m13682d() {
            return this.f10525a;
        }

        /* renamed from: e */
        public final InterfaceC1607b m13683e() {
            return this.f10527c;
        }

        /* renamed from: f */
        public final C2909s m13684f() {
            return this.f10528d;
        }
    }

    public C2902l(InterfaceC2897g interfaceC2897g) {
        this.f10522a = interfaceC2897g;
        InterfaceC2897g interfaceC2897g2 = this.f10522a;
        if (interfaceC2897g2 == null) {
            return;
        }
        interfaceC2897g2.mo13628a(new b(this));
    }

    @Override // androidx.window.layout.InterfaceC2904n
    /* renamed from: a */
    public void mo13652a(Activity activity, Executor executor, InterfaceC1607b callback) {
        C2909s c2909sM13684f;
        Object next;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(executor, "executor");
        Intrinsics.checkNotNullParameter(callback, "callback");
        ReentrantLock reentrantLock = f10521e;
        reentrantLock.lock();
        try {
            InterfaceC2897g interfaceC2897gM13673g = m13673g();
            if (interfaceC2897gM13673g == null) {
                callback.accept(new C2909s(CollectionsKt.emptyList()));
                return;
            }
            boolean zM13675i = m13675i(activity);
            c cVar = new c(activity, executor, callback);
            m13674h().add(cVar);
            if (zM13675i) {
                Iterator it = m13674h().iterator();
                while (true) {
                    c2909sM13684f = null;
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    } else {
                        next = it.next();
                        if (Intrinsics.areEqual(activity, ((c) next).m13682d())) {
                            break;
                        }
                    }
                }
                c cVar2 = (c) next;
                if (cVar2 != null) {
                    c2909sM13684f = cVar2.m13684f();
                }
                if (c2909sM13684f != null) {
                    cVar.m13681b(c2909sM13684f);
                }
            } else {
                interfaceC2897gM13673g.mo13629b(activity);
            }
            Unit unit = Unit.INSTANCE;
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // androidx.window.layout.InterfaceC2904n
    /* renamed from: b */
    public void mo13653b(InterfaceC1607b callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        synchronized (f10521e) {
            try {
                if (m13673g() == null) {
                    return;
                }
                ArrayList arrayList = new ArrayList();
                Iterator it = m13674h().iterator();
                while (it.hasNext()) {
                    c callbackWrapper = (c) it.next();
                    if (callbackWrapper.m13683e() == callback) {
                        Intrinsics.checkNotNullExpressionValue(callbackWrapper, "callbackWrapper");
                        arrayList.add(callbackWrapper);
                    }
                }
                m13674h().removeAll(arrayList);
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    m13672f(((c) it2.next()).m13682d());
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: f */
    public final void m13672f(Activity activity) {
        CopyOnWriteArrayList copyOnWriteArrayList = this.f10523b;
        if (!AbstractC14982b.m52392a(copyOnWriteArrayList) || !copyOnWriteArrayList.isEmpty()) {
            Iterator it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                if (Intrinsics.areEqual(((c) it.next()).m13682d(), activity)) {
                    return;
                }
            }
        }
        InterfaceC2897g interfaceC2897g = this.f10522a;
        if (interfaceC2897g == null) {
            return;
        }
        interfaceC2897g.mo13630c(activity);
    }

    /* renamed from: g */
    public final InterfaceC2897g m13673g() {
        return this.f10522a;
    }

    /* renamed from: h */
    public final CopyOnWriteArrayList m13674h() {
        return this.f10523b;
    }

    /* renamed from: i */
    public final boolean m13675i(Activity activity) {
        CopyOnWriteArrayList copyOnWriteArrayList = this.f10523b;
        if (AbstractC14982b.m52392a(copyOnWriteArrayList) && copyOnWriteArrayList.isEmpty()) {
            return false;
        }
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            if (Intrinsics.areEqual(((c) it.next()).m13682d(), activity)) {
                return true;
            }
        }
        return false;
    }
}
