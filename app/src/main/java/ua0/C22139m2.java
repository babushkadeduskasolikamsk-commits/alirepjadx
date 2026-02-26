package ua0;

import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.jvm.internal.Intrinsics;
import sa0.AbstractC21491e;
import sa0.InterfaceC21492f;

/* renamed from: ua0.m2 */
/* loaded from: classes3.dex */
public final class C22139m2 implements InterfaceC21492f {

    /* renamed from: a */
    public final String f65757a;

    /* renamed from: b */
    public final AbstractC21491e f65758b;

    public C22139m2(String serialName, AbstractC21491e kind) {
        Intrinsics.checkNotNullParameter(serialName, "serialName");
        Intrinsics.checkNotNullParameter(kind, "kind");
        this.f65757a = serialName;
        this.f65758b = kind;
    }

    /* renamed from: a */
    private final Void m70587a() {
        throw new IllegalStateException("Primitive descriptor does not have elements");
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
        m70587a();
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
        m70587a();
        throw new KotlinNothingValueException();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C22139m2)) {
            return false;
        }
        C22139m2 c22139m2 = (C22139m2) obj;
        return Intrinsics.areEqual(mo68986h(), c22139m2.mo68986h()) && Intrinsics.areEqual(getKind(), c22139m2.getKind());
    }

    @Override // sa0.InterfaceC21492f
    /* renamed from: f */
    public List mo68984f(int i11) {
        m70587a();
        throw new KotlinNothingValueException();
    }

    @Override // sa0.InterfaceC21492f
    /* renamed from: g */
    public InterfaceC21492f mo68985g(int i11) {
        m70587a();
        throw new KotlinNothingValueException();
    }

    @Override // sa0.InterfaceC21492f
    public List getAnnotations() {
        return InterfaceC21492f.a.m68988a(this);
    }

    @Override // sa0.InterfaceC21492f
    /* renamed from: h */
    public String mo68986h() {
        return this.f65757a;
    }

    public int hashCode() {
        return mo68986h().hashCode() + (getKind().hashCode() * 31);
    }

    @Override // sa0.InterfaceC21492f
    /* renamed from: i */
    public boolean mo68987i(int i11) {
        m70587a();
        throw new KotlinNothingValueException();
    }

    @Override // sa0.InterfaceC21492f
    public boolean isInline() {
        return InterfaceC21492f.a.m68989b(this);
    }

    @Override // sa0.InterfaceC21492f
    /* renamed from: j, reason: merged with bridge method [inline-methods] */
    public AbstractC21491e getKind() {
        return this.f65758b;
    }

    public String toString() {
        return "PrimitiveDescriptor(" + mo68986h() + ')';
    }
}
