package com.alibaba.aliexpress.featuremanager;

import com.google.android.play.core.tasks.Task;
import kotlin.jvm.internal.Intrinsics;
import t20.AbstractC21682c;

/* renamed from: com.alibaba.aliexpress.featuremanager.j */
/* loaded from: classes3.dex */
public abstract class AbstractC4055j {
    /* renamed from: a */
    public static final String m16965a(int i11) {
        String str;
        StringBuilder sb2 = new StringBuilder();
        if (i11 != -100) {
            switch (i11) {
                case -14:
                    str = "PLAY_STORE_NOT_FOUND";
                    break;
                case -13:
                    str = "SPLITCOMPAT_COPY_ERROR";
                    break;
                case -12:
                    str = "SPLITCOMPAT_EMULATION_ERROR";
                    break;
                case -11:
                    str = "SPLITCOMPAT_VERIFICATION_ERROR";
                    break;
                case -10:
                    str = "INSUFFICIENT_STORAGE";
                    break;
                case -9:
                    str = "SERVICE_DIED";
                    break;
                case -8:
                    str = "INCOMPATIBLE_WITH_EXISTING_SESSION";
                    break;
                case -7:
                    str = "ACCESS_DENIED";
                    break;
                case -6:
                    str = "NETWORK_ERROR";
                    break;
                case -5:
                    str = "API_NOT_AVAILABLE";
                    break;
                case -4:
                    str = "SESSION_NOT_FOUND";
                    break;
                case -3:
                    str = "INVALID_REQUEST";
                    break;
                case -2:
                    str = "MODULE_UNAVAILABLE";
                    break;
                case -1:
                    str = "ACTIVE_SESSIONS_LIMIT_EXCEEDED";
                    break;
                case 0:
                    str = "NO_ERROR";
                    break;
                default:
                    str = "UNKNOWN_ERROR";
                    break;
            }
        } else {
            str = "INTERNAL_ERROR";
        }
        sb2.append(str);
        sb2.append('(');
        sb2.append(i11);
        sb2.append(')');
        return sb2.toString();
    }

    /* renamed from: b */
    public static final String m16966b(AbstractC21682c toSessionStateString) {
        Intrinsics.checkParameterIsNotNull(toSessionStateString, "$this$toSessionStateString");
        String str = "SplitInstallSessionState{sessionId=" + toSessionStateString.mo69483f() + ", status=" + m16967c(toSessionStateString.mo69484g()) + ", errorCode=" + m16965a(toSessionStateString.mo69479b()) + ", bytesDownloaded=" + toSessionStateString.mo69478a() + ", totalBytesToDownload=" + toSessionStateString.mo69485h() + ", moduleNamesNullable=" + toSessionStateString.m69481d() + ", languagesNullable=" + toSessionStateString.m69480c() + ", resolutionIntent=" + toSessionStateString.mo69482e() + "}";
        Intrinsics.checkExpressionValueIsNotNull(str, "StringBuilder()\n        …(\"}\")\n        .toString()");
        return str;
    }

    /* renamed from: c */
    public static final String m16967c(int i11) {
        StringBuilder sb2 = new StringBuilder();
        String str = "UNKNOWN_STATUS";
        switch (i11) {
            case 1:
                str = "PENDING";
                break;
            case 2:
                str = "DOWNLOADING";
                break;
            case 3:
                str = "DOWNLOADED";
                break;
            case 4:
                str = "INSTALLING";
                break;
            case 5:
                str = "INSTALLED";
                break;
            case 6:
                str = "FAILED";
                break;
            case 7:
                str = "CANCELED";
                break;
            case 8:
                str = "REQUIRES_USER_CONFIRMATION";
                break;
            case 9:
                str = "CANCELING";
                break;
        }
        sb2.append(str);
        sb2.append('(');
        sb2.append(i11);
        sb2.append(')');
        return sb2.toString();
    }

    /* renamed from: d */
    public static final String m16968d(Task toTaskString) {
        Intrinsics.checkParameterIsNotNull(toTaskString, "$this$toTaskString");
        StringBuilder sb2 = new StringBuilder();
        if (toTaskString.isComplete() && toTaskString.isSuccessful()) {
            sb2.append("Task{sessionId=");
            sb2.append(toTaskString.getResult());
            sb2.append(", isComplete=");
        } else {
            sb2.append("Task{isComplete=");
        }
        sb2.append(toTaskString.isComplete());
        sb2.append(", isSuccessful=");
        sb2.append(toTaskString.isSuccessful());
        sb2.append(", exception=");
        sb2.append(toTaskString.getException());
        sb2.append("}");
        String string = sb2.toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "StringBuilder()\n        …(\"}\")\n        .toString()");
        return string;
    }
}
