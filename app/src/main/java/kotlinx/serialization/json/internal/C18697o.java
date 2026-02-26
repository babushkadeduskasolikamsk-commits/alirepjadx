package kotlinx.serialization.json.internal;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: kotlinx.serialization.json.internal.o */
/* loaded from: classes6.dex */
public final class C18697o extends C18695n {

    /* renamed from: c */
    public final boolean f54241c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C18697o(InterfaceC18713w writer, boolean z11) {
        super(writer);
        Intrinsics.checkNotNullParameter(writer, "writer");
        this.f54241c = z11;
    }

    @Override // kotlinx.serialization.json.internal.C18695n
    /* renamed from: n */
    public void mo60188n(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (this.f54241c) {
            super.mo60188n(value);
        } else {
            super.m60185k(value);
        }
    }
}
