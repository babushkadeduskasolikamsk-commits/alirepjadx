package p326j9;

import android.text.TextUtils;
import java.util.Arrays;
import java.util.Comparator;

/* renamed from: j9.j */
/* loaded from: classes4.dex */
public class C17460j {

    /* renamed from: c */
    public static C17460j f50505c = new C17460j();

    /* renamed from: a */
    public c f50506a;

    /* renamed from: b */
    public b f50507b;

    /* renamed from: j9.j$b */
    public class b implements Comparator {
        public b() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(String str, String str2) {
            if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
                return 0;
            }
            return str.compareTo(str2);
        }
    }

    /* renamed from: j9.j$c */
    public class c implements Comparator {
        public c() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(String str, String str2) {
            if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
                return 0;
            }
            return str.compareTo(str2) * (-1);
        }
    }

    public C17460j() {
        this.f50506a = new c();
        this.f50507b = new b();
    }

    /* renamed from: a */
    public static C17460j m57040a() {
        return f50505c;
    }

    /* renamed from: b */
    public String[] m57041b(String[] strArr, boolean z11) {
        Comparator comparator = z11 ? this.f50507b : this.f50506a;
        if (comparator == null || strArr == null || strArr.length <= 0) {
            return null;
        }
        Arrays.sort(strArr, comparator);
        return strArr;
    }
}
