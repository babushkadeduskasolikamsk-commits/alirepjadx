package retrofit2;

import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;

/* renamed from: retrofit2.c */
/* loaded from: classes6.dex */
public interface InterfaceC20782c {

    /* renamed from: retrofit2.c$a */
    public static abstract class a {
        /* renamed from: b */
        public static Type m66528b(int i11, ParameterizedType parameterizedType) {
            return AbstractC20803x.m66629g(i11, parameterizedType);
        }

        /* renamed from: c */
        public static Class m66529c(Type type) {
            return AbstractC20803x.m66630h(type);
        }

        /* renamed from: a */
        public abstract InterfaceC20782c mo66530a(Type type, Annotation[] annotationArr, C20801v c20801v);
    }

    /* renamed from: a */
    Type mo66526a();

    /* renamed from: b */
    Object mo66527b(InterfaceC20781b interfaceC20781b);
}
