package p211f8;

import android.graphics.Point;
import androidx.core.util.C1610e;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* renamed from: f8.b */
/* loaded from: classes4.dex */
public class C14453b {

    /* renamed from: a */
    public long f42761a;

    /* renamed from: b */
    public long f42762b;

    /* renamed from: c */
    public long f42763c;

    /* renamed from: d */
    public long f42764d;

    /* renamed from: e */
    public Map f42765e;

    /* renamed from: f */
    public List f42766f;

    /* renamed from: g */
    public String f42767g;

    /* renamed from: h */
    public String f42768h;

    /* renamed from: i */
    public Throwable f42769i;

    /* renamed from: j */
    public int f42770j;

    /* renamed from: k */
    public long f42771k;

    /* renamed from: l */
    public String f42772l;

    /* renamed from: m */
    public String f42773m;

    /* renamed from: n */
    public String f42774n;

    /* renamed from: o */
    public boolean f42775o;

    /* renamed from: p */
    public int f42776p = -1;

    /* renamed from: q */
    public String f42777q;

    /* renamed from: r */
    public String f42778r;

    /* renamed from: s */
    public Point f42779s;

    /* renamed from: t */
    public Point f42780t;

    /* renamed from: a */
    public void m50882a(String str, String str2) {
        if (this.f42766f == null) {
            this.f42766f = new ArrayList();
        }
        this.f42766f.add(new C1610e(str, str2));
    }

    /* renamed from: b */
    public List m50883b() {
        return this.f42766f;
    }

    /* renamed from: c */
    public void m50884c(List list) {
        this.f42766f = list;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("url:");
        sb2.append(this.f42768h);
        sb2.append("\nprotocol:");
        sb2.append(this.f42767g);
        sb2.append("\nresponseHeaders:");
        Map map = this.f42765e;
        sb2.append(map != null ? map.toString() : " ");
        sb2.append("\nstartTimeStamp:");
        sb2.append(this.f42761a);
        sb2.append("\nfirstByteTimeStamp:");
        sb2.append(this.f42762b);
        sb2.append("\nfinishTimeStamp:");
        sb2.append(this.f42764d);
        return sb2.toString();
    }
}
