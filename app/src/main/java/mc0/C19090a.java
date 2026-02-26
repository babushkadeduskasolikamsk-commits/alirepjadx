package mc0;

import io.appmetrica.analytics.coreutils.internal.StringUtils;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* renamed from: mc0.a */
/* loaded from: classes3.dex */
public final class C19090a {

    /* renamed from: d */
    public static final ByteString f55589d;

    /* renamed from: e */
    public static final ByteString f55590e;

    /* renamed from: f */
    public static final ByteString f55591f;

    /* renamed from: g */
    public static final ByteString f55592g;

    /* renamed from: h */
    public static final ByteString f55593h;

    /* renamed from: i */
    public static final ByteString f55594i;

    /* renamed from: j */
    public static final a f55595j = new a(null);

    /* renamed from: a */
    public final int f55596a;

    /* renamed from: b */
    public final ByteString f55597b;

    /* renamed from: c */
    public final ByteString f55598c;

    /* renamed from: mc0.a$a */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        ByteString.Companion companion = ByteString.INSTANCE;
        f55589d = companion.m63698d(StringUtils.PROCESS_POSTFIX_DELIMITER);
        f55590e = companion.m63698d(":status");
        f55591f = companion.m63698d(":method");
        f55592g = companion.m63698d(":path");
        f55593h = companion.m63698d(":scheme");
        f55594i = companion.m63698d(":authority");
    }

    public C19090a(ByteString name, ByteString value) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(value, "value");
        this.f55597b = name;
        this.f55598c = value;
        this.f55596a = name.size() + 32 + value.size();
    }

    /* renamed from: a */
    public final ByteString m61215a() {
        return this.f55597b;
    }

    /* renamed from: b */
    public final ByteString m61216b() {
        return this.f55598c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19090a)) {
            return false;
        }
        C19090a c19090a = (C19090a) obj;
        return Intrinsics.areEqual(this.f55597b, c19090a.f55597b) && Intrinsics.areEqual(this.f55598c, c19090a.f55598c);
    }

    public int hashCode() {
        ByteString byteString = this.f55597b;
        int iHashCode = (byteString != null ? byteString.hashCode() : 0) * 31;
        ByteString byteString2 = this.f55598c;
        return iHashCode + (byteString2 != null ? byteString2.hashCode() : 0);
    }

    public String toString() {
        return this.f55597b.utf8() + ": " + this.f55598c.utf8();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C19090a(String name, String value) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(value, "value");
        ByteString.Companion companion = ByteString.INSTANCE;
        this(companion.m63698d(name), companion.m63698d(value));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C19090a(ByteString name, String value) {
        this(name, ByteString.INSTANCE.m63698d(value));
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(value, "value");
    }
}
