package pk;

import com.aliexpress.aer.login.tools.AbstractC5775f;
import com.aliexpress.aer.login.tools.mask.PhoneMask;
import com.redmadrobot.inputmask.model.Notation;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* renamed from: pk.k */
/* loaded from: classes4.dex */
public final class C20240k {

    /* renamed from: b */
    public static final a f59531b = new a(null);

    /* renamed from: c */
    public static final Notation f59532c = new Notation('p', " +-()0123456789", true);

    /* renamed from: a */
    public final List f59533a;

    /* renamed from: pk.k$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final Notation m64788a() {
            return C20240k.f59532c;
        }

        public a() {
        }
    }

    /* renamed from: pk.k$b */
    public static final class b {

        /* renamed from: a */
        public final PhoneMask f59534a;

        /* renamed from: b */
        public final String f59535b;

        public b(PhoneMask phoneMask, String phone) {
            Intrinsics.checkNotNullParameter(phone, "phone");
            this.f59534a = phoneMask;
            this.f59535b = phone;
        }

        /* renamed from: a */
        public final PhoneMask m64789a() {
            return this.f59534a;
        }

        /* renamed from: b */
        public final String m64790b() {
            return this.f59535b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return Intrinsics.areEqual(this.f59534a, bVar.f59534a) && Intrinsics.areEqual(this.f59535b, bVar.f59535b);
        }

        public int hashCode() {
            PhoneMask phoneMask = this.f59534a;
            return ((phoneMask == null ? 0 : phoneMask.hashCode()) * 31) + this.f59535b.hashCode();
        }

        public String toString() {
            return "PastingPhoneResult(mask=" + this.f59534a + ", phone=" + this.f59535b + ")";
        }
    }

    public C20240k(List phoneMasks) {
        Intrinsics.checkNotNullParameter(phoneMasks, "phoneMasks");
        this.f59533a = phoneMasks;
    }

    /* renamed from: b */
    public final PhoneMask m64782b(String str) {
        Object obj;
        Iterator it = this.f59533a.iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            PhoneMask phoneMask = (PhoneMask) next;
            if (StringsKt.startsWith$default(AbstractC5775f.m23276c(str), phoneMask.getPhoneCodeWithoutPlus(), false, 2, (Object) null) && AbstractC5775f.m23276c(str).length() == AbstractC5775f.m23276c(phoneMask.getPhoneMask()).length()) {
                obj = next;
                break;
            }
        }
        return (PhoneMask) obj;
    }

    /* renamed from: c */
    public final PhoneMask m64783c(String str) throws IOException {
        Object next;
        Iterator it = this.f59533a.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            String phoneMask = ((PhoneMask) next).getPhoneMask();
            StringBuilder sb2 = new StringBuilder();
            int length = phoneMask.length();
            for (int i11 = 0; i11 < length; i11++) {
                char cCharAt = phoneMask.charAt(i11);
                if (cCharAt == '0') {
                    sb2.append(cCharAt);
                }
            }
            if (sb2.toString().length() == AbstractC5775f.m23276c(str).length()) {
                break;
            }
        }
        return (PhoneMask) next;
    }

    /* renamed from: d */
    public final PhoneMask m64784d(String phone) {
        Object obj;
        Intrinsics.checkNotNullParameter(phone, "phone");
        Iterator it = this.f59533a.iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            PhoneMask phoneMask = (PhoneMask) next;
            if (StringsKt.startsWith$default(AbstractC5775f.m23276c(phone), phoneMask.getPhoneCodeWithoutPlus(), false, 2, (Object) null) && AbstractC5775f.m23276c(phone).length() > AbstractC5775f.m23276c(phoneMask.getPhoneMask()).length()) {
                obj = next;
                break;
            }
        }
        return (PhoneMask) obj;
    }

    /* renamed from: e */
    public final PhoneMask m64785e(String phone) {
        Object obj;
        Intrinsics.checkNotNullParameter(phone, "phone");
        Iterator it = this.f59533a.iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            PhoneMask phoneMask = (PhoneMask) next;
            if (StringsKt.startsWith$default(AbstractC5775f.m23276c(phone), phoneMask.getPhoneCodeWithoutPlus(), false, 2, (Object) null) && AbstractC5775f.m23276c(phone).length() <= AbstractC5775f.m23276c(phoneMask.getPhoneMask()).length()) {
                obj = next;
                break;
            }
        }
        return (PhoneMask) obj;
    }

    /* renamed from: f */
    public final b m64786f(String currentPhone, String text, PhoneMask phoneMask) throws IOException {
        Intrinsics.checkNotNullParameter(currentPhone, "currentPhone");
        Intrinsics.checkNotNullParameter(text, "text");
        String strM23276c = AbstractC5775f.m23276c(text);
        if (phoneMask != null && m64787g(phoneMask, strM23276c)) {
            return new b(phoneMask, phoneMask.getPhoneCodeWithoutPlus() + strM23276c);
        }
        PhoneMask phoneMaskM64782b = m64782b(strM23276c);
        if (phoneMaskM64782b != null) {
            return new b(phoneMaskM64782b, strM23276c);
        }
        PhoneMask phoneMaskM64783c = m64783c(strM23276c);
        if (phoneMaskM64783c != null) {
            return new b(phoneMaskM64783c, phoneMaskM64783c.getPhoneCodeWithoutPlus() + strM23276c);
        }
        if (phoneMask != null || !StringsKt.isBlank(currentPhone)) {
            return new b(phoneMask, currentPhone + strM23276c);
        }
        StringBuilder sb2 = new StringBuilder();
        int length = text.length();
        for (int i11 = 0; i11 < length; i11++) {
            char cCharAt = text.charAt(i11);
            if (StringsKt.contains$default((CharSequence) " +-()0123456789", cCharAt, false, 2, (Object) null)) {
                sb2.append(cCharAt);
            }
        }
        return new b(null, currentPhone + sb2.toString());
    }

    /* renamed from: g */
    public final boolean m64787g(PhoneMask phoneMask, String str) throws IOException {
        String phoneMask2 = phoneMask.getPhoneMask();
        StringBuilder sb2 = new StringBuilder();
        int length = phoneMask2.length();
        for (int i11 = 0; i11 < length; i11++) {
            char cCharAt = phoneMask2.charAt(i11);
            if (cCharAt == '0') {
                sb2.append(cCharAt);
            }
        }
        return sb2.toString().length() == AbstractC5775f.m23276c(str).length();
    }
}
