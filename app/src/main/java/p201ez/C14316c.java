package p201ez;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* renamed from: ez.c */
/* loaded from: classes.dex */
public final class C14316c {

    /* renamed from: c */
    public static final C14316c f42249c = new a().m50490a();

    /* renamed from: a */
    public final String f42250a;

    /* renamed from: b */
    public final List f42251b;

    /* renamed from: ez.c$a */
    /* loaded from: classes3.dex */
    public static final class a {

        /* renamed from: a */
        public String f42252a = "";

        /* renamed from: b */
        public List f42253b = new ArrayList();

        /* renamed from: a */
        public C14316c m50490a() {
            return new C14316c(this.f42252a, Collections.unmodifiableList(this.f42253b));
        }

        /* renamed from: b */
        public a m50491b(List list) {
            this.f42253b = list;
            return this;
        }

        /* renamed from: c */
        public a m50492c(String str) {
            this.f42252a = str;
            return this;
        }
    }

    public C14316c(String str, List list) {
        this.f42250a = str;
        this.f42251b = list;
    }

    /* renamed from: c */
    public static a m50487c() {
        return new a();
    }

    /* renamed from: a */
    public List m50488a() {
        return this.f42251b;
    }

    /* renamed from: b */
    public String m50489b() {
        return this.f42250a;
    }
}
