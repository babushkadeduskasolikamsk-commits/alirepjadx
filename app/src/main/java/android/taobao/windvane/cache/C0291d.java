package android.taobao.windvane.cache;

import android.text.TextUtils;
import com.adjust.sdk.Constants;
import com.taobao.orange.OConstant;
import java.io.UnsupportedEncodingException;
import p235g0.AbstractC14671l;

/* renamed from: android.taobao.windvane.cache.d */
/* loaded from: classes3.dex */
public class C0291d {

    /* renamed from: a */
    public long f723a;

    /* renamed from: b */
    public long f724b;

    /* renamed from: c */
    public String f725c;

    /* renamed from: d */
    public String f726d;

    /* renamed from: e */
    public String f727e;

    /* renamed from: f */
    public String f728f;

    /* renamed from: g */
    public String f729g;

    /* renamed from: h */
    public long f730h;

    /* renamed from: i */
    public boolean f731i = true;

    /* renamed from: a */
    public byte[] m924a() {
        StringBuilder sb2 = new StringBuilder();
        long j11 = this.f723a;
        if (j11 > 0) {
            sb2.append(j11);
        } else {
            sb2.append("0000000000000");
        }
        if (this.f731i) {
            sb2.append('~');
        } else {
            sb2.append('_');
        }
        long j12 = this.f724b;
        if (j12 > 0) {
            sb2.append(j12);
        } else {
            sb2.append("0000000000000");
        }
        if (this.f731i) {
            sb2.append('~');
        } else {
            sb2.append('_');
        }
        String str = this.f725c;
        if (str == null) {
            sb2.append("");
        } else {
            sb2.append(str);
        }
        if (this.f731i) {
            sb2.append('~');
        } else {
            sb2.append('_');
        }
        String str2 = this.f727e;
        if (str2 == null) {
            sb2.append("");
        } else {
            sb2.append(str2);
        }
        if (this.f731i) {
            sb2.append('~');
        } else {
            sb2.append('_');
        }
        String str3 = this.f726d;
        if (str3 == null) {
            sb2.append("");
        } else {
            sb2.append(str3);
        }
        if (this.f731i) {
            sb2.append('~');
        } else {
            sb2.append('_');
        }
        String str4 = this.f728f;
        if (str4 == null) {
            sb2.append("");
        } else {
            sb2.append(str4);
        }
        if (this.f731i) {
            sb2.append('~');
        } else {
            sb2.append('_');
        }
        if (TextUtils.isEmpty(this.f729g)) {
            sb2.append(OConstant.UTF_8);
        } else {
            sb2.append(this.f729g);
        }
        if (AbstractC14671l.m51726h()) {
            AbstractC14671l.m51719a("FileInfo", "composeFileInfoStr:" + ((Object) sb2));
        }
        try {
            return sb2.toString().getBytes(Constants.ENCODING);
        } catch (UnsupportedEncodingException e11) {
            e11.printStackTrace();
            return null;
        }
    }

    /* renamed from: b */
    public C0291d m925b() {
        if (getClass().equals(C0291d.class)) {
            return this;
        }
        C0291d c0291d = new C0291d();
        c0291d.f723a = this.f723a;
        c0291d.f724b = this.f724b;
        c0291d.f725c = this.f725c;
        c0291d.f726d = this.f726d;
        c0291d.f727e = this.f727e;
        c0291d.f728f = this.f728f;
        c0291d.f729g = this.f729g;
        c0291d.f730h = this.f730h;
        c0291d.f731i = this.f731i;
        return c0291d;
    }
}
