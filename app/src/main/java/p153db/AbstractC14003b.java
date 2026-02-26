package p153db;

/* renamed from: db.b */
/* loaded from: classes4.dex */
public abstract class AbstractC14003b {
    /* renamed from: a */
    public static final String m49573a(int i11, Integer num) {
        Object obj = num;
        if (num == null) {
            obj = "UNKNOWN";
        }
        return "SERVER_ERROR_" + obj + "_" + i11;
    }
}
