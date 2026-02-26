package p598s2;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.CancellationSignal;
import android.os.ParcelFileDescriptor;
import android.system.ErrnoException;
import android.system.Os;
import android.system.OsConstants;
import android.util.Log;
import androidx.core.content.res.FontResourcesParserCompat;
import androidx.core.provider.FontsContractCompat;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* renamed from: s2.g */
/* loaded from: classes3.dex */
public class C21378g extends AbstractC21383l {

    /* renamed from: b */
    public static Class f63328b = null;

    /* renamed from: c */
    public static Constructor f63329c = null;

    /* renamed from: d */
    public static Method f63330d = null;

    /* renamed from: e */
    public static Method f63331e = null;

    /* renamed from: f */
    public static boolean f63332f = false;

    /* renamed from: h */
    public static boolean m68621h(Object obj, String str, int i11, boolean z11) throws NoSuchMethodException, ClassNotFoundException, SecurityException {
        m68623k();
        try {
        } catch (IllegalAccessException | InvocationTargetException e11) {
            e = e11;
        }
        try {
            return ((Boolean) f63330d.invoke(obj, str, Integer.valueOf(i11), Boolean.valueOf(z11))).booleanValue();
        } catch (InvocationTargetException e12) {
            e = e12;
            throw new RuntimeException(e);
        }
    }

    /* renamed from: i */
    private static Typeface m68622i(Object obj) throws NoSuchMethodException, ClassNotFoundException, SecurityException, ArrayIndexOutOfBoundsException, IllegalArgumentException, NegativeArraySizeException {
        Object objNewInstance;
        m68623k();
        try {
            objNewInstance = Array.newInstance((Class<?>) f63328b, 1);
            Array.set(objNewInstance, 0, obj);
        } catch (IllegalAccessException | InvocationTargetException e11) {
            e = e11;
        }
        try {
            return (Typeface) f63331e.invoke(null, objNewInstance);
        } catch (InvocationTargetException e12) {
            e = e12;
            throw new RuntimeException(e);
        }
    }

    /* renamed from: k */
    public static void m68623k() throws NoSuchMethodException, ClassNotFoundException, SecurityException {
        Method method;
        Class<?> cls;
        Method method2;
        if (f63332f) {
            return;
        }
        f63332f = true;
        Constructor<?> constructor = null;
        try {
            cls = Class.forName("android.graphics.FontFamily");
            Constructor<?> constructor2 = cls.getConstructor(null);
            method2 = cls.getMethod("addFontWeightStyle", String.class, Integer.TYPE, Boolean.TYPE);
            method = Typeface.class.getMethod("createFromFamiliesWithDefault", Array.newInstance(cls, 1).getClass());
            constructor = constructor2;
        } catch (ClassNotFoundException | NoSuchMethodException e11) {
            Log.e("TypefaceCompatApi21Impl", e11.getClass().getName(), e11);
            method = null;
            cls = null;
            method2 = null;
        }
        f63329c = constructor;
        f63328b = cls;
        f63330d = method2;
        f63331e = method;
    }

    /* renamed from: l */
    private static Object m68624l() throws NoSuchMethodException, ClassNotFoundException, SecurityException {
        m68623k();
        try {
            return f63329c.newInstance(null);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException e11) {
            throw new RuntimeException(e11);
        }
    }

    @Override // p598s2.AbstractC21383l
    /* renamed from: a */
    public Typeface mo68625a(Context context, FontResourcesParserCompat.C1573c c1573c, Resources resources, int i11) throws NoSuchMethodException, ClassNotFoundException, SecurityException {
        Object objM68624l = m68624l();
        for (FontResourcesParserCompat.C1574d c1574d : c1573c.m6988a()) {
            File fileM68661e = AbstractC21384m.m68661e(context);
            if (fileM68661e == null) {
                return null;
            }
            try {
                if (!AbstractC21384m.m68659c(fileM68661e, resources, c1574d.m6990b())) {
                    return null;
                }
                if (!m68621h(objM68624l, fileM68661e.getPath(), c1574d.m6993e(), c1574d.m6994f())) {
                    return null;
                }
                fileM68661e.delete();
            } catch (RuntimeException unused) {
                return null;
            } finally {
                fileM68661e.delete();
            }
        }
        return m68622i(objM68624l);
    }

    @Override // p598s2.AbstractC21383l
    /* renamed from: b */
    public Typeface mo68626b(Context context, CancellationSignal cancellationSignal, FontsContractCompat.C1600b[] c1600bArr, int i11) throws IOException {
        Typeface typefaceM68652c;
        if (c1600bArr.length < 1) {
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
                File fileM68627j = m68627j(parcelFileDescriptorOpenFileDescriptor);
                if (fileM68627j == null || !fileM68627j.canRead()) {
                    FileInputStream fileInputStream = new FileInputStream(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
                    try {
                        typefaceM68652c = super.m68652c(context, fileInputStream);
                        fileInputStream.close();
                    } finally {
                    }
                } else {
                    typefaceM68652c = Typeface.createFromFile(fileM68627j);
                }
                parcelFileDescriptorOpenFileDescriptor.close();
                return typefaceM68652c;
            } finally {
            }
        } catch (IOException unused) {
            return null;
        }
    }

    /* renamed from: j */
    public final File m68627j(ParcelFileDescriptor parcelFileDescriptor) throws ErrnoException {
        try {
            String str = Os.readlink("/proc/self/fd/" + parcelFileDescriptor.getFd());
            if (OsConstants.S_ISREG(Os.stat(str).st_mode)) {
                return new File(str);
            }
        } catch (ErrnoException unused) {
        }
        return null;
    }
}
