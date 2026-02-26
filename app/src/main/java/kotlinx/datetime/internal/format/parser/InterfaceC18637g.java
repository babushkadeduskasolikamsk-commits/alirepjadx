package kotlinx.datetime.internal.format.parser;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: kotlinx.datetime.internal.format.parser.g */
/* loaded from: classes6.dex */
public interface InterfaceC18637g {

    /* renamed from: kotlinx.datetime.internal.format.parser.g$a */
    public static final class a implements InterfaceC18637g {

        /* renamed from: a */
        public final Object f54112a;

        public a(Object conflicting) {
            Intrinsics.checkNotNullParameter(conflicting, "conflicting");
            this.f54112a = conflicting;
        }

        @Override // kotlinx.datetime.internal.format.parser.InterfaceC18637g
        /* renamed from: a */
        public String mo59903a() {
            return "attempted to overwrite the existing value '" + this.f54112a + '\'';
        }
    }

    /* renamed from: kotlinx.datetime.internal.format.parser.g$b */
    public static final class b implements InterfaceC18637g {

        /* renamed from: a */
        public static final b f54113a = new b();

        @Override // kotlinx.datetime.internal.format.parser.InterfaceC18637g
        /* renamed from: a */
        public String mo59903a() {
            return "expected an Int value";
        }
    }

    /* renamed from: kotlinx.datetime.internal.format.parser.g$c */
    public static final class c implements InterfaceC18637g {

        /* renamed from: a */
        public final int f54114a;

        public c(int i11) {
            this.f54114a = i11;
        }

        @Override // kotlinx.datetime.internal.format.parser.InterfaceC18637g
        /* renamed from: a */
        public String mo59903a() {
            return "expected at least " + this.f54114a + " digits";
        }
    }

    /* renamed from: kotlinx.datetime.internal.format.parser.g$d */
    public static final class d implements InterfaceC18637g {

        /* renamed from: a */
        public final int f54115a;

        public d(int i11) {
            this.f54115a = i11;
        }

        @Override // kotlinx.datetime.internal.format.parser.InterfaceC18637g
        /* renamed from: a */
        public String mo59903a() {
            return "expected at most " + this.f54115a + " digits";
        }
    }

    /* renamed from: kotlinx.datetime.internal.format.parser.g$e */
    public static final class e implements InterfaceC18637g {

        /* renamed from: a */
        public final String f54116a;

        public e(String expected) {
            Intrinsics.checkNotNullParameter(expected, "expected");
            this.f54116a = expected;
        }

        @Override // kotlinx.datetime.internal.format.parser.InterfaceC18637g
        /* renamed from: a */
        public String mo59903a() {
            return "expected '" + this.f54116a + '\'';
        }
    }

    /* renamed from: a */
    String mo59903a();
}
