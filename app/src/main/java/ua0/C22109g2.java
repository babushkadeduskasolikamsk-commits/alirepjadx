package ua0;

import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import qa0.InterfaceC20417b;
import sa0.AbstractC21500n;
import sa0.AbstractC21501o;
import sa0.InterfaceC21492f;

/* renamed from: ua0.g2 */
/* loaded from: classes3.dex */
public class C22109g2 implements InterfaceC21492f, InterfaceC22141n {

    /* renamed from: a */
    public final String f65703a;

    /* renamed from: b */
    public final InterfaceC22137m0 f65704b;

    /* renamed from: c */
    public final int f65705c;

    /* renamed from: d */
    public int f65706d;

    /* renamed from: e */
    public final String[] f65707e;

    /* renamed from: f */
    public final List[] f65708f;

    /* renamed from: g */
    public List f65709g;

    /* renamed from: h */
    public final boolean[] f65710h;

    /* renamed from: i */
    public Map f65711i;

    /* renamed from: j */
    public final Lazy f65712j;

    /* renamed from: k */
    public final Lazy f65713k;

    /* renamed from: l */
    public final Lazy f65714l;

    public C22109g2(String serialName, InterfaceC22137m0 interfaceC22137m0, int i11) {
        Intrinsics.checkNotNullParameter(serialName, "serialName");
        this.f65703a = serialName;
        this.f65704b = interfaceC22137m0;
        this.f65705c = i11;
        this.f65706d = -1;
        String[] strArr = new String[i11];
        for (int i12 = 0; i12 < i11; i12++) {
            strArr[i12] = "[UNINITIALIZED]";
        }
        this.f65707e = strArr;
        int i13 = this.f65705c;
        this.f65708f = new List[i13];
        this.f65710h = new boolean[i13];
        this.f65711i = MapsKt.emptyMap();
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        this.f65712j = LazyKt.lazy(lazyThreadSafetyMode, new Function0() { // from class: ua0.d2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C22109g2.m70502r(this.f65680a);
            }
        });
        this.f65713k = LazyKt.lazy(lazyThreadSafetyMode, new Function0() { // from class: ua0.e2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C22109g2.m70505y(this.f65688a);
            }
        });
        this.f65714l = LazyKt.lazy(lazyThreadSafetyMode, new Function0() { // from class: ua0.f2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(C22109g2.m70500n(this.f65694a));
            }
        });
    }

    /* renamed from: n */
    public static final int m70500n(C22109g2 c22109g2) {
        return AbstractC22114h2.m70524a(c22109g2, c22109g2.m70509t());
    }

    /* renamed from: p */
    public static /* synthetic */ void m70501p(C22109g2 c22109g2, String str, boolean z11, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addElement");
        }
        if ((i11 & 2) != 0) {
            z11 = false;
        }
        c22109g2.m70506o(str, z11);
    }

    /* renamed from: r */
    public static final InterfaceC20417b[] m70502r(C22109g2 c22109g2) {
        InterfaceC20417b[] interfaceC20417bArrChildSerializers;
        InterfaceC22137m0 interfaceC22137m0 = c22109g2.f65704b;
        return (interfaceC22137m0 == null || (interfaceC20417bArrChildSerializers = interfaceC22137m0.childSerializers()) == null) ? AbstractC22119i2.f65729a : interfaceC20417bArrChildSerializers;
    }

    /* renamed from: u */
    private final int m70503u() {
        return ((Number) this.f65714l.getValue()).intValue();
    }

    /* renamed from: x */
    public static final CharSequence m70504x(C22109g2 c22109g2, int i11) {
        return c22109g2.mo68983e(i11) + ": " + c22109g2.mo68985g(i11).mo68986h();
    }

    /* renamed from: y */
    public static final InterfaceC21492f[] m70505y(C22109g2 c22109g2) {
        ArrayList arrayList;
        InterfaceC20417b[] interfaceC20417bArrTypeParametersSerializers;
        InterfaceC22137m0 interfaceC22137m0 = c22109g2.f65704b;
        if (interfaceC22137m0 == null || (interfaceC20417bArrTypeParametersSerializers = interfaceC22137m0.typeParametersSerializers()) == null) {
            arrayList = null;
        } else {
            arrayList = new ArrayList(interfaceC20417bArrTypeParametersSerializers.length);
            for (InterfaceC20417b interfaceC20417b : interfaceC20417bArrTypeParametersSerializers) {
                arrayList.add(interfaceC20417b.getDescriptor());
            }
        }
        return AbstractC22079a2.m70430b(arrayList);
    }

    @Override // ua0.InterfaceC22141n
    /* renamed from: a */
    public Set mo68995a() {
        return this.f65711i.keySet();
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
        Integer num = (Integer) this.f65711i.get(name);
        if (num != null) {
            return num.intValue();
        }
        return -3;
    }

    @Override // sa0.InterfaceC21492f
    /* renamed from: d */
    public final int mo68982d() {
        return this.f65705c;
    }

    @Override // sa0.InterfaceC21492f
    /* renamed from: e */
    public String mo68983e(int i11) {
        return this.f65707e[i11];
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C22109g2)) {
            return false;
        }
        InterfaceC21492f interfaceC21492f = (InterfaceC21492f) obj;
        if (!Intrinsics.areEqual(mo68986h(), interfaceC21492f.mo68986h()) || !Arrays.equals(m70509t(), ((C22109g2) obj).m70509t()) || mo68982d() != interfaceC21492f.mo68982d()) {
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
        List list = this.f65708f[i11];
        return list == null ? CollectionsKt.emptyList() : list;
    }

    @Override // sa0.InterfaceC21492f
    /* renamed from: g */
    public InterfaceC21492f mo68985g(int i11) {
        return m70508s()[i11].getDescriptor();
    }

    @Override // sa0.InterfaceC21492f
    public List getAnnotations() {
        List list = this.f65709g;
        return list == null ? CollectionsKt.emptyList() : list;
    }

    @Override // sa0.InterfaceC21492f
    public AbstractC21500n getKind() {
        return AbstractC21501o.a.f63757a;
    }

    @Override // sa0.InterfaceC21492f
    /* renamed from: h */
    public String mo68986h() {
        return this.f65703a;
    }

    public int hashCode() {
        return m70503u();
    }

    @Override // sa0.InterfaceC21492f
    /* renamed from: i */
    public boolean mo68987i(int i11) {
        return this.f65710h[i11];
    }

    @Override // sa0.InterfaceC21492f
    public boolean isInline() {
        return InterfaceC21492f.a.m68989b(this);
    }

    /* renamed from: o */
    public final void m70506o(String name, boolean z11) {
        Intrinsics.checkNotNullParameter(name, "name");
        String[] strArr = this.f65707e;
        int i11 = this.f65706d + 1;
        this.f65706d = i11;
        strArr[i11] = name;
        this.f65710h[i11] = z11;
        this.f65708f[i11] = null;
        if (i11 == this.f65705c - 1) {
            this.f65711i = m70507q();
        }
    }

    /* renamed from: q */
    public final Map m70507q() {
        HashMap map = new HashMap();
        int length = this.f65707e.length;
        for (int i11 = 0; i11 < length; i11++) {
            map.put(this.f65707e[i11], Integer.valueOf(i11));
        }
        return map;
    }

    /* renamed from: s */
    public final InterfaceC20417b[] m70508s() {
        return (InterfaceC20417b[]) this.f65712j.getValue();
    }

    /* renamed from: t */
    public final InterfaceC21492f[] m70509t() {
        return (InterfaceC21492f[]) this.f65713k.getValue();
    }

    public String toString() {
        return CollectionsKt.joinToString$default(RangesKt.until(0, this.f65705c), AVFSCacheConstants.COMMA_SEP, mo68986h() + '(', ")", 0, null, new Function1() { // from class: ua0.c2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C22109g2.m70504x(this.f65670a, ((Integer) obj).intValue());
            }
        }, 24, null);
    }

    /* renamed from: v */
    public final void m70510v(Annotation annotation) {
        Intrinsics.checkNotNullParameter(annotation, "annotation");
        List arrayList = this.f65708f[this.f65706d];
        if (arrayList == null) {
            arrayList = new ArrayList(1);
            this.f65708f[this.f65706d] = arrayList;
        }
        arrayList.add(annotation);
    }

    /* renamed from: w */
    public final void m70511w(Annotation a11) {
        Intrinsics.checkNotNullParameter(a11, "a");
        if (this.f65709g == null) {
            this.f65709g = new ArrayList(1);
        }
        List list = this.f65709g;
        Intrinsics.checkNotNull(list);
        list.add(a11);
    }

    public /* synthetic */ C22109g2(String str, InterfaceC22137m0 interfaceC22137m0, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i12 & 2) != 0 ? null : interfaceC22137m0, i11);
    }
}
