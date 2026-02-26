package kotlinx.serialization.json.internal;

import kotlin.UByte;
import kotlin.UInt;
import kotlin.ULong;
import kotlin.UShort;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: kotlinx.serialization.json.internal.r */
/* loaded from: classes6.dex */
public final class C18703r extends C18695n {

    /* renamed from: c */
    public final boolean f54263c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C18703r(InterfaceC18713w writer, boolean z11) {
        super(writer);
        Intrinsics.checkNotNullParameter(writer, "writer");
        this.f54263c = z11;
    }

    @Override // kotlinx.serialization.json.internal.C18695n
    /* renamed from: e */
    public void mo60179e(byte b11) {
        boolean z11 = this.f54263c;
        String strM74379toStringimpl = UByte.m74379toStringimpl(UByte.m74335constructorimpl(b11));
        if (z11) {
            mo60188n(strM74379toStringimpl);
        } else {
            m60185k(strM74379toStringimpl);
        }
    }

    @Override // kotlinx.serialization.json.internal.C18695n
    /* renamed from: i */
    public void mo60183i(int i11) {
        boolean z11 = this.f54263c;
        String string = Long.toString(UInt.m74412constructorimpl(i11) & 4294967295L, 10);
        if (z11) {
            mo60188n(string);
        } else {
            m60185k(string);
        }
    }

    @Override // kotlinx.serialization.json.internal.C18695n
    /* renamed from: j */
    public void mo60184j(long j11) {
        boolean z11 = this.f54263c;
        long jM74491constructorimpl = ULong.m74491constructorimpl(j11);
        if (z11) {
            mo60188n(AbstractC18683h.m60155a(jM74491constructorimpl, 10));
        } else {
            m60185k(AbstractC18683h.m60155a(jM74491constructorimpl, 10));
        }
    }

    @Override // kotlinx.serialization.json.internal.C18695n
    /* renamed from: l */
    public void mo60186l(short s11) {
        boolean z11 = this.f54263c;
        String strM74642toStringimpl = UShort.m74642toStringimpl(UShort.m74598constructorimpl(s11));
        if (z11) {
            mo60188n(strM74642toStringimpl);
        } else {
            m60185k(strM74642toStringimpl);
        }
    }
}
