package kotlinx.serialization.json.internal;

import kotlin.KotlinNothingValueException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.UStringsKt;
import kotlinx.serialization.modules.AbstractC18721b;
import sa0.InterfaceC21492f;
import ta0.AbstractC21827a;
import va0.AbstractC22443a;

/* renamed from: kotlinx.serialization.json.internal.x */
/* loaded from: classes6.dex */
public final class C18715x extends AbstractC21827a {

    /* renamed from: a */
    public final AbstractC18669a f54271a;

    /* renamed from: b */
    public final AbstractC18721b f54272b;

    public C18715x(AbstractC18669a lexer, AbstractC22443a json) {
        Intrinsics.checkNotNullParameter(lexer, "lexer");
        Intrinsics.checkNotNullParameter(json, "json");
        this.f54271a = lexer;
        this.f54272b = json.mo65355a();
    }

    @Override // ta0.AbstractC21827a, ta0.InterfaceC21831e
    /* renamed from: H */
    public byte mo60199H() {
        AbstractC18669a abstractC18669a = this.f54271a;
        String strM60023q = abstractC18669a.m60023q();
        try {
            return UStringsKt.toUByte(strM60023q);
        } catch (IllegalArgumentException unused) {
            AbstractC18669a.m59990x(abstractC18669a, "Failed to parse type 'UByte' for input '" + strM60023q + '\'', 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
    }

    @Override // ta0.InterfaceC21829c
    /* renamed from: a */
    public AbstractC18721b mo60070a() {
        return this.f54272b;
    }

    @Override // ta0.AbstractC21827a, ta0.InterfaceC21831e
    /* renamed from: i */
    public int mo60209i() {
        AbstractC18669a abstractC18669a = this.f54271a;
        String strM60023q = abstractC18669a.m60023q();
        try {
            return UStringsKt.toUInt(strM60023q);
        } catch (IllegalArgumentException unused) {
            AbstractC18669a.m59990x(abstractC18669a, "Failed to parse type 'UInt' for input '" + strM60023q + '\'', 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
    }

    @Override // ta0.AbstractC21827a, ta0.InterfaceC21831e
    /* renamed from: m */
    public long mo60211m() {
        AbstractC18669a abstractC18669a = this.f54271a;
        String strM60023q = abstractC18669a.m60023q();
        try {
            return UStringsKt.toULong(strM60023q);
        } catch (IllegalArgumentException unused) {
            AbstractC18669a.m59990x(abstractC18669a, "Failed to parse type 'ULong' for input '" + strM60023q + '\'', 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
    }

    @Override // ta0.AbstractC21827a, ta0.InterfaceC21831e
    /* renamed from: q */
    public short mo60212q() {
        AbstractC18669a abstractC18669a = this.f54271a;
        String strM60023q = abstractC18669a.m60023q();
        try {
            return UStringsKt.toUShort(strM60023q);
        } catch (IllegalArgumentException unused) {
            AbstractC18669a.m59990x(abstractC18669a, "Failed to parse type 'UShort' for input '" + strM60023q + '\'', 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
    }

    @Override // ta0.InterfaceC21829c
    /* renamed from: w */
    public int mo60093w(InterfaceC21492f descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        throw new IllegalStateException("unsupported");
    }
}
