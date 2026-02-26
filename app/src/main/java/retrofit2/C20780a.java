package retrofit2;

import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import kotlin.Unit;
import okhttp3.AbstractC19689b0;
import okhttp3.AbstractC19771z;
import retrofit2.InterfaceC20786g;
import retrofit2.http.Streaming;

/* renamed from: retrofit2.a */
/* loaded from: classes6.dex */
public final class C20780a extends InterfaceC20786g.a {

    /* renamed from: a */
    public boolean f61381a = true;

    /* renamed from: retrofit2.a$a */
    public static final class a implements InterfaceC20786g {

        /* renamed from: a */
        public static final a f61382a = new a();

        @Override // retrofit2.InterfaceC20786g
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public AbstractC19689b0 mo66516a(AbstractC19689b0 abstractC19689b0) {
            try {
                return AbstractC20803x.m66623a(abstractC19689b0);
            } finally {
                abstractC19689b0.close();
            }
        }
    }

    /* renamed from: retrofit2.a$b */
    public static final class b implements InterfaceC20786g {

        /* renamed from: a */
        public static final b f61383a = new b();

        @Override // retrofit2.InterfaceC20786g
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public AbstractC19771z mo66516a(AbstractC19771z abstractC19771z) {
            return abstractC19771z;
        }
    }

    /* renamed from: retrofit2.a$c */
    public static final class c implements InterfaceC20786g {

        /* renamed from: a */
        public static final c f61384a = new c();

        @Override // retrofit2.InterfaceC20786g
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public AbstractC19689b0 mo66516a(AbstractC19689b0 abstractC19689b0) {
            return abstractC19689b0;
        }
    }

    /* renamed from: retrofit2.a$d */
    public static final class d implements InterfaceC20786g {

        /* renamed from: a */
        public static final d f61385a = new d();

        @Override // retrofit2.InterfaceC20786g
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public String mo66516a(Object obj) {
            return obj.toString();
        }
    }

    /* renamed from: retrofit2.a$e */
    public static final class e implements InterfaceC20786g {

        /* renamed from: a */
        public static final e f61386a = new e();

        @Override // retrofit2.InterfaceC20786g
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Unit mo66516a(AbstractC19689b0 abstractC19689b0) {
            abstractC19689b0.close();
            return Unit.INSTANCE;
        }
    }

    /* renamed from: retrofit2.a$f */
    public static final class f implements InterfaceC20786g {

        /* renamed from: a */
        public static final f f61387a = new f();

        @Override // retrofit2.InterfaceC20786g
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Void mo66516a(AbstractC19689b0 abstractC19689b0) {
            abstractC19689b0.close();
            return null;
        }
    }

    @Override // retrofit2.InterfaceC20786g.a
    /* renamed from: c */
    public InterfaceC20786g mo66514c(Type type, Annotation[] annotationArr, Annotation[] annotationArr2, C20801v c20801v) {
        if (AbstractC19771z.class.isAssignableFrom(AbstractC20803x.m66630h(type))) {
            return b.f61383a;
        }
        return null;
    }

    @Override // retrofit2.InterfaceC20786g.a
    /* renamed from: d */
    public InterfaceC20786g mo66515d(Type type, Annotation[] annotationArr, C20801v c20801v) {
        if (type == AbstractC19689b0.class) {
            return AbstractC20803x.m66634l(annotationArr, Streaming.class) ? c.f61384a : a.f61382a;
        }
        if (type == Void.class) {
            return f.f61387a;
        }
        if (!this.f61381a || type != Unit.class) {
            return null;
        }
        try {
            return e.f61386a;
        } catch (NoClassDefFoundError unused) {
            this.f61381a = false;
            return null;
        }
    }
}
