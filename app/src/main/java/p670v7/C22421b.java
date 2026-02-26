package p670v7;

import android.taobao.windvane.jsbridge.WVApiPlugin;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.ConnectException;
import java.net.MalformedURLException;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;

/* renamed from: v7.b */
/* loaded from: classes4.dex */
public class C22421b {

    /* renamed from: a */
    public int f66620a;

    /* renamed from: b */
    public String f66621b;

    public C22421b(int i11, String str) {
        this.f66620a = i11;
        this.f66621b = str;
    }

    /* renamed from: a */
    public static C22421b m71542a(int i11) {
        if (i11 == 400) {
            return new C22421b(4003, i11 + "");
        }
        if (i11 == 403) {
            return new C22421b(WVApiPlugin.REQUEST_PICK_PHOTO, i11 + "");
        }
        if (i11 == 404) {
            return new C22421b(WVApiPlugin.REQUEST_TAKE_PHOTO, i11 + "");
        }
        if (i11 == 503) {
            return new C22421b(4004, i11 + "");
        }
        if (i11 == 502) {
            return new C22421b(4005, i11 + "");
        }
        if (i11 == 302) {
            return new C22421b(4005, i11 + "");
        }
        return new C22421b(4010, i11 + "");
    }

    /* renamed from: b */
    public static C22421b m71543b(Throwable th2) {
        return th2 == null ? new C22421b(1, "unKnow") : th2 instanceof SocketException ? m71545d(th2) : th2 instanceof UnknownHostException ? new C22421b(2001, th2.getMessage()) : th2 instanceof SocketTimeoutException ? new C22421b(3001, th2.getMessage()) : th2 instanceof IOException ? m71544c(th2) : new C22421b(1, th2.getMessage());
    }

    /* renamed from: c */
    public static C22421b m71544c(Throwable th2) {
        return th2 instanceof FileNotFoundException ? new C22421b(6001, th2.getMessage()) : th2 instanceof MalformedURLException ? new C22421b(6002, th2.getMessage()) : new C22421b(6010, th2.getMessage());
    }

    /* renamed from: d */
    public static C22421b m71545d(Throwable th2) {
        return th2 instanceof ConnectException ? new C22421b(1004, th2.getMessage()) : th2.getMessage().contains("ECONNRESET") ? new C22421b(1001, th2.getMessage()) : th2.getMessage().contains("readAsciiLine") ? new C22421b(1002, th2.getMessage()) : th2.getMessage().contains("readUtf8LineStrict") ? new C22421b(1003, th2.getMessage()) : new C22421b(1010, th2.getMessage());
    }

    public String toString() {
        return this.f66620a + StringUtils.PROCESS_POSTFIX_DELIMITER + this.f66621b;
    }
}
