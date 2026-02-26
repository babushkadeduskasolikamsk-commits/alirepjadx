package pf0;

import com.aliexpress.module.share.service.unit.UnitInfoFactory;

/* renamed from: pf0.b */
/* loaded from: classes6.dex */
public abstract class AbstractC20177b {

    /* renamed from: a */
    public final String f59136a;

    /* renamed from: b */
    public final String[] f59137b;

    /* renamed from: pf0.b$a */
    public static final class a extends AbstractC20177b {

        /* renamed from: c */
        public static final a f59138c = new a();

        public a() {
            super("tg", new String[]{UnitInfoFactory.PACKAGEID_TELEGRAM});
        }
    }

    /* renamed from: pf0.b$b */
    public static final class b extends AbstractC20177b {

        /* renamed from: c */
        public static final b f59139c = new b();

        public b() {
            super("vb", new String[]{UnitInfoFactory.PACKAGEID_VIBER});
        }
    }

    /* renamed from: pf0.b$c */
    public static final class c extends AbstractC20177b {

        /* renamed from: c */
        public static final c f59140c = new c();

        public c() {
            super("wa", new String[]{UnitInfoFactory.PACKAGEID_WHATSAPP, "com.whatsapp.w4b"});
        }
    }

    public AbstractC20177b(String str, String[] strArr) {
        this.f59136a = str;
        this.f59137b = strArr;
    }

    /* renamed from: a */
    public final String m64621a() {
        return this.f59136a;
    }

    /* renamed from: b */
    public final String[] m64622b() {
        return this.f59137b;
    }
}
