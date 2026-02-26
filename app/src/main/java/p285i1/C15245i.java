package p285i1;

import android.util.Pair;
import android.util.Rational;
import android.util.Size;
import androidx.camera.core.AbstractC0967c1;
import androidx.camera.core.impl.ImageOutputConfig;
import androidx.camera.core.impl.InterfaceC1010a3;
import androidx.camera.core.impl.InterfaceC1012b0;
import androidx.camera.core.impl.utils.AbstractC1094a;
import androidx.camera.core.impl.utils.AbstractC1096c;
import androidx.camera.core.impl.utils.C1097d;
import androidx.camera.core.resolutionselector.AspectRatioStrategy;
import androidx.camera.core.resolutionselector.ResolutionSelector;
import androidx.camera.core.resolutionselector.ResolutionStrategy;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p405m1.AbstractC19013c;
import p504q1.InterfaceC20343a;

/* renamed from: i1.i */
/* loaded from: classes3.dex */
public class C15245i {

    /* renamed from: a */
    public final InterfaceC1012b0 f45156a;

    /* renamed from: b */
    public final int f45157b;

    /* renamed from: c */
    public final int f45158c;

    /* renamed from: d */
    public final Rational f45159d;

    /* renamed from: e */
    public final C15246j f45160e;

    public C15245i(InterfaceC1012b0 interfaceC1012b0, Size size) {
        this.f45156a = interfaceC1012b0;
        this.f45157b = interfaceC1012b0.mo3246a();
        this.f45158c = interfaceC1012b0.mo3250e();
        Rational rationalM53133h = size != null ? m53133h(size) : m53134i(interfaceC1012b0);
        this.f45159d = rationalM53133h;
        this.f45160e = new C15246j(interfaceC1012b0, rationalM53133h);
    }

    /* renamed from: a */
    public static LinkedHashMap m53119a(List list, AspectRatioStrategy aspectRatioStrategy, Rational rational) {
        return m53120b(m53127o(list), aspectRatioStrategy, rational);
    }

