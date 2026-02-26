package ua0;

import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import sa0.AbstractC21500n;
import sa0.InterfaceC21492f;

/* renamed from: ua0.p2 */
/* loaded from: classes3.dex */
public final class C22154p2 implements InterfaceC21492f, InterfaceC22141n {

    /* renamed from: a */
    public final InterfaceC21492f f65776a;

    /* renamed from: b */
    public final String f65777b;

    /* renamed from: c */
    public final Set f65778c;

    public C22154p2(InterfaceC21492f original) {
        Intrinsics.checkNotNullParameter(original, "original");
        this.f65776a = original;
        this.f65777b = original.mo68986h() + '?';
        this.f65778c = AbstractC22079a2.m70429a(original);
    }

    @Override // ua0.InterfaceC22141n
    /* renamed from: a */
    public Set mo68995a() {
        return this.f65778c;
    }

    @Override // sa0.InterfaceC21492f
    /* renamed from: b */
    public boolean mo68980b() {
        return true;
    }

    @Override // sa0.InterfaceC21492f
    /* renamed from: c */
    public int mo68981c(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return this.f65776a.mo68981c(name);
    }

    @Override // sa0.InterfaceC21492f
    /* renamed from: d */
    public int mo68982d() {
        return this.f65776a.mo68982d();
    }

    @Override // sa0.InterfaceC21492f
    /* renamed from: e */
    public String mo68983e(int i11) {
        return this.f65776a.mo68983e(i11);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C22154p2) && Intrinsics.areEqual(this.f65776a, ((C22154p2) obj).f65776a);
    }

    @Override // sa0.InterfaceC21492f
    /* renamed from: f */
    public List mo68984f(int i11) {
        return this.f65776a.mo68984f(i11);
    }

    @Override // sa0.InterfaceC21492f
    /* renamed from: g */
    public InterfaceC21492f mo68985g(int i11) {
        return this.f65776a.mo68985g(i11);
    }

    @Override // sa0.InterfaceC21492f
    public List getAnnotations() {
        return this.f65776a.getAnnotations();
    }

    @Override // sa0.InterfaceC21492f
    public AbstractC21500n getKind() {
        return this.f65776a.getKind();
    }

    @Override // sa0.InterfaceC21492f
    /* renamed from: h */
    public String mo68986h() {
        return this.f65777b;
    }

    public int hashCode() {
        return this.f65776a.hashCode() * 31;
    }

    @Override // sa0.InterfaceC21492f
    /* renamed from: i */
    public boolean mo68987i(int i11) {
        return this.f65776a.mo68987i(i11);
    }

    @Override // sa0.InterfaceC21492f
    public boolean isInline() {
        return this.f65776a.isInline();
    }

    /* renamed from: j */
    public final InterfaceC21492f m70624j() {
        return this.f65776a;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f65776a);
        sb2.append('?');
        return sb2.toString();
    }
}
