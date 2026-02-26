package kotlinx.datetime.serializers;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.LocalDateTime;
import qa0.InterfaceC20417b;
import sa0.AbstractC21491e;
import sa0.AbstractC21499m;
import sa0.InterfaceC21492f;
import ta0.InterfaceC21831e;
import ta0.InterfaceC21832f;

/* renamed from: kotlinx.datetime.serializers.g */
/* loaded from: classes6.dex */
public final class C18664g implements InterfaceC20417b {

    /* renamed from: a */
    public static final C18664g f54165a = new C18664g();

    /* renamed from: b */
    public static final InterfaceC21492f f54166b = AbstractC21499m.m69003c("kotlinx.datetime.LocalDateTime", AbstractC21491e.i.f63734a);

    @Override // qa0.InterfaceC20416a
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public LocalDateTime deserialize(InterfaceC21831e decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        return LocalDateTime.Companion.m59509c(LocalDateTime.INSTANCE, decoder.mo60198E(), null, 2, null);
    }

    @Override // qa0.InterfaceC20427l
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void serialize(InterfaceC21832f encoder, LocalDateTime value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        encoder.mo60135F(value.toString());
    }

    @Override // qa0.InterfaceC20417b, qa0.InterfaceC20427l, qa0.InterfaceC20416a
    public InterfaceC21492f getDescriptor() {
        return f54166b;
    }
}
