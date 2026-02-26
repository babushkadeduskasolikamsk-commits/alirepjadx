package ua0;

import java.util.Iterator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import qa0.InterfaceC20417b;
import sa0.InterfaceC21492f;
import ta0.InterfaceC21829c;
import ta0.InterfaceC21830d;
import ta0.InterfaceC21832f;

/* renamed from: ua0.v */
/* loaded from: classes3.dex */
public abstract class AbstractC22177v extends AbstractC22076a {

    /* renamed from: a */
    public final InterfaceC20417b f65813a;

    public /* synthetic */ AbstractC22177v(InterfaceC20417b interfaceC20417b, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC20417b);
    }

    @Override // ua0.AbstractC22076a
    /* renamed from: g */
    public final void mo70410g(InterfaceC21829c decoder, Object obj, int i11, int i12) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        if (i12 < 0) {
            throw new IllegalArgumentException("Size must be known in advance when using READ_ALL");
        }
        for (int i13 = 0; i13 < i12; i13++) {
            mo70411h(decoder, i11 + i13, obj, false);
        }
    }

    @Override // qa0.InterfaceC20417b, qa0.InterfaceC20427l, qa0.InterfaceC20416a
    public abstract InterfaceC21492f getDescriptor();

    @Override // ua0.AbstractC22076a
    /* renamed from: h */
    public void mo70411h(InterfaceC21829c decoder, int i11, Object obj, boolean z11) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        mo70451n(obj, i11, InterfaceC21829c.a.m69764c(decoder, getDescriptor(), i11, this.f65813a, null, 8, null));
    }

    /* renamed from: n */
    public abstract void mo70451n(Object obj, int i11, Object obj2);

    @Override // qa0.InterfaceC20427l
    public void serialize(InterfaceC21832f encoder, Object obj) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        int iMo70408e = mo70408e(obj);
        InterfaceC21492f descriptor = getDescriptor();
        InterfaceC21830d interfaceC21830dMo69756l = encoder.mo69756l(descriptor, iMo70408e);
        Iterator itMo70407d = mo70407d(obj);
        for (int i11 = 0; i11 < iMo70408e; i11++) {
            interfaceC21830dMo69756l.mo69755k(getDescriptor(), i11, this.f65813a, itMo70407d.next());
        }
        interfaceC21830dMo69756l.mo60221c(descriptor);
    }

    public AbstractC22177v(InterfaceC20417b interfaceC20417b) {
        super(null);
        this.f65813a = interfaceC20417b;
    }
}
