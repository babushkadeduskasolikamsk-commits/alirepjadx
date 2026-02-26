package ii0;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import summer.LifecycleViewModel;
import summer.android.SummerViewModelNotInitializedYet;

/* renamed from: ii0.c */
/* loaded from: classes6.dex */
public class C15403c implements ReadOnlyProperty {

    /* renamed from: a */
    public final Function0 f45485a;

    /* renamed from: b */
    public final Object f45486b;

    /* renamed from: c */
    public LifecycleViewModel f45487c;

    /* renamed from: ii0.c$a */
    public static final class a implements Function0 {

        /* renamed from: a */
        public static final a f45488a = new a();

        @Override // kotlin.jvm.functions.Function0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Void invoke() {
            return null;
        }
    }

    public C15403c(Function0 createViewModel, Object obj) {
        Intrinsics.checkNotNullParameter(createViewModel, "createViewModel");
        this.f45485a = createViewModel;
        this.f45486b = obj;
    }

    /* renamed from: g */
    public static final Object m53470g(C15403c c15403c) {
        return c15403c.f45486b;
    }

    @Override // kotlin.properties.ReadOnlyProperty
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public LifecycleViewModel getValue(Object obj, KProperty property) {
        Intrinsics.checkNotNullParameter(property, "property");
        return m53473d();
    }

    /* renamed from: c */
    public final void m53472c() {
        this.f45487c = (LifecycleViewModel) this.f45485a.invoke();
    }

    /* renamed from: d */
    public final LifecycleViewModel m53473d() {
        LifecycleViewModel lifecycleViewModel = this.f45487c;
        if (lifecycleViewModel != null) {
            return lifecycleViewModel;
        }
        throw new SummerViewModelNotInitializedYet();
    }

    /* renamed from: e */
    public final void m53474e() {
        LifecycleViewModel lifecycleViewModel = this.f45487c;
        if (lifecycleViewModel != null) {
            lifecycleViewModel.mo69297H();
        }
    }

    /* renamed from: f */
    public final void m53475f() {
        LifecycleViewModel lifecycleViewModelM53473d = m53473d();
        lifecycleViewModelM53473d.mo69304g(new Function0() { // from class: ii0.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C15403c.m53470g(this.f45484a);
            }
        });
        lifecycleViewModelM53473d.mo19573w();
    }

    /* renamed from: h */
    public final void m53476h() {
        LifecycleViewModel lifecycleViewModel = this.f45487c;
        if (lifecycleViewModel != null) {
            lifecycleViewModel.mo69304g(a.f45488a);
        }
    }

    /* renamed from: i */
    public final void m53477i() {
        LifecycleViewModel lifecycleViewModel = this.f45487c;
        if (lifecycleViewModel != null) {
            lifecycleViewModel.mo69311v();
        }
    }
}
