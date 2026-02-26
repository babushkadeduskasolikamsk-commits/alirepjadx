package ua0;

import com.alibaba.p065ut.abtest.internal.bucketing.ExperimentGroupDO;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;
import qa0.InterfaceC20417b;
import sa0.AbstractC21499m;
import sa0.AbstractC21501o;
import sa0.C21487a;
import sa0.InterfaceC21492f;

/* renamed from: ua0.i1 */
/* loaded from: classes6.dex */
public final class C22118i1 extends AbstractC22190y0 {

    /* renamed from: c */
    public final InterfaceC21492f f65726c;

    /* renamed from: ua0.i1$a */
    public static final class a implements Map.Entry, KMappedMarker {

        /* renamed from: a */
        public final Object f65727a;

        /* renamed from: b */
        public final Object f65728b;

        public a(Object obj, Object obj2) {
            this.f65727a = obj;
            this.f65728b = obj2;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.areEqual(this.f65727a, aVar.f65727a) && Intrinsics.areEqual(this.f65728b, aVar.f65728b);
        }

        @Override // java.util.Map.Entry
        public Object getKey() {
            return this.f65727a;
        }

        @Override // java.util.Map.Entry
        public Object getValue() {
            return this.f65728b;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            Object obj = this.f65727a;
            int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
            Object obj2 = this.f65728b;
            return iHashCode + (obj2 != null ? obj2.hashCode() : 0);
        }

        @Override // java.util.Map.Entry
        public Object setValue(Object obj) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        public String toString() {
            return "MapEntry(key=" + this.f65727a + ", value=" + this.f65728b + ')';
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22118i1(final InterfaceC20417b keySerializer, final InterfaceC20417b valueSerializer) {
        super(keySerializer, valueSerializer, null);
        Intrinsics.checkNotNullParameter(keySerializer, "keySerializer");
        Intrinsics.checkNotNullParameter(valueSerializer, "valueSerializer");
        this.f65726c = AbstractC21499m.m69007g("kotlin.collections.Map.Entry", AbstractC21501o.c.f63759a, new InterfaceC21492f[0], new Function1() { // from class: ua0.h1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C22118i1.m70535g(keySerializer, valueSerializer, (C21487a) obj);
            }
        });
    }

    /* renamed from: g */
    public static final Unit m70535g(InterfaceC20417b interfaceC20417b, InterfaceC20417b interfaceC20417b2, C21487a buildSerialDescriptor) {
        Intrinsics.checkNotNullParameter(buildSerialDescriptor, "$this$buildSerialDescriptor");
        C21487a.m68968b(buildSerialDescriptor, ExperimentGroupDO.COLUMN_KEY, interfaceC20417b.getDescriptor(), null, false, 12, null);
        C21487a.m68968b(buildSerialDescriptor, "value", interfaceC20417b2.getDescriptor(), null, false, 12, null);
        return Unit.INSTANCE;
    }

    @Override // qa0.InterfaceC20417b, qa0.InterfaceC20427l, qa0.InterfaceC20416a
    public InterfaceC21492f getDescriptor() {
        return this.f65726c;
    }

    @Override // ua0.AbstractC22190y0
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public Object mo70536a(Map.Entry entry) {
        Intrinsics.checkNotNullParameter(entry, "<this>");
        return entry.getKey();
    }

    @Override // ua0.AbstractC22190y0
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public Object mo70537c(Map.Entry entry) {
        Intrinsics.checkNotNullParameter(entry, "<this>");
        return entry.getValue();
    }

    @Override // ua0.AbstractC22190y0
    /* renamed from: j, reason: merged with bridge method [inline-methods] */
    public Map.Entry mo70538e(Object obj, Object obj2) {
        return new a(obj, obj2);
    }
}
