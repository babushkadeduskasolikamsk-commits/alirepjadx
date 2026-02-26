package androidx.view;

import android.os.Build;
import android.window.BackEvent;
import android.window.OnBackAnimationCallback;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.core.util.InterfaceC1607b;
import androidx.view.InterfaceC2172s;
import androidx.view.InterfaceC2178v;
import androidx.view.Lifecycle;
import androidx.view.OnBackPressedDispatcher;
import com.taobao.process.interaction.utils.MonitorContants;
import java.util.Iterator;
import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p252h.AbstractC14982b;

/* loaded from: classes.dex */
public final class OnBackPressedDispatcher {

    /* renamed from: a */
    public final Runnable f1162a;

    /* renamed from: b */
    public final InterfaceC1607b f1163b;

    /* renamed from: c */
    public final ArrayDeque f1164c;

    /* renamed from: d */
    public AbstractC0472t f1165d;

    /* renamed from: e */
    public OnBackInvokedCallback f1166e;

    /* renamed from: f */
    public OnBackInvokedDispatcher f1167f;

    /* renamed from: g */
    public boolean f1168g;

    /* renamed from: h */
    public boolean f1169h;

    @Metadata(m57990d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\b\u0082\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, m57991d2 = {"Landroidx/activity/OnBackPressedDispatcher$LifecycleOnBackPressedCancellable;", "Landroidx/lifecycle/s;", "Landroidx/activity/c;", "Landroidx/lifecycle/Lifecycle;", MonitorContants.IpcTypeLifeCycle, "Landroidx/activity/t;", "onBackPressedCallback", "<init>", "(Landroidx/activity/OnBackPressedDispatcher;Landroidx/lifecycle/Lifecycle;Landroidx/activity/t;)V", "Landroidx/lifecycle/v;", "source", "Landroidx/lifecycle/Lifecycle$Event;", "event", "", "g", "(Landroidx/lifecycle/v;Landroidx/lifecycle/Lifecycle$Event;)V", "cancel", "()V", "a", "Landroidx/lifecycle/Lifecycle;", "b", "Landroidx/activity/t;", "c", "Landroidx/activity/c;", "currentCancellable", "activity_release"}, m57992k = 1, m57993mv = {1, 8, 0}, m57995xi = 48)
    public final class LifecycleOnBackPressedCancellable implements InterfaceC2172s, InterfaceC0434c {

        /* renamed from: a, reason: from kotlin metadata */
        public final Lifecycle lifecycle;

        /* renamed from: b, reason: from kotlin metadata */
        public final AbstractC0472t onBackPressedCallback;

        /* renamed from: c, reason: from kotlin metadata */
        public InterfaceC0434c currentCancellable;

        /* renamed from: d */
        public final /* synthetic */ OnBackPressedDispatcher f1173d;

        public LifecycleOnBackPressedCancellable(OnBackPressedDispatcher onBackPressedDispatcher, Lifecycle lifecycle, AbstractC0472t onBackPressedCallback) {
            Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
            Intrinsics.checkNotNullParameter(onBackPressedCallback, "onBackPressedCallback");
            this.f1173d = onBackPressedDispatcher;
            this.lifecycle = lifecycle;
            this.onBackPressedCallback = onBackPressedCallback;
            lifecycle.mo10257a(this);
        }

        @Override // androidx.view.InterfaceC0434c
        public void cancel() {
            this.lifecycle.mo10260d(this);
            this.onBackPressedCallback.m1270i(this);
            InterfaceC0434c interfaceC0434c = this.currentCancellable;
            if (interfaceC0434c != null) {
                interfaceC0434c.cancel();
            }
            this.currentCancellable = null;
        }

        @Override // androidx.view.InterfaceC2172s
        /* renamed from: g */
        public void mo1155g(InterfaceC2178v source, Lifecycle.Event event) {
            Intrinsics.checkNotNullParameter(source, "source");
            Intrinsics.checkNotNullParameter(event, "event");
            if (event == Lifecycle.Event.ON_START) {
                this.currentCancellable = this.f1173d.m1173j(this.onBackPressedCallback);
                return;
            }
            if (event != Lifecycle.Event.ON_STOP) {
                if (event == Lifecycle.Event.ON_DESTROY) {
                    cancel();
                }
            } else {
                InterfaceC0434c interfaceC0434c = this.currentCancellable;
                if (interfaceC0434c != null) {
                    interfaceC0434c.cancel();
                }
            }
        }
    }

