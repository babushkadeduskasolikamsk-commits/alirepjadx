package tc;

import android.text.TextUtils;
import com.alibaba.p065ut.abtest.pipeline.RequestMethod;
import java.lang.reflect.Type;
import java.util.HashMap;
import java.util.Map;
import p551rc.AbstractC20730f;
import vc.C22484b;

/* renamed from: tc.c */
/* loaded from: classes4.dex */
public class C21838c {

    /* renamed from: a */
    public Map f64865a;

    /* renamed from: b */
    public C22484b f64866b;

    /* renamed from: c */
    public String f64867c;

    /* renamed from: d */
    public RequestMethod f64868d = RequestMethod.GET;

    /* renamed from: e */
    public Object f64869e;

    /* renamed from: f */
    public Class f64870f;

    /* renamed from: g */
    public Type f64871g;

    /* renamed from: tc.c$a */
    public static final class a {

        /* renamed from: a */
        public C21838c f64872a;

        public a(String str) {
            AbstractC20730f.m66372d(!TextUtils.isEmpty(str), "Url cannot be empty");
            C21838c c21838c = new C21838c();
            this.f64872a = c21838c;
            c21838c.f64867c = str;
        }

        /* renamed from: a */
        public C21838c m69792a() {
            return this.f64872a;
        }

        /* renamed from: b */
        public a m69793b(Map map) {
            if (this.f64872a.f64865a == null) {
                this.f64872a.f64865a = new HashMap();
            } else {
                this.f64872a.f64865a.clear();
            }
            this.f64872a.f64865a.putAll(map);
            return this;
        }

        /* renamed from: c */
        public a m69794c(RequestMethod requestMethod) {
            this.f64872a.f64868d = requestMethod;
            return this;
        }

        /* renamed from: d */
        public a m69795d(C22484b c22484b) {
            this.f64872a.f64866b = c22484b;
            return this;
        }

        /* renamed from: e */
        public a m69796e(Class cls) {
            this.f64872a.f64870f = cls;
            return this;
        }
    }

    /* renamed from: g */
    public Map m69785g() {
        return this.f64865a;
    }

    /* renamed from: h */
    public RequestMethod m69786h() {
        return this.f64868d;
    }

    /* renamed from: i */
    public C22484b m69787i() {
        return this.f64866b;
    }

    /* renamed from: j */
    public Object m69788j() {
        return this.f64869e;
    }

    /* renamed from: k */
    public Class m69789k() {
        return this.f64870f;
    }

    /* renamed from: l */
    public Type m69790l() {
        return this.f64871g;
    }

    /* renamed from: m */
    public String m69791m() {
        return this.f64867c;
    }

    public String toString() {
        return super.toString() + " { url=" + m69791m() + ", method=" + m69786h() + ", headers=" + m69785g() + ", params=" + m69787i() + ", requestContext=" + m69788j() + "}";
    }
}
