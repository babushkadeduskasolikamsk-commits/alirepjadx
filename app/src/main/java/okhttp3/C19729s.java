package okhttp3;

import hc0.AbstractC15098b;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
import kc0.AbstractC17732c;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.jvm.internal.markers.KMappedMarker;
import kotlin.ranges.IntProgression;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* renamed from: okhttp3.s */
/* loaded from: classes3.dex */
public final class C19729s implements Iterable, KMappedMarker {

    /* renamed from: b */
    public static final b f58158b = new b(null);

    /* renamed from: a */
    public final String[] f58159a;

    /* renamed from: okhttp3.s$a */
    public static final class a {

        /* renamed from: a */
        public final List f58160a = new ArrayList(20);

        /* renamed from: a */
        public final a m63270a(String line) {
            Intrinsics.checkNotNullParameter(line, "line");
            int iIndexOf$default = StringsKt.indexOf$default((CharSequence) line, ':', 0, false, 6, (Object) null);
            if (!(iIndexOf$default != -1)) {
                throw new IllegalArgumentException(("Unexpected header: " + line).toString());
            }
            String strSubstring = line.substring(0, iIndexOf$default);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            if (strSubstring == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.CharSequence");
            }
            String string = StringsKt.trim((CharSequence) strSubstring).toString();
            String strSubstring2 = line.substring(iIndexOf$default + 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "(this as java.lang.String).substring(startIndex)");
            m63271b(string, strSubstring2);
            return this;
        }

        /* renamed from: b */
        public final a m63271b(String name, String value) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(value, "value");
            b bVar = C19729s.f58158b;
            bVar.m63284d(name);
            bVar.m63285e(value, name);
            m63274e(name, value);
            return this;
        }

        /* renamed from: c */
        public final a m63272c(C19729s headers) {
            Intrinsics.checkNotNullParameter(headers, "headers");
            int size = headers.size();
            for (int i11 = 0; i11 < size; i11++) {
                m63274e(headers.m63264f(i11), headers.m63268p(i11));
            }
            return this;
        }

        /* renamed from: d */
        public final a m63273d(String line) {
            Intrinsics.checkNotNullParameter(line, "line");
            int iIndexOf$default = StringsKt.indexOf$default((CharSequence) line, ':', 1, false, 4, (Object) null);
            if (iIndexOf$default != -1) {
                String strSubstring = line.substring(0, iIndexOf$default);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                String strSubstring2 = line.substring(iIndexOf$default + 1);
                Intrinsics.checkNotNullExpressionValue(strSubstring2, "(this as java.lang.String).substring(startIndex)");
                m63274e(strSubstring, strSubstring2);
                return this;
            }
            if (line.charAt(0) != ':') {
                m63274e("", line);
                return this;
            }
            String strSubstring3 = line.substring(1);
            Intrinsics.checkNotNullExpressionValue(strSubstring3, "(this as java.lang.String).substring(startIndex)");
            m63274e("", strSubstring3);
            return this;
        }

