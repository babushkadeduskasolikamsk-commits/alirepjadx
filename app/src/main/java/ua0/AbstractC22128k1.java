package ua0;

import java.util.Iterator;
import java.util.Map;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntProgression;
import kotlin.ranges.RangesKt;
import qa0.InterfaceC20417b;
import sa0.AbstractC21491e;
import sa0.InterfaceC21492f;
import ta0.InterfaceC21829c;
import ta0.InterfaceC21830d;
import ta0.InterfaceC21832f;

/* renamed from: ua0.k1 */
/* loaded from: classes3.dex */
public abstract class AbstractC22128k1 extends AbstractC22076a {

    /* renamed from: a */
    public final InterfaceC20417b f65744a;

    /* renamed from: b */
    public final InterfaceC20417b f65745b;

    public /* synthetic */ AbstractC22128k1(InterfaceC20417b interfaceC20417b, InterfaceC20417b interfaceC20417b2, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC20417b, interfaceC20417b2);
    }

    @Override // qa0.InterfaceC20417b, qa0.InterfaceC20427l, qa0.InterfaceC20416a
    public abstract InterfaceC21492f getDescriptor();

    /* renamed from: m */
    public final InterfaceC20417b m70561m() {
        return this.f65744a;
    }

    /* renamed from: n */
    public final InterfaceC20417b m70562n() {
        return this.f65745b;
    }

    @Override // ua0.AbstractC22076a
    /* renamed from: o, reason: merged with bridge method [inline-methods] */
    public final void mo70410g(InterfaceC21829c decoder, Map builder, int i11, int i12) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        Intrinsics.checkNotNullParameter(builder, "builder");
        if (i12 < 0) {
            throw new IllegalArgumentException("Size must be known in advance when using READ_ALL");
        }
        IntProgression intProgressionStep = RangesKt.step(RangesKt.until(0, i12 * 2), 2);
        int first = intProgressionStep.getFirst();
        int last = intProgressionStep.getLast();
        int step = intProgressionStep.getStep();
        if ((step <= 0 || first > last) && (step >= 0 || last > first)) {
            return;
        }
        while (true) {
            mo70411h(decoder, i11 + first, builder, false);
            if (first == last) {
                return;
            } else {
                first += step;
            }
        }
    }

    @Override // ua0.AbstractC22076a
    /* renamed from: p, reason: merged with bridge method [inline-methods] */
    public final void mo70411h(InterfaceC21829c decoder, int i11, Map builder, boolean z11) {
        int iMo60093w;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        Intrinsics.checkNotNullParameter(builder, "builder");
        Object objM69764c = InterfaceC21829c.a.m69764c(decoder, getDescriptor(), i11, this.f65744a, null, 8, null);
        if (z11) {
            iMo60093w = decoder.mo60093w(getDescriptor());
            if (iMo60093w != i11 + 1) {
                throw new IllegalArgumentException(("Value must follow key in a map, index for key: " + i11 + ", returned index for value: " + iMo60093w).toString());
            }
        } else {
            iMo60093w = i11 + 1;
        }
        int i12 = iMo60093w;
        builder.put(objM69764c, (!builder.containsKey(objM69764c) || (this.f65745b.getDescriptor().getKind() instanceof AbstractC21491e)) ? InterfaceC21829c.a.m69764c(decoder, getDescriptor(), i12, this.f65745b, null, 8, null) : decoder.mo60215u(getDescriptor(), i12, this.f65745b, MapsKt.getValue(builder, objM69764c)));
    }

    @Override // qa0.InterfaceC20427l
    public void serialize(InterfaceC21832f encoder, Object obj) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        int iMo70408e = mo70408e(obj);
        InterfaceC21492f descriptor = getDescriptor();
        InterfaceC21830d interfaceC21830dMo69756l = encoder.mo69756l(descriptor, iMo70408e);
        Iterator itMo70407d = mo70407d(obj);
        int i11 = 0;
        while (itMo70407d.hasNext()) {
            Map.Entry entry = (Map.Entry) itMo70407d.next();
            Object key = entry.getKey();
            Object value = entry.getValue();
            int i12 = i11 + 1;
            interfaceC21830dMo69756l.mo69755k(getDescriptor(), i11, m70561m(), key);
            i11 += 2;
            interfaceC21830dMo69756l.mo69755k(getDescriptor(), i12, m70562n(), value);
        }
        interfaceC21830dMo69756l.mo60221c(descriptor);
    }

    public AbstractC22128k1(InterfaceC20417b interfaceC20417b, InterfaceC20417b interfaceC20417b2) {
        super(null);
        this.f65744a = interfaceC20417b;
        this.f65745b = interfaceC20417b2;
    }
}
