package ru.mail.libverify.p568c;

import android.content.Context;
import gf0.AbstractC14834h;
import hh0.AbstractC15131a;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt;
import lf0.AbstractC18921a;
import ru.mail.libverify.p582o0.AbstractC21229m;

/* renamed from: ru.mail.libverify.c.g */
/* loaded from: classes6.dex */
public final class C21121g {

    /* renamed from: a */
    public final Context f62767a;

    /* renamed from: b */
    public final Lazy f62768b = LazyKt.lazy(new b());

    /* renamed from: c */
    public final Lazy f62769c = LazyKt.lazy(new a());

    /* renamed from: d */
    public final Lazy f62770d = LazyKt.lazy(new c());

    /* renamed from: ru.mail.libverify.c.g$a */
    public static final class a extends Lambda implements Function0<String> {
        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return C21121g.m67767c(C21121g.this, AbstractC14834h.f43841b, "libverify_application_key", "ru.mail.libverify.application_key");
        }
    }

    /* renamed from: ru.mail.libverify.c.g$b */
    public static final class b extends Lambda implements Function0<String> {
        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return C21121g.m67767c(C21121g.this, AbstractC14834h.f43842c, "libverify_application_name", "ru.mail.libverify.application_name");
        }
    }

    /* renamed from: ru.mail.libverify.c.g$c */
    public static final class c extends Lambda implements Function0<String> {
        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return AbstractC18921a.m60824g(C21121g.this.f62767a);
        }
    }

    public C21121g(Context context) {
        this.f62767a = context;
    }

    /* renamed from: c */
    public static final String m67767c(C21121g c21121g, int i11, String str, String str2) {
        String string = c21121g.f62767a.getString(i11);
        if (string == null || StringsKt.isBlank(string)) {
            string = AbstractC21229m.m68272b(c21121g.f62767a, str2);
        }
        if (string != null && !StringsKt.isBlank(string)) {
            return string;
        }
        AbstractC15131a.m52859h("ResourceParamsBase", "String resource must be set in file libverify.xml ('%s') or in Manifest ('%s')", str, str2);
        throw new IllegalArgumentException("String resource must be set in resource file or in Manifest");
    }

    /* renamed from: b */
    public final String m67768b() {
        return (String) this.f62769c.getValue();
    }

    /* renamed from: d */
    public final String m67769d() {
        return (String) this.f62768b.getValue();
    }

    /* renamed from: e */
    public final String m67770e() {
        return (String) this.f62770d.getValue();
    }
}
