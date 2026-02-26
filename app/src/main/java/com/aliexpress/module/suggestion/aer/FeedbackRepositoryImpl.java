package com.aliexpress.module.suggestion.aer;

import android.content.Context;
import android.os.Build;
import com.aliexpress.service.utils.AbstractC8182a;
import java.util.Locale;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;
import okhttp3.C19767v;

/* loaded from: classes4.dex */
public final class FeedbackRepositoryImpl implements InterfaceC8095a {

    /* renamed from: a */
    public static final C8094a f24896a = new C8094a(null);

    /* renamed from: b */
    public static final C19767v f24897b = C19767v.f58299g.m63552a("image/png");

    /* renamed from: com.aliexpress.module.suggestion.aer.FeedbackRepositoryImpl$a */
    public static final class C8094a {
        public /* synthetic */ C8094a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C8094a() {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    @Override // com.aliexpress.module.suggestion.aer.InterfaceC8095a
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object mo30372a(java.lang.String r18, kotlin.coroutines.Continuation r19) {
        /*
            Method dump skipped, instructions count: 252
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.module.suggestion.aer.FeedbackRepositoryImpl.mo30372a(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    @Override // com.aliexpress.module.suggestion.aer.InterfaceC8095a
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object mo30373b(android.content.Context r31, java.lang.String r32, java.lang.String r33, java.lang.String r34, java.util.List r35, kotlin.coroutines.Continuation r36) throws java.lang.NoSuchMethodException, java.lang.ClassNotFoundException, java.lang.SecurityException {
        /*
            Method dump skipped, instructions count: 426
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.module.suggestion.aer.FeedbackRepositoryImpl.mo30373b(android.content.Context, java.lang.String, java.lang.String, java.lang.String, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: c */
    public final String m30374c(String str) {
        String strValueOf;
        if (str.length() <= 0) {
            return str;
        }
        StringBuilder sb2 = new StringBuilder();
        char cCharAt = str.charAt(0);
        if (Character.isLowerCase(cCharAt)) {
            Locale locale = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
            strValueOf = CharsKt.titlecase(cCharAt, locale);
        } else {
            strValueOf = String.valueOf(cCharAt);
        }
        sb2.append((Object) strValueOf);
        String strSubstring = str.substring(1);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        sb2.append(strSubstring);
        return sb2.toString();
    }

    /* renamed from: d */
    public final String m30375d(long j11) {
        String str;
        if (j11 >= 1024) {
            long j12 = 1024;
            j11 /= j12;
            if (j11 >= 1024) {
                j11 /= j12;
                str = "MB";
            } else {
                str = "KB";
            }
        } else {
            str = null;
        }
        StringBuilder sb2 = new StringBuilder(String.valueOf(j11));
        for (int length = sb2.length() - 3; length > 0; length -= 3) {
            sb2.insert(length, ',');
        }
        if (str != null) {
            sb2.append(str);
        }
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    /* renamed from: e */
    public final String m30376e() {
        String str = Build.MANUFACTURER;
        String str2 = Build.MODEL;
        Intrinsics.checkNotNull(str2);
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
        String lowerCase = str2.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        Intrinsics.checkNotNull(str);
        Locale locale2 = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale2, "getDefault(...)");
        String lowerCase2 = str.toLowerCase(locale2);
        Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
        if (StringsKt.startsWith$default(lowerCase, lowerCase2, false, 2, (Object) null)) {
            return m30374c(str2);
        }
        return m30374c(str) + " " + str2;
    }

    /* renamed from: f */
    public final boolean m30377f(Context context) {
        if (Build.VERSION.SDK_INT >= 23) {
            return AbstractC8182a.m30818A(context);
        }
        return false;
    }
}