    /* renamed from: androidx.activity.OnBackPressedDispatcher$a */
    public static final class C0421a {

        /* renamed from: a */
        public static final C0421a f1174a = new C0421a();

        /* renamed from: c */
        public static final void m1182c(Function0 onBackInvoked) {
            Intrinsics.checkNotNullParameter(onBackInvoked, "$onBackInvoked");
            onBackInvoked.invoke();
        }

        /* renamed from: b */
        public final OnBackInvokedCallback m1183b(final Function0 onBackInvoked) {
            Intrinsics.checkNotNullParameter(onBackInvoked, "onBackInvoked");
            return new OnBackInvokedCallback() { // from class: androidx.activity.u
                @Override // android.window.OnBackInvokedCallback
                public final void onBackInvoked() {
                    OnBackPressedDispatcher.C0421a.m1182c(onBackInvoked);
                }
            };
        }

        /* renamed from: d */
        public final void m1184d(Object dispatcher, int i11, Object callback) {
            Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
            Intrinsics.checkNotNullParameter(callback, "callback");
            ((OnBackInvokedDispatcher) dispatcher).registerOnBackInvokedCallback(i11, (OnBackInvokedCallback) callback);
        }

        /* renamed from: e */
        public final void m1185e(Object dispatcher, Object callback) {
            Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
            Intrinsics.checkNotNullParameter(callback, "callback");
            ((OnBackInvokedDispatcher) dispatcher).unregisterOnBackInvokedCallback((OnBackInvokedCallback) callback);
        }
    }

    /* renamed from: androidx.activity.OnBackPressedDispatcher$b */
    public static final class C0422b {

        /* renamed from: a */
        public static final C0422b f1175a = new C0422b();

        /* renamed from: androidx.activity.OnBackPressedDispatcher$b$a */
        public static final class a implements OnBackAnimationCallback {

            /* renamed from: a */
            public final /* synthetic */ Function1 f1176a;

            /* renamed from: b */
            public final /* synthetic */ Function1 f1177b;

            /* renamed from: c */
            public final /* synthetic */ Function0 f1178c;

            /* renamed from: d */
            public final /* synthetic */ Function0 f1179d;

            public a(Function1 function1, Function1 function12, Function0 function0, Function0 function02) {
                this.f1176a = function1;
                this.f1177b = function12;
                this.f1178c = function0;
                this.f1179d = function02;
            }

            @Override // android.window.OnBackAnimationCallback
            public void onBackCancelled() {
                this.f1179d.invoke();
            }

            @Override // android.window.OnBackInvokedCallback
            public void onBackInvoked() {
                this.f1178c.invoke();
            }

            @Override // android.window.OnBackAnimationCallback
            public void onBackProgressed(BackEvent backEvent) {
                Intrinsics.checkNotNullParameter(backEvent, "backEvent");
                this.f1177b.invoke(new BackEventCompat(backEvent));
            }

            @Override // android.window.OnBackAnimationCallback
            public void onBackStarted(BackEvent backEvent) {
                Intrinsics.checkNotNullParameter(backEvent, "backEvent");
                this.f1176a.invoke(new BackEventCompat(backEvent));
            }
        }

        /* renamed from: a */
        public final OnBackInvokedCallback m1186a(Function1 onBackStarted, Function1 onBackProgressed, Function0 onBackInvoked, Function0 onBackCancelled) {
            Intrinsics.checkNotNullParameter(onBackStarted, "onBackStarted");
            Intrinsics.checkNotNullParameter(onBackProgressed, "onBackProgressed");
            Intrinsics.checkNotNullParameter(onBackInvoked, "onBackInvoked");
            Intrinsics.checkNotNullParameter(onBackCancelled, "onBackCancelled");
            return new a(onBackStarted, onBackProgressed, onBackInvoked, onBackCancelled);
        }
    }

    /* renamed from: androidx.activity.OnBackPressedDispatcher$c */
    public final class C0423c implements InterfaceC0434c {

        /* renamed from: a */
        public final AbstractC0472t f1180a;

        /* renamed from: b */
        public final /* synthetic */ OnBackPressedDispatcher f1181b;

        public C0423c(OnBackPressedDispatcher onBackPressedDispatcher, AbstractC0472t onBackPressedCallback) {
            Intrinsics.checkNotNullParameter(onBackPressedCallback, "onBackPressedCallback");
            this.f1181b = onBackPressedDispatcher;
            this.f1180a = onBackPressedCallback;
        }

