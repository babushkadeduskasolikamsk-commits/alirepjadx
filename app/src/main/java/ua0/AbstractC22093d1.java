package ua0;

import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import sa0.AbstractC21500n;
import sa0.AbstractC21501o;
import sa0.InterfaceC21492f;

/* renamed from: ua0.d1 */
/* loaded from: classes3.dex */
public abstract class AbstractC22093d1 implements InterfaceC21492f {

    /* renamed from: a */
    public final InterfaceC21492f f65678a;

    /* renamed from: b */
    public final int f65679b;

    public /* synthetic */ AbstractC22093d1(InterfaceC21492f interfaceC21492f, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC21492f);
    }

    @Override // sa0.InterfaceC21492f
    /* renamed from: b */
    public boolean mo68980b() {
        return InterfaceC21492f.a.m68990c(this);
    }

    @Override // sa0.InterfaceC21492f
    /* renamed from: c */
    public int mo68981c(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        Integer intOrNull = StringsKt.toIntOrNull(name);
        if (intOrNull != null) {
            return intOrNull.intValue();
        }
        throw new IllegalArgumentException(name + " is not a valid list index");
    }

    @Override // sa0.InterfaceC21492f
    /* renamed from: d */
    public int mo68982d() {
        return this.f65679b;
    }

    @Override // sa0.InterfaceC21492f
    /* renamed from: e */
    public String mo68983e(int i11) {
        return String.valueOf(i11);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AbstractC22093d1)) {
            return false;
        }
        AbstractC22093d1 abstractC22093d1 = (AbstractC22093d1) obj;
        return Intrinsics.areEqual(this.f65678a, abstractC22093d1.f65678a) && Intrinsics.areEqual(mo68986h(), abstractC22093d1.mo68986h());
    }

    @Override // sa0.InterfaceC21492f
    /* renamed from: f */
    public List mo68984f(int i11) {
        if (i11 >= 0) {
            return CollectionsKt.emptyList();
        }
        throw new IllegalArgumentException(("Illegal index " + i11 + AVFSCacheConstants.COMMA_SEP + mo68986h() + " expects only non-negative indices").toString());
    }

    @Override // sa0.InterfaceC21492f
    /* renamed from: g */
    public InterfaceC21492f mo68985g(int i11) {
        if (i11 >= 0) {
            return this.f65678a;
        }
        throw new IllegalArgumentException(("Illegal index " + i11 + AVFSCacheConstants.COMMA_SEP + mo68986h() + " expects only non-negative indices").toString());
    }

    @Override // sa0.InterfaceC21492f
    public List getAnnotations() {
        return InterfaceC21492f.a.m68988a(this);
    }

    @Override // sa0.InterfaceC21492f
    public AbstractC21500n getKind() {
        return AbstractC21501o.b.f63758a;
    }

    public int hashCode() {
        return (this.f65678a.hashCode() * 31) + mo68986h().hashCode();
    }

    @Override // sa0.InterfaceC21492f
    /* renamed from: i */
    public boolean mo68987i(int i11) {
        if (i11 >= 0) {
            return false;
        }
        throw new IllegalArgumentException(("Illegal index " + i11 + AVFSCacheConstants.COMMA_SEP + mo68986h() + " expects only non-negative indices").toString());
    }

    @Override // sa0.InterfaceC21492f
    public boolean isInline() {
        return InterfaceC21492f.a.m68989b(this);
    }

    public String toString() {
        return mo68986h() + '(' + this.f65678a + ')';
    }

    public AbstractC22093d1(InterfaceC21492f interfaceC21492f) {
        this.f65678a = interfaceC21492f;
        this.f65679b = 1;
    }
}
