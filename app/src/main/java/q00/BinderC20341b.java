package q00;

import android.os.IBinder;
import d00.AbstractC13910m;
import java.lang.reflect.Field;
import q00.InterfaceC20340a;

/* renamed from: q00.b */
/* loaded from: classes.dex */
public final class BinderC20341b extends InterfaceC20340a.a {

    /* renamed from: a */
    public final Object f59897a;

    public BinderC20341b(Object obj) {
        this.f59897a = obj;
    }

    /* renamed from: C2 */
    public static Object m65072C2(InterfaceC20340a interfaceC20340a) throws SecurityException {
        if (interfaceC20340a instanceof BinderC20341b) {
            return ((BinderC20341b) interfaceC20340a).f59897a;
        }
        IBinder iBinderAsBinder = interfaceC20340a.asBinder();
        Field[] declaredFields = iBinderAsBinder.getClass().getDeclaredFields();
        Field field = null;
        int i11 = 0;
        for (Field field2 : declaredFields) {
            if (!field2.isSynthetic()) {
                i11++;
                field = field2;
            }
        }
        if (i11 != 1) {
            int length = declaredFields.length;
            StringBuilder sb2 = new StringBuilder(String.valueOf(length).length() + 53);
            sb2.append("Unexpected number of IObjectWrapper declared fields: ");
            sb2.append(length);
            throw new IllegalArgumentException(sb2.toString());
        }
        AbstractC13910m.m49335l(field);
        if (field.isAccessible()) {
            throw new IllegalArgumentException("IObjectWrapper declared field not private!");
        }
        field.setAccessible(true);
        try {
            return field.get(iBinderAsBinder);
        } catch (IllegalAccessException e11) {
            throw new IllegalArgumentException("Could not access the field in remoteBinder.", e11);
        } catch (NullPointerException e12) {
            throw new IllegalArgumentException("Binder object is null.", e12);
        }
    }

    /* renamed from: D2 */
    public static InterfaceC20340a m65073D2(Object obj) {
        return new BinderC20341b(obj);
    }
}
