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

/* renamed from: ua0.j1 */
/* loaded from: classes3.dex */
public abstract class AbstractC22123j1 implements InterfaceC21492f {

    /* renamed from: a */
    public final String f65736a;

    /* renamed from: b */
    public final InterfaceC21492f f65737b;

    /* renamed from: c */
    public final InterfaceC21492f f65738c;

    /* renamed from: d */
    public final int f65739d;

    public /* synthetic */ AbstractC22123j1(String str, InterfaceC21492f interfaceC21492f, InterfaceC21492f interfaceC21492f2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, interfaceC21492f, interfaceC21492f2);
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
        throw new IllegalArgumentException(name + " is not a valid map index");
    }

    @Override // sa0.InterfaceC21492f
    /* renamed from: d */
    public int mo68982d() {
        return this.f65739d;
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
        if (!(obj instanceof AbstractC22123j1)) {
            return false;
        }
        AbstractC22123j1 abstractC22123j1 = (AbstractC22123j1) obj;
        return Intrinsics.areEqual(mo68986h(), abstractC22123j1.mo68986h()) && Intrinsics.areEqual(this.f65737b, abstractC22123j1.f65737b) && Intrinsics.areEqual(this.f65738c, abstractC22123j1.f65738c);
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
            int i12 = i11 % 2;
            if (i12 == 0) {
                return this.f65737b;
            }
            if (i12 == 1) {
                return this.f65738c;
            }
            throw new IllegalStateException("Unreached");
        }
        throw new IllegalArgumentException(("Illegal index " + i11 + AVFSCacheConstants.COMMA_SEP + mo68986h() + " expects only non-negative indices").toString());
    }

    @Override // sa0.InterfaceC21492f
    public List getAnnotations() {
        return InterfaceC21492f.a.m68988a(this);
    }

    @Override // sa0.InterfaceC21492f
    public AbstractC21500n getKind() {
        return AbstractC21501o.c.f63759a;
    }

    @Override // sa0.InterfaceC21492f
    /* renamed from: h */
    public String mo68986h() {
        return this.f65736a;
    }

    public int hashCode() {
        return (((mo68986h().hashCode() * 31) + this.f65737b.hashCode()) * 31) + this.f65738c.hashCode();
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
        return mo68986h() + '(' + this.f65737b + AVFSCacheConstants.COMMA_SEP + this.f65738c + ')';
    }

    public AbstractC22123j1(String str, InterfaceC21492f interfaceC21492f, InterfaceC21492f interfaceC21492f2) {
        this.f65736a = str;
        this.f65737b = interfaceC21492f;
        this.f65738c = interfaceC21492f2;
        this.f65739d = 2;
    }
}
