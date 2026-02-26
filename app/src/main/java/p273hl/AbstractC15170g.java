package p273hl;

import com.aliexpress.aer.login.tools.dto.VerificationChannel;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import tk.AbstractC21890g;

/* renamed from: hl.g */
/* loaded from: classes4.dex */
public abstract class AbstractC15170g {

    /* renamed from: hl.g$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f44865a;

        static {
            int[] iArr = new int[VerificationChannel.values().length];
            try {
                iArr[VerificationChannel.EMAIL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[VerificationChannel.SMS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[VerificationChannel.CALL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[VerificationChannel.SMS_SMART_DELIVERY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[VerificationChannel.CALL_SMART_DELIVERY.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[VerificationChannel.LIBVERIFY.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[VerificationChannel.TELEGRAM_VERIFY.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            f44865a = iArr;
        }
    }

    /* renamed from: a */
    public static final int m52968a(VerificationChannel verificationChannel) {
        Intrinsics.checkNotNullParameter(verificationChannel, "<this>");
        switch (a.f44865a[verificationChannel.ordinal()]) {
            case 1:
                return AbstractC21890g.f65183h;
            case 2:
                return AbstractC21890g.f65185j;
            case 3:
                return AbstractC21890g.f65182g;
            case 4:
                return AbstractC21890g.f65185j;
            case 5:
                return AbstractC21890g.f65182g;
            case 6:
                return AbstractC21890g.f65184i;
            case 7:
                return AbstractC21890g.f65186k;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
