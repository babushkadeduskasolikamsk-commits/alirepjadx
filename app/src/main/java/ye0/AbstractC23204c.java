package ye0;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.HashMap;
import java.util.Map;

/* renamed from: ye0.c */
/* loaded from: classes6.dex */
public abstract class AbstractC23204c {

    /* renamed from: a */
    public static Map f69150a = new HashMap();

    /* renamed from: a */
    public static Field m73534a(Class cls, String str, boolean z11) throws NoSuchFieldException, SecurityException {
        Field field;
        Field declaredField;
        String strM73535b = m73535b(cls, str);
        synchronized (f69150a) {
            field = (Field) f69150a.get(strM73535b);
        }
        if (field != null) {
            if (z11 && !field.isAccessible()) {
                field.setAccessible(true);
            }
            return field;
        }
        while (cls != null) {
            try {
                declaredField = cls.getDeclaredField(str);
            } catch (NoSuchFieldException unused) {
            }
            if (!Modifier.isPublic(declaredField.getModifiers())) {
                if (z11) {
                    declaredField.setAccessible(true);
                } else {
                    continue;
                    cls = cls.getSuperclass();
                }
            }
            synchronized (f69150a) {
                f69150a.put(strM73535b, declaredField);
            }
            return declaredField;
        }
        return null;
    }

    /* renamed from: b */
    public static String m73535b(Class cls, String str) {
        return cls.toString() + "#" + str;
    }
}
