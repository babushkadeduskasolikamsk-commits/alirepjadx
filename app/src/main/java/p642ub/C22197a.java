package p642ub;

/* renamed from: ub.a */
/* loaded from: classes4.dex */
public class C22197a {

    /* renamed from: a */
    public int f65840a;

    /* renamed from: b */
    public String f65841b;

    public C22197a(int i11, String str) {
        this.f65841b = str;
        this.f65840a = i11;
    }

    /* renamed from: a */
    public final void m70720a(StringBuilder sb2) {
        String str = this.f65841b;
        if (str != null) {
            sb2.append(String.format("; %s", str));
        }
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("VKError (");
        int i11 = this.f65840a;
        switch (i11) {
            case -106:
                sb2.append("Other error");
            case -105:
                sb2.append("HTTP failed");
                break;
            case -104:
                sb2.append("JSON failed");
                break;
            case -103:
                sb2.append("Request wasn't prepared");
                break;
            case -102:
                sb2.append("Canceled");
                break;
            case -101:
                sb2.append("API error");
                break;
            default:
                sb2.append(String.format("code: %d; ", Integer.valueOf(i11)));
                break;
        }
        m70720a(sb2);
        sb2.append(")");
        return sb2.toString();
    }
}
