package androidx.gridlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.LogPrinter;
import android.util.Pair;
import android.util.Printer;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.AbstractC1677f0;
import androidx.core.view.ViewCompat;
import androidx.legacy.widget.Space;
import com.alibaba.snsauth.user.bean.internal.SnsAuthErrorInfo;
import com.alibaba.wireless.security.SecExceptionCode;
import com.p125uc.webview.export.extension.UCCore;
import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import p407m3.AbstractC19027a;
import p407m3.AbstractC19028b;

/* loaded from: classes3.dex */
public class GridLayout extends ViewGroup {

    /* renamed from: A */
    public static final AbstractC2105i f7621A;

    /* renamed from: B */
    public static final AbstractC2105i f7622B;

    /* renamed from: C */
    public static final AbstractC2105i f7623C;

    /* renamed from: i */
    public static final Printer f7624i = new LogPrinter(3, GridLayout.class.getName());

    /* renamed from: j */
    public static final Printer f7625j = new C2097a();

    /* renamed from: k */
    public static final int f7626k = AbstractC19028b.f55449l;

    /* renamed from: l */
    public static final int f7627l = AbstractC19028b.f55450m;

    /* renamed from: m */
    public static final int f7628m = AbstractC19028b.f55447j;

    /* renamed from: n */
    public static final int f7629n = AbstractC19028b.f55452o;

    /* renamed from: o */
    public static final int f7630o = AbstractC19028b.f55446i;

    /* renamed from: p */
    public static final int f7631p = AbstractC19028b.f55451n;

    /* renamed from: q */
    public static final int f7632q = AbstractC19028b.f55448k;

    /* renamed from: r */
    public static final AbstractC2105i f7633r = new C2098b();

    /* renamed from: s */
    public static final AbstractC2105i f7634s;

    /* renamed from: t */
    public static final AbstractC2105i f7635t;

    /* renamed from: u */
    public static final AbstractC2105i f7636u;

    /* renamed from: v */
    public static final AbstractC2105i f7637v;

    /* renamed from: w */
    public static final AbstractC2105i f7638w;

    /* renamed from: x */
    public static final AbstractC2105i f7639x;

    /* renamed from: y */
    public static final AbstractC2105i f7640y;

    /* renamed from: z */
    public static final AbstractC2105i f7641z;

    /* renamed from: a */
    public final C2107k f7642a;

    /* renamed from: b */
    public final C2107k f7643b;

    /* renamed from: c */
    public int f7644c;

    /* renamed from: d */
    public boolean f7645d;

    /* renamed from: e */
    public int f7646e;

    /* renamed from: f */
    public int f7647f;

    /* renamed from: g */
    public int f7648g;

    /* renamed from: h */
    public Printer f7649h;

    public static final class Assoc<K, V> extends ArrayList<Pair<K, V>> {
        private final Class<K> keyType;
        private final Class<V> valueType;

        private Assoc(Class<K> cls, Class<V> cls2) {
            this.keyType = cls;
            this.valueType = cls2;
        }

        /* renamed from: of */
        public static <K, V> Assoc<K, V> m10174of(Class<K> cls, Class<V> cls2) {
            return new Assoc<>(cls, cls2);
        }

        public C2112p pack() {
            int size = size();
            Object[] objArr = (Object[]) Array.newInstance((Class<?>) this.keyType, size);
            Object[] objArr2 = (Object[]) Array.newInstance((Class<?>) this.valueType, size);
            for (int i11 = 0; i11 < size; i11++) {
                objArr[i11] = get(i11).first;
                objArr2[i11] = get(i11).second;
            }
            return new C2112p(objArr, objArr2);
        }

        public void put(K k11, V v11) {
            add(Pair.create(k11, v11));
        }
    }

    /* renamed from: androidx.gridlayout.widget.GridLayout$a */
    public static class C2097a implements Printer {
        @Override // android.util.Printer
        public void println(String str) {
        }
    }

    /* renamed from: androidx.gridlayout.widget.GridLayout$b */
    public static class C2098b extends AbstractC2105i {
        @Override // androidx.gridlayout.widget.GridLayout.AbstractC2105i
        /* renamed from: a */
        public int mo10175a(View view, int i11, int i12) {
            return Integer.MIN_VALUE;
        }

        @Override // androidx.gridlayout.widget.GridLayout.AbstractC2105i
        /* renamed from: c */
        public String mo10176c() {
            return "UNDEFINED";
        }

        @Override // androidx.gridlayout.widget.GridLayout.AbstractC2105i
        /* renamed from: d */
        public int mo10177d(View view, int i11) {
            return Integer.MIN_VALUE;
        }
    }

    /* renamed from: androidx.gridlayout.widget.GridLayout$c */
    public static class C2099c extends AbstractC2105i {
        @Override // androidx.gridlayout.widget.GridLayout.AbstractC2105i
        /* renamed from: a */
        public int mo10175a(View view, int i11, int i12) {
            return 0;
        }

        @Override // androidx.gridlayout.widget.GridLayout.AbstractC2105i
        /* renamed from: c */
        public String mo10176c() {
            return "LEADING";
        }

        @Override // androidx.gridlayout.widget.GridLayout.AbstractC2105i
        /* renamed from: d */
        public int mo10177d(View view, int i11) {
            return 0;
        }
    }

    /* renamed from: androidx.gridlayout.widget.GridLayout$d */
    public static class C2100d extends AbstractC2105i {
        @Override // androidx.gridlayout.widget.GridLayout.AbstractC2105i
        /* renamed from: a */
        public int mo10175a(View view, int i11, int i12) {
            return i11;
        }

        @Override // androidx.gridlayout.widget.GridLayout.AbstractC2105i
        /* renamed from: c */
        public String mo10176c() {
            return "TRAILING";
        }

        @Override // androidx.gridlayout.widget.GridLayout.AbstractC2105i
        /* renamed from: d */
        public int mo10177d(View view, int i11) {
            return i11;
        }
    }

    /* renamed from: androidx.gridlayout.widget.GridLayout$e */
    public static class C2101e extends AbstractC2105i {

        /* renamed from: a */
        public final /* synthetic */ AbstractC2105i f7650a;

        /* renamed from: b */
        public final /* synthetic */ AbstractC2105i f7651b;

        public C2101e(AbstractC2105i abstractC2105i, AbstractC2105i abstractC2105i2) {
            this.f7650a = abstractC2105i;
            this.f7651b = abstractC2105i2;
        }

        @Override // androidx.gridlayout.widget.GridLayout.AbstractC2105i
        /* renamed from: a */
        public int mo10175a(View view, int i11, int i12) {
            return (ViewCompat.m7209H(view) == 1 ? this.f7651b : this.f7650a).mo10175a(view, i11, i12);
        }

        @Override // androidx.gridlayout.widget.GridLayout.AbstractC2105i
        /* renamed from: c */
        public String mo10176c() {
            return "SWITCHING[L:" + this.f7650a.mo10176c() + ", R:" + this.f7651b.mo10176c() + "]";
        }

        @Override // androidx.gridlayout.widget.GridLayout.AbstractC2105i
        /* renamed from: d */
        public int mo10177d(View view, int i11) {
            return (ViewCompat.m7209H(view) == 1 ? this.f7651b : this.f7650a).mo10177d(view, i11);
        }
    }

    /* renamed from: androidx.gridlayout.widget.GridLayout$f */
    public static class C2102f extends AbstractC2105i {
        @Override // androidx.gridlayout.widget.GridLayout.AbstractC2105i
        /* renamed from: a */
        public int mo10175a(View view, int i11, int i12) {
            return i11 >> 1;
        }

        @Override // androidx.gridlayout.widget.GridLayout.AbstractC2105i
        /* renamed from: c */
        public String mo10176c() {
            return "CENTER";
        }

        @Override // androidx.gridlayout.widget.GridLayout.AbstractC2105i
        /* renamed from: d */
        public int mo10177d(View view, int i11) {
            return i11 >> 1;
        }
    }

    /* renamed from: androidx.gridlayout.widget.GridLayout$g */
    public static class C2103g extends AbstractC2105i {

        /* renamed from: androidx.gridlayout.widget.GridLayout$g$a */
        public class a extends C2108l {

            /* renamed from: d */
            public int f7652d;

            public a() {
            }

            @Override // androidx.gridlayout.widget.GridLayout.C2108l
            /* renamed from: a */
            public int mo10179a(GridLayout gridLayout, View view, AbstractC2105i abstractC2105i, int i11, boolean z11) {
                return Math.max(0, super.mo10179a(gridLayout, view, abstractC2105i, i11, z11));
            }

            @Override // androidx.gridlayout.widget.GridLayout.C2108l
            /* renamed from: b */
            public void mo10180b(int i11, int i12) {
                super.mo10180b(i11, i12);
                this.f7652d = Math.max(this.f7652d, i11 + i12);
            }

