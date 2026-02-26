package ru.aliexpress.mixer.experimental.viewModel;

import he0.C15111b;
import ie0.C15383b;
import ie0.InterfaceC15382a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.TimeSource;
import kotlinx.coroutines.AbstractC18431j;
import kotlinx.coroutines.InterfaceC18448n0;
import kotlinx.coroutines.sync.InterfaceC18492a;
import kotlinx.coroutines.sync.MutexKt;
import ne0.C19444m;
import ne0.InterfaceC19446o;
import org.jetbrains.annotations.NotNull;
import ru.aliexpress.mixer.experimental.C20932j;
import ru.aliexpress.mixer.experimental.InterfaceC20930h;
import ru.aliexpress.mixer.experimental.InterfaceC20931i;
import ru.aliexpress.mixer.experimental.InterfaceC20933k;
import ru.aliexpress.mixer.experimental.LifecycleState;
import ru.aliexpress.mixer.experimental.data.dataSources.MixerResponseBody;
import ru.aliexpress.mixer.experimental.viewModel.WidgetControllersManager;

/* loaded from: classes3.dex */
public final class WidgetControllersManager implements InterfaceC19446o {

    /* renamed from: l */
    public static final C20939a f62124l = new C20939a(null);

    /* renamed from: a */
    public final C15383b f62125a;

    /* renamed from: b */
    public final NewMixerViewModel f62126b;

    /* renamed from: c */
    public final int f62127c;

    /* renamed from: d */
    public final InterfaceC18492a f62128d;

    /* renamed from: e */
    public boolean f62129e;

    /* renamed from: f */
    public boolean f62130f;

    /* renamed from: g */
    public C20940b f62131g;

    /* renamed from: h */
    public final C19444m f62132h;

    /* renamed from: i */
    public LifecycleState f62133i;

    /* renamed from: j */
    public final Map f62134j;

    /* renamed from: k */
    public final Map f62135k;

    /* renamed from: ru.aliexpress.mixer.experimental.viewModel.WidgetControllersManager$a */
    public static final class C20939a {
        public /* synthetic */ C20939a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C20939a() {
        }
    }

    /* renamed from: ru.aliexpress.mixer.experimental.viewModel.WidgetControllersManager$b */
    public final class C20940b implements LifecycleState.InterfaceC20905a {

        /* renamed from: a */
        public final String f62136a;

        /* renamed from: b */
        public InterfaceC20931i f62137b;

        /* renamed from: c */
        public InterfaceC20930h f62138c;

        /* renamed from: d */
        public List f62139d;

        /* renamed from: e */
        public LifecycleState f62140e;

        /* renamed from: f */
        public C15111b f62141f;

        /* renamed from: g */
        public List f62142g;

        /* renamed from: h */
        public final /* synthetic */ WidgetControllersManager f62143h;

        /* renamed from: ru.aliexpress.mixer.experimental.viewModel.WidgetControllersManager$b$a */
        /* loaded from: classes6.dex */
        public static final class a implements LifecycleState.InterfaceC20905a {

            /* renamed from: a */
            public final /* synthetic */ InterfaceC20930h f62144a;

            public a(InterfaceC20930h interfaceC20930h) {
                this.f62144a = interfaceC20930h;
            }

            @Override // ru.aliexpress.mixer.experimental.LifecycleState.InterfaceC20905a
            public void onCreate() {
                this.f62144a.mo57788b(new C20932j(false, 1, null));
            }

            @Override // ru.aliexpress.mixer.experimental.LifecycleState.InterfaceC20905a
            public void onDestroy() {
                this.f62144a.mo57789c();
            }

            @Override // ru.aliexpress.mixer.experimental.LifecycleState.InterfaceC20905a
            public void onStart() {
                this.f62144a.mo57791e();
            }

            @Override // ru.aliexpress.mixer.experimental.LifecycleState.InterfaceC20905a
            public void onStop() {
                this.f62144a.mo57787a();
            }
        }

