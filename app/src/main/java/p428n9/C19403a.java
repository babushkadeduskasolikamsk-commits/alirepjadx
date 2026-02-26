package p428n9;

/* renamed from: n9.a */
/* loaded from: classes4.dex */
public class C19403a extends AbstractC19405c {

    /* renamed from: f */
    public String f56906f;

    /* renamed from: g */
    public String f56907g;

    /* renamed from: h */
    public String f56908h;

    /* renamed from: i */
    public String f56909i;

    public C19403a(String str, String str2, String str3, String str4, String str5, boolean z11, String str6, String str7) {
        super(str, str2, str6, str7);
        this.f56908h = str3;
        this.f56906f = str4;
        this.f56907g = str5;
        this.f56909i = z11 ? "1" : "0";
    }

    /* renamed from: a */
    public boolean m62169a() {
        return "1".equalsIgnoreCase(this.f56909i);
    }

    public String toString() {
        return "TempAlarm{ module='" + this.f56912a + "', monitorPoint='" + this.f56913b + "', commitTime=" + this.f56914c + ", access='" + this.f56915d + "', accessSubType='" + this.f56916e + "', arg='" + this.f56908h + "', errCode='" + this.f56906f + "', errMsg='" + this.f56907g + "', success='" + this.f56909i + "'}";
    }
}
