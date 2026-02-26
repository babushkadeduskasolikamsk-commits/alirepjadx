package d00;

import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* renamed from: d00.k */
/* loaded from: classes.dex */
public abstract class AbstractC13904k {

    /* renamed from: d00.k$a */
    /* loaded from: classes5.dex */
    public static final class a {

        /* renamed from: a */
        public final List f41325a;

        /* renamed from: b */
        public final Object f41326b;

        public /* synthetic */ a(Object obj, byte[] bArr) {
            AbstractC13910m.m49335l(obj);
            this.f41326b = obj;
            this.f41325a = new ArrayList();
        }

        /* renamed from: a */
        public a m49316a(String str, Object obj) {
            AbstractC13910m.m49335l(str);
            int length = str.length();
            String strValueOf = String.valueOf(obj);
            StringBuilder sb2 = new StringBuilder(length + 1 + strValueOf.length());
            sb2.append(str);
            sb2.append("=");
            sb2.append(strValueOf);
            this.f41325a.add(sb2.toString());
            return this;
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder(100);
            sb2.append(this.f41326b.getClass().getSimpleName());
            sb2.append('{');
            List list = this.f41325a;
            int size = list.size();
            for (int i11 = 0; i11 < size; i11++) {
                sb2.append((String) list.get(i11));
                if (i11 < size - 1) {
                    sb2.append(AVFSCacheConstants.COMMA_SEP);
                }
            }
            sb2.append('}');
            return sb2.toString();
        }
    }

    /* renamed from: a */
    public static boolean m49313a(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    /* renamed from: b */
    public static int m49314b(Object... objArr) {
        return Arrays.hashCode(objArr);
    }

    /* renamed from: c */
    public static a m49315c(Object obj) {
        return new a(obj, null);
    }
}
