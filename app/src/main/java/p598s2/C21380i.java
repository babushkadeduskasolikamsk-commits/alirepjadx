package p598s2;

import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.fonts.FontVariationAxis;
import android.os.CancellationSignal;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import androidx.core.content.res.FontResourcesParserCompat;
import androidx.core.provider.FontsContractCompat;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.Map;

/* renamed from: s2.i */
/* loaded from: classes3.dex */
public class C21380i extends C21378g {

    /* renamed from: g */
    public final Class f63337g;

    /* renamed from: h */
    public final Constructor f63338h;

    /* renamed from: i */
    public final Method f63339i;

    /* renamed from: j */
    public final Method f63340j;

    /* renamed from: k */
    public final Method f63341k;

    /* renamed from: l */
    public final Method f63342l;

    /* renamed from: m */
    public final Method f63343m;

    public C21380i() {
        Class clsM68644v;
        Constructor constructorM68645w;
        Method methodM68641s;
        Method methodM68642t;
        Method methodM68646x;
        Method methodM68640r;
        Method methodMo68643u;
        try {
            clsM68644v = m68644v();
            constructorM68645w = m68645w(clsM68644v);
            methodM68641s = m68641s(clsM68644v);
            methodM68642t = m68642t(clsM68644v);
            methodM68646x = m68646x(clsM68644v);
            methodM68640r = m68640r(clsM68644v);
            methodMo68643u = mo68643u(clsM68644v);
        } catch (ClassNotFoundException | NoSuchMethodException e11) {
            Log.e("TypefaceCompatApi26Impl", "Unable to collect necessary methods for class " + e11.getClass().getName(), e11);
            clsM68644v = null;
            constructorM68645w = null;
            methodM68641s = null;
            methodM68642t = null;
            methodM68646x = null;
            methodM68640r = null;
            methodMo68643u = null;
        }
        this.f63337g = clsM68644v;
        this.f63338h = constructorM68645w;
        this.f63339i = methodM68641s;
        this.f63340j = methodM68642t;
        this.f63341k = methodM68646x;
        this.f63342l = methodM68640r;
        this.f63343m = methodMo68643u;
    }

