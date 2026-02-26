package ua0;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import qa0.InterfaceC20417b;
import sa0.InterfaceC21492f;

/* renamed from: ua0.o0 */
/* loaded from: classes6.dex */
public final class C22147o0 extends AbstractC22128k1 {

    /* renamed from: c */
    public final InterfaceC21492f f65764c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22147o0(InterfaceC20417b kSerializer, InterfaceC20417b vSerializer) {
        super(kSerializer, vSerializer, null);
        Intrinsics.checkNotNullParameter(kSerializer, "kSerializer");
        Intrinsics.checkNotNullParameter(vSerializer, "vSerializer");
        this.f65764c = new C22142n0(kSerializer.getDescriptor(), vSerializer.getDescriptor());
    }

    @Override // ua0.AbstractC22128k1, qa0.InterfaceC20417b, qa0.InterfaceC20427l, qa0.InterfaceC20416a
    public InterfaceC21492f getDescriptor() {
        return this.f65764c;
    }

    @Override // ua0.AbstractC22076a
    /* renamed from: q, reason: merged with bridge method [inline-methods] */
    public HashMap mo70404a() {
        return new HashMap();
    }

    @Override // ua0.AbstractC22076a
    /* renamed from: r, reason: merged with bridge method [inline-methods] */
    public int mo70405b(HashMap map) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        return map.size() * 2;
    }

    @Override // ua0.AbstractC22076a
    /* renamed from: s, reason: merged with bridge method [inline-methods] */
    public void mo70406c(HashMap map, int i11) {
        Intrinsics.checkNotNullParameter(map, "<this>");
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
    public HashMap mo70413k(Map map) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        HashMap map2 = map instanceof HashMap ? (HashMap) map : null;
        return map2 == null ? new HashMap(map) : map2;
    }

    @Override // ua0.AbstractC22076a
    /* renamed from: w, reason: merged with bridge method [inline-methods] */
    public Map mo70414l(HashMap map) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        return map;
    }
}
