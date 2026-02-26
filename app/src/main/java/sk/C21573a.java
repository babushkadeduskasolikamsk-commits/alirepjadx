package sk;

import android.content.Context;
import android.content.Intent;
import com.aliexpress.aer.login.p077ui.passwordRecovery.PasswordRecoveryActivity;
import kotlin.jvm.internal.Intrinsics;
import p350k0.AbstractC17618a;

/* renamed from: sk.a */
/* loaded from: classes4.dex */
public final class C21573a extends AbstractC17618a {
    @Override // p350k0.AbstractC17618a
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public Intent mo1228a(Context context, String input) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(input, "input");
        return PasswordRecoveryActivity.INSTANCE.m25211a(context, input);
    }

    @Override // p350k0.AbstractC17618a
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public String mo1229c(int i11, Intent intent) {
        if (intent != null) {
            return intent.getStringExtra("EMAIL_RESULT");
        }
        return null;
    }
}