        @Override // androidx.view.InterfaceC0434c
        public void cancel() {
            this.f1181b.f1164c.remove(this.f1180a);
            if (Intrinsics.areEqual(this.f1181b.f1165d, this.f1180a)) {
                this.f1180a.mo1264c();
                this.f1181b.f1165d = null;
            }
            this.f1180a.m1270i(this);
            Function0 function0M1263b = this.f1180a.m1263b();
            if (function0M1263b != null) {
                function0M1263b.invoke();
            }
            this.f1180a.m1272k(null);
        }
    }

    public OnBackPressedDispatcher(Runnable runnable, InterfaceC1607b interfaceC1607b) {
        this.f1162a = runnable;
        this.f1163b = interfaceC1607b;
        this.f1164c = new ArrayDeque();
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 33) {
            this.f1166e = i11 >= 34 ? C0422b.f1175a.m1186a(new Function1<BackEventCompat, Unit>() { // from class: androidx.activity.OnBackPressedDispatcher.1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(BackEventCompat backEventCompat) {
                    invoke2(backEventCompat);
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@NotNull BackEventCompat backEvent) {
                    Intrinsics.checkNotNullParameter(backEvent, "backEvent");
                    OnBackPressedDispatcher.this.m1177n(backEvent);
                }
            }, new Function1<BackEventCompat, Unit>() { // from class: androidx.activity.OnBackPressedDispatcher.2
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(BackEventCompat backEventCompat) {
                    invoke2(backEventCompat);
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@NotNull BackEventCompat backEvent) {
                    Intrinsics.checkNotNullParameter(backEvent, "backEvent");
                    OnBackPressedDispatcher.this.m1176m(backEvent);
                }
            }, new Function0<Unit>() { // from class: androidx.activity.OnBackPressedDispatcher.3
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
                    OnBackPressedDispatcher.this.m1175l();
                }
            }, new Function0<Unit>() { // from class: androidx.activity.OnBackPressedDispatcher.4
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
                    OnBackPressedDispatcher.this.m1174k();
                }
            }) : C0421a.f1174a.m1183b(new Function0<Unit>() { // from class: androidx.activity.OnBackPressedDispatcher.5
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
                    OnBackPressedDispatcher.this.m1175l();
                }
            });
        }
    }

    /* renamed from: h */
    public final void m1171h(AbstractC0472t onBackPressedCallback) {
        Intrinsics.checkNotNullParameter(onBackPressedCallback, "onBackPressedCallback");
        m1173j(onBackPressedCallback);
    }

    /* renamed from: i */
    public final void m1172i(InterfaceC2178v owner, AbstractC0472t onBackPressedCallback) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(onBackPressedCallback, "onBackPressedCallback");
        Lifecycle lifecycleMo1133U1 = owner.mo1133U1();
        if (lifecycleMo1133U1.mo10258b() == Lifecycle.State.DESTROYED) {
            return;
        }
        onBackPressedCallback.m1262a(new LifecycleOnBackPressedCancellable(this, lifecycleMo1133U1, onBackPressedCallback));
        m1180q();
        onBackPressedCallback.m1272k(new OnBackPressedDispatcher$addCallback$1(this));
    }

    /* renamed from: j */
    public final InterfaceC0434c m1173j(AbstractC0472t onBackPressedCallback) {
        Intrinsics.checkNotNullParameter(onBackPressedCallback, "onBackPressedCallback");
        this.f1164c.add(onBackPressedCallback);
        C0423c c0423c = new C0423c(this, onBackPressedCallback);
        onBackPressedCallback.m1262a(c0423c);
        m1180q();
        onBackPressedCallback.m1272k(new OnBackPressedDispatcher$addCancellableCallback$1(this));
        return c0423c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.lang.Object] */
    /* renamed from: k */
    public final void m1174k() {
        AbstractC0472t abstractC0472tPrevious;
        AbstractC0472t abstractC0472t = this.f1165d;
        if (abstractC0472t == null) {
            ArrayDeque arrayDeque = this.f1164c;
            ListIterator listIterator = arrayDeque.listIterator(arrayDeque.size());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    abstractC0472tPrevious = 0;
                    break;
                } else {
                    abstractC0472tPrevious = listIterator.previous();
                    if (((AbstractC0472t) abstractC0472tPrevious).m1268g()) {
                        break;
                    }
                }
            }
            abstractC0472t = abstractC0472tPrevious;
        }
        this.f1165d = null;
        if (abstractC0472t != null) {
            abstractC0472t.mo1264c();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.lang.Object] */
    /* renamed from: l */
    public final void m1175l() {
        AbstractC0472t abstractC0472tPrevious;
        AbstractC0472t abstractC0472t = this.f1165d;
        if (abstractC0472t == null) {
            ArrayDeque arrayDeque = this.f1164c;
            ListIterator listIterator = arrayDeque.listIterator(arrayDeque.size());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    abstractC0472tPrevious = 0;
                    break;
                } else {
                    abstractC0472tPrevious = listIterator.previous();
                    if (((AbstractC0472t) abstractC0472tPrevious).m1268g()) {
                        break;
                    }
                }
            }
            abstractC0472t = abstractC0472tPrevious;
        }
        this.f1165d = null;
        if (abstractC0472t != null) {
            abstractC0472t.mo1265d();
            return;
        }
        Runnable runnable = this.f1162a;
        if (runnable != null) {
            runnable.run();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.lang.Object] */
    /* renamed from: m */
    public final void m1176m(BackEventCompat backEventCompat) {
        AbstractC0472t abstractC0472tPrevious;
        AbstractC0472t abstractC0472t = this.f1165d;
        if (abstractC0472t == null) {
            ArrayDeque arrayDeque = this.f1164c;
            ListIterator listIterator = arrayDeque.listIterator(arrayDeque.size());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    abstractC0472tPrevious = 0;
                    break;
                } else {
                    abstractC0472tPrevious = listIterator.previous();
                    if (((AbstractC0472t) abstractC0472tPrevious).m1268g()) {
                        break;
                    }
                }
            }
            abstractC0472t = abstractC0472tPrevious;
        }
        if (abstractC0472t != null) {
            abstractC0472t.mo1266e(backEventCompat);
        }
    }

    /* renamed from: n */
    public final void m1177n(BackEventCompat backEventCompat) {
        Object objPrevious;
        ArrayDeque arrayDeque = this.f1164c;
        ListIterator<E> listIterator = arrayDeque.listIterator(arrayDeque.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                objPrevious = null;
                break;
            } else {
                objPrevious = listIterator.previous();
                if (((AbstractC0472t) objPrevious).m1268g()) {
                    break;
                }
            }
        }
        AbstractC0472t abstractC0472t = (AbstractC0472t) objPrevious;
        this.f1165d = abstractC0472t;
        if (abstractC0472t != null) {
            abstractC0472t.mo1267f(backEventCompat);
        }
    }

    /* renamed from: o */
    public final void m1178o(OnBackInvokedDispatcher invoker) {
        Intrinsics.checkNotNullParameter(invoker, "invoker");
        this.f1167f = invoker;
        m1179p(this.f1169h);
    }

    /* renamed from: p */
    public final void m1179p(boolean z11) {
        OnBackInvokedDispatcher onBackInvokedDispatcher = this.f1167f;
        OnBackInvokedCallback onBackInvokedCallback = this.f1166e;
        if (onBackInvokedDispatcher == null || onBackInvokedCallback == null) {
            return;
        }
        if (z11 && !this.f1168g) {
            C0421a.f1174a.m1184d(onBackInvokedDispatcher, 0, onBackInvokedCallback);
            this.f1168g = true;
        } else {
            if (z11 || !this.f1168g) {
                return;
            }
            C0421a.f1174a.m1185e(onBackInvokedDispatcher, onBackInvokedCallback);
            this.f1168g = false;
        }
    }

    /* renamed from: q */
    public final void m1180q() {
        boolean z11 = this.f1169h;
        ArrayDeque arrayDeque = this.f1164c;
        boolean z12 = false;
        if (!AbstractC14982b.m52392a(arrayDeque) || !arrayDeque.isEmpty()) {
            Iterator<E> it = arrayDeque.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                } else if (((AbstractC0472t) it.next()).m1268g()) {
                    z12 = true;
                    break;
                }
            }
        }
        this.f1169h = z12;
        if (z12 != z11) {
            InterfaceC1607b interfaceC1607b = this.f1163b;
            if (interfaceC1607b != null) {
                interfaceC1607b.accept(Boolean.valueOf(z12));
            }
            if (Build.VERSION.SDK_INT >= 33) {
                m1179p(z12);
            }
        }
    }

    public OnBackPressedDispatcher(Runnable runnable) {
        this(runnable, null);
    }
}
