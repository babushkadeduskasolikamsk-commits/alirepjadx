package p171dy;

import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import p830zx.AbstractC23453a;

/* renamed from: dy.a */
/* loaded from: classes.dex */
public final class C14095a {

    /* renamed from: a */
    public final a f41669a = new a("8.20.535");

    /* renamed from: b */
    public final a f41670b = new a("8.20.590");

    /* renamed from: c */
    public final Regex f41671c = new Regex("^https://st.aliexpress.ru/dinamicx/([a-zA-Z0-9\\-]+)/[a-zA-Z0-9\\-]+/main-(\\d+\\.\\d+\\.\\d+).fusion$");

    /* renamed from: dy.a$a */
    public static final class a extends AbstractC23453a implements Comparable {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String version) {
            super(version);
            Intrinsics.checkNotNullParameter(version, "version");
        }

        @Override // java.lang.Comparable
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public int compareTo(a other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return super.m74209a(other);
        }
    }

    /* renamed from: a */
    public final String m49796a(String original) {
        Intrinsics.checkNotNullParameter(original, "original");
        MatchResult matchResultMatchEntire = this.f41671c.matchEntire(original);
        if (matchResultMatchEntire == null) {
            return null;
        }
        if (RangesKt.rangeUntil(this.f41669a, this.f41670b).contains(new a(matchResultMatchEntire.getGroupValues().get(2)))) {
            return StringsKt.replaceRange((CharSequence) original, original.length() - 7, original.length(), (CharSequence) "-lite.fusion").toString();
        }
        return null;
    }
}
