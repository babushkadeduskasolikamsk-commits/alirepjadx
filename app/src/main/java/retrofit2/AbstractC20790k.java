package retrofit2;

import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import kotlin.coroutines.Continuation;
import okhttp3.C19687a0;
import okhttp3.InterfaceC19693e;
import retrofit2.AbstractC20803x;

/* renamed from: retrofit2.k */
/* loaded from: classes6.dex */
public abstract class AbstractC20790k extends AbstractC20802w {

    /* renamed from: a */
    public final C20799t f61410a;

    /* renamed from: b */
    public final InterfaceC19693e.a f61411b;

    /* renamed from: c */
    public final InterfaceC20786g f61412c;

    /* renamed from: retrofit2.k$a */
    public static final class a extends AbstractC20790k {

        /* renamed from: d */
        public final InterfaceC20782c f61413d;

        public a(C20799t c20799t, InterfaceC19693e.a aVar, InterfaceC20786g interfaceC20786g, InterfaceC20782c interfaceC20782c) {
            super(c20799t, aVar, interfaceC20786g);
            this.f61413d = interfaceC20782c;
        }

        @Override // retrofit2.AbstractC20790k
        /* renamed from: c */
        public Object mo66544c(InterfaceC20781b interfaceC20781b, Object[] objArr) {
            return this.f61413d.mo66527b(interfaceC20781b);
        }
    }

    /* renamed from: retrofit2.k$b */
    public static final class b extends AbstractC20790k {

        /* renamed from: d */
        public final InterfaceC20782c f61414d;

        /* renamed from: e */
        public final boolean f61415e;

        public b(C20799t c20799t, InterfaceC19693e.a aVar, InterfaceC20786g interfaceC20786g, InterfaceC20782c interfaceC20782c, boolean z11) {
            super(c20799t, aVar, interfaceC20786g);
            this.f61414d = interfaceC20782c;
            this.f61415e = z11;
        }

        @Override // retrofit2.AbstractC20790k
        /* renamed from: c */
        public Object mo66544c(InterfaceC20781b interfaceC20781b, Object[] objArr) {
            InterfaceC20781b interfaceC20781b2 = (InterfaceC20781b) this.f61414d.mo66527b(interfaceC20781b);
            Continuation continuation = (Continuation) objArr[objArr.length - 1];
            try {
                return this.f61415e ? KotlinExtensions.m66510b(interfaceC20781b2, continuation) : KotlinExtensions.m66509a(interfaceC20781b2, continuation);
            } catch (Exception e11) {
                return KotlinExtensions.m66512d(e11, continuation);
            }
        }
    }

    /* renamed from: retrofit2.k$c */
    public static final class c extends AbstractC20790k {

        /* renamed from: d */
        public final InterfaceC20782c f61416d;

        public c(C20799t c20799t, InterfaceC19693e.a aVar, InterfaceC20786g interfaceC20786g, InterfaceC20782c interfaceC20782c) {
            super(c20799t, aVar, interfaceC20786g);
            this.f61416d = interfaceC20782c;
        }

        @Override // retrofit2.AbstractC20790k
        /* renamed from: c */
        public Object mo66544c(InterfaceC20781b interfaceC20781b, Object[] objArr) {
            InterfaceC20781b interfaceC20781b2 = (InterfaceC20781b) this.f61416d.mo66527b(interfaceC20781b);
            Continuation continuation = (Continuation) objArr[objArr.length - 1];
            try {
                return KotlinExtensions.m66511c(interfaceC20781b2, continuation);
            } catch (Exception e11) {
                return KotlinExtensions.m66512d(e11, continuation);
            }
        }
    }

    public AbstractC20790k(C20799t c20799t, InterfaceC19693e.a aVar, InterfaceC20786g interfaceC20786g) {
        this.f61410a = c20799t;
        this.f61411b = aVar;
        this.f61412c = interfaceC20786g;
    }

    /* renamed from: d */
    public static InterfaceC20782c m66540d(C20801v c20801v, Method method, Type type, Annotation[] annotationArr) {
        try {
            return c20801v.m66606a(type, annotationArr);
        } catch (RuntimeException e11) {
            throw AbstractC20803x.m66636n(method, e11, "Unable to create call adapter for %s", type);
        }
    }

    /* renamed from: e */
    public static InterfaceC20786g m66541e(C20801v c20801v, Method method, Type type) {
        try {
            return c20801v.m66613h(type, method.getAnnotations());
        } catch (RuntimeException e11) {
            throw AbstractC20803x.m66636n(method, e11, "Unable to create converter for %s", type);
        }
    }

    /* renamed from: f */
    public static AbstractC20790k m66542f(C20801v c20801v, Method method, C20799t c20799t) {
        Type genericReturnType;
        boolean z11;
        boolean z12 = c20799t.f61511k;
        Annotation[] annotations = method.getAnnotations();
        if (z12) {
            Type[] genericParameterTypes = method.getGenericParameterTypes();
            Type typeM66628f = AbstractC20803x.m66628f(0, (ParameterizedType) genericParameterTypes[genericParameterTypes.length - 1]);
            if (AbstractC20803x.m66630h(typeM66628f) == C20800u.class && (typeM66628f instanceof ParameterizedType)) {
                typeM66628f = AbstractC20803x.m66629g(0, (ParameterizedType) typeM66628f);
                z11 = true;
            } else {
                z11 = false;
            }
            genericReturnType = new AbstractC20803x.b(null, InterfaceC20781b.class, typeM66628f);
            annotations = SkipCallbackExecutorImpl.m66513a(annotations);
        } else {
            genericReturnType = method.getGenericReturnType();
            z11 = false;
        }
        InterfaceC20782c interfaceC20782cM66540d = m66540d(c20801v, method, genericReturnType, annotations);
        Type typeMo66526a = interfaceC20782cM66540d.mo66526a();
        if (typeMo66526a == C19687a0.class) {
            throw AbstractC20803x.m66635m(method, "'" + AbstractC20803x.m66630h(typeMo66526a).getName() + "' is not a valid response body type. Did you mean ResponseBody?", new Object[0]);
        }
        if (typeMo66526a == C20800u.class) {
            throw AbstractC20803x.m66635m(method, "Response must include generic type (e.g., Response<String>)", new Object[0]);
        }
        if (c20799t.f61503c.equals("HEAD") && !Void.class.equals(typeMo66526a)) {
            throw AbstractC20803x.m66635m(method, "HEAD method must use Void as response type.", new Object[0]);
        }
        InterfaceC20786g interfaceC20786gM66541e = m66541e(c20801v, method, typeMo66526a);
        InterfaceC19693e.a aVar = c20801v.f61541b;
        return !z12 ? new a(c20799t, aVar, interfaceC20786gM66541e, interfaceC20782cM66540d) : z11 ? new c(c20799t, aVar, interfaceC20786gM66541e, interfaceC20782cM66540d) : new b(c20799t, aVar, interfaceC20786gM66541e, interfaceC20782cM66540d, false);
    }

    @Override // retrofit2.AbstractC20802w
    /* renamed from: a */
    public final Object mo66543a(Object[] objArr) {
        return mo66544c(new C20792m(this.f61410a, objArr, this.f61411b, this.f61412c), objArr);
    }

    /* renamed from: c */
    public abstract Object mo66544c(InterfaceC20781b interfaceC20781b, Object[] objArr);
}