    @Override // p598s2.C21378g, p598s2.AbstractC21383l
    /* renamed from: a */
    public Typeface mo68625a(Context context, FontResourcesParserCompat.C1573c c1573c, Resources resources, int i11) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (!m68639q()) {
            return super.mo68625a(context, c1573c, resources, i11);
        }
        Object objM68634l = m68634l();
        if (objM68634l == null) {
            return null;
        }
        FontResourcesParserCompat.C1574d[] c1574dArrM6988a = c1573c.m6988a();
        int length = c1574dArrM6988a.length;
        int i12 = 0;
        while (i12 < length) {
            FontResourcesParserCompat.C1574d c1574d = c1574dArrM6988a[i12];
            String strM6989a = c1574d.m6989a();
            int iM6991c = c1574d.m6991c();
            int iM6993e = c1574d.m6993e();
            boolean zM6994f = c1574d.m6994f();
            Context context2 = context;
            if (!m68636n(context2, objM68634l, strM6989a, iM6991c, iM6993e, zM6994f ? 1 : 0, FontVariationAxis.fromFontVariationSettings(c1574d.m6992d()))) {
                m68635m(objM68634l);
                return null;
            }
            i12++;
            context = context2;
        }
        if (m68638p(objM68634l)) {
            return mo68633i(objM68634l);
        }
        return null;
    }

    @Override // p598s2.C21378g, p598s2.AbstractC21383l
    /* renamed from: b */
    public Typeface mo68626b(Context context, CancellationSignal cancellationSignal, FontsContractCompat.C1600b[] c1600bArr, int i11) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        Typeface typefaceMo68633i;
        Object obj;
        if (c1600bArr.length < 1) {
            return null;
        }
        if (m68639q()) {
            Map mapM68664h = AbstractC21384m.m68664h(context, c1600bArr, cancellationSignal);
            Object objM68634l = m68634l();
            if (objM68634l == null) {
                return null;
            }
            int length = c1600bArr.length;
            int i12 = 0;
            boolean z11 = false;
            while (i12 < length) {
                FontsContractCompat.C1600b c1600b = c1600bArr[i12];
                ByteBuffer byteBuffer = (ByteBuffer) mapM68664h.get(c1600b.m7115d());
                if (byteBuffer == null) {
                    obj = objM68634l;
                } else {
                    boolean zM68637o = m68637o(objM68634l, byteBuffer, c1600b.m7114c(), c1600b.m7116e(), c1600b.m7117f() ? 1 : 0);
                    obj = objM68634l;
                    if (!zM68637o) {
                        m68635m(obj);
                        return null;
                    }
                    z11 = true;
                }
                i12++;
                objM68634l = obj;
            }
            Object obj2 = objM68634l;
            if (!z11) {
                m68635m(obj2);
                return null;
            }
            if (m68638p(obj2) && (typefaceMo68633i = mo68633i(obj2)) != null) {
                return Typeface.create(typefaceMo68633i, i11);
            }
            return null;
        }
        FontsContractCompat.C1600b c1600bMo68648g = mo68648g(c1600bArr, i11);
        try {
            ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(c1600bMo68648g.m7115d(), "r", cancellationSignal);
            if (parcelFileDescriptorOpenFileDescriptor == null) {
                if (parcelFileDescriptorOpenFileDescriptor != null) {
                    parcelFileDescriptorOpenFileDescriptor.close();
                }
                return null;
            }
            try {
                Typeface typefaceBuild = new Typeface.Builder(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor()).setWeight(c1600bMo68648g.m7116e()).setItalic(c1600bMo68648g.m7117f()).build();
                parcelFileDescriptorOpenFileDescriptor.close();
                return typefaceBuild;
            } finally {
            }
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // p598s2.AbstractC21383l
    /* renamed from: d */
    public Typeface mo68632d(Context context, Resources resources, int i11, String str, int i12) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (!m68639q()) {
            return super.mo68632d(context, resources, i11, str, i12);
        }
        Object objM68634l = m68634l();
        if (objM68634l == null) {
            return null;
        }
        if (!m68636n(context, objM68634l, str, 0, -1, -1, null)) {
            m68635m(objM68634l);
            return null;
        }
        if (m68638p(objM68634l)) {
            return mo68633i(objM68634l);
        }
        return null;
    }

    /* renamed from: i */
    public Typeface mo68633i(Object obj) throws ArrayIndexOutOfBoundsException, IllegalArgumentException, NegativeArraySizeException {
        try {
            Object objNewInstance = Array.newInstance((Class<?>) this.f63337g, 1);
            Array.set(objNewInstance, 0, obj);
            return (Typeface) this.f63343m.invoke(null, objNewInstance, -1, -1);
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return null;
        }
    }

    /* renamed from: l */
    public final Object m68634l() {
        try {
            return this.f63338h.newInstance(null);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            return null;
        }
    }

    /* renamed from: m */
    public final void m68635m(Object obj) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        try {
            this.f63342l.invoke(obj, null);
        } catch (IllegalAccessException | InvocationTargetException unused) {
        }
    }

    /* renamed from: n */
    public final boolean m68636n(Context context, Object obj, String str, int i11, int i12, int i13, FontVariationAxis[] fontVariationAxisArr) {
        try {
            return ((Boolean) this.f63339i.invoke(obj, context.getAssets(), str, 0, Boolean.FALSE, Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13), fontVariationAxisArr)).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    /* renamed from: o */
    public final boolean m68637o(Object obj, ByteBuffer byteBuffer, int i11, int i12, int i13) {
        try {
            return ((Boolean) this.f63340j.invoke(obj, byteBuffer, Integer.valueOf(i11), null, Integer.valueOf(i12), Integer.valueOf(i13))).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    /* renamed from: p */
    public final boolean m68638p(Object obj) {
        try {
            return ((Boolean) this.f63341k.invoke(obj, null)).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    /* renamed from: q */
    public final boolean m68639q() {
        return this.f63339i != null;
    }

    /* renamed from: r */
    public Method m68640r(Class cls) {
        return cls.getMethod("abortCreation", null);
    }

    /* renamed from: s */
    public Method m68641s(Class cls) {
        Class<?> cls2 = Integer.TYPE;
        return cls.getMethod("addFontFromAssetManager", AssetManager.class, String.class, cls2, Boolean.TYPE, cls2, cls2, cls2, FontVariationAxis[].class);
    }

    /* renamed from: t */
    public Method m68642t(Class cls) {
        Class<?> cls2 = Integer.TYPE;
        return cls.getMethod("addFontFromBuffer", ByteBuffer.class, cls2, FontVariationAxis[].class, cls2, cls2);
    }

    /* renamed from: u */
    public Method mo68643u(Class cls) throws NoSuchMethodException, SecurityException {
        Class cls2 = Integer.TYPE;
        Method declaredMethod = Typeface.class.getDeclaredMethod("createFromFamiliesWithDefault", Array.newInstance((Class<?>) cls, 1).getClass(), cls2, cls2);
        declaredMethod.setAccessible(true);
        return declaredMethod;
    }

    /* renamed from: v */
    public Class m68644v() {
        return Class.forName("android.graphics.FontFamily");
    }

    /* renamed from: w */
    public Constructor m68645w(Class cls) {
        return cls.getConstructor(null);
    }

    /* renamed from: x */
    public Method m68646x(Class cls) {
        return cls.getMethod("freeze", null);
    }
}
