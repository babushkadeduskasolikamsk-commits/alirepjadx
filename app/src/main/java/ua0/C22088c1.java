package ua0;

import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import qa0.InterfaceC20417b;
import sa0.InterfaceC21492f;

/* renamed from: ua0.c1 */
/* loaded from: classes6.dex */
public final class C22088c1 extends AbstractC22181w {

    /* renamed from: b */
    public final InterfaceC21492f f65669b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22088c1(InterfaceC20417b eSerializer) {
        super(eSerializer);
        Intrinsics.checkNotNullParameter(eSerializer, "eSerializer");
        this.f65669b = new C22083b1(eSerializer.getDescriptor());
    }

    @Override // ua0.AbstractC22177v, qa0.InterfaceC20417b, qa0.InterfaceC20427l, qa0.InterfaceC20416a
    public InterfaceC21492f getDescriptor() {
        return this.f65669b;
    }

    @Override // ua0.AbstractC22076a
    /* renamed from: q, reason: merged with bridge method [inline-methods] */
    public LinkedHashSet mo70404a() {
        return new LinkedHashSet();
    }

    @Override // ua0.AbstractC22076a
    /* renamed from: r, reason: merged with bridge method [inline-methods] */
    public int mo70405b(LinkedHashSet linkedHashSet) {
        Intrinsics.checkNotNullParameter(linkedHashSet, "<this>");
        return linkedHashSet.size();
    }

    @Override // ua0.AbstractC22076a
    /* renamed from: s, reason: merged with bridge method [inline-methods] */
    public void mo70406c(LinkedHashSet linkedHashSet, int i11) {
        Intrinsics.checkNotNullParameter(linkedHashSet, "<this>");
    }

    @Override // ua0.AbstractC22177v
    /* renamed from: t, reason: merged with bridge method [inline-methods] */
    public void mo70451n(LinkedHashSet linkedHashSet, int i11, Object obj) {
        Intrinsics.checkNotNullParameter(linkedHashSet, "<this>");
        linkedHashSet.add(obj);
    }

    @Override // ua0.AbstractC22076a
    /* renamed from: u, reason: merged with bridge method [inline-methods] */
    public LinkedHashSet mo70413k(Set set) {
        Intrinsics.checkNotNullParameter(set, "<this>");
        LinkedHashSet linkedHashSet = set instanceof LinkedHashSet ? (LinkedHashSet) set : null;
        return linkedHashSet == null ? new LinkedHashSet(set) : linkedHashSet;
    }

    @Override // ua0.AbstractC22076a
    /* renamed from: v, reason: merged with bridge method [inline-methods] */
    public Set mo70414l(LinkedHashSet linkedHashSet) {
        Intrinsics.checkNotNullParameter(linkedHashSet, "<this>");
        return linkedHashSet;
    }
}
