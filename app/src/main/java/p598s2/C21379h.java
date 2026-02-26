package p598s2;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.CancellationSignal;
import android.util.Log;
import androidx.collection.C1390g0;
import androidx.core.content.res.FontResourcesParserCompat;
import androidx.core.provider.FontsContractCompat;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.List;

/* renamed from: s2.h */
/* loaded from: classes3.dex */
public class C21379h extends AbstractC21383l {

    /* renamed from: b */
    public static final Class f63333b;

    /* renamed from: c */
    public static final Constructor f63334c;

    /* renamed from: d */
    public static final Method f63335d;

    /* renamed from: e */
    public static final Method f63336e;

    static {
        Class<?> cls;
        Method method;
        Method method2;
        Constructor<?> constructor = null;
        try {
            cls = Class.forName("android.graphics.FontFamily");
            Constructor<?> constructor2 = cls.getConstructor(null);
            Class<?> cls2 = Integer.TYPE;
            method2 = cls.getMethod("addFontWeightStyle", ByteBuffer.class, cls2, List.class, cls2, Boolean.TYPE);
            method = Typeface.class.getMethod("createFromFamiliesWithDefault", Array.newInstance(cls, 1).getClass());
            constructor = constructor2;
        } catch (ClassNotFoundException | NoSuchMethodException e11) {
            Log.e("TypefaceCompatApi24Impl", e11.getClass().getName(), e11);
            cls = null;
            method = null;
            method2 = null;
        }
        f63334c = constructor;
        f63333b = cls;
        f63335d = method2;
        f63336e = method;
    }

    /* renamed from: h */
    public static boolean m68628h(Object obj, ByteBuffer byteBuffer, int i11, int i12, boolean z11) {
        try {
            return ((Boolean) f63335d.invoke(obj, byteBuffer, Integer.valueOf(i11), null, Integer.valueOf(i12), Boolean.valueOf(z11))).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    /* renamed from: i */
    private static Typeface m68629i(Object obj) throws ArrayIndexOutOfBoundsException, IllegalArgumentException, NegativeArraySizeException {
        try {
            Object objNewInstance = Array.newInstance((Class<?>) f63333b, 1);
            Array.set(objNewInstance, 0, obj);
            return (Typeface) f63336e.invoke(null, objNewInstance);
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return null;
        }
    }

    /* renamed from: j */
    public static boolean m68630j() {
        return f63335d != null;
    }

    /* renamed from: k */
    private static Object m68631k() {
        try {
            return f63334c.newInstance(null);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            return null;
        }
    }

    @Override // p598s2.AbstractC21383l
    /* renamed from: a */
    public Typeface mo68625a(Context context, FontResourcesParserCompat.C1573c c1573c, Resources resources, int i11) {
        Object objM68631k = m68631k();
        if (objM68631k == null) {
            return null;
        }
        for (FontResourcesParserCompat.C1574d c1574d : c1573c.m6988a()) {
            ByteBuffer byteBufferM68658b = AbstractC21384m.m68658b(context, resources, c1574d.m6990b());
            if (byteBufferM68658b == null || !m68628h(objM68631k, byteBufferM68658b, c1574d.m6991c(), c1574d.m6993e(), c1574d.m6994f())) {
                return null;
            }
        }
        return m68629i(objM68631k);
    }

    @Override // p598s2.AbstractC21383l
    /* renamed from: b */
    public Typeface mo68626b(Context context, CancellationSignal cancellationSignal, FontsContractCompat.C1600b[] c1600bArr, int i11) throws IOException, ArrayIndexOutOfBoundsException, IllegalArgumentException, NegativeArraySizeException {
        Object objM68631k = m68631k();
        if (objM68631k == null) {
            return null;
        }
        C1390g0 c1390g0 = new C1390g0();
        for (FontsContractCompat.C1600b c1600b : c1600bArr) {
            Uri uriM7115d = c1600b.m7115d();
            ByteBuffer byteBufferM68662f = (ByteBuffer) c1390g0.get(uriM7115d);
            if (byteBufferM68662f == null) {
                byteBufferM68662f = AbstractC21384m.m68662f(context, cancellationSignal, uriM7115d);
                c1390g0.put(uriM7115d, byteBufferM68662f);
            }
            if (byteBufferM68662f == null || !m68628h(objM68631k, byteBufferM68662f, c1600b.m7114c(), c1600b.m7116e(), c1600b.m7117f())) {
                return null;
            }
        }
        Typeface typefaceM68629i = m68629i(objM68631k);
        if (typefaceM68629i == null) {
            return null;
        }
        return Typeface.create(typefaceM68629i, i11);
    }
}
