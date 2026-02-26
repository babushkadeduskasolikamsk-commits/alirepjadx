package ua0;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import qa0.InterfaceC20417b;
import sa0.InterfaceC21492f;

/* renamed from: ua0.f */
/* loaded from: classes3.dex */
public final class C22101f extends AbstractC22181w {

    /* renamed from: b */
    public final InterfaceC21492f f65690b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22101f(InterfaceC20417b element) {
        super(element);
        Intrinsics.checkNotNullParameter(element, "element");
        this.f65690b = new C22096e(element.getDescriptor());
    }

    @Override // ua0.AbstractC22177v, qa0.InterfaceC20417b, qa0.InterfaceC20427l, qa0.InterfaceC20416a
    public InterfaceC21492f getDescriptor() {
        return this.f65690b;
    }

    @Override // ua0.AbstractC22076a
    /* renamed from: q, reason: merged with bridge method [inline-methods] */
    public ArrayList mo70404a() {
        return new ArrayList();
    }

    @Override // ua0.AbstractC22076a
    /* renamed from: r, reason: merged with bridge method [inline-methods] */
    public int mo70405b(ArrayList arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<this>");
        return arrayList.size();
    }

    @Override // ua0.AbstractC22076a
    /* renamed from: s, reason: merged with bridge method [inline-methods] */
    public void mo70406c(ArrayList arrayList, int i11) {
        Intrinsics.checkNotNullParameter(arrayList, "<this>");
        arrayList.ensureCapacity(i11);
    }

    @Override // ua0.AbstractC22177v
    /* renamed from: t, reason: merged with bridge method [inline-methods] */
    public void mo70451n(ArrayList arrayList, int i11, Object obj) {
        Intrinsics.checkNotNullParameter(arrayList, "<this>");
        arrayList.add(i11, obj);
    }

    @Override // ua0.AbstractC22076a
    /* renamed from: u, reason: merged with bridge method [inline-methods] */
    public ArrayList mo70413k(List list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        ArrayList arrayList = list instanceof ArrayList ? (ArrayList) list : null;
        return arrayList == null ? new ArrayList(list) : arrayList;
    }

    @Override // ua0.AbstractC22076a
    /* renamed from: v, reason: merged with bridge method [inline-methods] */
    public List mo70414l(ArrayList arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<this>");
        return arrayList;
    }
}
