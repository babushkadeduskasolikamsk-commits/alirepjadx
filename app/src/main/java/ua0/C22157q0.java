package ua0;

import java.util.HashSet;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import qa0.InterfaceC20417b;
import sa0.InterfaceC21492f;

/* renamed from: ua0.q0 */
/* loaded from: classes6.dex */
public final class C22157q0 extends AbstractC22181w {

    /* renamed from: b */
    public final InterfaceC21492f f65782b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22157q0(InterfaceC20417b eSerializer) {
        super(eSerializer);
        Intrinsics.checkNotNullParameter(eSerializer, "eSerializer");
        this.f65782b = new C22152p0(eSerializer.getDescriptor());
    }

    @Override // ua0.AbstractC22177v, qa0.InterfaceC20417b, qa0.InterfaceC20427l, qa0.InterfaceC20416a
    public InterfaceC21492f getDescriptor() {
        return this.f65782b;
    }

    @Override // ua0.AbstractC22076a
    /* renamed from: q, reason: merged with bridge method [inline-methods] */
    public HashSet mo70404a() {
        return new HashSet();
    }

    @Override // ua0.AbstractC22076a
    /* renamed from: r, reason: merged with bridge method [inline-methods] */
    public int mo70405b(HashSet hashSet) {
        Intrinsics.checkNotNullParameter(hashSet, "<this>");
        return hashSet.size();
    }

    @Override // ua0.AbstractC22076a
    /* renamed from: s, reason: merged with bridge method [inline-methods] */
    public void mo70406c(HashSet hashSet, int i11) {
        Intrinsics.checkNotNullParameter(hashSet, "<this>");
    }

    @Override // ua0.AbstractC22177v
    /* renamed from: t, reason: merged with bridge method [inline-methods] */
    public void mo70451n(HashSet hashSet, int i11, Object obj) {
        Intrinsics.checkNotNullParameter(hashSet, "<this>");
        hashSet.add(obj);
    }

    @Override // ua0.AbstractC22076a
    /* renamed from: u, reason: merged with bridge method [inline-methods] */
    public HashSet mo70413k(Set set) {
        Intrinsics.checkNotNullParameter(set, "<this>");
        HashSet hashSet = set instanceof HashSet ? (HashSet) set : null;
        return hashSet == null ? new HashSet(set) : hashSet;
    }

    @Override // ua0.AbstractC22076a
    /* renamed from: v, reason: merged with bridge method [inline-methods] */
    public Set mo70414l(HashSet hashSet) {
        Intrinsics.checkNotNullParameter(hashSet, "<this>");
        return hashSet;
    }
}
