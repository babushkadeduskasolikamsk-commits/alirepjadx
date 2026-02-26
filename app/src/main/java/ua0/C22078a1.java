package ua0;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import qa0.InterfaceC20417b;
import sa0.InterfaceC21492f;

/* renamed from: ua0.a1 */
/* loaded from: classes3.dex */
public final class C22078a1 extends AbstractC22128k1 {

    /* renamed from: c */
    public final InterfaceC21492f f65658c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22078a1(InterfaceC20417b kSerializer, InterfaceC20417b vSerializer) {
        super(kSerializer, vSerializer, null);
        Intrinsics.checkNotNullParameter(kSerializer, "kSerializer");
        Intrinsics.checkNotNullParameter(vSerializer, "vSerializer");
        this.f65658c = new C22194z0(kSerializer.getDescriptor(), vSerializer.getDescriptor());
    }

    @Override // ua0.AbstractC22128k1, qa0.InterfaceC20417b, qa0.InterfaceC20427l, qa0.InterfaceC20416a
    public InterfaceC21492f getDescriptor() {
        return this.f65658c;
    }

    @Override // ua0.AbstractC22076a
    /* renamed from: q, reason: merged with bridge method [inline-methods] */
    public LinkedHashMap mo70404a() {
        return new LinkedHashMap();
    }

    @Override // ua0.AbstractC22076a
    /* renamed from: r, reason: merged with bridge method [inline-methods] */
    public int mo70405b(LinkedHashMap linkedHashMap) {
        Intrinsics.checkNotNullParameter(linkedHashMap, "<this>");
        return linkedHashMap.size() * 2;
    }

    @Override // ua0.AbstractC22076a
    /* renamed from: s, reason: merged with bridge method [inline-methods] */
    public void mo70406c(LinkedHashMap linkedHashMap, int i11) {
        Intrinsics.checkNotNullParameter(linkedHashMap, "<this>");
    }

    @Override // ua0.AbstractC22076a
    /* renamed from: t, reason: merged with bridge method [inline-methods] */
    public Iterator mo70407d(Map map) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        return map.entrySet().iterator();
    }

    @Override // ua0.AbstractC22076a
    /* renamed from: u, reason: merged with bridge method [inline-methods] */
    public int mo70408e(Map map) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        return map.size();
    }

    @Override // ua0.AbstractC22076a
    /* renamed from: v, reason: merged with bridge method [inline-methods] */
    public LinkedHashMap mo70413k(Map map) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        LinkedHashMap linkedHashMap = map instanceof LinkedHashMap ? (LinkedHashMap) map : null;
        return linkedHashMap == null ? new LinkedHashMap(map) : linkedHashMap;
    }

    @Override // ua0.AbstractC22076a
    /* renamed from: w, reason: merged with bridge method [inline-methods] */
    public Map mo70414l(LinkedHashMap linkedHashMap) {
        Intrinsics.checkNotNullParameter(linkedHashMap, "<this>");
        return linkedHashMap;
    }
}
