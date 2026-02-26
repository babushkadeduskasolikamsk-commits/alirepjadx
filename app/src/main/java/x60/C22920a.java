package x60;

import com.yandex.pay.core.finances.FinancialAmount;
import kotlin.jvm.internal.Intrinsics;
import qa0.InterfaceC20417b;
import sa0.AbstractC21491e;
import sa0.AbstractC21499m;
import sa0.InterfaceC21492f;
import ta0.InterfaceC21831e;
import ta0.InterfaceC21832f;
import y60.AbstractC23148a;

/* renamed from: x60.a */
/* loaded from: classes4.dex */
public final class C22920a implements InterfaceC20417b {

    /* renamed from: a */
    public final InterfaceC21492f f67861a = AbstractC21499m.m69003c("amount", AbstractC21491e.i.f63734a);

    @Override // qa0.InterfaceC20416a
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public FinancialAmount deserialize(InterfaceC21831e decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        return AbstractC23148a.m73309a(decoder.mo60198E());
    }

    @Override // qa0.InterfaceC20427l
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void serialize(InterfaceC21832f encoder, FinancialAmount value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        encoder.mo60135F(value.toString());
    }

    @Override // qa0.InterfaceC20417b, qa0.InterfaceC20427l, qa0.InterfaceC20416a
    public InterfaceC21492f getDescriptor() {
        return this.f67861a;
    }
}