            @Override // androidx.gridlayout.widget.GridLayout.C2108l
            /* renamed from: d */
            public void mo10181d() {
                super.mo10181d();
                this.f7652d = Integer.MIN_VALUE;
            }

            @Override // androidx.gridlayout.widget.GridLayout.C2108l
            /* renamed from: e */
            public int mo10182e(boolean z11) {
                return Math.max(super.mo10182e(z11), this.f7652d);
            }
        }

        @Override // androidx.gridlayout.widget.GridLayout.AbstractC2105i
        /* renamed from: a */
        public int mo10175a(View view, int i11, int i12) {
            if (view.getVisibility() == 8) {
                return 0;
            }
            int baseline = view.getBaseline();
            if (baseline == -1) {
                return Integer.MIN_VALUE;
            }
            return baseline;
        }

        @Override // androidx.gridlayout.widget.GridLayout.AbstractC2105i
        /* renamed from: b */
        public C2108l mo10178b() {
            return new a();
        }

        @Override // androidx.gridlayout.widget.GridLayout.AbstractC2105i
        /* renamed from: c */
        public String mo10176c() {
            return "BASELINE";
        }

        @Override // androidx.gridlayout.widget.GridLayout.AbstractC2105i
        /* renamed from: d */
        public int mo10177d(View view, int i11) {
            return 0;
        }
    }

    /* renamed from: androidx.gridlayout.widget.GridLayout$h */
    public static class C2104h extends AbstractC2105i {
        @Override // androidx.gridlayout.widget.GridLayout.AbstractC2105i
        /* renamed from: a */
        public int mo10175a(View view, int i11, int i12) {
            return Integer.MIN_VALUE;
        }

        @Override // androidx.gridlayout.widget.GridLayout.AbstractC2105i
        /* renamed from: c */
        public String mo10176c() {
            return "FILL";
        }

        @Override // androidx.gridlayout.widget.GridLayout.AbstractC2105i
        /* renamed from: d */
        public int mo10177d(View view, int i11) {
            return 0;
        }

        @Override // androidx.gridlayout.widget.GridLayout.AbstractC2105i
        /* renamed from: e */
        public int mo10183e(View view, int i11, int i12) {
            return i12;
        }
    }

    /* renamed from: androidx.gridlayout.widget.GridLayout$i */
    public static abstract class AbstractC2105i {
        /* renamed from: a */
        public abstract int mo10175a(View view, int i11, int i12);

        /* renamed from: b */
        public C2108l mo10178b() {
            return new C2108l();
        }

        /* renamed from: c */
        public abstract String mo10176c();

        /* renamed from: d */
        public abstract int mo10177d(View view, int i11);

        /* renamed from: e */
        public int mo10183e(View view, int i11, int i12) {
            return i11;
        }

        public String toString() {
            return "Alignment:" + mo10176c();
        }
    }

    /* renamed from: androidx.gridlayout.widget.GridLayout$j */
    public static final class C2106j {

        /* renamed from: a */
        public final C2109m f7654a;

        /* renamed from: b */
        public final C2111o f7655b;

        /* renamed from: c */
        public boolean f7656c = true;

        public C2106j(C2109m c2109m, C2111o c2111o) {
            this.f7654a = c2109m;
            this.f7655b = c2111o;
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(this.f7654a);
            sb2.append(" ");
            sb2.append(!this.f7656c ? "+>" : "->");
            sb2.append(" ");
            sb2.append(this.f7655b);
            return sb2.toString();
        }
    }

    /* renamed from: androidx.gridlayout.widget.GridLayout$k */
    public final class C2107k {

        /* renamed from: a */
        public final boolean f7657a;

        /* renamed from: d */
        public C2112p f7660d;

        /* renamed from: f */
        public C2112p f7662f;

        /* renamed from: h */
        public C2112p f7664h;

        /* renamed from: j */
        public int[] f7666j;

        /* renamed from: l */
        public int[] f7668l;

        /* renamed from: n */
        public C2106j[] f7670n;

        /* renamed from: p */
        public int[] f7672p;

        /* renamed from: r */
        public boolean f7674r;

        /* renamed from: t */
        public int[] f7676t;

        /* renamed from: b */
        public int f7658b = Integer.MIN_VALUE;

        /* renamed from: c */
        public int f7659c = Integer.MIN_VALUE;

        /* renamed from: e */
        public boolean f7661e = false;

        /* renamed from: g */
        public boolean f7663g = false;

        /* renamed from: i */
        public boolean f7665i = false;

        /* renamed from: k */
        public boolean f7667k = false;

        /* renamed from: m */
        public boolean f7669m = false;

        /* renamed from: o */
        public boolean f7671o = false;

        /* renamed from: q */
        public boolean f7673q = false;

        /* renamed from: s */
        public boolean f7675s = false;

        /* renamed from: u */
        public boolean f7677u = true;

        /* renamed from: v */
        public C2111o f7678v = new C2111o(0);

        /* renamed from: w */
        public C2111o f7679w = new C2111o(-100000);

        /* renamed from: androidx.gridlayout.widget.GridLayout$k$a */
        public class a {

            /* renamed from: a */
            public C2106j[] f7681a;

            /* renamed from: b */
            public int f7682b;

            /* renamed from: c */
            public C2106j[][] f7683c;

            /* renamed from: d */
            public int[] f7684d;

            /* renamed from: e */
            public final /* synthetic */ C2106j[] f7685e;

            public a(C2106j[] c2106jArr) {
                this.f7685e = c2106jArr;
                this.f7681a = new C2106j[c2106jArr.length];
                this.f7682b = r0.length - 1;
                this.f7683c = C2107k.this.m10229z(c2106jArr);
                this.f7684d = new int[C2107k.this.m10219p() + 1];
            }

            /* renamed from: a */
            public C2106j[] m10230a() {
                int length = this.f7683c.length;
                for (int i11 = 0; i11 < length; i11++) {
                    m10231b(i11);
                }
                return this.f7681a;
            }

            /* renamed from: b */
            public void m10231b(int i11) {
                int[] iArr = this.f7684d;
                if (iArr[i11] != 0) {
                    return;
                }
                iArr[i11] = 1;
                for (C2106j c2106j : this.f7683c[i11]) {
                    m10231b(c2106j.f7654a.f7691b);
                    C2106j[] c2106jArr = this.f7681a;
                    int i12 = this.f7682b;
                    this.f7682b = i12 - 1;
                    c2106jArr[i12] = c2106j;
                }
                this.f7684d[i11] = 2;
            }
        }

        public C2107k(boolean z11) {
            this.f7657a = z11;
        }

        /* renamed from: A */
        public final boolean m10184A() {
            if (!this.f7675s) {
                this.f7674r = m10210g();
                this.f7675s = true;
            }
            return this.f7674r;
        }

        /* renamed from: B */
        public final void m10185B(List list, C2109m c2109m, C2111o c2111o) {
            m10186C(list, c2109m, c2111o, true);
        }