        public C20940b(WidgetControllersManager widgetControllersManager, String id2, List children) {
            Intrinsics.checkNotNullParameter(id2, "id");
            Intrinsics.checkNotNullParameter(children, "children");
            this.f62143h = widgetControllersManager;
            this.f62136a = id2;
            this.f62140e = LifecycleState.Initial;
            this.f62142g = children;
        }

        /* renamed from: f */
        public static /* synthetic */ void m67156f(C20940b c20940b, InterfaceC20931i interfaceC20931i, InterfaceC20930h interfaceC20930h, int i11, Object obj) {
            if ((i11 & 2) != 0) {
                interfaceC20930h = null;
            }
            c20940b.m67161e(interfaceC20931i, interfaceC20930h);
        }

        /* renamed from: a */
        public final List m67157a() {
            return this.f62142g;
        }

        /* renamed from: b */
        public final InterfaceC20931i m67158b() {
            return this.f62137b;
        }

        /* renamed from: c */
        public final String m67159c() {
            return this.f62136a;
        }

        /* renamed from: d */
        public final void m67160d(LifecycleState target) {
            Intrinsics.checkNotNullParameter(target, "target");
            if (this.f62137b == null) {
                return;
            }
            this.f62140e.moveToState(target, this);
            this.f62140e = target;
        }

        /* renamed from: e */
        public final void m67161e(InterfaceC20931i factory, InterfaceC20930h interfaceC20930h) {
            Intrinsics.checkNotNullParameter(factory, "factory");
            if (this.f62137b != null) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            if (this.f62138c != null) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            this.f62137b = factory;
            this.f62138c = interfaceC20930h;
        }

        /* renamed from: g */
        public final void m67162g(C15111b widget) {
            Intrinsics.checkNotNullParameter(widget, "widget");
            this.f62141f = widget;
        }

        /* renamed from: h */
        public final void m67163h() {
            C15111b c15111b = this.f62141f;
            if (c15111b == null) {
                return;
            }
            this.f62141f = null;
            InterfaceC20931i interfaceC20931i = this.f62137b;
            if (interfaceC20931i == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            interfaceC20931i.mo57794b(c15111b);
            InterfaceC20930h interfaceC20930h = this.f62138c;
            if (interfaceC20930h != null) {
                interfaceC20930h.mo57790d();
            }
            List list = this.f62139d;
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((InterfaceC20930h) it.next()).mo57790d();
                }
            }
        }

        /* renamed from: i */
        public final void m67164i(InterfaceC20930h controller) {
            Intrinsics.checkNotNullParameter(controller, "controller");
            List arrayList = this.f62139d;
            if (arrayList == null) {
                arrayList = new ArrayList();
                this.f62139d = arrayList;
            }
            LifecycleState.Initial.moveToState(this.f62140e, new a(controller));
            arrayList.add(controller);
        }

        /* renamed from: j */
        public final void m67165j(List children) {
            Intrinsics.checkNotNullParameter(children, "children");
            this.f62142g = children;
        }

        /* renamed from: k */
        public final void m67166k(LifecycleState target) {
            Intrinsics.checkNotNullParameter(target, "target");
            if (this.f62140e.isAtLeast(target)) {
                return;
            }
            m67160d(target);
        }

