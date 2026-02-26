package gg0;

import androidx.annotation.Nullable;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import ru.mail.libverify.p586r0.InterfaceC21237b;
import ru.mail.verify.core.utils.Gsonable;

/* renamed from: gg0.a */
/* loaded from: classes6.dex */
public class C14838a implements Gsonable {

    @InterfaceC21237b("cond_s")
    private final String condition;

    @InterfaceC21237b("config")
    private final Map<String, Object> map;

    @Nullable
    @InterfaceC21237b("segments")
    private final Map<String, String> segments;

    @InterfaceC21237b("config_v")
    private final Integer version;

    /* renamed from: gg0.a$a */
    public static final class a {

        /* renamed from: a */
        public Integer f43868a;

        /* renamed from: b */
        public String f43869b;

        /* renamed from: c */
        public final HashMap f43870c;

        /* renamed from: d */
        public Map f43871d;

        /* renamed from: e */
        public final a m52041e(Integer num) {
            this.f43868a = num;
            return this;
        }

        /* renamed from: f */
        public final a m52042f(String str) {
            this.f43869b = str;
            return this;
        }

        /* renamed from: g */
        public final a m52043g(Map map) {
            this.f43871d = map;
            return this;
        }

        /* renamed from: h */
        public final C14838a m52044h() {
            return new C14838a(this);
        }

        /* renamed from: i */
        public final void m52045i(String str, Object obj) {
            if ((obj instanceof String) || (obj instanceof Number) || (obj instanceof Boolean)) {
                this.f43870c.put(str, obj);
                return;
            }
            throw new IllegalArgumentException("Value of type " + obj.getClass() + " not supported");
        }

        public a() {
            this.f43870c = new HashMap();
        }
    }

    /* renamed from: f */
    public static a m52031f() {
        return new a();
    }

    /* renamed from: a */
    public final Map m52032a() {
        return Collections.unmodifiableMap(this.map);
    }

    /* renamed from: b */
    public final boolean m52033b() {
        Object obj = this.map.get("signatures");
        if (obj instanceof Boolean) {
            return ((Boolean) obj).booleanValue();
        }
        return false;
    }

    /* renamed from: c */
    public final String m52034c() {
        return this.condition;
    }

    /* renamed from: d */
    public final Map m52035d() {
        Map<String, String> map = this.segments;
        if (map == null) {
            return null;
        }
        return Collections.unmodifiableMap(map);
    }

    /* renamed from: e */
    public final Integer m52036e() {
        return this.version;
    }

    public final String toString() {
        return "";
    }

    public C14838a() {
        this.version = 0;
        this.condition = "";
        this.map = Collections.EMPTY_MAP;
        this.segments = null;
    }

    private C14838a(a aVar) {
        this.version = aVar.f43868a;
        this.condition = aVar.f43869b;
        this.map = aVar.f43870c;
        this.segments = aVar.f43871d;
    }
}
