package androidx.appcompat.app;

import android.content.res.Resources;
import android.os.Build;
import android.util.Log;
import android.util.LongSparseArray;
import java.lang.reflect.Field;
import java.util.Map;

/* renamed from: androidx.appcompat.app.r */
/* loaded from: classes3.dex */
public abstract class AbstractC0531r {

    /* renamed from: a */
    public static Field f1522a;

    /* renamed from: b */
    public static boolean f1523b;

    /* renamed from: c */
    public static Class f1524c;

    /* renamed from: d */
    public static boolean f1525d;

    /* renamed from: e */
    public static Field f1526e;

    /* renamed from: f */
    public static boolean f1527f;

    /* renamed from: g */
    public static Field f1528g;

    /* renamed from: h */
    public static boolean f1529h;

    /* renamed from: a */
    public static void m1577a(Resources resources) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 28) {
            return;
        }
        if (i11 >= 24) {
            m1580d(resources);
        } else if (i11 >= 23) {
            m1579c(resources);
        } else {
            m1578b(resources);
        }
    }

    /* renamed from: b */
    public static void m1578b(Resources resources) throws NoSuchFieldException, SecurityException {
        Map map;
        if (!f1523b) {
            try {
                Field declaredField = Resources.class.getDeclaredField("mDrawableCache");
                f1522a = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException e11) {
                Log.e("ResourcesFlusher", "Could not retrieve Resources#mDrawableCache field", e11);
            }
            f1523b = true;
        }
        Field field = f1522a;
        if (field != null) {
            try {
                map = (Map) field.get(resources);
            } catch (IllegalAccessException e12) {
                Log.e("ResourcesFlusher", "Could not retrieve value from Resources#mDrawableCache", e12);
                map = null;
            }
            if (map != null) {
                map.clear();
            }
        }
    }

    /* renamed from: c */
    public static void m1579c(Resources resources) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        Object obj;
        if (!f1523b) {
            try {
                Field declaredField = Resources.class.getDeclaredField("mDrawableCache");
                f1522a = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException e11) {
                Log.e("ResourcesFlusher", "Could not retrieve Resources#mDrawableCache field", e11);
            }
            f1523b = true;
        }
        Field field = f1522a;
        if (field != null) {
            try {
                obj = field.get(resources);
            } catch (IllegalAccessException e12) {
                Log.e("ResourcesFlusher", "Could not retrieve value from Resources#mDrawableCache", e12);
            }
        } else {
            obj = null;
        }
        if (obj == null) {
            return;
        }
        m1581e(obj);
    }

    /* renamed from: d */
    public static void m1580d(Resources resources) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        Object obj;
        if (!f1529h) {
            try {
                Field declaredField = Resources.class.getDeclaredField("mResourcesImpl");
                f1528g = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException e11) {
                Log.e("ResourcesFlusher", "Could not retrieve Resources#mResourcesImpl field", e11);
            }
            f1529h = true;
        }
        Field field = f1528g;
        if (field == null) {
            return;
        }
        Object obj2 = null;
        try {
            obj = field.get(resources);
        } catch (IllegalAccessException e12) {
            Log.e("ResourcesFlusher", "Could not retrieve value from Resources#mResourcesImpl", e12);
            obj = null;
        }
        if (obj == null) {
            return;
        }
        if (!f1523b) {
            try {
                Field declaredField2 = obj.getClass().getDeclaredField("mDrawableCache");
                f1522a = declaredField2;
                declaredField2.setAccessible(true);
            } catch (NoSuchFieldException e13) {
                Log.e("ResourcesFlusher", "Could not retrieve ResourcesImpl#mDrawableCache field", e13);
            }
            f1523b = true;
        }
        Field field2 = f1522a;
        if (field2 != null) {
            try {
                obj2 = field2.get(obj);
            } catch (IllegalAccessException e14) {
                Log.e("ResourcesFlusher", "Could not retrieve value from ResourcesImpl#mDrawableCache", e14);
            }
        }
        if (obj2 != null) {
            m1581e(obj2);
        }
    }

    /* renamed from: e */
    public static void m1581e(Object obj) throws NoSuchFieldException, SecurityException {
        LongSparseArray longSparseArray;
        if (!f1525d) {
            try {
                f1524c = Class.forName("android.content.res.ThemedResourceCache");
            } catch (ClassNotFoundException e11) {
                Log.e("ResourcesFlusher", "Could not find ThemedResourceCache class", e11);
            }
            f1525d = true;
        }
        Class cls = f1524c;
        if (cls == null) {
            return;
        }
        if (!f1527f) {
            try {
                Field declaredField = cls.getDeclaredField("mUnthemedEntries");
                f1526e = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException e12) {
                Log.e("ResourcesFlusher", "Could not retrieve ThemedResourceCache#mUnthemedEntries field", e12);
            }
            f1527f = true;
        }
        Field field = f1526e;
        if (field == null) {
            return;
        }
        try {
            longSparseArray = (LongSparseArray) field.get(obj);
        } catch (IllegalAccessException e13) {
            Log.e("ResourcesFlusher", "Could not retrieve value from ThemedResourceCache#mUnthemedEntries", e13);
            longSparseArray = null;
        }
        if (longSparseArray != null) {
            longSparseArray.clear();
        }
    }
}
