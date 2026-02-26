package retrofit2;

import java.lang.reflect.Method;
import java.lang.reflect.Type;

/* renamed from: retrofit2.w */
/* loaded from: classes6.dex */
public abstract class AbstractC20802w {
    /* renamed from: b */
    public static AbstractC20802w m66622b(C20801v c20801v, Method method) {
        C20799t c20799tM66586b = C20799t.m66586b(c20801v, method);
        Type genericReturnType = method.getGenericReturnType();
        if (AbstractC20803x.m66632j(genericReturnType)) {
            throw AbstractC20803x.m66635m(method, "Method return type must not include a type variable or wildcard: %s", genericReturnType);
        }
        if (genericReturnType != Void.TYPE) {
            return AbstractC20790k.m66542f(c20801v, method, c20799tM66586b);
        }
        throw AbstractC20803x.m66635m(method, "Service methods cannot return void.", new Object[0]);
    }

    /* renamed from: a */
    public abstract Object mo66543a(Object[] objArr);
}
