package ua0;

import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import sa0.AbstractC21496j;
import sa0.AbstractC21499m;
import sa0.AbstractC21500n;
import sa0.AbstractC21501o;
import sa0.InterfaceC21492f;

/* renamed from: ua0.f0 */
/* loaded from: classes3.dex */
public final class C22102f0 extends C22109g2 {

    /* renamed from: m */
    public final AbstractC21500n f65691m;

    /* renamed from: n */
    public final Lazy f65692n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22102f0(final String name, final int i11) {
        super(name, null, i11, 2, null);
        Intrinsics.checkNotNullParameter(name, "name");
        this.f65691m = AbstractC21500n.b.f63756a;
        this.f65692n = LazyKt.lazy(new Function0() { // from class: ua0.e0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C22102f0.m70482A(i11, name, this);
            }
        });
    }

    /* renamed from: A */
    public static final InterfaceC21492f[] m70482A(int i11, String str, C22102f0 c22102f0) {
        InterfaceC21492f[] interfaceC21492fArr = new InterfaceC21492f[i11];
        for (int i12 = 0; i12 < i11; i12++) {
            interfaceC21492fArr[i12] = AbstractC21499m.m69008h(str + '.' + c22102f0.mo68983e(i12), AbstractC21501o.d.f63760a, new InterfaceC21492f[0], null, 8, null);
        }
        return interfaceC21492fArr;
    }

    /* renamed from: B */
    public final InterfaceC21492f[] m70484B() {
        return (InterfaceC21492f[]) this.f65692n.getValue();
    }

    @Override // ua0.C22109g2
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof InterfaceC21492f)) {
            return false;
        }
        InterfaceC21492f interfaceC21492f = (InterfaceC21492f) obj;
        return interfaceC21492f.getKind() == AbstractC21500n.b.f63756a && Intrinsics.areEqual(mo68986h(), interfaceC21492f.mo68986h()) && Intrinsics.areEqual(AbstractC22079a2.m70429a(this), AbstractC22079a2.m70429a(interfaceC21492f));
    }

    @Override // ua0.C22109g2, sa0.InterfaceC21492f
    /* renamed from: g */
    public InterfaceC21492f mo68985g(int i11) {
        return m70484B()[i11];
    }

    @Override // ua0.C22109g2, sa0.InterfaceC21492f
    public AbstractC21500n getKind() {
        return this.f65691m;
    }

    @Override // ua0.C22109g2
    public int hashCode() {
        int iHashCode = mo68986h().hashCode();
        int iHashCode2 = 1;
        for (String str : AbstractC21496j.m68998b(this)) {
            int i11 = iHashCode2 * 31;
            iHashCode2 = i11 + (str != null ? str.hashCode() : 0);
        }
        return (iHashCode * 31) + iHashCode2;
    }

    @Override // ua0.C22109g2
    public String toString() {
        return CollectionsKt.joinToString$default(AbstractC21496j.m68998b(this), AVFSCacheConstants.COMMA_SEP, mo68986h() + '(', ")", 0, null, null, 56, null);
    }
}
