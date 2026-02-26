package dg0;

import android.text.TextUtils;
import ru.mail.verify.core.utils.Gsonable;

/* renamed from: dg0.i */
/* loaded from: classes6.dex */
public final class C14044i extends C14038c {
    private a info;
    private String[] printable;
    private b typing_check;

    /* renamed from: dg0.i$a */
    public static class a implements Gsonable {
        public String iso_country_code;
    }

    /* renamed from: dg0.i$b */
    public static class b implements Gsonable {
        private String modified_phone_number;
        private String modified_prefix;
        private String[] prefix_state;
        private Integer[] remaining_lengths;
        private int show_warning;

        /* renamed from: a */
        public final String m49661a() {
            return this.modified_phone_number;
        }

        /* renamed from: b */
        public final String m49662b() {
            return this.modified_prefix;
        }

        /* renamed from: c */
        public final Integer[] m49663c() {
            Integer[] numArr = this.remaining_lengths;
            if (numArr == null || numArr.length == 0) {
                return null;
            }
            return numArr;
        }

        /* renamed from: d */
        public final boolean m49664d() {
            String[] strArr = this.prefix_state;
            if (strArr == null) {
                return false;
            }
            for (String str : strArr) {
                if (!TextUtils.isEmpty(str) && str.equalsIgnoreCase("fixed-line")) {
                    return true;
                }
            }
            return false;
        }

        /* renamed from: e */
        public final boolean m49665e() {
            String[] strArr = this.prefix_state;
            if (strArr == null) {
                return false;
            }
            for (String str : strArr) {
                if (!TextUtils.isEmpty(str) && str.equalsIgnoreCase("mobile")) {
                    return true;
                }
            }
            return false;
        }

        /* renamed from: f */
        public final boolean m49666f() {
            return this.show_warning == 1;
        }
    }

    /* renamed from: k */
    public final a m49658k() {
        return this.info;
    }

    /* renamed from: l */
    public final String[] m49659l() {
        return this.printable;
    }

    /* renamed from: m */
    public final b m49660m() {
        return this.typing_check;
    }
}