        /* renamed from: e */
        public final a m63274e(String name, String value) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(value, "value");
            this.f58160a.add(name);
            this.f58160a.add(StringsKt.trim((CharSequence) value).toString());
            return this;
        }

        /* renamed from: f */
        public final a m63275f(String name, String value) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(value, "value");
            C19729s.f58158b.m63284d(name);
            m63274e(name, value);
            return this;
        }

        /* renamed from: g */
        public final C19729s m63276g() {
            Object[] array = this.f58160a.toArray(new String[0]);
            if (array != null) {
                return new C19729s((String[]) array, null);
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
        }

        /* renamed from: h */
        public final String m63277h(String name) {
            Intrinsics.checkNotNullParameter(name, "name");
            IntProgression intProgressionStep = RangesKt.step(RangesKt.downTo(this.f58160a.size() - 2, 0), 2);
            int first = intProgressionStep.getFirst();
            int last = intProgressionStep.getLast();
            int step = intProgressionStep.getStep();
            if (step >= 0) {
                if (first > last) {
                    return null;
                }
            } else if (first < last) {
                return null;
            }
            while (!StringsKt.equals(name, (String) this.f58160a.get(first), true)) {
                if (first == last) {
                    return null;
                }
                first += step;
            }
            return (String) this.f58160a.get(first + 1);
        }

        /* renamed from: i */
        public final List m63278i() {
            return this.f58160a;
        }

        /* renamed from: j */
        public final a m63279j(String name) {
            Intrinsics.checkNotNullParameter(name, "name");
            int i11 = 0;
            while (i11 < this.f58160a.size()) {
                if (StringsKt.equals(name, (String) this.f58160a.get(i11), true)) {
                    this.f58160a.remove(i11);
                    this.f58160a.remove(i11);
                    i11 -= 2;
                }
                i11 += 2;
            }
            return this;
        }

        /* renamed from: k */
        public final a m63280k(String name, String value) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(value, "value");
            b bVar = C19729s.f58158b;
            bVar.m63284d(name);
            bVar.m63285e(value, name);
            m63279j(name);
            m63274e(name, value);
            return this;
        }
    }

    /* renamed from: okhttp3.s$b */
    public static final class b {
        public b() {
        }

        /* renamed from: d */
        public final void m63284d(String str) {
            if (!(str.length() > 0)) {
                throw new IllegalArgumentException("name is empty");
            }
            int length = str.length();
            for (int i11 = 0; i11 < length; i11++) {
                char cCharAt = str.charAt(i11);
                if (!('!' <= cCharAt && '~' >= cCharAt)) {
                    throw new IllegalArgumentException(AbstractC15098b.m52769q("Unexpected char %#04x at %d in header name: %s", Integer.valueOf(cCharAt), Integer.valueOf(i11), str).toString());
                }
            }
        }

        /* renamed from: e */
        public final void m63285e(String str, String str2) {
            int length = str.length();
            for (int i11 = 0; i11 < length; i11++) {
                char cCharAt = str.charAt(i11);
                if (!(cCharAt == '\t' || (' ' <= cCharAt && '~' >= cCharAt))) {
                    throw new IllegalArgumentException(AbstractC15098b.m52769q("Unexpected char %#04x at %d in %s value: %s", Integer.valueOf(cCharAt), Integer.valueOf(i11), str2, str).toString());
                }
            }
        }

        /* renamed from: f */
        public final String m63286f(String[] strArr, String str) {
            IntProgression intProgressionStep = RangesKt.step(RangesKt.downTo(strArr.length - 2, 0), 2);
            int first = intProgressionStep.getFirst();
            int last = intProgressionStep.getLast();
            int step = intProgressionStep.getStep();
            if (step >= 0) {
                if (first > last) {
                    return null;
                }
            } else if (first < last) {
                return null;
            }
            while (!StringsKt.equals(str, strArr[first], true)) {
                if (first == last) {
                    return null;
                }
                first += step;
            }
            return strArr[first + 1];
        }

        /* renamed from: g */
        public final C19729s m63287g(Map toHeaders) {
            Intrinsics.checkNotNullParameter(toHeaders, "$this$toHeaders");
            String[] strArr = new String[toHeaders.size() * 2];
            int i11 = 0;
            for (Map.Entry entry : toHeaders.entrySet()) {
                String str = (String) entry.getKey();
                String str2 = (String) entry.getValue();
                if (str == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.CharSequence");
                }
                String string = StringsKt.trim((CharSequence) str).toString();
                if (str2 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.CharSequence");
                }
                String string2 = StringsKt.trim((CharSequence) str2).toString();
                m63284d(string);
                m63285e(string2, string);
                strArr[i11] = string;
                strArr[i11 + 1] = string2;
                i11 += 2;
            }
            return new C19729s(strArr, null);
        }

        /* renamed from: h */
        public final C19729s m63288h(String... namesAndValues) throws CloneNotSupportedException {
            Intrinsics.checkNotNullParameter(namesAndValues, "namesAndValues");
            if (!(namesAndValues.length % 2 == 0)) {
                throw new IllegalArgumentException("Expected alternating header names and values");
            }
            Object objClone = namesAndValues.clone();
            if (objClone == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<kotlin.String>");
            }
            String[] strArr = (String[]) objClone;
            int length = strArr.length;
            for (int i11 = 0; i11 < length; i11++) {
                String str = strArr[i11];
                if (!(str != null)) {
                    throw new IllegalArgumentException("Headers cannot be null");
                }
                if (str == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.CharSequence");
                }
                strArr[i11] = StringsKt.trim((CharSequence) str).toString();
            }
            IntProgression intProgressionStep = RangesKt.step(RangesKt.until(0, strArr.length), 2);
            int first = intProgressionStep.getFirst();
            int last = intProgressionStep.getLast();
            int step = intProgressionStep.getStep();
            if (step < 0 ? first >= last : first <= last) {
                while (true) {
                    String str2 = strArr[first];
                    String str3 = strArr[first + 1];
                    m63284d(str2);
                    m63285e(str3, str2);
                    if (first == last) {
                        break;
                    }
                    first += step;
                }
            }
            return new C19729s(strArr, null);
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public C19729s(String[] strArr) {
        this.f58159a = strArr;
    }

    /* renamed from: l */
    public static final C19729s m63261l(String... strArr) {
        return f58158b.m63288h(strArr);
    }

    /* renamed from: b */
    public final String m63262b(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return f58158b.m63286f(this.f58159a, name);
    }

    /* renamed from: d */
    public final Date m63263d(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        String strM63262b = m63262b(name);
        if (strM63262b != null) {
            return AbstractC17732c.m57705a(strM63262b);
        }
        return null;
    }

    public boolean equals(Object obj) {
        return (obj instanceof C19729s) && Arrays.equals(this.f58159a, ((C19729s) obj).f58159a);
    }

    /* renamed from: f */
    public final String m63264f(int i11) {
        return this.f58159a[i11 * 2];
    }

    public int hashCode() {
        return Arrays.hashCode(this.f58159a);
    }

    /* renamed from: i */
    public final Set m63265i() {
        TreeSet treeSet = new TreeSet(StringsKt.getCASE_INSENSITIVE_ORDER(StringCompanionObject.INSTANCE));
        int size = size();
        for (int i11 = 0; i11 < size; i11++) {
            treeSet.add(m63264f(i11));
        }
        Set setUnmodifiableSet = Collections.unmodifiableSet(treeSet);
        Intrinsics.checkNotNullExpressionValue(setUnmodifiableSet, "Collections.unmodifiableSet(result)");
        return setUnmodifiableSet;
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        int size = size();
        Pair[] pairArr = new Pair[size];
        for (int i11 = 0; i11 < size; i11++) {
            pairArr[i11] = TuplesKt.m57998to(m63264f(i11), m63268p(i11));
        }
        return ArrayIteratorKt.iterator(pairArr);
    }

    /* renamed from: k */
    public final a m63266k() {
        a aVar = new a();
        CollectionsKt.addAll(aVar.m63278i(), this.f58159a);
        return aVar;
    }

    /* renamed from: o */
    public final Map m63267o() {
        TreeMap treeMap = new TreeMap(StringsKt.getCASE_INSENSITIVE_ORDER(StringCompanionObject.INSTANCE));
        int size = size();
        for (int i11 = 0; i11 < size; i11++) {
            String strM63264f = m63264f(i11);
            Locale locale = Locale.US;
            Intrinsics.checkNotNullExpressionValue(locale, "Locale.US");
            if (strM63264f == null) {
                throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
            }
            String lowerCase = strM63264f.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
            List arrayList = (List) treeMap.get(lowerCase);
            if (arrayList == null) {
                arrayList = new ArrayList(2);
                treeMap.put(lowerCase, arrayList);
            }
            arrayList.add(m63268p(i11));
        }
        return treeMap;
    }

    /* renamed from: p */
    public final String m63268p(int i11) {
        return this.f58159a[(i11 * 2) + 1];
    }

    /* renamed from: q */
    public final List m63269q(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        int size = size();
        ArrayList arrayList = null;
        for (int i11 = 0; i11 < size; i11++) {
            if (StringsKt.equals(name, m63264f(i11), true)) {
                if (arrayList == null) {
                    arrayList = new ArrayList(2);
                }
                arrayList.add(m63268p(i11));
            }
        }
        if (arrayList == null) {
            return CollectionsKt.emptyList();
        }
        List listUnmodifiableList = Collections.unmodifiableList(arrayList);
        Intrinsics.checkNotNullExpressionValue(listUnmodifiableList, "Collections.unmodifiableList(result)");
        return listUnmodifiableList;
    }

    public final int size() {
        return this.f58159a.length / 2;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        int size = size();
        for (int i11 = 0; i11 < size; i11++) {
            sb2.append(m63264f(i11));
            sb2.append(": ");
            sb2.append(m63268p(i11));
            sb2.append("\n");
        }
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }

    public /* synthetic */ C19729s(String[] strArr, DefaultConstructorMarker defaultConstructorMarker) {
        this(strArr);
    }
}
