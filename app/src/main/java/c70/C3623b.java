package c70;

import c70.C3623b;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: c70.b */
/* loaded from: classes4.dex */
public final class C3623b {

    /* renamed from: b */
    public static final a f12445b = new a(null);

    /* renamed from: c */
    public static final C3623b f12446c = new C3623b("SBP");

    /* renamed from: d */
    public static final C3623b f12447d = new C3623b("DSC");

    /* renamed from: e */
    public static final C3623b f12448e = new C3623b("PRE2");

    /* renamed from: f */
    public static final C3623b f12449f = new C3623b("WEB");

    /* renamed from: a */
    public final String f12450a;

    /* renamed from: c70.b$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: c */
        public static final CharSequence m15773c(C3623b it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return it.m15771a();
        }

        /* renamed from: b */
        public final String m15774b(Set set) {
            Intrinsics.checkNotNullParameter(set, "set");
            return CollectionsKt.joinToString$default(set, ",", null, null, 0, null, new Function1() { // from class: c70.a
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C3623b.a.m15773c((C3623b) obj);
                }
            }, 30, null);
        }

        public a() {
        }
    }

    public C3623b(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.f12450a = value;
    }

    /* renamed from: a */
    public final String m15771a() {
        return this.f12450a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C3623b) && Intrinsics.areEqual(this.f12450a, ((C3623b) obj).f12450a);
    }

    public int hashCode() {
        return this.f12450a.hashCode();
    }

    public String toString() {
        return "FeatureFlag(value=" + this.f12450a + ")";
    }
}
