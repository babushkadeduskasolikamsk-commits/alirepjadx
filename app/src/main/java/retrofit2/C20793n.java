package retrofit2;

import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import okhttp3.AbstractC19689b0;
import p315j$.util.Optional;
import retrofit2.InterfaceC20786g;

/* renamed from: retrofit2.n */
/* loaded from: classes6.dex */
public final class C20793n extends InterfaceC20786g.a {

    /* renamed from: a */
    public static final InterfaceC20786g.a f61435a = new C20793n();

    /* renamed from: retrofit2.n$a */
    public static final class a implements InterfaceC20786g {

        /* renamed from: a */
        public final InterfaceC20786g f61436a;

        public a(InterfaceC20786g interfaceC20786g) {
            this.f61436a = interfaceC20786g;
        }

        @Override // retrofit2.InterfaceC20786g
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Optional mo66516a(AbstractC19689b0 abstractC19689b0) {
            return Optional.ofNullable(this.f61436a.mo66516a(abstractC19689b0));
        }
    }

    @Override // retrofit2.InterfaceC20786g.a
    /* renamed from: d */
    public InterfaceC20786g mo66515d(Type type, Annotation[] annotationArr, C20801v c20801v) {
        if (InterfaceC20786g.a.m66535b(type) != Optional.class) {
            return null;
        }
        return new a(c20801v.m66613h(InterfaceC20786g.a.m66534a(0, (ParameterizedType) type), annotationArr));
    }
}
