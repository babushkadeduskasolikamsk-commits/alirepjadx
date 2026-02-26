package sa0;

import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import sa0.InterfaceC21492f;
import ua0.AbstractC22079a2;
import ua0.AbstractC22114h2;
import ua0.InterfaceC22141n;

/* renamed from: sa0.i */
/* loaded from: classes3.dex */
public final class C21495i implements InterfaceC21492f, InterfaceC22141n {

    /* renamed from: a */
    public final String f63737a;

    /* renamed from: b */
    public final AbstractC21500n f63738b;

    /* renamed from: c */
    public final int f63739c;

    /* renamed from: d */
    public final List f63740d;

    /* renamed from: e */
    public final Set f63741e;

    /* renamed from: f */
    public final String[] f63742f;

    /* renamed from: g */
    public final InterfaceC21492f[] f63743g;

    /* renamed from: h */
    public final List[] f63744h;

    /* renamed from: i */
    public final boolean[] f63745i;

    /* renamed from: j */
    public final Map f63746j;

    /* renamed from: k */
    public final InterfaceC21492f[] f63747k;

    /* renamed from: l */
    public final Lazy f63748l;

    public C21495i(String serialName, AbstractC21500n kind, int i11, List typeParameters, C21487a builder) {
        Intrinsics.checkNotNullParameter(serialName, "serialName");
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(typeParameters, "typeParameters");
        Intrinsics.checkNotNullParameter(builder, "builder");
        this.f63737a = serialName;
        this.f63738b = kind;
        this.f63739c = i11;
        this.f63740d = builder.m68970c();
        this.f63741e = CollectionsKt.toHashSet(builder.m68973f());
        String[] strArr = (String[]) builder.m68973f().toArray(new String[0]);
        this.f63742f = strArr;
        this.f63743g = AbstractC22079a2.m70430b(builder.m68972e());
        this.f63744h = (List[]) builder.m68971d().toArray(new List[0]);
        this.f63745i = CollectionsKt.toBooleanArray(builder.m68974g());
        Iterable<IndexedValue> iterableWithIndex = ArraysKt.withIndex(strArr);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterableWithIndex, 10));
        for (IndexedValue indexedValue : iterableWithIndex) {
            arrayList.add(TuplesKt.m57998to(indexedValue.getValue(), Integer.valueOf(indexedValue.getIndex())));
        }
        this.f63746j = MapsKt.toMap(arrayList);
        this.f63747k = AbstractC22079a2.m70430b(typeParameters);
        this.f63748l = LazyKt.lazy(new Function0() { // from class: sa0.g
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(C21495i.m68993l(this.f63735a));
            }
        });
    }

    /* renamed from: l */
    public static final int m68993l(C21495i c21495i) {
        return AbstractC22114h2.m70524a(c21495i, c21495i.f63747k);
    }

    /* renamed from: n */
    public static final CharSequence m68994n(C21495i c21495i, int i11) {
        return c21495i.mo68983e(i11) + ": " + c21495i.mo68985g(i11).mo68986h();
    }

    @Override // ua0.InterfaceC22141n
    /* renamed from: a */
    public Set mo68995a() {
        return this.f63741e;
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
        Integer num = (Integer) this.f63746j.get(name);
        if (num != null) {
            return num.intValue();
        }
        return -3;
    }

    @Override // sa0.InterfaceC21492f
    /* renamed from: d */
    public int mo68982d() {
        return this.f63739c;
    }

    @Override // sa0.InterfaceC21492f
    /* renamed from: e */
    public String mo68983e(int i11) {
        return this.f63742f[i11];
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21495i)) {
            return false;
        }
        InterfaceC21492f interfaceC21492f = (InterfaceC21492f) obj;
        if (!Intrinsics.areEqual(mo68986h(), interfaceC21492f.mo68986h()) || !Arrays.equals(this.f63747k, ((C21495i) obj).f63747k) || mo68982d() != interfaceC21492f.mo68982d()) {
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

    @Override // sa0.InterfaceC21492f
    /* renamed from: f */
    public List mo68984f(int i11) {
        return this.f63744h[i11];
    }

    @Override // sa0.InterfaceC21492f
    /* renamed from: g */
    public InterfaceC21492f mo68985g(int i11) {
        return this.f63743g[i11];
    }

    @Override // sa0.InterfaceC21492f
    public List getAnnotations() {
        return this.f63740d;
    }

    @Override // sa0.InterfaceC21492f
    public AbstractC21500n getKind() {
        return this.f63738b;
    }

    @Override // sa0.InterfaceC21492f
    /* renamed from: h */
    public String mo68986h() {
        return this.f63737a;
    }

    public int hashCode() {
        return m68996m();
    }

    @Override // sa0.InterfaceC21492f
    /* renamed from: i */
    public boolean mo68987i(int i11) {
        return this.f63745i[i11];
    }

    @Override // sa0.InterfaceC21492f
    public boolean isInline() {
        return InterfaceC21492f.a.m68989b(this);
    }

    /* renamed from: m */
    public final int m68996m() {
        return ((Number) this.f63748l.getValue()).intValue();
    }

    public String toString() {
        return CollectionsKt.joinToString$default(RangesKt.until(0, mo68982d()), AVFSCacheConstants.COMMA_SEP, mo68986h() + '(', ")", 0, null, new Function1() { // from class: sa0.h
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C21495i.m68994n(this.f63736a, ((Integer) obj).intValue());
            }
        }, 24, null);
    }
}
