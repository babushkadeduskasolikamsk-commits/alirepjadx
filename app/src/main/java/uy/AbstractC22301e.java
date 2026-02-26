package uy;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p780yg.AbstractC23211a;

/* renamed from: uy.e */
/* loaded from: classes.dex */
public abstract class AbstractC22301e {

    /* renamed from: a */
    public static final a f66330a = new a(null);

    /* renamed from: uy.e$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final AbstractC22301e m71174a(String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            String string = StringsKt.trim((CharSequence) value).toString();
            return Intrinsics.areEqual(string, "wrap") ? c.b.f66334b : Intrinsics.areEqual(string, "fill") ? c.a.f66333b : m71176c(string);
        }

        /* renamed from: b */
        public final b m71175b(String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            return m71176c(StringsKt.trim((CharSequence) value).toString());
        }

        /* renamed from: c */
        public final b m71176c(String str) {
            b aVar = null;
            try {
                aVar = StringsKt.endsWith$default(str, "ap", false, 2, (Object) null) ? new b.a(Double.parseDouble(StringsKt.substringBefore$default(str, "ap", (String) null, 2, (Object) null))) : StringsKt.endsWith$default(str, "np", false, 2, (Object) null) ? new b.C23849b(Double.parseDouble(StringsKt.substringBefore$default(str, "np", (String) null, 2, (Object) null))) : new b.a(Double.parseDouble(str));
                return aVar;
            } catch (NumberFormatException unused) {
                return aVar;
            }
        }

        public a() {
        }
    }

    /* renamed from: uy.e$b */
    public static abstract class b extends AbstractC22301e {

        /* renamed from: uy.e$b$a */
        public static final class a extends b {

            /* renamed from: b */
            public final double f66331b;

            public a(double d11) {
                super(null);
                this.f66331b = d11;
            }

            @Override // uy.AbstractC22301e.b
            /* renamed from: a */
            public double mo71177a() {
                return this.f66331b;
            }

            public boolean equals(Object obj) {
                if (!(obj instanceof String)) {
                    return (obj instanceof a) && ((a) obj).mo71177a() == mo71177a();
                }
                AbstractC22301e abstractC22301eM71174a = AbstractC22301e.f66330a.m71174a((String) obj);
                a aVar = abstractC22301eM71174a instanceof a ? (a) abstractC22301eM71174a : null;
                return Intrinsics.areEqual(aVar != null ? Double.valueOf(aVar.mo71177a()) : null, mo71177a());
            }

            public int hashCode() {
                return AbstractC23211a.m73543a(mo71177a());
            }

            public String toString() {
                return mo71177a() + "ap";
            }
        }

        /* renamed from: uy.e$b$b, reason: collision with other inner class name */
        public static final class C23849b extends b {

            /* renamed from: b */
            public final double f66332b;

            public C23849b(double d11) {
                super(null);
                this.f66332b = d11;
            }

            @Override // uy.AbstractC22301e.b
            /* renamed from: a */
            public double mo71177a() {
                return this.f66332b;
            }

            public boolean equals(Object obj) {
                if (!(obj instanceof String)) {
                    return (obj instanceof C23849b) && ((C23849b) obj).mo71177a() == mo71177a();
                }
                AbstractC22301e abstractC22301eM71174a = AbstractC22301e.f66330a.m71174a((String) obj);
                C23849b c23849b = abstractC22301eM71174a instanceof C23849b ? (C23849b) abstractC22301eM71174a : null;
                return Intrinsics.areEqual(c23849b != null ? Double.valueOf(c23849b.mo71177a()) : null, mo71177a());
            }

            public int hashCode() {
                return AbstractC23211a.m73543a(mo71177a());
            }

            public String toString() {
                return mo71177a() + "np";
            }
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public abstract double mo71177a();

        public b() {
            super(null);
        }
    }

    /* renamed from: uy.e$c */
    public static abstract class c extends AbstractC22301e {

        /* renamed from: uy.e$c$a */
        public static final class a extends c {

            /* renamed from: b */
            public static final a f66333b = new a();

            public a() {
                super(null);
            }

            public boolean equals(Object obj) {
                if (obj == this) {
                    return true;
                }
                return (obj instanceof String) && this == AbstractC22301e.f66330a.m71174a((String) obj);
            }

            public int hashCode() {
                return super.hashCode();
            }

            public String toString() {
                return "fill";
            }
        }

        /* renamed from: uy.e$c$b */
        public static final class b extends c {

            /* renamed from: b */
            public static final b f66334b = new b();

            public b() {
                super(null);
            }

            public boolean equals(Object obj) {
                if (obj == this) {
                    return true;
                }
                return (obj instanceof String) && this == AbstractC22301e.f66330a.m71174a((String) obj);
            }

            public int hashCode() {
                return super.hashCode();
            }

            public String toString() {
                return "wrap";
            }
        }

        public /* synthetic */ c(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public c() {
            super(null);
        }
    }

    public /* synthetic */ AbstractC22301e(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public AbstractC22301e() {
    }
}