        /* renamed from: C */
        public final void m10186C(List list, C2109m c2109m, C2111o c2111o, boolean z11) {
            if (c2109m.m10234b() == 0) {
                return;
            }
            if (z11) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    if (((C2106j) it.next()).f7654a.equals(c2109m)) {
                        return;
                    }
                }
            }
            list.add(new C2106j(c2109m, c2111o));
        }

        /* renamed from: D */
        public final void m10187D(int[] iArr) {
            Arrays.fill(iArr, 0);
        }

        /* renamed from: E */
        public void m10188E() {
            this.f7659c = Integer.MIN_VALUE;
            this.f7660d = null;
            this.f7662f = null;
            this.f7664h = null;
            this.f7666j = null;
            this.f7668l = null;
            this.f7670n = null;
            this.f7672p = null;
            this.f7676t = null;
            this.f7675s = false;
            m10189F();
        }

        /* renamed from: F */
        public void m10189F() {
            this.f7661e = false;
            this.f7663g = false;
            this.f7665i = false;
            this.f7667k = false;
            this.f7669m = false;
            this.f7671o = false;
            this.f7673q = false;
        }

        /* renamed from: G */
        public void m10190G(int i11) {
            m10195L(i11, i11);
            m10224u();
        }

        /* renamed from: H */
        public final void m10191H(String str, C2106j[] c2106jArr, boolean[] zArr) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (int i11 = 0; i11 < c2106jArr.length; i11++) {
                C2106j c2106j = c2106jArr[i11];
                if (zArr[i11]) {
                    arrayList.add(c2106j);
                }
                if (!c2106j.f7656c) {
                    arrayList2.add(c2106j);
                }
            }
            GridLayout.this.f7649h.println(str + " constraints: " + m10205b(arrayList) + " are inconsistent; permanently removing: " + m10205b(arrayList2) + ". ");
        }

        /* renamed from: I */
        public final boolean m10192I(int[] iArr, C2106j c2106j) {
            if (!c2106j.f7656c) {
                return false;
            }
            C2109m c2109m = c2106j.f7654a;
            int i11 = c2109m.f7690a;
            int i12 = c2109m.f7691b;
            int i13 = iArr[i11] + c2106j.f7655b.f7708a;
            if (i13 <= iArr[i12]) {
                return false;
            }
            iArr[i12] = i13;
            return true;
        }

        /* renamed from: J */
        public void m10193J(int i11) {
            if (i11 != Integer.MIN_VALUE && i11 < m10225v()) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(this.f7657a ? "column" : "row");
                sb2.append("Count must be greater than or equal to the maximum of all grid indices ");
                sb2.append("(and spans) defined in the LayoutParams of each child");
                GridLayout.m10152w(sb2.toString());
            }
            this.f7658b = i11;
        }

        /* renamed from: K */
        public void m10194K(boolean z11) {
            this.f7677u = z11;
            m10188E();
        }

        /* renamed from: L */
        public final void m10195L(int i11, int i12) {
            this.f7678v.f7708a = i11;
            this.f7679w.f7708a = -i12;
            this.f7673q = false;
        }

        /* renamed from: M */
        public final void m10196M(int i11, float f11) {
            Arrays.fill(this.f7676t, 0);
            int childCount = GridLayout.this.getChildCount();
            for (int i12 = 0; i12 < childCount; i12++) {
                View childAt = GridLayout.this.getChildAt(i12);
                if (childAt.getVisibility() != 8) {
                    C2110n c2110nM10165q = GridLayout.this.m10165q(childAt);
                    float f12 = (this.f7657a ? c2110nM10165q.f7707b : c2110nM10165q.f7706a).f7716d;
                    if (f12 != 0.0f) {
                        int iRound = Math.round((i11 * f12) / f11);
                        this.f7676t[i12] = iRound;
                        i11 -= iRound;
                        f11 -= f12;
                    }
                }
            }
        }

        /* renamed from: N */
        public final int m10197N(int[] iArr) {
            return iArr[m10219p()];
        }

        /* renamed from: O */
        public final boolean m10198O(int[] iArr) {
            return m10199P(m10217n(), iArr);
        }

        /* renamed from: P */
        public final boolean m10199P(C2106j[] c2106jArr, int[] iArr) {
            return m10200Q(c2106jArr, iArr, true);
        }

        /* renamed from: Q */
        public final boolean m10200Q(C2106j[] c2106jArr, int[] iArr, boolean z11) {
            String str = this.f7657a ? "horizontal" : "vertical";
            int iM10219p = m10219p() + 1;
            boolean[] zArr = null;
            for (int i11 = 0; i11 < c2106jArr.length; i11++) {
                m10187D(iArr);
                for (int i12 = 0; i12 < iM10219p; i12++) {
                    boolean zM10192I = false;
                    for (C2106j c2106j : c2106jArr) {
                        zM10192I |= m10192I(iArr, c2106j);
                    }
                    if (!zM10192I) {
                        if (zArr != null) {
                            m10191H(str, c2106jArr, zArr);
                        }
                        return true;
                    }
                }
                if (!z11) {
                    return false;
                }
                boolean[] zArr2 = new boolean[c2106jArr.length];
                for (int i13 = 0; i13 < iM10219p; i13++) {
                    int length = c2106jArr.length;
                    for (int i14 = 0; i14 < length; i14++) {
                        zArr2[i14] = zArr2[i14] | m10192I(iArr, c2106jArr[i14]);
                    }
                }
                if (i11 == 0) {
                    zArr = zArr2;
                }
                int i15 = 0;
                while (true) {
                    if (i15 >= c2106jArr.length) {
                        break;
                    }
                    if (zArr2[i15]) {
                        C2106j c2106j2 = c2106jArr[i15];
                        C2109m c2109m = c2106j2.f7654a;
                        if (c2109m.f7690a >= c2109m.f7691b) {
                            c2106j2.f7656c = false;
                            break;
                        }
                    }
                    i15++;
                }
            }
            return true;
        }

        /* renamed from: R */
        public final void m10201R(int[] iArr) {
            Arrays.fill(m10220q(), 0);
            m10198O(iArr);
            boolean z11 = true;
            int childCount = (this.f7678v.f7708a * GridLayout.this.getChildCount()) + 1;
            if (childCount < 2) {
                return;
            }
            float fM10207d = m10207d();
            int i11 = -1;
            int i12 = 0;
            while (i12 < childCount) {
                int i13 = (int) ((i12 + childCount) / 2);
                m10189F();
                m10196M(i13, fM10207d);
                boolean zM10200Q = m10200Q(m10217n(), iArr, false);
                if (zM10200Q) {
                    i12 = i13 + 1;
                    i11 = i13;
                } else {
                    childCount = i13;
                }
                z11 = zM10200Q;
            }
            if (i11 <= 0 || z11) {
                return;
            }
            m10189F();
            m10196M(i11, fM10207d);
            m10198O(iArr);
        }

        /* renamed from: S */
        public final C2106j[] m10202S(List list) {
            return m10203T((C2106j[]) list.toArray(new C2106j[list.size()]));
        }

        /* renamed from: T */
        public final C2106j[] m10203T(C2106j[] c2106jArr) {
            return new a(c2106jArr).m10230a();
        }

        /* renamed from: a */
        public final void m10204a(List list, C2112p c2112p) {
            int i11 = 0;
            while (true) {
                Object[] objArr = c2112p.f7710b;
                if (i11 >= ((C2109m[]) objArr).length) {
                    return;
                }
                m10186C(list, ((C2109m[]) objArr)[i11], ((C2111o[]) c2112p.f7711c)[i11], false);
                i11++;
            }
        }

        /* renamed from: b */
        public final String m10205b(List list) {
            StringBuilder sb2;
            String str = this.f7657a ? "x" : "y";
            StringBuilder sb3 = new StringBuilder();
            Iterator it = list.iterator();
            boolean z11 = true;
            while (it.hasNext()) {
                C2106j c2106j = (C2106j) it.next();
                if (z11) {
                    z11 = false;
                } else {
                    sb3.append(AVFSCacheConstants.COMMA_SEP);
                }
                C2109m c2109m = c2106j.f7654a;
                int i11 = c2109m.f7690a;
                int i12 = c2109m.f7691b;
                int i13 = c2106j.f7655b.f7708a;
                if (i11 < i12) {
                    sb2 = new StringBuilder();
                    sb2.append(str);
                    sb2.append(i12);
                    sb2.append("-");
                    sb2.append(str);
                    sb2.append(i11);
                    sb2.append(">=");
                } else {
                    sb2 = new StringBuilder();
                    sb2.append(str);
                    sb2.append(i11);
                    sb2.append("-");
                    sb2.append(str);
                    sb2.append(i12);
                    sb2.append("<=");
                    i13 = -i13;
                }
                sb2.append(i13);
                sb3.append(sb2.toString());
            }
            return sb3.toString();
        }

        /* renamed from: c */
        public final int m10206c() {
            int childCount = GridLayout.this.getChildCount();
            int iMax = -1;
            for (int i11 = 0; i11 < childCount; i11++) {
                C2110n c2110nM10165q = GridLayout.this.m10165q(GridLayout.this.getChildAt(i11));
                C2109m c2109m = (this.f7657a ? c2110nM10165q.f7707b : c2110nM10165q.f7706a).f7714b;
                iMax = Math.max(Math.max(Math.max(iMax, c2109m.f7690a), c2109m.f7691b), c2109m.m10234b());
            }
            if (iMax == -1) {
                return Integer.MIN_VALUE;
            }
            return iMax;
        }

        /* renamed from: d */
        public final float m10207d() {
            int childCount = GridLayout.this.getChildCount();
            float f11 = 0.0f;
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = GridLayout.this.getChildAt(i11);
                if (childAt.getVisibility() != 8) {
                    C2110n c2110nM10165q = GridLayout.this.m10165q(childAt);
                    f11 += (this.f7657a ? c2110nM10165q.f7707b : c2110nM10165q.f7706a).f7716d;
                }
            }
            return f11;
        }

        /* renamed from: e */
        public final void m10208e() {
            m10221r();
            m10218o();
        }

        /* renamed from: f */
        public final void m10209f() {
            for (C2108l c2108l : (C2108l[]) this.f7660d.f7711c) {
                c2108l.mo10181d();
            }
            int childCount = GridLayout.this.getChildCount();
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = GridLayout.this.getChildAt(i11);
                C2110n c2110nM10165q = GridLayout.this.m10165q(childAt);
                boolean z11 = this.f7657a;
                C2113q c2113q = z11 ? c2110nM10165q.f7707b : c2110nM10165q.f7706a;
                ((C2108l) this.f7660d.m10242c(i11)).m10232c(GridLayout.this, childAt, c2113q, this, GridLayout.this.m10169u(childAt, z11) + (c2113q.f7716d == 0.0f ? 0 : m10220q()[i11]));
            }
        }

        /* renamed from: g */
        public final boolean m10210g() {
            int childCount = GridLayout.this.getChildCount();
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = GridLayout.this.getChildAt(i11);
                if (childAt.getVisibility() != 8) {
                    C2110n c2110nM10165q = GridLayout.this.m10165q(childAt);
                    if ((this.f7657a ? c2110nM10165q.f7707b : c2110nM10165q.f7706a).f7716d != 0.0f) {
                        return true;
                    }
                }
            }
            return false;
        }

        /* renamed from: h */
        public final void m10211h(C2112p c2112p, boolean z11) {
            for (C2111o c2111o : (C2111o[]) c2112p.f7711c) {
                c2111o.m10239a();
            }
            C2108l[] c2108lArr = (C2108l[]) m10222s().f7711c;
            for (int i11 = 0; i11 < c2108lArr.length; i11++) {
                int iMo10182e = c2108lArr[i11].mo10182e(z11);
                C2111o c2111o2 = (C2111o) c2112p.m10242c(i11);
                int i12 = c2111o2.f7708a;
                if (!z11) {
                    iMo10182e = -iMo10182e;
                }
                c2111o2.f7708a = Math.max(i12, iMo10182e);
            }
        }

        /* renamed from: i */
        public final void m10212i(int[] iArr) {
            if (m10184A()) {
                m10201R(iArr);
            } else {
                m10198O(iArr);
            }
            if (this.f7677u) {
                return;
            }
            int i11 = iArr[0];
            int length = iArr.length;
            for (int i12 = 0; i12 < length; i12++) {
                iArr[i12] = iArr[i12] - i11;
            }
        }

        /* renamed from: j */
        public final void m10213j(boolean z11) {
            int[] iArr = z11 ? this.f7666j : this.f7668l;
            int childCount = GridLayout.this.getChildCount();
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = GridLayout.this.getChildAt(i11);
                if (childAt.getVisibility() != 8) {
                    C2110n c2110nM10165q = GridLayout.this.m10165q(childAt);
                    boolean z12 = this.f7657a;
                    C2109m c2109m = (z12 ? c2110nM10165q.f7707b : c2110nM10165q.f7706a).f7714b;
                    int i12 = z11 ? c2109m.f7690a : c2109m.f7691b;
                    iArr[i12] = Math.max(iArr[i12], GridLayout.this.m10167s(childAt, z12, z11));
                }
            }
        }

        /* renamed from: k */
        public final C2106j[] m10214k() {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            m10204a(arrayList, m10221r());
            m10204a(arrayList2, m10218o());
            if (this.f7677u) {
                int i11 = 0;
                while (i11 < m10219p()) {
                    int i12 = i11 + 1;
                    m10185B(arrayList, new C2109m(i11, i12), new C2111o(0));
                    i11 = i12;
                }
            }
            int iM10219p = m10219p();
            m10186C(arrayList, new C2109m(0, iM10219p), this.f7678v, false);
            m10186C(arrayList2, new C2109m(iM10219p, 0), this.f7679w, false);
            return (C2106j[]) GridLayout.m10146b(m10202S(arrayList), m10202S(arrayList2));
        }

        /* renamed from: l */
        public final C2112p m10215l() {
            Assoc assocM10174of = Assoc.m10174of(C2113q.class, C2108l.class);
            int childCount = GridLayout.this.getChildCount();
            for (int i11 = 0; i11 < childCount; i11++) {
                C2110n c2110nM10165q = GridLayout.this.m10165q(GridLayout.this.getChildAt(i11));
                boolean z11 = this.f7657a;
                C2113q c2113q = z11 ? c2110nM10165q.f7707b : c2110nM10165q.f7706a;
                assocM10174of.put(c2113q, c2113q.m10244b(z11).mo10178b());
            }
            return assocM10174of.pack();
        }

        /* renamed from: m */
        public final C2112p m10216m(boolean z11) {
            Assoc assocM10174of = Assoc.m10174of(C2109m.class, C2111o.class);
            C2113q[] c2113qArr = (C2113q[]) m10222s().f7710b;
            int length = c2113qArr.length;
            for (int i11 = 0; i11 < length; i11++) {
                assocM10174of.put(z11 ? c2113qArr[i11].f7714b : c2113qArr[i11].f7714b.m10233a(), new C2111o());
            }
            return assocM10174of.pack();
        }

        /* renamed from: n */
        public C2106j[] m10217n() {
            if (this.f7670n == null) {
                this.f7670n = m10214k();
            }
            if (!this.f7671o) {
                m10208e();
                this.f7671o = true;
            }
            return this.f7670n;
        }

        /* renamed from: o */
        public final C2112p m10218o() {
            if (this.f7664h == null) {
                this.f7664h = m10216m(false);
            }
            if (!this.f7665i) {
                m10211h(this.f7664h, false);
                this.f7665i = true;
            }
            return this.f7664h;
        }

        /* renamed from: p */
        public int m10219p() {
            return Math.max(this.f7658b, m10225v());
        }

        /* renamed from: q */
        public int[] m10220q() {
            if (this.f7676t == null) {
                this.f7676t = new int[GridLayout.this.getChildCount()];
            }
            return this.f7676t;
        }

        /* renamed from: r */
        public final C2112p m10221r() {
            if (this.f7662f == null) {
                this.f7662f = m10216m(true);
            }
            if (!this.f7663g) {
                m10211h(this.f7662f, true);
                this.f7663g = true;
            }
            return this.f7662f;
        }

        /* renamed from: s */
        public C2112p m10222s() {
            if (this.f7660d == null) {
                this.f7660d = m10215l();
            }
            if (!this.f7661e) {
                m10209f();
                this.f7661e = true;
            }
            return this.f7660d;
        }

        /* renamed from: t */
        public int[] m10223t() {
            if (this.f7666j == null) {
                this.f7666j = new int[m10219p() + 1];
            }
            if (!this.f7667k) {
                m10213j(true);
                this.f7667k = true;
            }
            return this.f7666j;
        }

        /* renamed from: u */
        public int[] m10224u() {
            if (this.f7672p == null) {
                this.f7672p = new int[m10219p() + 1];
            }
            if (!this.f7673q) {
                m10212i(this.f7672p);
                this.f7673q = true;
            }
            return this.f7672p;
        }

        /* renamed from: v */
        public final int m10225v() {
            if (this.f7659c == Integer.MIN_VALUE) {
                this.f7659c = Math.max(0, m10206c());
            }
            return this.f7659c;
        }

        /* renamed from: w */
        public int m10226w(int i11) {
            int mode = View.MeasureSpec.getMode(i11);
            int size = View.MeasureSpec.getSize(i11);
            if (mode == Integer.MIN_VALUE) {
                return m10227x(0, size);
            }
            if (mode == 0) {
                return m10227x(0, SnsAuthErrorInfo.Huawei.GET_AUTH_FAILED);
            }
            if (mode != 1073741824) {
                return 0;
            }
            return m10227x(size, size);
        }

        /* renamed from: x */
        public final int m10227x(int i11, int i12) {
            m10195L(i11, i12);
            return m10197N(m10224u());
        }

        /* renamed from: y */
        public int[] m10228y() {
            if (this.f7668l == null) {
                this.f7668l = new int[m10219p() + 1];
            }
            if (!this.f7669m) {
                m10213j(false);
                this.f7669m = true;
            }
            return this.f7668l;
        }

        /* renamed from: z */
        public C2106j[][] m10229z(C2106j[] c2106jArr) {
            int iM10219p = m10219p() + 1;
            C2106j[][] c2106jArr2 = new C2106j[iM10219p][];
            int[] iArr = new int[iM10219p];
            for (C2106j c2106j : c2106jArr) {
                int i11 = c2106j.f7654a.f7690a;
                iArr[i11] = iArr[i11] + 1;
            }
            for (int i12 = 0; i12 < iM10219p; i12++) {
                c2106jArr2[i12] = new C2106j[iArr[i12]];
            }
            Arrays.fill(iArr, 0);
            for (C2106j c2106j2 : c2106jArr) {
                int i13 = c2106j2.f7654a.f7690a;
                C2106j[] c2106jArr3 = c2106jArr2[i13];
                int i14 = iArr[i13];
                iArr[i13] = i14 + 1;
                c2106jArr3[i14] = c2106j2;
            }
            return c2106jArr2;
        }
    }

    /* renamed from: androidx.gridlayout.widget.GridLayout$l */
    public static class C2108l {

        /* renamed from: a */
        public int f7687a;

        /* renamed from: b */
        public int f7688b;

        /* renamed from: c */
        public int f7689c;

        public C2108l() {
            mo10181d();
        }

        /* renamed from: a */
        public int mo10179a(GridLayout gridLayout, View view, AbstractC2105i abstractC2105i, int i11, boolean z11) {
            return this.f7687a - abstractC2105i.mo10175a(view, i11, AbstractC1677f0.m7586a(gridLayout));
        }

        /* renamed from: b */
        public void mo10180b(int i11, int i12) {
            this.f7687a = Math.max(this.f7687a, i11);
            this.f7688b = Math.max(this.f7688b, i12);
        }

        /* renamed from: c */
        public final void m10232c(GridLayout gridLayout, View view, C2113q c2113q, C2107k c2107k, int i11) {
            this.f7689c &= c2113q.m10245c();
            int iMo10175a = c2113q.m10244b(c2107k.f7657a).mo10175a(view, i11, AbstractC1677f0.m7586a(gridLayout));
            mo10180b(iMo10175a, i11 - iMo10175a);
        }

        /* renamed from: d */
        public void mo10181d() {
            this.f7687a = Integer.MIN_VALUE;
            this.f7688b = Integer.MIN_VALUE;
            this.f7689c = 2;
        }

        /* renamed from: e */
        public int mo10182e(boolean z11) {
            return (z11 || !GridLayout.m10147c(this.f7689c)) ? this.f7687a + this.f7688b : SnsAuthErrorInfo.Huawei.GET_AUTH_FAILED;
        }

        public String toString() {
            return "Bounds{before=" + this.f7687a + ", after=" + this.f7688b + '}';
        }
    }

    /* renamed from: androidx.gridlayout.widget.GridLayout$m */
    public static final class C2109m {

        /* renamed from: a */
        public final int f7690a;

        /* renamed from: b */
        public final int f7691b;

        public C2109m(int i11, int i12) {
            this.f7690a = i11;
            this.f7691b = i12;
        }

        /* renamed from: a */
        public C2109m m10233a() {
            return new C2109m(this.f7691b, this.f7690a);
        }

        /* renamed from: b */
        public int m10234b() {
            return this.f7691b - this.f7690a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || C2109m.class != obj.getClass()) {
                return false;
            }
            C2109m c2109m = (C2109m) obj;
            return this.f7691b == c2109m.f7691b && this.f7690a == c2109m.f7690a;
        }

        public int hashCode() {
            return (this.f7690a * 31) + this.f7691b;
        }

        public String toString() {
            return "[" + this.f7690a + AVFSCacheConstants.COMMA_SEP + this.f7691b + "]";
        }
    }

    /* renamed from: androidx.gridlayout.widget.GridLayout$p */
    public static final class C2112p {

        /* renamed from: a */
        public final int[] f7709a;

        /* renamed from: b */
        public final Object[] f7710b;

        /* renamed from: c */
        public final Object[] f7711c;

        public C2112p(Object[] objArr, Object[] objArr2) {
            int[] iArrM10241b = m10241b(objArr);
            this.f7709a = iArrM10241b;
            this.f7710b = m10240a(objArr, iArrM10241b);
            this.f7711c = m10240a(objArr2, iArrM10241b);
        }

        /* renamed from: a */
        public static Object[] m10240a(Object[] objArr, int[] iArr) {
            int length = objArr.length;
            Object[] objArr2 = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), GridLayout.m10138A(iArr, -1) + 1);
            for (int i11 = 0; i11 < length; i11++) {
                objArr2[iArr[i11]] = objArr[i11];
            }
            return objArr2;
        }

        /* renamed from: b */
        public static int[] m10241b(Object[] objArr) {
            int length = objArr.length;
            int[] iArr = new int[length];
            HashMap map = new HashMap();
            for (int i11 = 0; i11 < length; i11++) {
                Object obj = objArr[i11];
                Integer numValueOf = (Integer) map.get(obj);
                if (numValueOf == null) {
                    numValueOf = Integer.valueOf(map.size());
                    map.put(obj, numValueOf);
                }
                iArr[i11] = numValueOf.intValue();
            }
            return iArr;
        }

        /* renamed from: c */
        public Object m10242c(int i11) {
            return this.f7711c[this.f7709a[i11]];
        }
    }

    static {
        C2099c c2099c = new C2099c();
        f7634s = c2099c;
        C2100d c2100d = new C2100d();
        f7635t = c2100d;
        f7636u = c2099c;
        f7637v = c2100d;
        f7638w = c2099c;
        f7639x = c2100d;
        f7640y = m10149h(c2099c, c2100d);
        f7641z = m10149h(c2100d, c2099c);
        f7621A = new C2102f();
        f7622B = new C2103g();
        f7623C = new C2104h();
    }

    public GridLayout(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f7642a = new C2107k(true);
        this.f7643b = new C2107k(false);
        this.f7644c = 0;
        this.f7645d = false;
        this.f7646e = 1;
        this.f7648g = 0;
        this.f7649h = f7624i;
        this.f7647f = context.getResources().getDimensionPixelOffset(AbstractC19027a.f55435a);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC19028b.f55445h);
        try {
            setRowCount(typedArrayObtainStyledAttributes.getInt(f7627l, Integer.MIN_VALUE));
            setColumnCount(typedArrayObtainStyledAttributes.getInt(f7628m, Integer.MIN_VALUE));
            setOrientation(typedArrayObtainStyledAttributes.getInt(f7626k, 0));
            setUseDefaultMargins(typedArrayObtainStyledAttributes.getBoolean(f7629n, false));
            setAlignmentMode(typedArrayObtainStyledAttributes.getInt(f7630o, 1));
            setRowOrderPreserved(typedArrayObtainStyledAttributes.getBoolean(f7631p, true));
            setColumnOrderPreserved(typedArrayObtainStyledAttributes.getBoolean(f7632q, true));
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* renamed from: A */
    public static int m10138A(int[] iArr, int i11) {
        for (int i12 : iArr) {
            i11 = Math.max(i11, i12);
        }
        return i11;
    }

    /* renamed from: D */
    public static void m10139D(int[] iArr, int i11, int i12, int i13) {
        int length = iArr.length;
        Arrays.fill(iArr, Math.min(i11, length), Math.min(i12, length), i13);
    }

    /* renamed from: E */
    public static void m10140E(C2110n c2110n, int i11, int i12, int i13, int i14) {
        c2110n.m10238d(new C2109m(i11, i12 + i11));
        c2110n.m10237c(new C2109m(i13, i14 + i13));
    }

    /* renamed from: F */
    public static C2113q m10141F(int i11) {
        return m10142G(i11, 1);
    }

    /* renamed from: G */
    public static C2113q m10142G(int i11, int i12) {
        return m10143H(i11, i12, f7633r);
    }

    /* renamed from: H */
    public static C2113q m10143H(int i11, int i12, AbstractC2105i abstractC2105i) {
        return m10144I(i11, i12, abstractC2105i, 0.0f);
    }

    /* renamed from: I */
    public static C2113q m10144I(int i11, int i12, AbstractC2105i abstractC2105i, float f11) {
        return new C2113q(i11 != Integer.MIN_VALUE, i11, i12, abstractC2105i, f11);
    }

    /* renamed from: a */
    public static int m10145a(int i11, int i12) {
        return View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i12 + i11), View.MeasureSpec.getMode(i11));
    }

    /* renamed from: b */
    public static Object[] m10146b(Object[] objArr, Object[] objArr2) {
        Object[] objArr3 = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), objArr.length + objArr2.length);
        System.arraycopy(objArr, 0, objArr3, 0, objArr.length);
        System.arraycopy(objArr2, 0, objArr3, objArr.length, objArr2.length);
        return objArr3;
    }

    /* renamed from: c */
    public static boolean m10147c(int i11) {
        return (i11 & 2) != 0;
    }

    /* renamed from: e */
    public static int m10148e(C2109m c2109m, boolean z11, int i11) {
        int iM10234b = c2109m.m10234b();
        if (i11 == 0) {
            return iM10234b;
        }
        return Math.min(iM10234b, i11 - (z11 ? Math.min(c2109m.f7690a, i11) : 0));
    }

    /* renamed from: h */
    public static AbstractC2105i m10149h(AbstractC2105i abstractC2105i, AbstractC2105i abstractC2105i2) {
        return new C2101e(abstractC2105i, abstractC2105i2);
    }

    /* renamed from: i */
    public static boolean m10150i(int[] iArr, int i11, int i12, int i13) {
        if (i13 > iArr.length) {
            return false;
        }
        while (i12 < i13) {
            if (iArr[i12] > i11) {
                return false;
            }
            i12++;
        }
        return true;
    }

    /* renamed from: m */
    public static AbstractC2105i m10151m(int i11, boolean z11) {
        int i12 = (i11 & (z11 ? 7 : SecExceptionCode.SEC_ERROR_INIT_LOAD_INTERFACE_NOT_EXISTED)) >> (z11 ? 0 : 4);
        return i12 != 1 ? i12 != 3 ? i12 != 5 ? i12 != 7 ? i12 != 8388611 ? i12 != 8388613 ? f7633r : f7639x : f7638w : f7623C : z11 ? f7641z : f7637v : z11 ? f7640y : f7636u : f7621A;
    }

    /* renamed from: w */
    public static void m10152w(String str) {
        throw new IllegalArgumentException(str + ". ");
    }

    /* renamed from: B */
    public final void m10153B(View view, int i11, int i12, int i13, int i14) {
        view.measure(ViewGroup.getChildMeasureSpec(i11, m10170v(view, true), i13), ViewGroup.getChildMeasureSpec(i12, m10170v(view, false), i14));
    }

    /* renamed from: C */
    public final void m10154C(int i11, int i12, boolean z11) {
        int i13;
        int i14;
        int childCount = getChildCount();
        int i15 = 0;
        while (i15 < childCount) {
            View childAt = getChildAt(i15);
            if (childAt.getVisibility() == 8) {
                i13 = i11;
                i14 = i12;
            } else {
                C2110n c2110nM10165q = m10165q(childAt);
                if (z11) {
                    i13 = i11;
                    i14 = i12;
                    m10153B(childAt, i13, i14, ((ViewGroup.MarginLayoutParams) c2110nM10165q).width, ((ViewGroup.MarginLayoutParams) c2110nM10165q).height);
                } else {
                    i13 = i11;
                    i14 = i12;
                    boolean z12 = this.f7644c == 0;
                    C2113q c2113q = z12 ? c2110nM10165q.f7707b : c2110nM10165q.f7706a;
                    if (c2113q.m10244b(z12) == f7623C) {
                        C2109m c2109m = c2113q.f7714b;
                        int[] iArrM10224u = (z12 ? this.f7642a : this.f7643b).m10224u();
                        int iM10170v = (iArrM10224u[c2109m.f7691b] - iArrM10224u[c2109m.f7690a]) - m10170v(childAt, z12);
                        if (z12) {
                            m10153B(childAt, i13, i14, iM10170v, ((ViewGroup.MarginLayoutParams) c2110nM10165q).height);
                        } else {
                            m10153B(childAt, i13, i14, ((ViewGroup.MarginLayoutParams) c2110nM10165q).width, iM10170v);
                        }
                    }
                }
            }
            i15++;
            i11 = i13;
            i12 = i14;
        }
    }

    /* renamed from: J */
    public final void m10155J() {
        boolean z11 = this.f7644c == 0;
        int i11 = (z11 ? this.f7642a : this.f7643b).f7658b;
        if (i11 == Integer.MIN_VALUE) {
            i11 = 0;
        }
        int[] iArr = new int[i11];
        int childCount = getChildCount();
        int i12 = 0;
        int i13 = 0;
        for (int i14 = 0; i14 < childCount; i14++) {
            C2110n c2110n = (C2110n) getChildAt(i14).getLayoutParams();
            C2113q c2113q = z11 ? c2110n.f7706a : c2110n.f7707b;
            C2109m c2109m = c2113q.f7714b;
            boolean z12 = c2113q.f7713a;
            int iM10234b = c2109m.m10234b();
            if (z12) {
                i12 = c2109m.f7690a;
            }
            C2113q c2113q2 = z11 ? c2110n.f7707b : c2110n.f7706a;
            C2109m c2109m2 = c2113q2.f7714b;
            boolean z13 = c2113q2.f7713a;
            int iM10148e = m10148e(c2109m2, z13, i11);
            if (z13) {
                i13 = c2109m2.f7690a;
            }
            if (i11 != 0) {
                if (!z12 || !z13) {
                    while (true) {
                        int i15 = i13 + iM10148e;
                        if (m10150i(iArr, i12, i13, i15)) {
                            break;
                        }
                        if (z13) {
                            i12++;
                        } else if (i15 <= i11) {
                            i13++;
                        } else {
                            i12++;
                            i13 = 0;
                        }
                    }
                }
                m10139D(iArr, i13, i13 + iM10148e, i12 + iM10234b);
            }
            if (z11) {
                m10140E(c2110n, i12, iM10234b, i13, iM10148e);
            } else {
                m10140E(c2110n, i13, iM10148e, i12, iM10234b);
            }
            i13 += iM10148e;
        }
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (!(layoutParams instanceof C2110n)) {
            return false;
        }
        C2110n c2110n = (C2110n) layoutParams;
        m10156d(c2110n, true);
        m10156d(c2110n, false);
        return true;
    }

    /* renamed from: d */
    public final void m10156d(C2110n c2110n, boolean z11) {
        String str = z11 ? "column" : "row";
        C2109m c2109m = (z11 ? c2110n.f7707b : c2110n.f7706a).f7714b;
        int i11 = c2109m.f7690a;
        if (i11 != Integer.MIN_VALUE && i11 < 0) {
            m10152w(str + " indices must be positive");
        }
        int i12 = (z11 ? this.f7642a : this.f7643b).f7658b;
        if (i12 != Integer.MIN_VALUE) {
            if (c2109m.f7691b > i12) {
                m10152w(str + " indices (start + span) mustn't exceed the " + str + " count");
            }
            if (c2109m.m10234b() > i12) {
                m10152w(str + " span mustn't exceed the " + str + " count");
            }
        }
    }

    /* renamed from: f */
    public final int m10157f() {
        int childCount = getChildCount();
        int iHashCode = 1;
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            if (childAt.getVisibility() != 8) {
                iHashCode = (iHashCode * 31) + ((C2110n) childAt.getLayoutParams()).hashCode();
            }
        }
        return iHashCode;
    }

    /* renamed from: g */
    public final void m10158g() {
        int i11 = this.f7648g;
        if (i11 == 0) {
            m10155J();
            this.f7648g = m10157f();
        } else if (i11 != m10157f()) {
            this.f7649h.println("The fields of some layout parameters were modified in between layout operations. Check the javadoc for GridLayout.LayoutParams#rowSpec.");
            m10171x();
            m10158g();
        }
    }

    public int getAlignmentMode() {
        return this.f7646e;
    }

    public int getColumnCount() {
        return this.f7642a.m10219p();
    }

    public int getOrientation() {
        return this.f7644c;
    }

    public Printer getPrinter() {
        return this.f7649h;
    }

    public int getRowCount() {
        return this.f7643b.m10219p();
    }

    public boolean getUseDefaultMargins() {
        return this.f7645d;
    }

    @Override // android.view.ViewGroup
    /* renamed from: j, reason: merged with bridge method [inline-methods] */
    public C2110n generateDefaultLayoutParams() {
        return new C2110n();
    }

    @Override // android.view.ViewGroup
    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public C2110n generateLayoutParams(AttributeSet attributeSet) {
        return new C2110n(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup
    /* renamed from: l, reason: merged with bridge method [inline-methods] */
    public C2110n generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C2110n ? new C2110n((C2110n) layoutParams) : layoutParams instanceof ViewGroup.MarginLayoutParams ? new C2110n((ViewGroup.MarginLayoutParams) layoutParams) : new C2110n(layoutParams);
    }

    /* renamed from: n */
    public final int m10162n(View view, C2110n c2110n, boolean z11, boolean z12) {
        boolean z13 = false;
        if (!this.f7645d) {
            return 0;
        }
        C2113q c2113q = z11 ? c2110n.f7707b : c2110n.f7706a;
        C2107k c2107k = z11 ? this.f7642a : this.f7643b;
        C2109m c2109m = c2113q.f7714b;
        if (!((z11 && m10173z()) ? !z12 : z12) ? c2109m.f7691b == c2107k.m10219p() : c2109m.f7690a == 0) {
            z13 = true;
        }
        return m10164p(view, z13, z11, z12);
    }

    /* renamed from: o */
    public final int m10163o(View view, boolean z11, boolean z12) {
        if (view.getClass() == Space.class || view.getClass() == android.widget.Space.class) {
            return 0;
        }
        return this.f7647f / 2;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        int i15;
        int i16;
        int i17;
        GridLayout gridLayout = this;
        gridLayout.m10158g();
        int i18 = i13 - i11;
        int paddingLeft = gridLayout.getPaddingLeft();
        int paddingTop = gridLayout.getPaddingTop();
        int paddingRight = gridLayout.getPaddingRight();
        int paddingBottom = gridLayout.getPaddingBottom();
        gridLayout.f7642a.m10190G((i18 - paddingLeft) - paddingRight);
        gridLayout.f7643b.m10190G(((i14 - i12) - paddingTop) - paddingBottom);
        int[] iArrM10224u = gridLayout.f7642a.m10224u();
        int[] iArrM10224u2 = gridLayout.f7643b.m10224u();
        int childCount = gridLayout.getChildCount();
        int i19 = 0;
        while (i19 < childCount) {
            View childAt = gridLayout.getChildAt(i19);
            if (childAt.getVisibility() == 8) {
                i15 = i18;
                i16 = paddingLeft;
                i17 = paddingTop;
            } else {
                C2110n c2110nM10165q = gridLayout.m10165q(childAt);
                C2113q c2113q = c2110nM10165q.f7707b;
                C2113q c2113q2 = c2110nM10165q.f7706a;
                C2109m c2109m = c2113q.f7714b;
                C2109m c2109m2 = c2113q2.f7714b;
                int i21 = iArrM10224u[c2109m.f7690a];
                int i22 = iArrM10224u2[c2109m2.f7690a];
                int i23 = iArrM10224u[c2109m.f7691b] - i21;
                int i24 = iArrM10224u2[c2109m2.f7691b] - i22;
                int iM10168t = gridLayout.m10168t(childAt, true);
                i15 = i18;
                int iM10168t2 = gridLayout.m10168t(childAt, false);
                AbstractC2105i abstractC2105iM10244b = c2113q.m10244b(true);
                AbstractC2105i abstractC2105iM10244b2 = c2113q2.m10244b(false);
                C2108l c2108l = (C2108l) gridLayout.f7642a.m10222s().m10242c(i19);
                C2108l c2108l2 = (C2108l) gridLayout.f7643b.m10222s().m10242c(i19);
                i16 = paddingLeft;
                int iMo10177d = abstractC2105iM10244b.mo10177d(childAt, i23 - c2108l.mo10182e(true));
                int iMo10177d2 = abstractC2105iM10244b2.mo10177d(childAt, i24 - c2108l2.mo10182e(true));
                int iM10166r = gridLayout.m10166r(childAt, true, true);
                int iM10166r2 = gridLayout.m10166r(childAt, false, true);
                int iM10166r3 = gridLayout.m10166r(childAt, true, false);
                int i25 = iM10166r + iM10166r3;
                int iM10166r4 = iM10166r2 + gridLayout.m10166r(childAt, false, false);
                int iMo10179a = c2108l.mo10179a(gridLayout, childAt, abstractC2105iM10244b, iM10168t + i25, true);
                i17 = paddingTop;
                int iMo10179a2 = c2108l2.mo10179a(this, childAt, abstractC2105iM10244b2, iM10168t2 + iM10166r4, false);
                int iMo10183e = abstractC2105iM10244b.mo10183e(childAt, iM10168t, i23 - i25);
                int iMo10183e2 = abstractC2105iM10244b2.mo10183e(childAt, iM10168t2, i24 - iM10166r4);
                int i26 = i21 + iMo10177d + iMo10179a;
                int i27 = !m10173z() ? i16 + iM10166r + i26 : (((i15 - iMo10183e) - paddingRight) - iM10166r3) - i26;
                int i28 = i17 + i22 + iMo10177d2 + iMo10179a2 + iM10166r2;
                if (iMo10183e != childAt.getMeasuredWidth() || iMo10183e2 != childAt.getMeasuredHeight()) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(iMo10183e, UCCore.VERIFY_POLICY_QUICK), View.MeasureSpec.makeMeasureSpec(iMo10183e2, UCCore.VERIFY_POLICY_QUICK));
                }
                childAt.layout(i27, i28, iMo10183e + i27, iMo10183e2 + i28);
            }
            i19++;
            gridLayout = this;
            paddingTop = i17;
            i18 = i15;
            paddingLeft = i16;
        }
    }

    @Override // android.view.View
    public void onMeasure(int i11, int i12) {
        int iM10226w;
        int iM10226w2;
        m10158g();
        m10172y();
        int paddingLeft = getPaddingLeft() + getPaddingRight();
        int paddingTop = getPaddingTop() + getPaddingBottom();
        int iM10145a = m10145a(i11, -paddingLeft);
        int iM10145a2 = m10145a(i12, -paddingTop);
        m10154C(iM10145a, iM10145a2, true);
        if (this.f7644c == 0) {
            iM10226w = this.f7642a.m10226w(iM10145a);
            m10154C(iM10145a, iM10145a2, false);
            iM10226w2 = this.f7643b.m10226w(iM10145a2);
        } else {
            int iM10226w3 = this.f7643b.m10226w(iM10145a2);
            m10154C(iM10145a, iM10145a2, false);
            iM10226w = this.f7642a.m10226w(iM10145a);
            iM10226w2 = iM10226w3;
        }
        setMeasuredDimension(View.resolveSizeAndState(Math.max(iM10226w + paddingLeft, getSuggestedMinimumWidth()), i11, 0), View.resolveSizeAndState(Math.max(iM10226w2 + paddingTop, getSuggestedMinimumHeight()), i12, 0));
    }

    /* renamed from: p */
    public final int m10164p(View view, boolean z11, boolean z12, boolean z13) {
        return m10163o(view, z12, z13);
    }

    /* renamed from: q */
    public final C2110n m10165q(View view) {
        return (C2110n) view.getLayoutParams();
    }

    /* renamed from: r */
    public final int m10166r(View view, boolean z11, boolean z12) {
        if (this.f7646e == 1) {
            return m10167s(view, z11, z12);
        }
        C2107k c2107k = z11 ? this.f7642a : this.f7643b;
        int[] iArrM10223t = z12 ? c2107k.m10223t() : c2107k.m10228y();
        C2110n c2110nM10165q = m10165q(view);
        C2109m c2109m = (z11 ? c2110nM10165q.f7707b : c2110nM10165q.f7706a).f7714b;
        return iArrM10223t[z12 ? c2109m.f7690a : c2109m.f7691b];
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        super.requestLayout();
        m10171x();
    }

    /* renamed from: s */
    public int m10167s(View view, boolean z11, boolean z12) {
        C2110n c2110nM10165q = m10165q(view);
        int i11 = z11 ? z12 ? ((ViewGroup.MarginLayoutParams) c2110nM10165q).leftMargin : ((ViewGroup.MarginLayoutParams) c2110nM10165q).rightMargin : z12 ? ((ViewGroup.MarginLayoutParams) c2110nM10165q).topMargin : ((ViewGroup.MarginLayoutParams) c2110nM10165q).bottomMargin;
        return i11 == Integer.MIN_VALUE ? m10162n(view, c2110nM10165q, z11, z12) : i11;
    }

    public void setAlignmentMode(int i11) {
        this.f7646e = i11;
        requestLayout();
    }

    public void setColumnCount(int i11) {
        this.f7642a.m10193J(i11);
        m10171x();
        requestLayout();
    }

    public void setColumnOrderPreserved(boolean z11) {
        this.f7642a.m10194K(z11);
        m10171x();
        requestLayout();
    }

    public void setOrientation(int i11) {
        if (this.f7644c != i11) {
            this.f7644c = i11;
            m10171x();
            requestLayout();
        }
    }

    public void setPrinter(Printer printer) {
        if (printer == null) {
            printer = f7625j;
        }
        this.f7649h = printer;
    }

    public void setRowCount(int i11) {
        this.f7643b.m10193J(i11);
        m10171x();
        requestLayout();
    }

    public void setRowOrderPreserved(boolean z11) {
        this.f7643b.m10194K(z11);
        m10171x();
        requestLayout();
    }

    public void setUseDefaultMargins(boolean z11) {
        this.f7645d = z11;
        requestLayout();
    }

    /* renamed from: t */
    public final int m10168t(View view, boolean z11) {
        return z11 ? view.getMeasuredWidth() : view.getMeasuredHeight();
    }

    /* renamed from: u */
    public final int m10169u(View view, boolean z11) {
        if (view.getVisibility() == 8) {
            return 0;
        }
        return m10168t(view, z11) + m10170v(view, z11);
    }

    /* renamed from: v */
    public final int m10170v(View view, boolean z11) {
        return m10166r(view, z11, true) + m10166r(view, z11, false);
    }

    /* renamed from: x */
    public final void m10171x() {
        this.f7648g = 0;
        C2107k c2107k = this.f7642a;
        if (c2107k != null) {
            c2107k.m10188E();
        }
        C2107k c2107k2 = this.f7643b;
        if (c2107k2 != null) {
            c2107k2.m10188E();
        }
        m10172y();
    }

    /* renamed from: y */
    public final void m10172y() {
        C2107k c2107k = this.f7642a;
        if (c2107k == null || this.f7643b == null) {
            return;
        }
        c2107k.m10189F();
        this.f7643b.m10189F();
    }

    /* renamed from: z */
    public final boolean m10173z() {
        return ViewCompat.m7209H(this) == 1;
    }

    /* renamed from: androidx.gridlayout.widget.GridLayout$o */
    public static final class C2111o {

        /* renamed from: a */
        public int f7708a;

        public C2111o() {
            m10239a();
        }

        /* renamed from: a */
        public void m10239a() {
            this.f7708a = Integer.MIN_VALUE;
        }

        public String toString() {
            return Integer.toString(this.f7708a);
        }

        public C2111o(int i11) {
            this.f7708a = i11;
        }
    }

    /* renamed from: androidx.gridlayout.widget.GridLayout$q */
    public static class C2113q {

        /* renamed from: e */
        public static final C2113q f7712e = GridLayout.m10141F(Integer.MIN_VALUE);

        /* renamed from: a */
        public final boolean f7713a;

        /* renamed from: b */
        public final C2109m f7714b;

        /* renamed from: c */
        public final AbstractC2105i f7715c;

        /* renamed from: d */
        public final float f7716d;

        public C2113q(boolean z11, C2109m c2109m, AbstractC2105i abstractC2105i, float f11) {
            this.f7713a = z11;
            this.f7714b = c2109m;
            this.f7715c = abstractC2105i;
            this.f7716d = f11;
        }

        /* renamed from: a */
        public final C2113q m10243a(C2109m c2109m) {
            return new C2113q(this.f7713a, c2109m, this.f7715c, this.f7716d);
        }

        /* renamed from: b */
        public AbstractC2105i m10244b(boolean z11) {
            AbstractC2105i abstractC2105i = this.f7715c;
            return abstractC2105i != GridLayout.f7633r ? abstractC2105i : this.f7716d == 0.0f ? z11 ? GridLayout.f7638w : GridLayout.f7622B : GridLayout.f7623C;
        }

        /* renamed from: c */
        public final int m10245c() {
            return (this.f7715c == GridLayout.f7633r && this.f7716d == 0.0f) ? 0 : 2;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            C2113q c2113q = (C2113q) obj;
            return this.f7715c.equals(c2113q.f7715c) && this.f7714b.equals(c2113q.f7714b);
        }

        public int hashCode() {
            return (this.f7714b.hashCode() * 31) + this.f7715c.hashCode();
        }

        public C2113q(boolean z11, int i11, int i12, AbstractC2105i abstractC2105i, float f11) {
            this(z11, new C2109m(i11, i12 + i11), abstractC2105i, f11);
        }
    }

    /* renamed from: androidx.gridlayout.widget.GridLayout$n */
    public static class C2110n extends ViewGroup.MarginLayoutParams {

        /* renamed from: c */
        public static final C2109m f7692c;

        /* renamed from: d */
        public static final int f7693d;

        /* renamed from: e */
        public static final int f7694e;

        /* renamed from: f */
        public static final int f7695f;

        /* renamed from: g */
        public static final int f7696g;

        /* renamed from: h */
        public static final int f7697h;

        /* renamed from: i */
        public static final int f7698i;

        /* renamed from: j */
        public static final int f7699j;

        /* renamed from: k */
        public static final int f7700k;

        /* renamed from: l */
        public static final int f7701l;

        /* renamed from: m */
        public static final int f7702m;

        /* renamed from: n */
        public static final int f7703n;

        /* renamed from: o */
        public static final int f7704o;

        /* renamed from: p */
        public static final int f7705p;

        /* renamed from: a */
        public C2113q f7706a;

        /* renamed from: b */
        public C2113q f7707b;

        static {
            C2109m c2109m = new C2109m(Integer.MIN_VALUE, -2147483647);
            f7692c = c2109m;
            f7693d = c2109m.m10234b();
            f7694e = AbstractC19028b.f55454q;
            f7695f = AbstractC19028b.f55455r;
            f7696g = AbstractC19028b.f55456s;
            f7697h = AbstractC19028b.f55457t;
            f7698i = AbstractC19028b.f55458u;
            f7699j = AbstractC19028b.f55459v;
            f7700k = AbstractC19028b.f55460w;
            f7701l = AbstractC19028b.f55461x;
            f7702m = AbstractC19028b.f55463z;
            f7703n = AbstractC19028b.f55436A;
            f7704o = AbstractC19028b.f55437B;
            f7705p = AbstractC19028b.f55462y;
        }

        public C2110n(int i11, int i12, int i13, int i14, int i15, int i16, C2113q c2113q, C2113q c2113q2) {
            super(i11, i12);
            C2113q c2113q3 = C2113q.f7712e;
            this.f7706a = c2113q3;
            this.f7707b = c2113q3;
            setMargins(i13, i14, i15, i16);
            this.f7706a = c2113q;
            this.f7707b = c2113q2;
        }

        /* renamed from: a */
        public final void m10235a(Context context, AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC19028b.f55453p);
            try {
                int i11 = typedArrayObtainStyledAttributes.getInt(f7705p, 0);
                int i12 = typedArrayObtainStyledAttributes.getInt(f7699j, Integer.MIN_VALUE);
                int i13 = f7700k;
                int i14 = f7693d;
                this.f7707b = GridLayout.m10144I(i12, typedArrayObtainStyledAttributes.getInt(i13, i14), GridLayout.m10151m(i11, true), typedArrayObtainStyledAttributes.getFloat(f7701l, 0.0f));
                this.f7706a = GridLayout.m10144I(typedArrayObtainStyledAttributes.getInt(f7702m, Integer.MIN_VALUE), typedArrayObtainStyledAttributes.getInt(f7703n, i14), GridLayout.m10151m(i11, false), typedArrayObtainStyledAttributes.getFloat(f7704o, 0.0f));
            } finally {
                typedArrayObtainStyledAttributes.recycle();
            }
        }

        /* renamed from: b */
        public final void m10236b(Context context, AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC19028b.f55453p);
            try {
                int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(f7694e, Integer.MIN_VALUE);
                ((ViewGroup.MarginLayoutParams) this).leftMargin = typedArrayObtainStyledAttributes.getDimensionPixelSize(f7695f, dimensionPixelSize);
                ((ViewGroup.MarginLayoutParams) this).topMargin = typedArrayObtainStyledAttributes.getDimensionPixelSize(f7696g, dimensionPixelSize);
                ((ViewGroup.MarginLayoutParams) this).rightMargin = typedArrayObtainStyledAttributes.getDimensionPixelSize(f7697h, dimensionPixelSize);
                ((ViewGroup.MarginLayoutParams) this).bottomMargin = typedArrayObtainStyledAttributes.getDimensionPixelSize(f7698i, dimensionPixelSize);
            } finally {
                typedArrayObtainStyledAttributes.recycle();
            }
        }

        /* renamed from: c */
        public final void m10237c(C2109m c2109m) {
            this.f7707b = this.f7707b.m10243a(c2109m);
        }

        /* renamed from: d */
        public final void m10238d(C2109m c2109m) {
            this.f7706a = this.f7706a.m10243a(c2109m);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            C2110n c2110n = (C2110n) obj;
            return this.f7707b.equals(c2110n.f7707b) && this.f7706a.equals(c2110n.f7706a);
        }

        public int hashCode() {
            return (this.f7706a.hashCode() * 31) + this.f7707b.hashCode();
        }

        @Override // android.view.ViewGroup.LayoutParams
        public void setBaseAttributes(TypedArray typedArray, int i11, int i12) {
            ((ViewGroup.MarginLayoutParams) this).width = typedArray.getLayoutDimension(i11, -2);
            ((ViewGroup.MarginLayoutParams) this).height = typedArray.getLayoutDimension(i12, -2);
        }

        public C2110n(C2113q c2113q, C2113q c2113q2) {
            this(-2, -2, Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE, c2113q, c2113q2);
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public C2110n() {
            C2113q c2113q = C2113q.f7712e;
            this(c2113q, c2113q);
        }

        public C2110n(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            C2113q c2113q = C2113q.f7712e;
            this.f7706a = c2113q;
            this.f7707b = c2113q;
        }

        public C2110n(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            C2113q c2113q = C2113q.f7712e;
            this.f7706a = c2113q;
            this.f7707b = c2113q;
        }

        public C2110n(C2110n c2110n) {
            super((ViewGroup.MarginLayoutParams) c2110n);
            C2113q c2113q = C2113q.f7712e;
            this.f7706a = c2113q;
            this.f7707b = c2113q;
            this.f7706a = c2110n.f7706a;
            this.f7707b = c2110n.f7707b;
        }

        public C2110n(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            C2113q c2113q = C2113q.f7712e;
            this.f7706a = c2113q;
            this.f7707b = c2113q;
            m10236b(context, attributeSet);
            m10235a(context, attributeSet);
        }
    }

    public GridLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public GridLayout(Context context) {
        this(context, null);
    }
}
