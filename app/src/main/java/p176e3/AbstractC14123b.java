package p176e3;

import android.graphics.Rect;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

/* renamed from: e3.b */
/* loaded from: classes3.dex */
public abstract class AbstractC14123b {

    /* renamed from: e3.b$a */
    public interface a {
        /* renamed from: a */
        void mo49932a(Object obj, Rect rect);
    }

    /* renamed from: e3.b$b */
    public interface b {
        /* renamed from: a */
        Object mo49934a(Object obj, int i11);

        /* renamed from: b */
        int mo49935b(Object obj);
    }

    /* renamed from: e3.b$c */
    public static class c implements Comparator {

        /* renamed from: a */
        public final Rect f41747a = new Rect();

        /* renamed from: b */
        public final Rect f41748b = new Rect();

        /* renamed from: c */
        public final boolean f41749c;

        /* renamed from: d */
        public final a f41750d;

        public c(boolean z11, a aVar) {
            this.f41749c = z11;
            this.f41750d = aVar;
        }

        @Override // java.util.Comparator
        public int compare(Object obj, Object obj2) {
            Rect rect = this.f41747a;
            Rect rect2 = this.f41748b;
            this.f41750d.mo49932a(obj, rect);
            this.f41750d.mo49932a(obj2, rect2);
            int i11 = rect.top;
            int i12 = rect2.top;
            if (i11 < i12) {
                return -1;
            }
            if (i11 > i12) {
                return 1;
            }
            int i13 = rect.left;
            int i14 = rect2.left;
            if (i13 < i14) {
                return this.f41749c ? 1 : -1;
            }
            if (i13 > i14) {
                return this.f41749c ? -1 : 1;
            }
            int i15 = rect.bottom;
            int i16 = rect2.bottom;
            if (i15 < i16) {
                return -1;
            }
            if (i15 > i16) {
                return 1;
            }
            int i17 = rect.right;
            int i18 = rect2.right;
            if (i17 < i18) {
                return this.f41749c ? 1 : -1;
            }
            if (i17 > i18) {
                return this.f41749c ? -1 : 1;
            }
            return 0;
        }
    }

    /* renamed from: a */
    public static boolean m49938a(int i11, Rect rect, Rect rect2, Rect rect3) {
        boolean zM49939b = m49939b(i11, rect, rect2);
        if (m49939b(i11, rect, rect3) || !zM49939b) {
            return false;
        }
        return !m49947j(i11, rect, rect3) || i11 == 17 || i11 == 66 || m49948k(i11, rect, rect2) < m49950m(i11, rect, rect3);
    }

    /* renamed from: b */
    public static boolean m49939b(int i11, Rect rect, Rect rect2) {
        if (i11 != 17) {
            if (i11 != 33) {
                if (i11 != 66) {
                    if (i11 != 130) {
                        throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                    }
                }
            }
            return rect2.right >= rect.left && rect2.left <= rect.right;
        }
        return rect2.bottom >= rect.top && rect2.top <= rect.bottom;
    }

    /* renamed from: c */
    public static Object m49940c(Object obj, b bVar, a aVar, Object obj2, Rect rect, int i11) {
        Rect rect2 = new Rect(rect);
        if (i11 == 17) {
            rect2.offset(rect.width() + 1, 0);
        } else if (i11 == 33) {
            rect2.offset(0, rect.height() + 1);
        } else if (i11 == 66) {
            rect2.offset(-(rect.width() + 1), 0);
        } else {
            if (i11 != 130) {
                throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
            }
            rect2.offset(0, -(rect.height() + 1));
        }
        int iMo49935b = bVar.mo49935b(obj);
        Rect rect3 = new Rect();
        Object obj3 = null;
        for (int i12 = 0; i12 < iMo49935b; i12++) {
            Object objMo49934a = bVar.mo49934a(obj, i12);
            if (objMo49934a != obj2) {
                aVar.mo49932a(objMo49934a, rect3);
                if (m49945h(i11, rect, rect3, rect2)) {
                    rect2.set(rect3);
                    obj3 = objMo49934a;
                }
            }
        }
        return obj3;
    }

    /* renamed from: d */
    public static Object m49941d(Object obj, b bVar, a aVar, Object obj2, int i11, boolean z11, boolean z12) {
        int iMo49935b = bVar.mo49935b(obj);
        ArrayList arrayList = new ArrayList(iMo49935b);
        for (int i12 = 0; i12 < iMo49935b; i12++) {
            arrayList.add(bVar.mo49934a(obj, i12));
        }
        Collections.sort(arrayList, new c(z11, aVar));
        if (i11 == 1) {
            return m49943f(obj2, arrayList, z12);
        }
        if (i11 == 2) {
            return m49942e(obj2, arrayList, z12);
        }
        throw new IllegalArgumentException("direction must be one of {FOCUS_FORWARD, FOCUS_BACKWARD}.");
    }

