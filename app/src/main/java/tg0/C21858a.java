package tg0;

import gg0.InterfaceC14844g;
import java.util.ArrayList;
import java.util.Map;

/* renamed from: tg0.a */
/* loaded from: classes6.dex */
public final class C21858a {

    /* renamed from: a */
    public final Integer f64916a;

    /* renamed from: b */
    public final String f64917b;

    /* renamed from: c */
    public final Map f64918c;

    /* renamed from: d */
    public final InterfaceC14844g f64919d;

    /* renamed from: e */
    public final String f64920e;

    /* renamed from: f */
    public final ArrayList f64921f;

    /* renamed from: tg0.a$a */
    public static class a {

        /* renamed from: a */
        public final ArrayList f64922a = new ArrayList();

        /* renamed from: b */
        public Integer f64923b;

        /* renamed from: c */
        public String f64924c;

        /* renamed from: d */
        public Map f64925d;

        /* renamed from: e */
        public String f64926e;

        /* renamed from: f */
        public InterfaceC14844g f64927f;

        /* renamed from: g */
        public final a m69857g(InterfaceC14844g interfaceC14844g) {
            this.f64927f = interfaceC14844g;
            return this;
        }

        /* renamed from: h */
        public final a m69858h(Integer num) {
            this.f64923b = num;
            return this;
        }

        /* renamed from: i */
        public final a m69859i(String str) {
            this.f64924c = str;
            return this;
        }

        /* renamed from: j */
        public final a m69860j(ArrayList arrayList) {
            this.f64922a.addAll(arrayList);
            return this;
        }

        /* renamed from: k */
        public final a m69861k(Map map) {
            this.f64925d = map;
            return this;
        }

        /* renamed from: l */
        public final C21858a m69862l() {
            if (this.f64927f != null) {
                return new C21858a(this);
            }
            throw new IllegalArgumentException("environment is required");
        }

        /* renamed from: m */
        public final a m69863m(String str) {
            this.f64926e = str;
            return this;
        }
    }

    /* renamed from: a */
    public final String m69845a() {
        return this.f64917b;
    }

    /* renamed from: b */
    public final InterfaceC14844g m69846b() {
        return this.f64919d;
    }

    /* renamed from: c */
    public final ArrayList m69847c() {
        return this.f64921f;
    }

    /* renamed from: d */
    public final Map m69848d() {
        return this.f64918c;
    }

    /* renamed from: e */
    public final String m69849e() {
        return this.f64920e;
    }

    /* renamed from: f */
    public final Integer m69850f() {
        return this.f64916a;
    }

    public C21858a(a aVar) {
        this.f64916a = aVar.f64923b;
        this.f64917b = aVar.f64924c;
        this.f64918c = aVar.f64925d;
        this.f64919d = aVar.f64927f;
        this.f64920e = aVar.f64926e;
        this.f64921f = aVar.f64922a;
    }
}
