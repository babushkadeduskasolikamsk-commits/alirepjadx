package sa0;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import kotlin.text.Typography;

/* renamed from: sa0.c */
/* loaded from: classes3.dex */
public final class C21489c implements InterfaceC21492f {

    /* renamed from: a */
    public final InterfaceC21492f f63721a;

    /* renamed from: b */
    public final KClass f63722b;

    /* renamed from: c */
    public final String f63723c;

    public C21489c(InterfaceC21492f original, KClass kClass) {
        Intrinsics.checkNotNullParameter(original, "original");
        Intrinsics.checkNotNullParameter(kClass, "kClass");
        this.f63721a = original;
        this.f63722b = kClass;
        this.f63723c = original.mo68986h() + Typography.less + kClass.getSimpleName() + Typography.greater;
    }

    @Override // sa0.InterfaceC21492f
    /* renamed from: b */
    public boolean mo68980b() {
        return this.f63721a.mo68980b();
    }

    @Override // sa0.InterfaceC21492f
    /* renamed from: c */
    public int mo68981c(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return this.f63721a.mo68981c(name);
    }

    @Override // sa0.InterfaceC21492f
    /* renamed from: d */
    public int mo68982d() {
        return this.f63721a.mo68982d();
    }

    @Override // sa0.InterfaceC21492f
    /* renamed from: e */
    public String mo68983e(int i11) {
        return this.f63721a.mo68983e(i11);
    }

    public boolean equals(Object obj) {
        C21489c c21489c = obj instanceof C21489c ? (C21489c) obj : null;
        return c21489c != null && Intrinsics.areEqual(this.f63721a, c21489c.f63721a) && Intrinsics.areEqual(c21489c.f63722b, this.f63722b);
    }

    @Override // sa0.InterfaceC21492f
    /* renamed from: f */
    public List mo68984f(int i11) {
        return this.f63721a.mo68984f(i11);
    }

    @Override // sa0.InterfaceC21492f
    /* renamed from: g */
    public InterfaceC21492f mo68985g(int i11) {
        return this.f63721a.mo68985g(i11);
    }

    @Override // sa0.InterfaceC21492f
    public List getAnnotations() {
        return this.f63721a.getAnnotations();
    }

    @Override // sa0.InterfaceC21492f
    public AbstractC21500n getKind() {
        return this.f63721a.getKind();
    }

    @Override // sa0.InterfaceC21492f
    /* renamed from: h */
    public String mo68986h() {
        return this.f63723c;
    }

    public int hashCode() {
        return (this.f63722b.hashCode() * 31) + mo68986h().hashCode();
    }

    @Override // sa0.InterfaceC21492f
    /* renamed from: i */
    public boolean mo68987i(int i11) {
        return this.f63721a.mo68987i(i11);
    }

    @Override // sa0.InterfaceC21492f
    public boolean isInline() {
        return this.f63721a.isInline();
    }

    public String toString() {
        return "ContextDescriptor(kClass: " + this.f63722b + ", original: " + this.f63721a + ')';
    }
}
