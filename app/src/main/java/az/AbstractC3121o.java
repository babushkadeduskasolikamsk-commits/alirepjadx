package az;

import az.C3114h;
import com.google.android.datatransport.cct.internal.ClientInfo;
import com.google.android.datatransport.cct.internal.QosTier;
import java.util.List;

/* renamed from: az.o */
/* loaded from: classes.dex */
public abstract class AbstractC3121o {

    /* renamed from: az.o$a */
    public static abstract class a {
        /* renamed from: a */
        public abstract AbstractC3121o mo14534a();

        /* renamed from: b */
        public abstract a mo14535b(ClientInfo clientInfo);

        /* renamed from: c */
        public abstract a mo14536c(List list);

        /* renamed from: d */
        public abstract a mo14537d(Integer num);

        /* renamed from: e */
        public abstract a mo14538e(String str);

        /* renamed from: f */
        public abstract a mo14539f(QosTier qosTier);

        /* renamed from: g */
        public abstract a mo14540g(long j11);

        /* renamed from: h */
        public abstract a mo14541h(long j11);

        /* renamed from: i */
        public a m14552i(int i11) {
            return mo14537d(Integer.valueOf(i11));
        }

        /* renamed from: j */
        public a m14553j(String str) {
            return mo14538e(str);
        }
    }

    /* renamed from: a */
    public static a m14551a() {
        return new C3114h.b();
    }

    /* renamed from: b */
    public abstract ClientInfo mo14527b();

    /* renamed from: c */
    public abstract List mo14528c();

    /* renamed from: d */
    public abstract Integer mo14529d();

    /* renamed from: e */
    public abstract String mo14530e();

    /* renamed from: f */
    public abstract QosTier mo14531f();

    /* renamed from: g */
    public abstract long mo14532g();

    /* renamed from: h */
    public abstract long mo14533h();
}
