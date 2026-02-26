package p285i1;

import android.util.Rational;
import android.util.Size;
import androidx.camera.core.impl.ImageOutputConfig;
import androidx.camera.core.impl.InterfaceC1010a3;
import androidx.camera.core.impl.InterfaceC1012b0;
import androidx.camera.core.impl.utils.AbstractC1094a;
import androidx.camera.core.impl.utils.AbstractC1096c;
import androidx.camera.core.impl.utils.C1097d;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p405m1.AbstractC19013c;

/* renamed from: i1.j */
/* loaded from: classes3.dex */
public class C15246j {

    /* renamed from: a */
    public final int f45161a;

    /* renamed from: b */
    public final int f45162b;

    /* renamed from: c */
    public final Rational f45163c;

    /* renamed from: d */
    public final boolean f45164d;

    public C15246j(InterfaceC1012b0 interfaceC1012b0, Rational rational) {
        this.f45161a = interfaceC1012b0.mo3246a();
        this.f45162b = interfaceC1012b0.mo3250e();
        this.f45163c = rational;
        boolean z11 = true;
        if (rational != null && rational.getNumerator() < rational.getDenominator()) {
            z11 = false;
        }
        this.f45164d = z11;
    }

    /* renamed from: a */
    public static Size m53138a(Size size, int i11, int i12, int i13) {
        return (size == null || !m53140e(i11, i12, i13)) ? size : new Size(size.getHeight(), size.getWidth());
    }

    /* renamed from: b */
    public static Rational m53139b(Size size, List list) {
        if (size == null) {
            return null;
        }
        for (Rational rational : C15245i.m53125k(list)) {
            if (AbstractC1094a.m4305a(size, rational)) {
                return rational;
            }
        }
        return new Rational(size.getWidth(), size.getHeight());
    }

    /* renamed from: e */
    public static boolean m53140e(int i11, int i12, int i13) {
        int iM4320a = AbstractC1096c.m4320a(AbstractC1096c.m4321b(i11), i13, 1 == i12);
        return iM4320a == 90 || iM4320a == 270;
    }

    /* renamed from: c */
    public final Rational m53141c(ImageOutputConfig imageOutputConfig, List list) {
        if (imageOutputConfig.mo3954x()) {
            return C15245i.m53126n(imageOutputConfig.mo3955z(), this.f45164d);
        }
        Size sizeM53142d = m53142d(imageOutputConfig);
        if (sizeM53142d != null) {
            return m53139b(sizeM53142d, list);
        }
        return null;
    }

    /* renamed from: d */
    public final Size m53142d(ImageOutputConfig imageOutputConfig) {
        return m53138a(imageOutputConfig.mo3947J(null), imageOutputConfig.mo3944B(0), this.f45162b, this.f45161a);
    }

    /* renamed from: f */
    public List m53143f(List list, InterfaceC1010a3 interfaceC1010a3) {
        if (list.isEmpty()) {
            return list;
        }
        ArrayList<Size> arrayList = new ArrayList(list);
        Collections.sort(arrayList, new C1097d(true));
        ArrayList arrayList2 = new ArrayList();
        ImageOutputConfig imageOutputConfig = (ImageOutputConfig) interfaceC1010a3;
        Size sizeMo3949e = imageOutputConfig.mo3949e(null);
        Size size = (Size) arrayList.get(0);
        if (sizeMo3949e == null || AbstractC19013c.m60979c(size) < AbstractC19013c.m60979c(sizeMo3949e)) {
            sizeMo3949e = size;
        }
        Size sizeM53142d = m53142d(imageOutputConfig);
        Size size2 = AbstractC19013c.f55385c;
        int iM60979c = AbstractC19013c.m60979c(size2);
        if (AbstractC19013c.m60979c(sizeMo3949e) < iM60979c) {
            size2 = AbstractC19013c.f55383a;
        } else if (sizeM53142d != null && AbstractC19013c.m60979c(sizeM53142d) < iM60979c) {
            size2 = sizeM53142d;
        }
        for (Size size3 : arrayList) {
            if (AbstractC19013c.m60979c(size3) <= AbstractC19013c.m60979c(sizeMo3949e) && AbstractC19013c.m60979c(size3) >= AbstractC19013c.m60979c(size2) && !arrayList2.contains(size3)) {
                arrayList2.add(size3);
            }
        }
        if (arrayList2.isEmpty()) {
            throw new IllegalArgumentException("All supported output sizes are filtered out according to current resolution selection settings. \nminSize = " + size2 + "\nmaxSize = " + sizeMo3949e + "\ninitial size list: " + arrayList);
        }
        Rational rationalM53141c = m53141c(imageOutputConfig, arrayList2);
        if (sizeM53142d == null) {
            sizeM53142d = imageOutputConfig.mo3946F(null);
        }
        ArrayList arrayList3 = new ArrayList();
        new HashMap();
        if (rationalM53141c == null) {
            arrayList3.addAll(arrayList2);
            if (sizeM53142d != null) {
                C15245i.m53129q(arrayList3, sizeM53142d, true);
                return arrayList3;
            }
        } else {
            Map mapM53127o = C15245i.m53127o(arrayList2);
            if (sizeM53142d != null) {
                Iterator it = mapM53127o.keySet().iterator();
                while (it.hasNext()) {
                    C15245i.m53129q((List) mapM53127o.get((Rational) it.next()), sizeM53142d, true);
                }
            }
            ArrayList arrayList4 = new ArrayList(mapM53127o.keySet());
            Collections.sort(arrayList4, new AbstractC1094a.a(rationalM53141c, this.f45163c));
            Iterator it2 = arrayList4.iterator();
            while (it2.hasNext()) {
                for (Size size4 : (List) mapM53127o.get((Rational) it2.next())) {
                    if (!arrayList3.contains(size4)) {
                        arrayList3.add(size4);
                    }
                }
            }
        }
        return arrayList3;
    }
}