        @Override // ru.aliexpress.mixer.experimental.LifecycleState.InterfaceC20905a
        public void onCreate() {
            C20932j c20932j = new C20932j(this.f62143h.f62129e);
            InterfaceC20930h interfaceC20930h = this.f62138c;
            if (interfaceC20930h != null) {
                interfaceC20930h.mo57788b(c20932j);
            }
            List list = this.f62139d;
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((InterfaceC20930h) it.next()).mo57788b(c20932j);
                }
            }
        }

        @Override // ru.aliexpress.mixer.experimental.LifecycleState.InterfaceC20905a
        public void onDestroy() {
            List listAsReversedMutable;
            InterfaceC20930h interfaceC20930h = this.f62138c;
            if (interfaceC20930h != null) {
                interfaceC20930h.mo57789c();
            }
            List list = this.f62139d;
            if (list == null || (listAsReversedMutable = CollectionsKt.asReversedMutable(list)) == null) {
                return;
            }
            Iterator it = listAsReversedMutable.iterator();
            while (it.hasNext()) {
                ((InterfaceC20930h) it.next()).mo57789c();
            }
        }

        @Override // ru.aliexpress.mixer.experimental.LifecycleState.InterfaceC20905a
        public void onStart() {
            InterfaceC20930h interfaceC20930h = this.f62138c;
            if (interfaceC20930h != null) {
                interfaceC20930h.mo57791e();
            }
            List list = this.f62139d;
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((InterfaceC20930h) it.next()).mo57791e();
                }
            }
        }

        @Override // ru.aliexpress.mixer.experimental.LifecycleState.InterfaceC20905a
        public void onStop() {
            List listAsReversedMutable;
            InterfaceC20930h interfaceC20930h = this.f62138c;
            if (interfaceC20930h != null) {
                interfaceC20930h.mo57787a();
            }
            List list = this.f62139d;
            if (list == null || (listAsReversedMutable = CollectionsKt.asReversedMutable(list)) == null) {
                return;
            }
            Iterator it = listAsReversedMutable.iterator();
            while (it.hasNext()) {
                ((InterfaceC20930h) it.next()).mo57787a();
            }
        }
    }

    public WidgetControllersManager(C15383b preRenderersRegistry, NewMixerViewModel host, int i11) {
        Intrinsics.checkNotNullParameter(preRenderersRegistry, "preRenderersRegistry");
        Intrinsics.checkNotNullParameter(host, "host");
        this.f62125a = preRenderersRegistry;
        this.f62126b = host;
        this.f62127c = i11;
        this.f62128d = MutexKt.m59323b(false, 1, null);
        this.f62129e = i11 == 0;
        this.f62130f = true;
        this.f62132h = new C19444m();
        this.f62133i = LifecycleState.Initial;
        this.f62134j = new LinkedHashMap();
        this.f62135k = new LinkedHashMap();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: A */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m67138A(he0.C15111b r10, kotlin.jvm.functions.Function3 r11, kotlin.coroutines.Continuation r12) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 198
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.aliexpress.mixer.experimental.viewModel.WidgetControllersManager.m67138A(he0.b, kotlin.jvm.functions.Function3, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: B */
    public final void m67139B(final C15111b widget) {
        Intrinsics.checkNotNullParameter(widget, "widget");
        if (this.f62128d.mo12824e()) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (this.f62133i == LifecycleState.Destroyed) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (!this.f62130f) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        m67153x(this.f62131g, new Function1<C20940b, Unit>() { // from class: ru.aliexpress.mixer.experimental.viewModel.WidgetControllersManager$updateWidget$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(WidgetControllersManager.C20940b c20940b) {
                invoke2(c20940b);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull WidgetControllersManager.C20940b it) {
                Intrinsics.checkNotNullParameter(it, "it");
                if (Intrinsics.areEqual(it.m67159c(), widget.mo50957b())) {
                    it.m67162g(widget);
                    it.m67163h();
                }
            }
        });
    }

    @Override // ne0.InterfaceC19446o
    /* renamed from: a */
    public InterfaceC20930h mo62370a(InterfaceC20933k key) {
        C20940b c20940b;
        InterfaceC20931i interfaceC20931iM67158b;
        InterfaceC20930h interfaceC20930hMo57793a;
        Intrinsics.checkNotNullParameter(key, "key");
        if (this.f62133i == LifecycleState.Destroyed) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        InterfaceC20930h interfaceC20930h = (InterfaceC20930h) this.f62135k.get(key);
        if (interfaceC20930h != null) {
            return interfaceC20930h;
        }
        if (!(key instanceof InterfaceC20933k.c) || (c20940b = (C20940b) this.f62134j.get(key.mo67058a())) == null || (interfaceC20931iM67158b = c20940b.m67158b()) == null || (interfaceC20930hMo57793a = interfaceC20931iM67158b.mo57793a((InterfaceC20933k.c) key, this.f62132h, this)) == null) {
            return null;
        }
        c20940b.m67164i(interfaceC20930hMo57793a);
        this.f62135k.put(key, interfaceC20930hMo57793a);
        return interfaceC20930hMo57793a;
    }

    /* renamed from: k */
    public final List m67140k(InterfaceC18448n0 interfaceC18448n0, C15111b c15111b, List list, Function3 function3) {
        C20940b c20940bM67141l;
        if (c15111b.m52812g().isEmpty()) {
            if (list.isEmpty()) {
                return CollectionsKt.emptyList();
            }
            throw new IllegalArgumentException(("Some of the widgets are missing in the new template: " + CollectionsKt.joinToString$default(list, null, null, null, 0, null, new Function1<C20940b, CharSequence>() { // from class: ru.aliexpress.mixer.experimental.viewModel.WidgetControllersManager$buildChildren$2$missing$1
                @Override // kotlin.jvm.functions.Function1
                @NotNull
                public final CharSequence invoke(@NotNull WidgetControllersManager.C20940b it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    return it.m67159c();
                }
            }, 31, null) + ". Widget removal is not supported.").toString());
        }
        List listM52812g = c15111b.m52812g();
        ArrayList arrayList = new ArrayList();
        int i11 = 0;
        int i12 = 0;
        while (i11 < listM52812g.size()) {
            int i13 = i11 + 1;
            C15111b c15111b2 = (C15111b) listM52812g.get(i11);
            C20940b c20940b = (C20940b) CollectionsKt.getOrNull(list, i12);
            if (c20940b == null || !Intrinsics.areEqual(c20940b.m67159c(), c15111b2.mo50957b())) {
                c20940bM67141l = m67141l(interfaceC18448n0, c15111b2, null, function3);
            } else {
                i12++;
                c20940bM67141l = m67141l(interfaceC18448n0, c15111b2, c20940b, function3);
            }
            arrayList.add(c20940bM67141l);
            i11 = i13;
        }
        if (i12 >= list.size()) {
            return arrayList;
        }
        throw new IllegalArgumentException(("Some of the widgets are missing in the new template: " + ((C20940b) list.get(i12)).m67159c() + ". Widget removal is not supported.").toString());
    }

    /* renamed from: l */
    public final C20940b m67141l(InterfaceC18448n0 interfaceC18448n0, C15111b c15111b, C20940b c20940b, Function3 function3) {
        List listEmptyList;
        C20940b c20940b2;
        if (c20940b != null && !Intrinsics.areEqual(c20940b.m67159c(), c15111b.mo50957b())) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (c20940b == null || (listEmptyList = c20940b.m67157a()) == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        List listM67140k = m67140k(interfaceC18448n0, c15111b, listEmptyList, function3);
        if (c20940b != null) {
            c20940b.m67162g(c15111b);
            c20940b.m67165j(listM67140k);
            return c20940b;
        }
        Map map = this.f62134j;
        String strMo50957b = c15111b.mo50957b();
        Object obj = map.get(strMo50957b);
        if (obj == null) {
            C20940b c20940b3 = new C20940b(this, c15111b.mo50957b(), listM67140k);
            InterfaceC15382a interfaceC15382aM53427a = this.f62125a.m53427a(c15111b.mo50956a());
            if (interfaceC15382aM53427a != null) {
                c20940b2 = c20940b3;
                AbstractC18431j.m59116d(interfaceC18448n0, null, null, new WidgetControllersManager$buildNodeTree$1$1(c20940b2, interfaceC15382aM53427a, c15111b, this, function3, TimeSource.Monotonic.INSTANCE.m75768markNowz9LOYto(), null), 3, null);
            } else {
                c20940b2 = c20940b3;
                C20940b.m67156f(c20940b2, InterfaceC20931i.a.f62081a, null, 2, null);
            }
            map.put(strMo50957b, c20940b2);
            obj = c20940b2;
        }
        return (C20940b) obj;
    }

    /* renamed from: m */
    public final void m67142m() {
        if (this.f62128d.mo12824e()) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (this.f62130f) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        LifecycleState.Initial.moveThrough(this.f62133i, new Function2<LifecycleState, Boolean, Unit>() { // from class: ru.aliexpress.mixer.experimental.viewModel.WidgetControllersManager$completeUpdate$1
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(LifecycleState lifecycleState, Boolean bool) {
                invoke(lifecycleState, bool.booleanValue());
                return Unit.INSTANCE;
            }

            public final void invoke(@NotNull final LifecycleState intermediateState, boolean z11) {
                Intrinsics.checkNotNullParameter(intermediateState, "intermediateState");
                if (!z11) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                WidgetControllersManager widgetControllersManager = this.this$0;
                widgetControllersManager.m67153x(widgetControllersManager.f62131g, new Function1<WidgetControllersManager.C20940b, Unit>() { // from class: ru.aliexpress.mixer.experimental.viewModel.WidgetControllersManager$completeUpdate$1.1
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(WidgetControllersManager.C20940b c20940b) {
                        invoke2(c20940b);
                        return Unit.INSTANCE;
                    }

                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(@NotNull WidgetControllersManager.C20940b it) {
                        Intrinsics.checkNotNullParameter(it, "it");
                        it.m67166k(intermediateState);
                        it.m67163h();
                    }
                });
                this.this$0.f62129e = false;
            }
        });
        this.f62130f = true;
    }

    /* renamed from: n */
    public final void m67143n(LifecycleState target) {
        Intrinsics.checkNotNullParameter(target, "target");
        if (this.f62128d.mo12824e()) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (this.f62130f) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        m67151v(target);
        this.f62130f = true;
    }

    /* renamed from: o */
    public final void m67144o(LifecycleState target, MixerResponseBody mixerResponseBody, String source) {
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(mixerResponseBody, "mixerResponseBody");
        Intrinsics.checkNotNullParameter(source, "source");
        if (this.f62128d.mo12824e()) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (this.f62130f) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        this.f62132h.m62367h(mixerResponseBody, source);
        m67143n(target);
    }

    /* renamed from: p */
    public final void m67145p(MixerResponseBody mixerResponseBody, String source) {
        Intrinsics.checkNotNullParameter(mixerResponseBody, "mixerResponseBody");
        Intrinsics.checkNotNullParameter(source, "source");
        if (this.f62128d.mo12824e()) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (this.f62130f) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        this.f62132h.m62367h(mixerResponseBody, source);
        m67142m();
    }

    /* renamed from: q */
    public final int m67146q() {
        return this.f62127c;
    }

    /* renamed from: r */
    public final LifecycleState m67147r() {
        return this.f62133i;
    }

    /* renamed from: s */
    public final boolean m67148s(C15111b c15111b) {
        if (this.f62128d.mo12824e()) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (this.f62133i == LifecycleState.Destroyed) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (this.f62127c == -1) {
            return false;
        }
        return m67149t(c15111b, this.f62131g);
    }

    /* renamed from: t */
    public final boolean m67149t(C15111b c15111b, C20940b c20940b) {
        List listEmptyList;
        boolean zM67149t;
        if (c15111b == null) {
            return c20940b == null;
        }
        if (c20940b != null && !Intrinsics.areEqual(c20940b.m67159c(), c15111b.mo50957b())) {
            return false;
        }
        if (c15111b.m52812g().isEmpty()) {
            List listM67157a = c20940b != null ? c20940b.m67157a() : null;
            return listM67157a == null || listM67157a.isEmpty();
        }
        List listM52812g = c15111b.m52812g();
        if (c20940b == null || (listEmptyList = c20940b.m67157a()) == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        int i11 = 0;
        int i12 = 0;
        while (i11 < listM52812g.size()) {
            int i13 = i11 + 1;
            C15111b c15111b2 = (C15111b) listM52812g.get(i11);
            C20940b c20940b2 = (C20940b) CollectionsKt.getOrNull(listEmptyList, i12);
            if (c20940b2 == null || !Intrinsics.areEqual(c20940b2.m67159c(), c15111b2.mo50957b())) {
                zM67149t = m67149t(c15111b2, null);
            } else {
                i12++;
                zM67149t = m67149t(c15111b2, c20940b2);
            }
            if (!zM67149t) {
                return false;
            }
            i11 = i13;
        }
        return i12 >= listEmptyList.size();
    }

    /* renamed from: u */
    public final List m67150u() {
        return CollectionsKt.toList(this.f62135k.values());
    }

    /* renamed from: v */
    public final LifecycleState m67151v(LifecycleState target) {
        Intrinsics.checkNotNullParameter(target, "target");
        if (this.f62131g != null) {
            this.f62133i.moveThrough(target, new Function2<LifecycleState, Boolean, Unit>() { // from class: ru.aliexpress.mixer.experimental.viewModel.WidgetControllersManager$moveToState$1$1
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(LifecycleState lifecycleState, Boolean bool) {
                    invoke(lifecycleState, bool.booleanValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(@NotNull final LifecycleState intermediateState, boolean z11) {
                    Intrinsics.checkNotNullParameter(intermediateState, "intermediateState");
                    WidgetControllersManager widgetControllersManager = this.this$0;
                    widgetControllersManager.m67154y(widgetControllersManager.f62131g, z11, new Function1<WidgetControllersManager.C20940b, Unit>() { // from class: ru.aliexpress.mixer.experimental.viewModel.WidgetControllersManager$moveToState$1$1.1
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(WidgetControllersManager.C20940b c20940b) {
                            invoke2(c20940b);
                            return Unit.INSTANCE;
                        }

                        /* renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(@NotNull WidgetControllersManager.C20940b it) {
                            Intrinsics.checkNotNullParameter(it, "it");
                            it.m67160d(intermediateState);
                        }
                    });
                    this.this$0.f62129e = false;
                }
            });
        }
        LifecycleState lifecycleState = this.f62133i;
        this.f62133i = target;
        return lifecycleState;
    }

    /* renamed from: w */
    public final int m67152w() {
        return this.f62127c + 1;
    }

    /* renamed from: x */
    public final void m67153x(C20940b c20940b, Function1 function1) {
        if (c20940b == null) {
            return;
        }
        function1.invoke(c20940b);
        Iterator it = c20940b.m67157a().iterator();
        while (it.hasNext()) {
            m67153x((C20940b) it.next(), function1);
        }
    }

    /* renamed from: y */
    public final void m67154y(C20940b c20940b, boolean z11, Function1 function1) {
        if (z11) {
            m67153x(c20940b, function1);
        } else {
            m67155z(c20940b, function1);
        }
    }

    /* renamed from: z */
    public final void m67155z(C20940b c20940b, Function1 function1) {
        if (c20940b == null) {
            return;
        }
        Iterator it = CollectionsKt.reversed(c20940b.m67157a()).iterator();
        while (it.hasNext()) {
            m67155z((C20940b) it.next(), function1);
        }
        function1.invoke(c20940b);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WidgetControllersManager(NewMixerViewModel host) {
        this(new C15383b(), host, -1);
        Intrinsics.checkNotNullParameter(host, "host");
    }
}
