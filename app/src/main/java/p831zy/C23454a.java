package p831zy;

import bz.InterfaceC3476g;
import com.adjust.sdk.Constants;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.regex.Pattern;
import p797yy.C23271c;

/* renamed from: zy.a */
/* loaded from: classes.dex */
public final class C23454a implements InterfaceC3476g {

    /* renamed from: c */
    public static final String f69877c;

    /* renamed from: d */
    public static final String f69878d;

    /* renamed from: e */
    public static final String f69879e;

    /* renamed from: f */
    public static final Set f69880f;

    /* renamed from: g */
    public static final C23454a f69881g;

    /* renamed from: h */
    public static final C23454a f69882h;

    /* renamed from: a */
    public final String f69883a;

    /* renamed from: b */
    public final String f69884b;

    static {
        String strM74228a = AbstractC23458e.m74228a("hts/frbslgiggolai.o/0clgbthfra=snpoo", "tp:/ieaeogn.ogepscmvc/o/ac?omtjo_rt3");
        f69877c = strM74228a;
        String strM74228a2 = AbstractC23458e.m74228a("hts/frbslgigp.ogepscmv/ieo/eaybtho", "tp:/ieaeogn-agolai.o/1frlglgc/aclg");
        f69878d = strM74228a2;
        String strM74228a3 = AbstractC23458e.m74228a("AzSCki82AwsLzKd5O8zo", "IayckHiZRO1EFl1aGoK");
        f69879e = strM74228a3;
        f69880f = Collections.unmodifiableSet(new HashSet(Arrays.asList(C23271c.m73650b("proto"), C23271c.m73650b("json"))));
        f69881g = new C23454a(strM74228a, null);
        f69882h = new C23454a(strM74228a2, strM74228a3);
    }

    public C23454a(String str, String str2) {
        this.f69883a = str;
        this.f69884b = str2;
    }

    /* renamed from: c */
    public static C23454a m74211c(byte[] bArr) {
        String str = new String(bArr, Charset.forName(Constants.ENCODING));
        if (!str.startsWith("1$")) {
            throw new IllegalArgumentException("Version marker missing from extras");
        }
        String[] strArrSplit = str.substring(2).split(Pattern.quote("\\"), 2);
        if (strArrSplit.length != 2) {
            throw new IllegalArgumentException("Extra is not a valid encoded LegacyFlgDestination");
        }
        String str2 = strArrSplit[0];
        if (str2.isEmpty()) {
            throw new IllegalArgumentException("Missing endpoint in CCTDestination extras");
        }
        String str3 = strArrSplit[1];
        if (str3.isEmpty()) {
            str3 = null;
        }
        return new C23454a(str2, str3);
    }

    @Override // bz.InterfaceC3476g
    /* renamed from: a */
    public Set mo15419a() {
        return f69880f;
    }

    /* renamed from: b */
    public byte[] m74212b() {
        String str = this.f69884b;
        if (str == null && this.f69883a == null) {
            return null;
        }
        String str2 = this.f69883a;
        if (str == null) {
            str = "";
        }
        return String.format("%s%s%s%s", "1$", str2, "\\", str).getBytes(Charset.forName(Constants.ENCODING));
    }

    /* renamed from: d */
    public String m74213d() {
        return this.f69884b;
    }

    /* renamed from: e */
    public String m74214e() {
        return this.f69883a;
    }

    @Override // bz.InterfaceC3475f
    public byte[] getExtras() {
        return m74212b();
    }

    @Override // bz.InterfaceC3475f
    public String getName() {
        return "cct";
    }
}
