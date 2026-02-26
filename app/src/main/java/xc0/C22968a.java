package xc0;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import retrofit2.C20801v;
import retrofit2.InterfaceC20786g;

/* renamed from: xc0.a */
/* loaded from: classes6.dex */
public final class C22968a extends InterfaceC20786g.a {

    /* renamed from: a */
    public final Gson f68159a;

    public C22968a(Gson gson) {
        this.f68159a = gson;
    }

    /* renamed from: f */
    public static C22968a m72818f() {
        return m72819g(new Gson());
    }

    /* renamed from: g */
    public static C22968a m72819g(Gson gson) {
        if (gson != null) {
            return new C22968a(gson);
        }
        throw new NullPointerException("gson == null");
    }

    @Override // retrofit2.InterfaceC20786g.a
    /* renamed from: c */
    public InterfaceC20786g mo66514c(Type type, Annotation[] annotationArr, Annotation[] annotationArr2, C20801v c20801v) {
        return new C22969b(this.f68159a, this.f68159a.m44587p(TypeToken.m44861b(type)));
    }

    @Override // retrofit2.InterfaceC20786g.a
    /* renamed from: d */
    public InterfaceC20786g mo66515d(Type type, Annotation[] annotationArr, C20801v c20801v) {
        return new C22970c(this.f68159a, this.f68159a.m44587p(TypeToken.m44861b(type)));
    }
}
