package p540r1;

import android.graphics.Rect;
import android.graphics.RectF;
import android.util.Pair;
import android.util.Rational;
import android.util.Size;
import androidx.camera.core.AbstractC0967c1;
import androidx.camera.core.impl.CameraInternal;
import androidx.camera.core.impl.ImageOutputConfig;
import androidx.camera.core.impl.InterfaceC1010a3;
import androidx.camera.core.impl.InterfaceC1012b0;
import androidx.camera.core.impl.InterfaceC1081s1;
import androidx.camera.core.impl.utils.AbstractC1094a;
import androidx.camera.core.impl.utils.AbstractC1117p;
import androidx.camera.core.impl.utils.C1097d;
import androidx.camera.core.resolutionselector.ResolutionSelector;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p285i1.C15245i;
import p315j$.util.Objects;

/* renamed from: r1.b */
/* loaded from: classes3.dex */
public class C20589b {

    /* renamed from: h */
    public static final double f60640h = Math.sqrt(2.3703703703703702d);

    /* renamed from: a */
    public final Size f60641a;

    /* renamed from: b */
    public final Rational f60642b;

    /* renamed from: c */
    public final Rational f60643c;

    /* renamed from: d */
    public final Set f60644d;

    /* renamed from: e */
    public final C15245i f60645e;

    /* renamed from: f */
    public final InterfaceC1012b0 f60646f;

    /* renamed from: g */
    public final Map f60647g;

    /* renamed from: r1.b$a */
    public static class a implements Comparator {

        /* renamed from: a */
        public final Rational f60648a;

        /* renamed from: b */
        public final boolean f60649b;

        public a(Rational rational, boolean z11) {
            this.f60648a = rational;
            this.f60649b = z11;
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(Rational rational, Rational rational2) {
            float fM65812c = C20589b.m65812c(rational, this.f60648a);
            float fM65812c2 = C20589b.m65812c(rational2, this.f60648a);
            return this.f60649b ? Float.compare(fM65812c2, fM65812c) : Float.compare(fM65812c, fM65812c2);
        }
    }

    public C20589b(CameraInternal cameraInternal, Set set) {
        this(AbstractC1117p.m4417m(cameraInternal.mo2622e().mo3330f()), cameraInternal.mo2634k(), set);
    }

    /* renamed from: A */
    public static boolean m65805A(Collection collection, Size size) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!m65823y((Size) it.next(), size)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: E */
    public static List m65806E(List list) {
        return list.isEmpty() ? list : new ArrayList(new LinkedHashSet(list));
    }

    /* renamed from: F */
    public static Rect m65807F(Rect rect) {
        return new Rect(rect.top, rect.left, rect.bottom, rect.right);
    }

    /* renamed from: L */
    public static void m65808L(List list) {
        Collections.sort(list, new C1097d(true));
    }

    /* renamed from: M */
    public static Rational m65809M(Size size) {
        return new Rational(size.getWidth(), size.getHeight());
    }

    /* renamed from: N */
    public static Rational m65810N(Size size) {
        Rational rational = AbstractC1094a.f3857a;
        if (AbstractC1094a.m4305a(size, rational)) {
            return rational;
        }
        Rational rational2 = AbstractC1094a.f3859c;
        return AbstractC1094a.m4305a(size, rational2) ? rational2 : m65809M(size);
    }

    /* renamed from: c */
    public static float m65812c(Rational rational, Rational rational2) {
        float fFloatValue = rational.floatValue();
        float fFloatValue2 = rational2.floatValue();
        return fFloatValue > fFloatValue2 ? fFloatValue2 / fFloatValue : fFloatValue / fFloatValue2;
    }

    /* renamed from: e */
    public static List m65813e(List list) {
        Rational rationalM65809M;
        HashMap map = new HashMap();
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Size size = (Size) it.next();
            Iterator it2 = map.keySet().iterator();
            while (true) {
                if (!it2.hasNext()) {
                    rationalM65809M = null;
                    break;
                }
                rationalM65809M = (Rational) it2.next();
                if (AbstractC1094a.m4305a(size, rationalM65809M)) {
                    break;
                }
            }
            if (rationalM65809M != null) {
                Size size2 = (Size) map.get(rationalM65809M);
                Objects.requireNonNull(size2);
                if (size.getHeight() > size2.getHeight() || size.getWidth() > size2.getWidth() || (size.getWidth() == size2.getWidth() && size.getHeight() == size2.getHeight())) {
                }
            } else {
                rationalM65809M = m65809M(size);
            }
            arrayList.add(size);
            map.put(rationalM65809M, size);
        }
        return arrayList;
    }

