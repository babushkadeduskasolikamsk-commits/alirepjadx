package androidx.camera.video;

import android.util.Range;
import android.util.Rational;
import android.util.Size;
import androidx.camera.core.impl.utils.AbstractC1094a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p315j$.util.Objects;
import p405m1.AbstractC19013c;

/* renamed from: androidx.camera.video.l */
/* loaded from: classes3.dex */
public class C1328l {

    /* renamed from: b */
    public static final Map f4552b;

    /* renamed from: c */
    public static final Map f4553c;

    /* renamed from: a */
    public final Map f4554a = new HashMap();

    /* renamed from: androidx.camera.video.l$a */
    public static abstract class a {
        /* renamed from: c */
        public static a m5201c(AbstractC1324j abstractC1324j, int i11) {
            return new C1244d(abstractC1324j, i11);
        }

        /* renamed from: a */
        public abstract int mo4953a();

        /* renamed from: b */
        public abstract AbstractC1324j mo4954b();
    }

    static {
        HashMap map = new HashMap();
        f4552b = map;
        map.put(AbstractC1324j.f4542d, Range.create(2160, 4319));
        map.put(AbstractC1324j.f4541c, Range.create(1080, 1439));
        map.put(AbstractC1324j.f4540b, Range.create(720, 1079));
        map.put(AbstractC1324j.f4539a, Range.create(241, 719));
        HashMap map2 = new HashMap();
        f4553c = map2;
        map2.put(0, AbstractC1094a.f3857a);
        map2.put(1, AbstractC1094a.f3859c);
    }

    public C1328l(List list, Map map) {
        for (AbstractC1324j abstractC1324j : f4552b.keySet()) {
            this.f4554a.put(a.m5201c(abstractC1324j, -1), new ArrayList());
            Iterator it = f4553c.keySet().iterator();
            while (it.hasNext()) {
                this.f4554a.put(a.m5201c(abstractC1324j, ((Integer) it.next()).intValue()), new ArrayList());
            }
        }
        m5196b(map);
        m5197c(list);
        m5200h(map);
    }

    /* renamed from: a */
    public static /* synthetic */ int m5193a(int i11, Size size, Size size2) {
        return Math.abs(AbstractC19013c.m60979c(size) - i11) - Math.abs(AbstractC19013c.m60979c(size2) - i11);
    }

    /* renamed from: d */
    public static Integer m5194d(Size size) {
        for (Map.Entry entry : f4553c.entrySet()) {
            if (AbstractC1094a.m4306b(size, (Rational) entry.getValue(), AbstractC19013c.f55384b)) {
                return (Integer) entry.getKey();
            }
        }
        return null;
    }

    /* renamed from: e */
    public static AbstractC1324j m5195e(Size size) {
        for (Map.Entry entry : f4552b.entrySet()) {
            if (((Range) entry.getValue()).contains((Range) Integer.valueOf(size.getHeight()))) {
                return (AbstractC1324j) entry.getKey();
            }
        }
        return null;
    }

    /* renamed from: b */
    public final void m5196b(Map map) {
        for (Map.Entry entry : map.entrySet()) {
            List listM5198f = m5198f((AbstractC1324j) entry.getKey(), -1);
            Objects.requireNonNull(listM5198f);
            listM5198f.add((Size) entry.getValue());
        }
    }

    /* renamed from: c */
    public final void m5197c(List list) {
        Integer numM5194d;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Size size = (Size) it.next();
            AbstractC1324j abstractC1324jM5195e = m5195e(size);
            if (abstractC1324jM5195e != null && (numM5194d = m5194d(size)) != null) {
                List listM5198f = m5198f(abstractC1324jM5195e, numM5194d.intValue());
                Objects.requireNonNull(listM5198f);
                listM5198f.add(size);
            }
        }
    }

    /* renamed from: f */
    public final List m5198f(AbstractC1324j abstractC1324j, int i11) {
        return (List) this.f4554a.get(a.m5201c(abstractC1324j, i11));
    }

    /* renamed from: g */
    public List m5199g(AbstractC1324j abstractC1324j, int i11) {
        List listM5198f = m5198f(abstractC1324j, i11);
        return listM5198f != null ? new ArrayList(listM5198f) : new ArrayList(0);
    }

    /* renamed from: h */
    public final void m5200h(Map map) {
        for (Map.Entry entry : this.f4554a.entrySet()) {
            Size size = (Size) map.get(((a) entry.getKey()).mo4954b());
            if (size != null) {
                final int iM60979c = AbstractC19013c.m60979c(size);
                Collections.sort((List) entry.getValue(), new Comparator() { // from class: androidx.camera.video.k
                    @Override // java.util.Comparator
                    public final int compare(Object obj, Object obj2) {
                        return C1328l.m5193a(iM60979c, (Size) obj, (Size) obj2);
                    }
                });
            }
        }
    }
}
