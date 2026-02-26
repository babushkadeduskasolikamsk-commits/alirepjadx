package va0;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.C18668a;
import kotlinx.serialization.json.internal.JsonDecodingException;
import qa0.InterfaceC20417b;
import sa0.AbstractC21499m;
import sa0.AbstractC21500n;
import sa0.InterfaceC21492f;
import ta0.InterfaceC21831e;
import ta0.InterfaceC21832f;

/* renamed from: va0.x */
/* loaded from: classes3.dex */
public final class C22469x implements InterfaceC20417b {

    /* renamed from: a */
    public static final C22469x f66782a = new C22469x();

    /* renamed from: b */
    public static final InterfaceC21492f f66783b = AbstractC21499m.m69008h("kotlinx.serialization.json.JsonNull", AbstractC21500n.b.f63756a, new InterfaceC21492f[0], null, 8, null);

    @Override // qa0.InterfaceC20416a
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public C18668a deserialize(InterfaceC21831e decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        AbstractC22462q.m71734g(decoder);
        if (decoder.mo60058F()) {
            throw new JsonDecodingException("Expected 'null' literal");
        }
        decoder.mo60210k();
        return C18668a.INSTANCE;
    }

    @Override // qa0.InterfaceC20427l
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void serialize(InterfaceC21832f encoder, C18668a value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        AbstractC22462q.m71735h(encoder);
        encoder.mo60130r();
    }

    @Override // qa0.InterfaceC20417b, qa0.InterfaceC20427l, qa0.InterfaceC20416a
    public InterfaceC21492f getDescriptor() {
        return f66783b;
    }
}
