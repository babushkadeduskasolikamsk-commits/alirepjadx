package p659uv;

import android.util.Log;
import androidx.core.util.C1613h;
import androidx.core.util.InterfaceC1611f;
import java.util.ArrayList;
import java.util.List;

/* renamed from: uv.a */
/* loaded from: classes.dex */
public abstract class AbstractC22287a {

    /* renamed from: a */
    public static final g f66130a = new a();

    /* renamed from: uv.a$b */
    public class b implements d {
        @Override // p659uv.AbstractC22287a.d
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public List mo31560a() {
            return new ArrayList();
        }
    }

    /* renamed from: uv.a$c */
    public class c implements g {
        @Override // p659uv.AbstractC22287a.g
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo70965a(List list) {
            list.clear();
        }
    }

    /* renamed from: uv.a$d */
    public interface d {
        /* renamed from: a */
        Object mo31560a();
    }

    /* renamed from: uv.a$e */
    public static final class e implements InterfaceC1611f {

        /* renamed from: a */
        public final d f66131a;

        /* renamed from: b */
        public final g f66132b;

        /* renamed from: c */
        public final InterfaceC1611f f66133c;

        public e(InterfaceC1611f interfaceC1611f, d dVar, g gVar) {
            this.f66133c = interfaceC1611f;
            this.f66131a = dVar;
            this.f66132b = gVar;
        }

        @Override // androidx.core.util.InterfaceC1611f
        /* renamed from: a */
        public boolean mo7159a(Object obj) {
            if (obj instanceof f) {
                ((f) obj).mo31402e().mo70975b(true);
            }
            this.f66132b.mo70965a(obj);
            return this.f66133c.mo7159a(obj);
        }

        @Override // androidx.core.util.InterfaceC1611f
        /* renamed from: b */
        public Object mo7160b() {
            Object objMo7160b = this.f66133c.mo7160b();
            if (objMo7160b == null) {
                objMo7160b = this.f66131a.mo31560a();
                if (Log.isLoggable("FactoryPools", 2)) {
                    objMo7160b.getClass().toString();
                }
            }
            if (objMo7160b instanceof f) {
                ((f) objMo7160b).mo31402e().mo70975b(false);
            }
            return objMo7160b;
        }
    }

    /* renamed from: uv.a$f */
    public interface f {
        /* renamed from: e */
        AbstractC22289c mo31402e();
    }

    /* renamed from: uv.a$g */
    public interface g {
        /* renamed from: a */
        void mo70965a(Object obj);
    }

    /* renamed from: a */
    public static InterfaceC1611f m70959a(InterfaceC1611f interfaceC1611f, d dVar) {
        return m70960b(interfaceC1611f, dVar, m70961c());
    }

    /* renamed from: b */
    public static InterfaceC1611f m70960b(InterfaceC1611f interfaceC1611f, d dVar, g gVar) {
        return new e(interfaceC1611f, dVar, gVar);
    }

    /* renamed from: c */
    public static g m70961c() {
        return f66130a;
    }

    /* renamed from: d */
    public static InterfaceC1611f m70962d(int i11, d dVar) {
        return m70959a(new C1613h(i11), dVar);
    }

    /* renamed from: e */
    public static InterfaceC1611f m70963e() {
        return m70964f(20);
    }

    /* renamed from: f */
    public static InterfaceC1611f m70964f(int i11) {
        return m70960b(new C1613h(i11), new b(), new c());
    }

    /* renamed from: uv.a$a */
    public class a implements g {
        @Override // p659uv.AbstractC22287a.g
        /* renamed from: a */
        public void mo70965a(Object obj) {
        }
    }
}
