package androidx.window.core;

import java.math.BigInteger;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
public final class Version implements Comparable {

    /* renamed from: f */
    public static final C2878a f10434f = new C2878a(null);

    /* renamed from: g */
    public static final Version f10435g = new Version(0, 0, 0, "");

    /* renamed from: h */
    public static final Version f10436h = new Version(0, 1, 0, "");

    /* renamed from: i */
    public static final Version f10437i;

    /* renamed from: j */
    public static final Version f10438j;

    /* renamed from: a */
    public final int f10439a;

    /* renamed from: b */
    public final int f10440b;

    /* renamed from: c */
    public final int f10441c;

    /* renamed from: d */
    public final String f10442d;

    /* renamed from: e */
    public final Lazy f10443e;

    /* renamed from: androidx.window.core.Version$a */
    public static final class C2878a {
        public /* synthetic */ C2878a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final Version m13582a() {
            return Version.f10436h;
        }

        /* renamed from: b */
        public final Version m13583b(String str) {
            if (str == null || StringsKt.isBlank(str)) {
                return null;
            }
            Matcher matcher = Pattern.compile("(\\d+)(?:\\.(\\d+))(?:\\.(\\d+))(?:-(.+))?").matcher(str);
            if (!matcher.matches()) {
                return null;
            }
            String strGroup = matcher.group(1);
            Integer numValueOf = strGroup == null ? null : Integer.valueOf(Integer.parseInt(strGroup));
            if (numValueOf == null) {
                return null;
            }
            int iIntValue = numValueOf.intValue();
            String strGroup2 = matcher.group(2);
            Integer numValueOf2 = strGroup2 == null ? null : Integer.valueOf(Integer.parseInt(strGroup2));
            if (numValueOf2 == null) {
                return null;
            }
            int iIntValue2 = numValueOf2.intValue();
            String strGroup3 = matcher.group(3);
            Integer numValueOf3 = strGroup3 == null ? null : Integer.valueOf(Integer.parseInt(strGroup3));
            if (numValueOf3 == null) {
                return null;
            }
            int iIntValue3 = numValueOf3.intValue();
            String description = matcher.group(4) != null ? matcher.group(4) : "";
            Intrinsics.checkNotNullExpressionValue(description, "description");
            return new Version(iIntValue, iIntValue2, iIntValue3, description, null);
        }

        public C2878a() {
        }
    }

    static {
        Version version = new Version(1, 0, 0, "");
        f10437i = version;
        f10438j = version;
    }

    public /* synthetic */ Version(int i11, int i12, int i13, String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(i11, i12, i13, str);
    }

    @Override // java.lang.Comparable
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public int compareTo(Version other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return m13578c().compareTo(other.m13578c());
    }

    /* renamed from: c */
    public final BigInteger m13578c() {
        Object value = this.f10443e.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-bigInteger>(...)");
        return (BigInteger) value;
    }

    /* renamed from: e */
    public final int m13579e() {
        return this.f10439a;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Version)) {
            return false;
        }
        Version version = (Version) obj;
        return this.f10439a == version.f10439a && this.f10440b == version.f10440b && this.f10441c == version.f10441c;
    }

    public int hashCode() {
        return ((((527 + this.f10439a) * 31) + this.f10440b) * 31) + this.f10441c;
    }

    /* renamed from: i */
    public final int m13580i() {
        return this.f10440b;
    }

    /* renamed from: j */
    public final int m13581j() {
        return this.f10441c;
    }

    public String toString() {
        return this.f10439a + '.' + this.f10440b + '.' + this.f10441c + (!StringsKt.isBlank(this.f10442d) ? Intrinsics.stringPlus("-", this.f10442d) : "");
    }

    public Version(int i11, int i12, int i13, String str) {
        this.f10439a = i11;
        this.f10440b = i12;
        this.f10441c = i13;
        this.f10442d = str;
        this.f10443e = LazyKt.lazy(new Function0<BigInteger>() { // from class: androidx.window.core.Version$bigInteger$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final BigInteger invoke() {
                return BigInteger.valueOf(this.this$0.m13579e()).shiftLeft(32).or(BigInteger.valueOf(this.this$0.m13580i())).shiftLeft(32).or(BigInteger.valueOf(this.this$0.m13581j()));
            }
        });
    }
}
