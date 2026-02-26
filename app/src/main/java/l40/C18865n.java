package l40;

import android.text.TextUtils;
import com.google.firebase.installations.local.AbstractC12103b;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import o40.C19567b;
import o40.InterfaceC19566a;

/* renamed from: l40.n */
/* loaded from: classes.dex */
public final class C18865n {

    /* renamed from: b */
    public static final long f55003b = TimeUnit.HOURS.toSeconds(1);

    /* renamed from: c */
    public static final Pattern f55004c = Pattern.compile("\\AA[\\w-]{38}\\z");

    /* renamed from: d */
    public static C18865n f55005d;

    /* renamed from: a */
    public final InterfaceC19566a f55006a;

    public C18865n(InterfaceC19566a interfaceC19566a) {
        this.f55006a = interfaceC19566a;
    }

    /* renamed from: c */
    public static C18865n m60594c() {
        return m60595d(C19567b.m62595a());
    }

    /* renamed from: d */
    public static C18865n m60595d(InterfaceC19566a interfaceC19566a) {
        if (f55005d == null) {
            f55005d = new C18865n(interfaceC19566a);
        }
        return f55005d;
    }

    /* renamed from: g */
    public static boolean m60596g(String str) {
        return f55004c.matcher(str).matches();
    }

    /* renamed from: h */
    public static boolean m60597h(String str) {
        return str.contains(StringUtils.PROCESS_POSTFIX_DELIMITER);
    }

    /* renamed from: a */
    public long m60598a() {
        return this.f55006a.currentTimeMillis();
    }

    /* renamed from: b */
    public long m60599b() {
        return TimeUnit.MILLISECONDS.toSeconds(m60598a());
    }

    /* renamed from: e */
    public long m60600e() {
        return (long) (Math.random() * 1000.0d);
    }

    /* renamed from: f */
    public boolean m60601f(AbstractC12103b abstractC12103b) {
        return TextUtils.isEmpty(abstractC12103b.mo43554b()) || abstractC12103b.mo43560h() + abstractC12103b.mo43555c() < m60599b() + f55003b;
    }
}
