package ua0;

import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.jvm.internal.Intrinsics;
import sa0.AbstractC21500n;
import sa0.AbstractC21501o;
import sa0.InterfaceC21492f;

/* renamed from: ua0.p1 */
/* loaded from: classes3.dex */
public final class C22153p1 implements InterfaceC21492f {

    /* renamed from: a */
    public static final C22153p1 f65773a = new C22153p1();

    /* renamed from: b */
    public static final AbstractC21500n f65774b = AbstractC21501o.d.f63760a;

    /* renamed from: c */
    public static final String f65775c = "kotlin.Nothing";

    /* renamed from: a */
    public final Void m70623a() {
        throw new IllegalStateException("Descriptor for type `kotlin.Nothing` does not have elements");
    }

    @Override // sa0.InterfaceC21492f
    /* renamed from: b */
    public boolean mo68980b() {
        return InterfaceC21492f.a.m68990c(this);
    }

    @Override // sa0.InterfaceC21492f
    /* renamed from: c */
    public int mo68981c(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        m70623a();
        throw new KotlinNothingValueException();
    }

    @Override // sa0.InterfaceC21492f
    /* renamed from: d */
    public int mo68982d() {
        return 0;
    }

    @Override // sa0.InterfaceC21492f
    /* renamed from: e */
    public String mo68983e(int i11) {
        m70623a();
        throw new KotlinNothingValueException();
    }

    public boolean equals(Object obj) {
        return this == obj;
    }

    @Override // sa0.InterfaceC21492f
    /* renamed from: f */
    public List mo68984f(int i11) {
        m70623a();
        throw new KotlinNothingValueException();
    }

    @Override // sa0.InterfaceC21492f
    /* renamed from: g */
    public InterfaceC21492f mo68985g(int i11) {
        m70623a();
        throw new KotlinNothingValueException();
    }

    @Override // sa0.InterfaceC21492f
    public List getAnnotations() {
        return InterfaceC21492f.a.m68988a(this);
    }

    @Override // sa0.InterfaceC21492f
    public AbstractC21500n getKind() {
        return f65774b;
    }

    @Override // sa0.InterfaceC21492f
    /* renamed from: h */
    public String mo68986h() {
        return f65775c;
    }

    public int hashCode() {
        return mo68986h().hashCode() + (getKind().hashCode() * 31);
    }

    @Override // sa0.InterfaceC21492f
    /* renamed from: i */
    public boolean mo68987i(int i11) {
        m70623a();
        throw new KotlinNothingValueException();
    }

    @Override // sa0.InterfaceC21492f
    public boolean isInline() {
        return InterfaceC21492f.a.m68989b(this);
    }

    public String toString() {
        return "NothingSerialDescriptor";
    }
}
