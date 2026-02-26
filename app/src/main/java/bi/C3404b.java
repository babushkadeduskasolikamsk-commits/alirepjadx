package bi;

import ci.AbstractC3701e;
import ci.C3697a;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import p159di.InterfaceC14053b;
import p459of.InterfaceC19653i;

/* renamed from: bi.b */
/* loaded from: classes.dex */
public final class C3404b implements InterfaceC19653i {

    /* renamed from: k */
    public static final /* synthetic */ KProperty[] f11960k = {Reflection.mutableProperty1(new MutablePropertyReference1Impl(C3404b.class, "isFavorite", "isFavorite()Z", 0))};

    /* renamed from: a */
    public final String f11961a;

    /* renamed from: b */
    public final boolean f11962b;

    /* renamed from: c */
    public final C3697a f11963c;

    /* renamed from: d */
    public final boolean f11964d;

    /* renamed from: e */
    public final boolean f11965e;

    /* renamed from: f */
    public final InterfaceC14053b f11966f;

    /* renamed from: g */
    public final C3405c f11967g;

    /* renamed from: h */
    public final String f11968h;

    /* renamed from: i */
    public final String f11969i;

    /* renamed from: j */
    public final Lazy f11970j;

    public C3404b(String name, boolean z11, C3697a firebaseBooleanFlag, AbstractC3701e abstractC3701e, boolean z12, boolean z13, InterfaceC14053b interfaceC14053b) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(firebaseBooleanFlag, "firebaseBooleanFlag");
        this.f11961a = name;
        this.f11962b = z11;
        this.f11963c = firebaseBooleanFlag;
        this.f11964d = z12;
        this.f11965e = z13;
        this.f11966f = interfaceC14053b;
        this.f11967g = new C3405c(firebaseBooleanFlag.m16006b().getKey());
        this.f11968h = name + firebaseBooleanFlag.m16006b().getKey() + ((String) null);
        this.f11969i = null;
        this.f11970j = LazyKt.lazy(new Function0() { // from class: bi.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(C3404b.m15239c(this.f11959a));
            }
        });
    }

    /* renamed from: c */
    public static final boolean m15239c(C3404b c3404b) {
        return c3404b.m15244g();
    }

    @Override // p459of.InterfaceC19653i
    /* renamed from: a */
    public boolean mo15240a(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return Intrinsics.areEqual((Object) null, key) || Intrinsics.areEqual(this.f11963c.m16006b().getKey(), key);
    }

    /* renamed from: d */
    public final Boolean m15241d(C3697a c3697a) {
        String value = c3697a.m16006b().getValue();
        if (value != null) {
            return c3697a.m16005a().get(value);
        }
        return null;
    }

    /* renamed from: e */
    public final boolean m15242e() {
        return ((Boolean) this.f11970j.getValue()).booleanValue();
    }

    /* renamed from: f */
    public final boolean m15243f() {
        return this.f11965e ? m15244g() : m15242e();
    }

    /* renamed from: g */
    public final boolean m15244g() {
        InterfaceC14053b interfaceC14053b = this.f11966f;
        Boolean bool = interfaceC14053b != null ? (Boolean) interfaceC14053b.mo49697a() : null;
        if (bool != null) {
            return bool.booleanValue();
        }
        if (this.f11962b) {
            return false;
        }
        Boolean boolM15241d = m15241d(this.f11963c);
        return boolM15241d != null ? boolM15241d.booleanValue() : this.f11964d;
    }

    public String toString() {
        return "firebaseFlag: " + m15241d(this.f11963c) + "\nisDevInProgress: " + this.f11962b + (!this.f11965e ? "\nReload app to apply changes!" : "");
    }

    public /* synthetic */ C3404b(String str, boolean z11, C3697a c3697a, AbstractC3701e abstractC3701e, boolean z12, boolean z13, InterfaceC14053b interfaceC14053b, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, z11, c3697a, (i11 & 8) != 0 ? null : abstractC3701e, z12, z13, (i11 & 64) != 0 ? null : interfaceC14053b);
    }
}
