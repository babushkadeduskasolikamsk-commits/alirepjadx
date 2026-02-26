package r90;

import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import r90.C20707k;

/* renamed from: r90.l */
/* loaded from: classes4.dex */
public final class C20708l {

    /* renamed from: c */
    public static final a f60960c = new a(null);

    /* renamed from: a */
    public final C20707k f60961a;

    /* renamed from: b */
    public final C20707k f60962b;

    /* renamed from: r90.l$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final C20708l m66273a(Object obj) {
            C20707k c20707kM66270a;
            if (!(obj instanceof Map)) {
                return null;
            }
            C20707k.a aVar = C20707k.f60957c;
            Map map = (Map) obj;
            C20707k c20707kM66270a2 = aVar.m66270a(map.get("topLeft"));
            if (c20707kM66270a2 == null || (c20707kM66270a = aVar.m66270a(map.get("bottomRight"))) == null) {
                return null;
            }
            return new C20708l(c20707kM66270a2, c20707kM66270a);
        }

        public a() {
        }
    }

    public C20708l(C20707k topLeft, C20707k bottomRight) {
        Intrinsics.checkNotNullParameter(topLeft, "topLeft");
        Intrinsics.checkNotNullParameter(bottomRight, "bottomRight");
        this.f60961a = topLeft;
        this.f60962b = bottomRight;
    }

    /* renamed from: a */
    public final C20707k m66271a() {
        return this.f60962b;
    }

    /* renamed from: b */
    public final C20707k m66272b() {
        return this.f60961a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20708l)) {
            return false;
        }
        C20708l c20708l = (C20708l) obj;
        return Intrinsics.areEqual(this.f60961a, c20708l.f60961a) && Intrinsics.areEqual(this.f60962b, c20708l.f60962b);
    }

    public int hashCode() {
        return (this.f60961a.hashCode() * 31) + this.f60962b.hashCode();
    }

    public String toString() {
        return "ScreenRect(topLeft=" + this.f60961a + ", bottomRight=" + this.f60962b + ")";
    }
}