    /* renamed from: f */
    public static List m65814f(Collection collection, List list) {
        if (collection.isEmpty() || list.isEmpty()) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Size size = (Size) it.next();
            if (m65805A(collection, size)) {
                arrayList.add(size);
            }
        }
        return arrayList;
    }

    /* renamed from: g */
    public static List m65815g(Rational rational, List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Size size = (Size) it.next();
            if (AbstractC1094a.m4305a(size, rational)) {
                arrayList.add(size);
            }
        }
        return arrayList;
    }

    /* renamed from: h */
    public static Rational m65816h(Size size) {
        return ((double) size.getWidth()) / ((double) size.getHeight()) > f60640h ? AbstractC1094a.f3859c : AbstractC1094a.f3857a;
    }

    /* renamed from: k */
    public static Rect m65817k(Rational rational, Size size) {
        RectF rectF;
        RectF rectF2;
        int width = size.getWidth();
        int height = size.getHeight();
        Rational rationalM65809M = m65809M(size);
        if (rational.floatValue() == rationalM65809M.floatValue()) {
            rectF2 = new RectF(0.0f, 0.0f, width, height);
        } else {
            if (rational.floatValue() > rationalM65809M.floatValue()) {
                float f11 = width;
                float fFloatValue = f11 / rational.floatValue();
                float f12 = (height - fFloatValue) / 2.0f;
                rectF = new RectF(0.0f, f12, f11, fFloatValue + f12);
            } else {
                float f13 = height;
                float fFloatValue2 = rational.floatValue() * f13;
                float f14 = (width - fFloatValue2) / 2.0f;
                rectF = new RectF(f14, 0.0f, fFloatValue2 + f14, f13);
            }
            rectF2 = rectF;
        }
        Rect rect = new Rect();
        rectF2.round(rect);
        return rect;
    }

    /* renamed from: m */
    public static Rect m65818m(Size size, Size size2) {
        return m65817k(m65809M(size2), size);
    }

    /* renamed from: n */
    public static Rational m65819n(Rational rational) {
        Rational rational2 = AbstractC1094a.f3857a;
        if (rational.equals(rational2)) {
            return AbstractC1094a.f3859c;
        }
        if (rational.equals(AbstractC1094a.f3859c)) {
            return rational2;
        }
        throw new IllegalArgumentException("Invalid sensor aspect-ratio: " + rational);
    }

    /* renamed from: p */
    public static List m65820p(Collection collection, List list) {
        if (collection.isEmpty() || list.isEmpty()) {
            return new ArrayList();
        }
        List<Size> listM65806E = m65806E(list);
        ArrayList arrayList = new ArrayList();
        for (Size size : listM65806E) {
            if (m65824z(collection, size)) {
                arrayList.add(size);
            }
        }
        if (!arrayList.isEmpty()) {
            arrayList.remove(arrayList.size() - 1);
        }
        return arrayList;
    }

    /* renamed from: u */
    public static Rational m65821u(Size size) {
        Rational rationalM65816h = m65816h(size);
        AbstractC0967c1.m3806a("ResolutionsMerger", "The closer aspect ratio to the sensor size (" + size + ") is " + rationalM65816h + ".");
        return rationalM65816h;
    }

    /* renamed from: w */
    public static List m65822w(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            if (((Integer) pair.first).equals(34)) {
                return Arrays.asList((Size[]) pair.second);
            }
        }
        return new ArrayList();
    }

    /* renamed from: y */
    public static boolean m65823y(Size size, Size size2) {
        return size.getHeight() > size2.getHeight() || size.getWidth() > size2.getWidth();
    }

    /* renamed from: z */
    public static boolean m65824z(Collection collection, Size size) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (m65823y((Size) it.next(), size)) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: B */
    public final boolean m65825B(Rational rational, Size size) {
        if (this.f60642b.equals(rational) || AbstractC1094a.m4305a(size, rational)) {
            return false;
        }
        return m65833b(this.f60642b.floatValue(), rational.floatValue(), m65810N(size).floatValue());
    }

    /* renamed from: C */
    public final boolean m65826C(Size size, Size size2) {
        return m65825B(m65810N(size), size2);
    }

    /* renamed from: D */
    public final boolean m65827D() {
        Iterator it = m65837l().iterator();
        while (it.hasNext()) {
            if (!AbstractC1094a.m4305a((Size) it.next(), this.f60643c)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: G */
    public final List m65828G(List list, boolean z11) {
        Map mapM65844x = m65844x(list);
        ArrayList<Rational> arrayList = new ArrayList(mapM65844x.keySet());
        m65832K(arrayList);
        ArrayList arrayList2 = new ArrayList();
        for (Rational rational : arrayList) {
            if (!rational.equals(AbstractC1094a.f3859c) && !rational.equals(AbstractC1094a.f3857a)) {
                List list2 = (List) mapM65844x.get(rational);
                Objects.requireNonNull(list2);
                arrayList2.addAll(m65830I(rational, list2, z11));
            }
        }
        return arrayList2;
    }

    /* renamed from: H */
    public final List m65829H(List list) {
        ArrayList arrayList = new ArrayList();
        if (m65827D()) {
            arrayList.addAll(m65830I(this.f60642b, list, false));
        }
        arrayList.addAll(m65830I(this.f60643c, list, false));
        arrayList.addAll(m65828G(list, false));
        if (arrayList.isEmpty()) {
            AbstractC0967c1.m3817l("ResolutionsMerger", "Failed to find a parent resolution that does not result in double-cropping, this might due to camera not supporting 4:3 and 16:9resolutions or a strict ResolutionSelector settings. Starting resolution selection process with resolutions that might have a smaller FOV.");
            arrayList.addAll(m65828G(list, true));
        }
        AbstractC0967c1.m3806a("ResolutionsMerger", "Parent resolutions: " + arrayList);
        return arrayList;
    }

    /* renamed from: I */
    public final List m65830I(Rational rational, List list, boolean z11) {
        List<Size> listM65815g = m65815g(rational, list);
        m65808L(listM65815g);
        HashSet hashSet = new HashSet(listM65815g);
        Iterator it = this.f60644d.iterator();
        while (it.hasNext()) {
            List listM65843v = m65843v((InterfaceC1010a3) it.next());
            if (!z11) {
                listM65843v = m65834d(rational, listM65843v);
            }
            if (listM65843v.isEmpty()) {
                return new ArrayList();
            }
            listM65815g = m65814f(listM65843v, listM65815g);
            hashSet.retainAll(m65820p(listM65843v, listM65815g));
        }
        ArrayList arrayList = new ArrayList();
        for (Size size : listM65815g) {
            if (!hashSet.contains(size)) {
                arrayList.add(size);
            }
        }
        return arrayList;
    }

    /* renamed from: J */
    public final boolean m65831J() {
        boolean z11;
        ResolutionSelector resolutionSelectorMo3953v;
        Iterator it = this.f60644d.iterator();
        while (true) {
            z11 = false;
            if (!it.hasNext()) {
                break;
            }
            InterfaceC1010a3 interfaceC1010a3 = (InterfaceC1010a3) it.next();
            if (!interfaceC1010a3.mo2763O(false) && (interfaceC1010a3 instanceof ImageOutputConfig) && (resolutionSelectorMo3953v = ((ImageOutputConfig) interfaceC1010a3).mo3953v(null)) != null) {
                z11 = true;
                if (resolutionSelectorMo3953v.m4692a() == 1) {
                    break;
                }
            }
        }
        return z11;
    }

    /* renamed from: K */
    public final void m65832K(List list) {
        Collections.sort(list, new a(m65809M(this.f60641a), true));
    }

    /* renamed from: b */
    public final boolean m65833b(float f11, float f12, float f13) {
        if (f11 != f12 && f12 != f13) {
            if (f11 > f12) {
                return f12 < f13;
            }
            if (f12 > f13) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: d */
    public final List m65834d(Rational rational, List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Size size = (Size) it.next();
            if (!m65825B(rational, size)) {
                arrayList.add(size);
            }
        }
        return arrayList;
    }

    /* renamed from: i */
    public final List m65835i() {
        return this.f60646f.mo3251f(34);
    }

    /* renamed from: j */
    public final List m65836j() {
        return this.f60646f.mo3253h(34);
    }

    /* renamed from: l */
    public final Set m65837l() {
        HashSet hashSet = new HashSet();
        Iterator it = this.f60644d.iterator();
        while (it.hasNext()) {
            hashSet.addAll(m65843v((InterfaceC1010a3) it.next()));
        }
        return hashSet;
    }

    /* renamed from: o */
    public List m65838o(InterfaceC1081s1 interfaceC1081s1) {
        List listM65836j = m65836j();
        if (m65831J()) {
            ArrayList arrayList = new ArrayList(listM65836j);
            arrayList.addAll(m65835i());
            listM65836j = arrayList;
        }
        List list = (List) interfaceC1081s1.mo2769d(ImageOutputConfig.f3581q, null);
        if (list != null) {
            listM65836j = m65822w(list);
        }
        return m65829H(listM65836j);
    }

    /* renamed from: q */
    public Size m65839q(Size size, InterfaceC1010a3 interfaceC1010a3) {
        List<Size> listM65843v = m65843v(interfaceC1010a3);
        for (Size size2 : listM65843v) {
            if (!m65826C(size, size2) && !m65823y(size2, size)) {
                return size2;
            }
        }
        for (Size size3 : listM65843v) {
            if (!m65823y(size3, size)) {
                return size3;
            }
        }
        return size;
    }

    /* renamed from: r */
    public Size m65840r(Size size, InterfaceC1010a3 interfaceC1010a3) {
        Iterator it = m65843v(interfaceC1010a3).iterator();
        while (it.hasNext()) {
            Size sizeM4417m = AbstractC1117p.m4417m(m65818m((Size) it.next(), size));
            if (!m65823y(sizeM4417m, size)) {
                return sizeM4417m;
            }
        }
        return size;
    }

    /* renamed from: s */
    public Pair m65841s(InterfaceC1010a3 interfaceC1010a3, Rect rect, int i11, boolean z11) {
        boolean z12;
        if (AbstractC1117p.m4413i(i11)) {
            rect = m65807F(rect);
            z12 = true;
        } else {
            z12 = false;
        }
        Pair pairM65842t = m65842t(rect, interfaceC1010a3, z11);
        Rect rectM65807F = (Rect) pairM65842t.first;
        Size sizeM4419o = (Size) pairM65842t.second;
        if (z12) {
            sizeM4419o = AbstractC1117p.m4419o(sizeM4419o);
            rectM65807F = m65807F(rectM65807F);
        }
        return new Pair(rectM65807F, sizeM4419o);
    }

    /* renamed from: t */
    public final Pair m65842t(Rect rect, InterfaceC1010a3 interfaceC1010a3, boolean z11) {
        Size sizeM65839q;
        if (z11) {
            sizeM65839q = m65840r(AbstractC1117p.m4417m(rect), interfaceC1010a3);
        } else {
            Size sizeM4417m = AbstractC1117p.m4417m(rect);
            sizeM65839q = m65839q(sizeM4417m, interfaceC1010a3);
            rect = m65818m(sizeM4417m, sizeM65839q);
        }
        return new Pair(rect, sizeM65839q);
    }

    /* renamed from: v */
    public final List m65843v(InterfaceC1010a3 interfaceC1010a3) {
        if (!this.f60644d.contains(interfaceC1010a3)) {
            throw new IllegalArgumentException("Invalid child config: " + interfaceC1010a3);
        }
        if (this.f60647g.containsKey(interfaceC1010a3)) {
            List list = (List) this.f60647g.get(interfaceC1010a3);
            Objects.requireNonNull(list);
            return list;
        }
        List listM65813e = m65813e(this.f60645e.m53137m(interfaceC1010a3));
        this.f60647g.put(interfaceC1010a3, listM65813e);
        return listM65813e;
    }

    /* renamed from: x */
    public final Map m65844x(List list) {
        List arrayList;
        HashMap map = new HashMap();
        Rational rational = AbstractC1094a.f3857a;
        map.put(rational, new ArrayList());
        Rational rational2 = AbstractC1094a.f3859c;
        map.put(rational2, new ArrayList());
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(rational);
        arrayList2.add(rational2);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Size size = (Size) it.next();
            if (size.getHeight() > 0) {
                Iterator it2 = arrayList2.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        arrayList = null;
                        break;
                    }
                    Rational rational3 = (Rational) it2.next();
                    if (AbstractC1094a.m4305a(size, rational3)) {
                        arrayList = (List) map.get(rational3);
                        break;
                    }
                }
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    Rational rationalM65809M = m65809M(size);
                    arrayList2.add(rationalM65809M);
                    map.put(rationalM65809M, arrayList);
                }
                arrayList.add(size);
            }
        }
        return map;
    }

    public C20589b(Size size, InterfaceC1012b0 interfaceC1012b0, Set set) {
        this(size, interfaceC1012b0, set, new C15245i(interfaceC1012b0, size));
    }

    public C20589b(Size size, InterfaceC1012b0 interfaceC1012b0, Set set, C15245i c15245i) {
        this.f60647g = new HashMap();
        this.f60641a = size;
        Rational rationalM65821u = m65821u(size);
        this.f60642b = rationalM65821u;
        this.f60643c = m65819n(rationalM65821u);
        this.f60646f = interfaceC1012b0;
        this.f60644d = set;
        this.f60645e = c15245i;
    }
}
