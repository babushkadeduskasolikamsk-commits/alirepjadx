package ua0;

import kotlin.jvm.internal.Intrinsics;
import sa0.InterfaceC21492f;

/* renamed from: ua0.k2 */
/* loaded from: classes3.dex */
public final class C22129k2 extends AbstractC22093d1 {

    /* renamed from: c */
    public final String f65746c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22129k2(InterfaceC21492f primitive) {
        super(primitive, null);
        Intrinsics.checkNotNullParameter(primitive, "primitive");
        this.f65746c = primitive.mo68986h() + "Array";
    }

    @Override // sa0.InterfaceC21492f
    /* renamed from: h */
    public String mo68986h() {
        return this.f65746c;
    }
}
