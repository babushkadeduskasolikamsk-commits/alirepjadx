package bi;

import ci.InterfaceC3699c;
import ci.InterfaceC3702f;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import p159di.InterfaceC14053b;
import p459of.InterfaceC19653i;

/* renamed from: bi.e */
/* loaded from: classes.dex */
public final class C3407e implements InterfaceC19653i {

    /* renamed from: k */
    public static final /* synthetic */ KProperty[] f11973k = {Reflection.mutableProperty1(new MutablePropertyReference1Impl(C3407e.class, "isFavorite", "isFavorite()Z", 0))};

    /* renamed from: a */
    public final String f11974a;

    /* renamed from: b */
    public final boolean f11975b;

    /* renamed from: c */
    public final InterfaceC3699c f11976c;

    /* renamed from: d */
    public final String f11977d;

    /* renamed from: e */
    public final boolean f11978e;

    /* renamed from: f */
    public final InterfaceC14053b f11979f;

    /* renamed from: g */
    public final C3405c f11980g;

    /* renamed from: h */
    public final String f11981h;

    /* renamed from: i */
    public final String f11982i;

    /* renamed from: j */
    public final Lazy f11983j;

    public C3407e(String name, boolean z11, InterfaceC3699c flag, String str, boolean z12, InterfaceC14053b interfaceC14053b) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(flag, "flag");
        this.f11974a = name;
        this.f11975b = z11;
        this.f11976c = flag;
        this.f11977d = str;
        this.f11978e = z12;
        this.f11979f = interfaceC14053b;
        this.f11980g = new C3405c(flag.getKey());
        this.f11981h = name + flag.getKey();
        InterfaceC3702f interfaceC3702f = flag instanceof InterfaceC3702f ? (InterfaceC3702f) flag : null;
        this.f11982i = interfaceC3702f != null ? interfaceC3702f.mo16007a() : null;
        this.f11983j = LazyKt.lazy(new Function0() { // from class: bi.d
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C3407e.m15246c(this.f11972a);
            }
        });
    }

    /* renamed from: c */
    public static final String m15246c(C3407e c3407e) {
        return c3407e.m15250g();
    }

    @Override // p459of.InterfaceC19653i
    /* renamed from: a */
    public boolean mo15240a(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return Intrinsics.areEqual(this.f11976c.getKey(), key);
    }

    /* renamed from: d */
    public final String m15247d() {
        return (String) this.f11983j.getValue();
    }

    /* renamed from: e */
    public final String m15248e() {
        return this.f11977d;
    }

    /* renamed from: f */
    public final String m15249f() {
        return this.f11978e ? m15250g() : m15247d();
    }

    /* renamed from: g */
    public final String m15250g() {
        InterfaceC14053b interfaceC14053b = this.f11979f;
        String str = interfaceC14053b != null ? (String) interfaceC14053b.mo49697a() : null;
        if (str != null) {
            return str;
        }
        if (this.f11975b) {
            return this.f11977d;
        }
        String value = this.f11976c.getValue();
        return value == null ? this.f11977d : value;
    }

    public String toString() {
        return this.f11976c.getTypeName() + ": " + this.f11976c.getValue() + "\nisDevInProgress: " + this.f11975b + (!this.f11978e ? "\nReload app to apply changes!" : "");
    }
}
