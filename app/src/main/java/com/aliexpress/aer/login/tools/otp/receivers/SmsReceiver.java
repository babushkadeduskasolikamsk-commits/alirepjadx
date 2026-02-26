package com.aliexpress.aer.login.tools.otp.receivers;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.aliexpress.aer.login.tools.otp.OneTimePassword;
import com.google.android.gms.common.api.Status;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

@Metadata(m57990d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\t\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\r\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0011\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m57991d2 = {"Lcom/aliexpress/aer/login/tools/otp/receivers/SmsReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "Landroid/content/Context;", "context", "Landroid/content/Intent;", "intent", "", "onReceive", "(Landroid/content/Context;Landroid/content/Intent;)V", "Landroid/os/Bundle;", "extras", "b", "(Landroid/os/Bundle;)V", "", "message", "a", "(Ljava/lang/String;)Ljava/lang/String;", "module-login-tools_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nSmsReceiver.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SmsReceiver.kt\ncom/aliexpress/aer/login/tools/otp/receivers/SmsReceiver\n+ 2 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n*L\n1#1,39:1\n434#2:40\n507#2,5:41\n*S KotlinDebug\n*F\n+ 1 SmsReceiver.kt\ncom/aliexpress/aer/login/tools/otp/receivers/SmsReceiver\n*L\n37#1:40\n37#1:41,5\n*E\n"})
/* loaded from: classes4.dex */
public final class SmsReceiver extends BroadcastReceiver {
    /* renamed from: a */
    public final String m23327a(String message) throws IOException {
        String strTake;
        if (message == null) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder();
        int length = message.length();
        for (int i11 = 0; i11 < length; i11++) {
            char cCharAt = message.charAt(i11);
            if (Character.isDigit(cCharAt)) {
                sb2.append(cCharAt);
            }
        }
        String string = sb2.toString();
        return (string == null || (strTake = StringsKt.take(string, OneTimePassword.f19836a.m23317g())) == null) ? "" : strTake;
    }

    /* renamed from: b */
    public final void m23328b(Bundle extras) {
        Object obj = extras != null ? extras.get("com.google.android.gms.auth.api.phone.EXTRA_STATUS") : null;
        Status status = obj instanceof Status ? (Status) obj : null;
        if (status == null || status.m34012t() != 0) {
            return;
        }
        OneTimePassword.f19836a.m23321p(m23327a(extras.getString("com.google.android.gms.auth.api.phone.EXTRA_SMS_MESSAGE")));
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (Intrinsics.areEqual(intent != null ? intent.getAction() : null, "com.google.android.gms.auth.api.phone.SMS_RETRIEVED")) {
            m23328b(intent.getExtras());
        }
    }
}
