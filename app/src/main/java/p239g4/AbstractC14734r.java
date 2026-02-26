package p239g4;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.os.Build;
import android.util.Property;
import android.view.View;
import androidx.core.view.ViewCompat;
import java.lang.reflect.InvocationTargetException;

/* renamed from: g4.r */
/* loaded from: classes3.dex */
public abstract class AbstractC14734r {

    /* renamed from: a */
    public static final AbstractC14740x f43602a;

    /* renamed from: b */
    public static final Property f43603b;

    /* renamed from: c */
    public static final Property f43604c;

    /* renamed from: g4.r$a */
    public static class a extends Property {
        public a(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Float get(View view) {
            return Float.valueOf(AbstractC14734r.m51852c(view));
        }

        @Override // android.util.Property
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(View view, Float f11) {
            AbstractC14734r.m51856g(view, f11.floatValue());
        }
    }

    /* renamed from: g4.r$b */
    public static class b extends Property {
        public b(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Rect get(View view) {
            return ViewCompat.m7303z(view);
        }

        @Override // android.util.Property
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(View view, Rect rect) {
            ViewCompat.m7212I0(view, rect);
        }
    }

    static {
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 29) {
            f43602a = new C14739w();
        } else if (i11 >= 23) {
            f43602a = new C14738v();
        } else if (i11 >= 22) {
            f43602a = new C14737u();
        } else {
            f43602a = new C14736t();
        }
        f43603b = new a(Float.class, "translationAlpha");
        f43604c = new b(Rect.class, "clipBounds");
    }

    /* renamed from: a */
    public static void m51850a(View view) {
        f43602a.mo51864a(view);
    }

    /* renamed from: b */
    public static InterfaceC14733q m51851b(View view) {
        return new C14732p(view);
    }

    /* renamed from: c */
    public static float m51852c(View view) {
        return f43602a.mo51865c(view);
    }

    /* renamed from: d */
    public static InterfaceC14742z m51853d(View view) {
        return new C14741y(view);
    }

    /* renamed from: e */
    public static void m51854e(View view) {
        f43602a.mo51866d(view);
    }

    /* renamed from: f */
    public static void m51855f(View view, int i11, int i12, int i13, int i14) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        f43602a.mo51870e(view, i11, i12, i13, i14);
    }

    /* renamed from: g */
    public static void m51856g(View view, float f11) {
        f43602a.mo51867f(view, f11);
    }

    /* renamed from: h */
    public static void m51857h(View view, int i11) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        f43602a.mo51871g(view, i11);
    }

    /* renamed from: i */
    public static void m51858i(View view, Matrix matrix) {
        f43602a.mo51868h(view, matrix);
    }

    /* renamed from: j */
    public static void m51859j(View view, Matrix matrix) {
        f43602a.mo51869i(view, matrix);
    }
}
