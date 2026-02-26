package b00;

import com.google.android.gms.common.api.Status;
import d00.AbstractC13874a;
import i10.C15270j;

/* renamed from: b00.v */
/* loaded from: classes.dex */
public abstract class AbstractC3214v {
    /* renamed from: a */
    public static void m14846a(Status status, C15270j c15270j) {
        m14847b(status, null, c15270j);
    }

    /* renamed from: b */
    public static void m14847b(Status status, Object obj, C15270j c15270j) {
        if (status.m34007Q0()) {
            c15270j.m53169c(obj);
        } else {
            c15270j.m53168b(AbstractC13874a.m49189a(status));
        }
    }

    /* renamed from: c */
    public static boolean m14848c(Status status, Object obj, C15270j c15270j) {
        return status.m34007Q0() ? c15270j.m53171e(obj) : c15270j.m53170d(AbstractC13874a.m49189a(status));
    }
}
