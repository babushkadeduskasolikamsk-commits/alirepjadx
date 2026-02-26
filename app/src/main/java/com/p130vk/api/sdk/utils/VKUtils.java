package com.p130vk.api.sdk.utils;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.graphics.Point;
import android.net.Uri;
import android.os.Build;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import android.webkit.CookieManager;
import com.adjust.sdk.Constants;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import okio.C19781e;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes5.dex */
public final class VKUtils {

    /* renamed from: a */
    public static final VKUtils f39800a = new VKUtils();

    public static final class MD5 {

        /* renamed from: b */
        public static final /* synthetic */ KProperty[] f39802b = {Reflection.property1(new PropertyReference1Impl(MD5.class, "tmpBuilder", "getTmpBuilder()Ljava/lang/StringBuilder;", 0))};

        /* renamed from: a */
        public static final MD5 f39801a = new MD5();

        /* renamed from: c */
        public static final char[] f39803c = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

        /* renamed from: d */
        public static final InterfaceC13367d f39804d = AbstractC13369f.m47791a(new Function0<StringBuilder>() { // from class: com.vk.api.sdk.utils.VKUtils$MD5$tmpBuilder$2
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final StringBuilder invoke() {
                return new StringBuilder();
            }
        });

        /* renamed from: a */
        public static final String m47770a(String h11) throws NoSuchAlgorithmException {
            Intrinsics.checkNotNullParameter(h11, "h");
            try {
                MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                Charset charsetForName = Charset.forName(Constants.ENCODING);
                Intrinsics.checkNotNullExpressionValue(charsetForName, "forName(charsetName)");
                byte[] bytes = h11.getBytes(charsetForName);
                Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
                byte[] md5 = messageDigest.digest(bytes);
                MD5 md52 = f39801a;
                md52.m47772b().setLength(0);
                Intrinsics.checkNotNullExpressionValue(md5, "md5");
                m47771c(md5);
                String string = md52.m47772b().toString();
                Intrinsics.checkNotNullExpressionValue(string, "tmpBuilder.toString()");
                return string;
            } catch (Exception unused) {
                return "";
            }
        }

        /* renamed from: c */
        public static final void m47771c(byte[] bArr) {
            int length = bArr.length;
            int i11 = 0;
            while (i11 < length) {
                byte b11 = bArr[i11];
                i11++;
                MD5 md5 = f39801a;
                StringBuilder sbM47772b = md5.m47772b();
                char[] cArr = f39803c;
                sbM47772b.append(cArr[(b11 & 240) >> 4]);
                md5.m47772b().append(cArr[b11 & 15]);
            }
        }

        /* renamed from: b */
        public final StringBuilder m47772b() {
            return (StringBuilder) f39804d.getValue(this, f39802b[0]);
        }
    }

    /* renamed from: d */
    public static final Map m47760d(String str) {
        if (str == null) {
            return null;
        }
        List listSplit$default = StringsKt.split$default((CharSequence) str, new String[]{"&"}, false, 0, 6, (Object) null);
        HashMap map = new HashMap(listSplit$default.size());
        Iterator it = listSplit$default.iterator();
        while (it.hasNext()) {
            List listSplit$default2 = StringsKt.split$default((CharSequence) it.next(), new String[]{"="}, false, 0, 6, (Object) null);
            if (listSplit$default2.size() > 1) {
                map.put(listSplit$default2.get(0), listSplit$default2.get(1));
            }
        }
        return map;
    }

    /* renamed from: i */
    public static final boolean m47761i(Context context, String action, Uri uri, String allowedPackage) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(allowedPackage, "allowedPackage");
        PackageManager packageManager = context.getPackageManager();
        List<ResolveInfo> listQueryIntentActivities = packageManager == null ? null : packageManager.queryIntentActivities(new Intent(action, uri), 65536);
        if (listQueryIntentActivities == null) {
            return false;
        }
        List<ResolveInfo> list = listQueryIntentActivities;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (Intrinsics.areEqual(((ResolveInfo) it.next()).activityInfo.packageName, allowedPackage)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: j */
    public static final String m47762j(String str) {
        if (str == null) {
            return "";
        }
        int iCharCount = 0;
        while (iCharCount < str.length()) {
            int iCodePointAt = str.codePointAt(iCharCount);
            if (32 > iCodePointAt || iCodePointAt >= 127) {
                C19781e c19781e = new C19781e();
                c19781e.mo63826n0(str, 0, iCharCount);
                while (iCharCount < str.length()) {
                    int iCodePointAt2 = str.codePointAt(iCharCount);
                    c19781e.m63784G1((32 > iCodePointAt2 || iCodePointAt2 >= 127) ? 63 : iCodePointAt2);
                    iCharCount += Character.charCount(iCodePointAt2);
                }
                return c19781e.m63801U();
            }
            iCharCount += Character.charCount(iCodePointAt);
        }
        return str;
    }

    /* renamed from: a */
    public final void m47763a() {
        CookieManager.getInstance().removeAllCookies(null);
    }

    /* renamed from: b */
    public final float m47764b() {
        return m47766e().density;
    }

    /* renamed from: c */
    public final int m47765c(int i11) {
        return (int) Math.ceil(i11 * m47764b());
    }

    /* renamed from: e */
    public final DisplayMetrics m47766e() {
        DisplayMetrics displayMetrics = Resources.getSystem().getDisplayMetrics();
        Intrinsics.checkNotNullExpressionValue(displayMetrics, "getSystem().displayMetrics");
        return displayMetrics;
    }

    /* renamed from: f */
    public final void m47767f(Display display, Point point) {
        if (display == null) {
            return;
        }
        display.getRealSize(point);
    }

    /* renamed from: g */
    public final void m47768g(Display display, Point point) {
        Display.Mode mode = display == null ? null : display.getMode();
        point.x = mode == null ? 0 : mode.getPhysicalWidth();
        point.y = mode != null ? mode.getPhysicalHeight() : 0;
    }

    /* renamed from: h */
    public final Point m47769h(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Point point = new Point();
        Object systemService = context.getSystemService("window");
        if (systemService == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.view.WindowManager");
        }
        Display defaultDisplay = ((WindowManager) systemService).getDefaultDisplay();
        if (Build.VERSION.SDK_INT >= 23) {
            m47768g(defaultDisplay, point);
            return point;
        }
        m47767f(defaultDisplay, point);
        return point;
    }
}
