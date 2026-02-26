package bg0;

import ag0.InterfaceC0230n;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Locale;
import ru.mail.libverify.api.VerificationApi;
import ru.mail.verify.core.utils.Gsonable;

/* renamed from: bg0.b */
/* loaded from: classes6.dex */
public final class C3381b implements Gsonable, InterfaceC0230n {
    final String applicationId;
    final String code;

    @Nullable
    final VerificationApi.VerificationSource codeSource;
    final String verificationUrl;

    public C3381b(@NonNull String str, @NonNull String str2, @Nullable VerificationApi.VerificationSource verificationSource, String str3) {
        this.verificationUrl = str;
        this.code = str2;
        this.applicationId = str3;
        this.codeSource = verificationSource;
    }

    @Override // ag0.InterfaceC0230n
    public final String getId() {
        Locale locale = Locale.US;
        return "attempt_" + this.verificationUrl + "_" + this.code + "_" + this.codeSource + "_" + this.applicationId;
    }

    private C3381b() {
        this.verificationUrl = null;
        this.code = null;
        this.applicationId = null;
        this.codeSource = null;
    }
}
