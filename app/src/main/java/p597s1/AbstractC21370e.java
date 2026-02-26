package p597s1;

import android.text.TextUtils;
import java.math.BigInteger;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p315j$.util.Objects;

/* renamed from: s1.e */
/* loaded from: classes3.dex */
public abstract class AbstractC21370e implements Comparable {

    /* renamed from: a */
    public static final AbstractC21370e f63306a = m68569c(1, 0, 0, "");

    /* renamed from: b */
    public static final AbstractC21370e f63307b = m68569c(1, 1, 0, "");

    /* renamed from: c */
    public static final AbstractC21370e f63308c = m68569c(1, 2, 0, "");

    /* renamed from: d */
    public static final AbstractC21370e f63309d = m68569c(1, 3, 0, "");

    /* renamed from: e */
    public static final AbstractC21370e f63310e = m68569c(1, 4, 0, "");

    /* renamed from: f */
    public static final Pattern f63311f = Pattern.compile("(\\d+)(?:\\.(\\d+))(?:\\.(\\d+))(?:\\-(.+))?");

    /* renamed from: c */
    public static AbstractC21370e m68569c(int i11, int i12, int i13, String str) {
        return new C21366a(i11, i12, i13, str);
    }

    /* renamed from: e */
    public static BigInteger m68570e(AbstractC21370e abstractC21370e) {
        return BigInteger.valueOf(abstractC21370e.mo68555j()).shiftLeft(32).or(BigInteger.valueOf(abstractC21370e.mo68556k())).shiftLeft(32).or(BigInteger.valueOf(abstractC21370e.mo68557l()));
    }

    /* renamed from: m */
    public static AbstractC21370e m68571m(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        Matcher matcher = f63311f.matcher(str);
        if (matcher.matches()) {
            return m68569c(Integer.parseInt(matcher.group(1)), Integer.parseInt(matcher.group(2)), Integer.parseInt(matcher.group(3)), matcher.group(4) != null ? matcher.group(4) : "");
        }
        return null;
    }

    /* renamed from: a */
    public int m68572a(int i11, int i12) {
        return mo68555j() == i11 ? Integer.compare(mo68556k(), i12) : Integer.compare(mo68555j(), i11);
    }

    @Override // java.lang.Comparable
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public int compareTo(AbstractC21370e abstractC21370e) {
        return m68570e(this).compareTo(m68570e(abstractC21370e));
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof AbstractC21370e)) {
            return false;
        }
        AbstractC21370e abstractC21370e = (AbstractC21370e) obj;
        return Integer.valueOf(mo68555j()).equals(Integer.valueOf(abstractC21370e.mo68555j())) && Integer.valueOf(mo68556k()).equals(Integer.valueOf(abstractC21370e.mo68556k())) && Integer.valueOf(mo68557l()).equals(Integer.valueOf(abstractC21370e.mo68557l()));
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(mo68555j()), Integer.valueOf(mo68556k()), Integer.valueOf(mo68557l()));
    }

    /* renamed from: i */
    public abstract String mo68554i();

    /* renamed from: j */
    public abstract int mo68555j();

    /* renamed from: k */
    public abstract int mo68556k();

    /* renamed from: l */
    public abstract int mo68557l();

    public final String toString() {
        StringBuilder sb2 = new StringBuilder(mo68555j() + "." + mo68556k() + "." + mo68557l());
        if (!TextUtils.isEmpty(mo68554i())) {
            sb2.append("-" + mo68554i());
        }
        return sb2.toString();
    }
}
