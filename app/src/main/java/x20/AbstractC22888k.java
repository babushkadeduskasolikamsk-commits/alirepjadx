package x20;

import com.google.crypto.tink.AbstractC11786d;
import com.google.crypto.tink.KeyTemplate;
import java.security.GeneralSecurityException;

/* renamed from: x20.k */
/* loaded from: classes.dex */
public abstract class AbstractC22888k {
    /* renamed from: a */
    public static KeyTemplate m72545a(String str) throws GeneralSecurityException {
        KeyTemplate keyTemplate = (KeyTemplate) AbstractC11786d.m41992h().get(str);
        if (keyTemplate != null) {
            return keyTemplate;
        }
        throw new GeneralSecurityException("cannot find key template: " + str);
    }
}