    /* renamed from: e */
    public static Object m49942e(Object obj, ArrayList arrayList, boolean z11) {
        int size = arrayList.size();
        int iLastIndexOf = (obj == null ? -1 : arrayList.lastIndexOf(obj)) + 1;
        if (iLastIndexOf < size) {
            return arrayList.get(iLastIndexOf);
        }
        if (!z11 || size <= 0) {
            return null;
        }
        return arrayList.get(0);
    }

    /* renamed from: f */
    public static Object m49943f(Object obj, ArrayList arrayList, boolean z11) {
        int size = arrayList.size();
        int iIndexOf = (obj == null ? size : arrayList.indexOf(obj)) - 1;
        if (iIndexOf >= 0) {
            return arrayList.get(iIndexOf);
        }
        if (!z11 || size <= 0) {
            return null;
        }
        return arrayList.get(size - 1);
    }

    /* renamed from: g */
    public static int m49944g(int i11, int i12) {
        return (i11 * 13 * i11) + (i12 * i12);
    }

    /* renamed from: h */
    public static boolean m49945h(int i11, Rect rect, Rect rect2, Rect rect3) {
        if (!m49946i(rect, rect2, i11)) {
            return false;
        }
        if (m49946i(rect, rect3, i11) && !m49938a(i11, rect, rect2, rect3)) {
            return !m49938a(i11, rect, rect3, rect2) && m49944g(m49948k(i11, rect, rect2), m49952o(i11, rect, rect2)) < m49944g(m49948k(i11, rect, rect3), m49952o(i11, rect, rect3));
        }
        return true;
    }

    /* renamed from: i */
    public static boolean m49946i(Rect rect, Rect rect2, int i11) {
        if (i11 == 17) {
            int i12 = rect.right;
            int i13 = rect2.right;
            return (i12 > i13 || rect.left >= i13) && rect.left > rect2.left;
        }
        if (i11 == 33) {
            int i14 = rect.bottom;
            int i15 = rect2.bottom;
            return (i14 > i15 || rect.top >= i15) && rect.top > rect2.top;
        }
        if (i11 == 66) {
            int i16 = rect.left;
            int i17 = rect2.left;
            return (i16 < i17 || rect.right <= i17) && rect.right < rect2.right;
        }
        if (i11 != 130) {
            throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
        }
        int i18 = rect.top;
        int i19 = rect2.top;
        return (i18 < i19 || rect.bottom <= i19) && rect.bottom < rect2.bottom;
    }

    /* renamed from: j */
    public static boolean m49947j(int i11, Rect rect, Rect rect2) {
        if (i11 == 17) {
            return rect.left >= rect2.right;
        }
        if (i11 == 33) {
            return rect.top >= rect2.bottom;
        }
        if (i11 == 66) {
            return rect.right <= rect2.left;
        }
        if (i11 == 130) {
            return rect.bottom <= rect2.top;
        }
        throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
    }

    /* renamed from: k */
    public static int m49948k(int i11, Rect rect, Rect rect2) {
        return Math.max(0, m49949l(i11, rect, rect2));
    }

    /* renamed from: l */
    public static int m49949l(int i11, Rect rect, Rect rect2) {
        int i12;
        int i13;
        if (i11 == 17) {
            i12 = rect.left;
            i13 = rect2.right;
        } else if (i11 == 33) {
            i12 = rect.top;
            i13 = rect2.bottom;
        } else if (i11 == 66) {
            i12 = rect2.left;
            i13 = rect.right;
        } else {
            if (i11 != 130) {
                throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
            }
            i12 = rect2.top;
            i13 = rect.bottom;
        }
        return i12 - i13;
    }

    /* renamed from: m */
    public static int m49950m(int i11, Rect rect, Rect rect2) {
        return Math.max(1, m49951n(i11, rect, rect2));
    }

    /* renamed from: n */
    public static int m49951n(int i11, Rect rect, Rect rect2) {
        int i12;
        int i13;
        if (i11 == 17) {
            i12 = rect.left;
            i13 = rect2.left;
        } else if (i11 == 33) {
            i12 = rect.top;
            i13 = rect2.top;
        } else if (i11 == 66) {
            i12 = rect2.right;
            i13 = rect.right;
        } else {
            if (i11 != 130) {
                throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
            }
            i12 = rect2.bottom;
            i13 = rect.bottom;
        }
        return i12 - i13;
    }

    /* renamed from: o */
    public static int m49952o(int i11, Rect rect, Rect rect2) {
        if (i11 != 17) {
            if (i11 != 33) {
                if (i11 != 66) {
                    if (i11 != 130) {
                        throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                    }
                }
            }
            return Math.abs((rect.left + (rect.width() / 2)) - (rect2.left + (rect2.width() / 2)));
        }
        return Math.abs((rect.top + (rect.height() / 2)) - (rect2.top + (rect2.height() / 2)));
    }
}
