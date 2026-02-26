package com.aliexpress.aer.login.p077ui.loginByPhone.confirm;

import com.aliexpress.aer.login.data.models.LoginFlow;
import com.aliexpress.aer.login.tools.dto.VerificationChannel;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.aliexpress.aer.login.ui.loginByPhone.confirm.o0 */
/* loaded from: classes4.dex */
public abstract class AbstractC6331o0 {

    /* renamed from: com.aliexpress.aer.login.ui.loginByPhone.confirm.o0$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f20873a;

        static {
            int[] iArr = new int[VerificationChannel.values().length];
            try {
                iArr[VerificationChannel.SMS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[VerificationChannel.SMS_SMART_DELIVERY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[VerificationChannel.CALL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[VerificationChannel.CALL_SMART_DELIVERY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[VerificationChannel.LIBVERIFY.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[VerificationChannel.EMAIL.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[VerificationChannel.TELEGRAM_VERIFY.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            f20873a = iArr;
        }
    }

    /* renamed from: a */
    public static final LoginFlow m24914a(VerificationChannel verificationChannel) {
        Intrinsics.checkNotNullParameter(verificationChannel, "<this>");
        switch (a.f20873a[verificationChannel.ordinal()]) {
            case 1:
                return LoginFlow.Sms.f19318b;
            case 2:
                return LoginFlow.SmsSmartDelivery.f19319b;
            case 3:
                return LoginFlow.Call.f19314b;
            case 4:
                return LoginFlow.CallSmartDelivery.f19315b;
            case 5:
                return LoginFlow.Libverify.f19317b;
            case 6:
                return LoginFlow.Sms.f19318b;
            case 7:
                return LoginFlow.Telegram.f19321b;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