    /* renamed from: b */
    public static LinkedHashMap m53120b(Map map, AspectRatioStrategy aspectRatioStrategy, Rational rational) {
        boolean z11 = true;
        if (rational != null && rational.getNumerator() < rational.getDenominator()) {
            z11 = false;
        }
        Rational rationalM53126n = m53126n(aspectRatioStrategy.m4691b(), z11);
        if (aspectRatioStrategy.m4690a() == 0) {
            Rational rationalM53126n2 = m53126n(aspectRatioStrategy.m4691b(), z11);
            Iterator it = new ArrayList(map.keySet()).iterator();
            while (it.hasNext()) {
                Rational rational2 = (Rational) it.next();
                if (!rational2.equals(rationalM53126n2)) {
                    map.remove(rational2);
                }
            }
        }
        ArrayList<Rational> arrayList = new ArrayList(map.keySet());
        Collections.sort(arrayList, new AbstractC1094a.a(rationalM53126n, rational));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Rational rational3 : arrayList) {
            linkedHashMap.put(rational3, (List) map.get(rational3));
        }
        return linkedHashMap;
    }

    /* renamed from: d */
    public static void m53121d(LinkedHashMap linkedHashMap, Size size) {
        int iM60979c = AbstractC19013c.m60979c(size);
        Iterator it = linkedHashMap.keySet().iterator();
        while (it.hasNext()) {
            List<Size> list = (List) linkedHashMap.get((Rational) it.next());
            ArrayList arrayList = new ArrayList();
            for (Size size2 : list) {
                if (AbstractC19013c.m60979c(size2) <= iM60979c) {
                    arrayList.add(size2);
                }
            }
            list.clear();
            list.addAll(arrayList);
        }
    }

    /* renamed from: e */
    public static List m53122e(List list, InterfaceC20343a interfaceC20343a, int i11, int i12, int i13) {
        if (interfaceC20343a == null) {
            return list;
        }
        List listMo3843a = interfaceC20343a.mo3843a(new ArrayList(list), AbstractC1096c.m4320a(AbstractC1096c.m4321b(i11), i12, i13 == 1));
        if (list.containsAll(listMo3843a)) {
            return listMo3843a;
        }
        throw new IllegalArgumentException("The returned sizes list of the resolution filter must be a subset of the provided sizes list.");
    }

    /* renamed from: f */
    public static void m53123f(LinkedHashMap linkedHashMap, ResolutionStrategy resolutionStrategy) {
        if (resolutionStrategy == null) {
            return;
        }
        Iterator it = linkedHashMap.keySet().iterator();
        while (it.hasNext()) {
            m53124g((List) linkedHashMap.get((Rational) it.next()), resolutionStrategy);
        }
    }

    /* renamed from: g */
    public static void m53124g(List list, ResolutionStrategy resolutionStrategy) {
        if (list.isEmpty()) {
            return;
        }
        int iM4703b = resolutionStrategy.m4703b();
        if (resolutionStrategy.equals(ResolutionStrategy.f4092c)) {
            return;
        }
        Size sizeM4702a = resolutionStrategy.m4702a();
        if (iM4703b == 0) {
            m53131s(list, sizeM4702a);
            return;
        }
        if (iM4703b == 1) {
            m53129q(list, sizeM4702a, true);
            return;
        }
        if (iM4703b == 2) {
            m53129q(list, sizeM4702a, false);
        } else if (iM4703b == 3) {
            m53130r(list, sizeM4702a, true);
        } else {
            if (iM4703b != 4) {
                return;
            }
            m53130r(list, sizeM4702a, false);
        }
    }

    /* renamed from: k */
    public static List m53125k(List list) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(AbstractC1094a.f3857a);
        arrayList.add(AbstractC1094a.f3859c);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Size size = (Size) it.next();
            Rational rational = new Rational(size.getWidth(), size.getHeight());
            if (!arrayList.contains(rational)) {
                Iterator it2 = arrayList.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        arrayList.add(rational);
                        break;
                    }
                    if (AbstractC1094a.m4305a(size, (Rational) it2.next())) {
                        break;
                    }
                }
            }
        }
        return arrayList;
    }

    /* renamed from: n */
    public static Rational m53126n(int i11, boolean z11) {
        if (i11 == -1) {
            return null;
        }
        if (i11 == 0) {
            return z11 ? AbstractC1094a.f3857a : AbstractC1094a.f3858b;
        }
        if (i11 == 1) {
            return z11 ? AbstractC1094a.f3859c : AbstractC1094a.f3860d;
        }
        AbstractC0967c1.m3808c("SupportedOutputSizesCollector", "Undefined target aspect ratio: " + i11);
        return null;
    }

    /* renamed from: o */
    public static Map m53127o(List list) {
        HashMap map = new HashMap();
        Iterator it = m53125k(list).iterator();
        while (it.hasNext()) {
            map.put((Rational) it.next(), new ArrayList());
        }
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            Size size = (Size) it2.next();
            for (Rational rational : map.keySet()) {
                if (AbstractC1094a.m4305a(size, rational)) {
                    ((List) map.get(rational)).add(size);
                }
            }
        }
        return map;
    }

    /* renamed from: p */
    public static List m53128p(ResolutionSelector resolutionSelector, List list, Size size, int i11, Rational rational, int i12, int i13) {
        LinkedHashMap linkedHashMapM53119a = m53119a(list, resolutionSelector.m4693b(), rational);
        if (size != null) {
            m53121d(linkedHashMapM53119a, size);
        }
        m53123f(linkedHashMapM53119a, resolutionSelector.m4695d());
        ArrayList arrayList = new ArrayList();
        Iterator it = linkedHashMapM53119a.values().iterator();
        while (it.hasNext()) {
            for (Size size2 : (List) it.next()) {
                if (!arrayList.contains(size2)) {
                    arrayList.add(size2);
                }
            }
        }
        return m53122e(arrayList, resolutionSelector.m4694c(), i11, i12, i13);
    }

    /* renamed from: q */
    public static void m53129q(List list, Size size, boolean z11) {
        ArrayList arrayList = new ArrayList();
        for (int size2 = list.size() - 1; size2 >= 0; size2--) {
            Size size3 = (Size) list.get(size2);
            if (size3.getWidth() >= size.getWidth() && size3.getHeight() >= size.getHeight()) {
                break;
            }
            arrayList.add(0, size3);
        }
        list.removeAll(arrayList);
        Collections.reverse(list);
        if (z11) {
            list.addAll(arrayList);
        }
    }

    /* renamed from: r */
    public static void m53130r(List list, Size size, boolean z11) {
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < list.size(); i11++) {
            Size size2 = (Size) list.get(i11);
            if (size2.getWidth() <= size.getWidth() && size2.getHeight() <= size.getHeight()) {
                break;
            }
            arrayList.add(0, size2);
        }
        list.removeAll(arrayList);
        if (z11) {
            list.addAll(arrayList);
        }
    }

    /* renamed from: s */
    public static void m53131s(List list, Size size) {
        boolean zContains = list.contains(size);
        list.clear();
        if (zContains) {
            list.add(size);
        }
    }

    /* renamed from: c */
    public final List m53132c(List list, ResolutionSelector resolutionSelector, int i11) {
        if (resolutionSelector.m4692a() != 1) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(list);
        arrayList.addAll(this.f45156a.mo3251f(i11));
        Collections.sort(arrayList, new C1097d(true));
        return arrayList;
    }

    /* renamed from: h */
    public final Rational m53133h(Size size) {
        return new Rational(size.getWidth(), size.getHeight());
    }

    /* renamed from: i */
    public final Rational m53134i(InterfaceC1012b0 interfaceC1012b0) {
        List listMo3253h = interfaceC1012b0.mo3253h(256);
        if (listMo3253h.isEmpty()) {
            return null;
        }
        Size size = (Size) Collections.max(listMo3253h, new C1097d());
        return new Rational(size.getWidth(), size.getHeight());
    }

    /* renamed from: j */
    public final List m53135j(List list, int i11) {
        List listM53136l = m53136l(list, i11);
        if (listM53136l == null) {
            listM53136l = this.f45156a.mo3253h(i11);
        }
        ArrayList arrayList = new ArrayList(listM53136l);
        Collections.sort(arrayList, new C1097d(true));
        if (arrayList.isEmpty()) {
            AbstractC0967c1.m3817l("SupportedOutputSizesCollector", "The retrieved supported resolutions from camera info internal is empty. Format is " + i11 + ".");
        }
        return arrayList;
    }

    /* renamed from: l */
    public final List m53136l(List list, int i11) {
        Size[] sizeArr;
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Pair pair = (Pair) it.next();
                if (((Integer) pair.first).intValue() == i11) {
                    sizeArr = (Size[]) pair.second;
                    break;
                }
            }
            sizeArr = null;
        } else {
            sizeArr = null;
        }
        if (sizeArr == null) {
            return null;
        }
        return Arrays.asList(sizeArr);
    }

    /* renamed from: m */
    public List m53137m(InterfaceC1010a3 interfaceC1010a3) {
        ImageOutputConfig imageOutputConfig = (ImageOutputConfig) interfaceC1010a3;
        List listMo3945D = imageOutputConfig.mo3945D(null);
        if (listMo3945D != null) {
            return listMo3945D;
        }
        ResolutionSelector resolutionSelectorMo3953v = imageOutputConfig.mo3953v(null);
        List listM53135j = m53135j(imageOutputConfig.mo3950g(null), interfaceC1010a3.mo2770i());
        if (resolutionSelectorMo3953v == null) {
            return this.f45160e.m53143f(listM53135j, interfaceC1010a3);
        }
        Size sizeMo3949e = ((ImageOutputConfig) interfaceC1010a3).mo3949e(null);
        int iMo3944B = imageOutputConfig.mo3944B(0);
        if (!interfaceC1010a3.mo2763O(false)) {
            listM53135j = m53132c(listM53135j, resolutionSelectorMo3953v, interfaceC1010a3.mo2770i());
        }
        return m53128p(imageOutputConfig.mo3951h(), listM53135j, sizeMo3949e, iMo3944B, this.f45159d, this.f45157b, this.f45158c);
    }
}
