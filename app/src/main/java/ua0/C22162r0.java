package ua0;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import sa0.InterfaceC21492f;

/* renamed from: ua0.r0 */
/* loaded from: classes3.dex */
public final class C22162r0 extends C22109g2 {

    /* renamed from: m */
    public final boolean f65789m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22162r0(String name, InterfaceC22137m0 generatedSerializer) {
        super(name, generatedSerializer, 1);
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(generatedSerializer, "generatedSerializer");
        this.f65789m = true;
    }

    @Override // ua0.C22109g2
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C22162r0)) {
            return false;
        }
        InterfaceC21492f interfaceC21492f = (InterfaceC21492f) obj;
        if (!Intrinsics.areEqual(mo68986h(), interfaceC21492f.mo68986h())) {
            return false;
        }
        C22162r0 c22162r0 = (C22162r0) obj;
        if (!c22162r0.isInline() || !Arrays.equals(m70509t(), c22162r0.m70509t()) || mo68982d() != interfaceC21492f.mo68982d()) {
            return false;
        }
        int iMo68982d = mo68982d();
        for (int i11 = 0; i11 < iMo68982d; i11++) {
            if (!Intrinsics.areEqual(mo68985g(i11).mo68986h(), interfaceC21492f.mo68985g(i11).mo68986h()) || !Intrinsics.areEqual(mo68985g(i11).getKind(), interfaceC21492f.mo68985g(i11).getKind())) {
                return false;
            }
        }
        return true;
    }

    @Override // ua0.C22109g2
    public int hashCode() {
        return super.hashCode() * 31;
    }

    @Override // ua0.C22109g2, sa0.InterfaceC21492f
    public boolean isInline() {
        return this.f65789m;
    }
}
