package ua0;

import java.util.ArrayList;
import java.util.Iterator;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import qa0.InterfaceC20417b;
import sa0.InterfaceC21492f;

/* renamed from: ua0.o2 */
/* loaded from: classes6.dex */
public final class C22149o2 extends AbstractC22177v {

    /* renamed from: b */
    public final KClass f65767b;

    /* renamed from: c */
    public final InterfaceC21492f f65768c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22149o2(KClass kClass, InterfaceC20417b eSerializer) {
        super(eSerializer, null);
        Intrinsics.checkNotNullParameter(kClass, "kClass");
        Intrinsics.checkNotNullParameter(eSerializer, "eSerializer");
        this.f65767b = kClass;
        this.f65768c = new C22091d(eSerializer.getDescriptor());
    }

    @Override // ua0.AbstractC22177v, qa0.InterfaceC20417b, qa0.InterfaceC20427l, qa0.InterfaceC20416a
    public InterfaceC21492f getDescriptor() {
        return this.f65768c;
    }

    @Override // ua0.AbstractC22076a
    /* renamed from: o, reason: merged with bridge method [inline-methods] */
    public ArrayList mo70404a() {
        return new ArrayList();
    }

    @Override // ua0.AbstractC22076a
    /* renamed from: p, reason: merged with bridge method [inline-methods] */
    public int mo70405b(ArrayList arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<this>");
        return arrayList.size();
    }

    @Override // ua0.AbstractC22076a
    /* renamed from: q, reason: merged with bridge method [inline-methods] */
    public void mo70406c(ArrayList arrayList, int i11) {
        Intrinsics.checkNotNullParameter(arrayList, "<this>");
        arrayList.ensureCapacity(i11);
    }

    @Override // ua0.AbstractC22076a
    /* renamed from: r, reason: merged with bridge method [inline-methods] */
    public Iterator mo70407d(Object[] objArr) {
        Intrinsics.checkNotNullParameter(objArr, "<this>");
        return ArrayIteratorKt.iterator(objArr);
    }

    @Override // ua0.AbstractC22076a
    /* renamed from: s, reason: merged with bridge method [inline-methods] */
    public int mo70408e(Object[] objArr) {
        Intrinsics.checkNotNullParameter(objArr, "<this>");
        return objArr.length;
    }

    @Override // ua0.AbstractC22177v
    /* renamed from: t, reason: merged with bridge method [inline-methods] */
    public void mo70451n(ArrayList arrayList, int i11, Object obj) {
        Intrinsics.checkNotNullParameter(arrayList, "<this>");
        arrayList.add(i11, obj);
    }

    @Override // ua0.AbstractC22076a
    /* renamed from: u, reason: merged with bridge method [inline-methods] */
    public ArrayList mo70413k(Object[] objArr) {
        Intrinsics.checkNotNullParameter(objArr, "<this>");
        return new ArrayList(ArraysKt.asList(objArr));
    }

    @Override // ua0.AbstractC22076a
    /* renamed from: v, reason: merged with bridge method [inline-methods] */
    public Object[] mo70414l(ArrayList arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<this>");
        return AbstractC22195z1.m70713q(arrayList, this.f65767b);
    }
}
