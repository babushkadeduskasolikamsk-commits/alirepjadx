package p197ev;

import com.adjust.sdk.Constants;
import java.nio.charset.Charset;
import java.security.MessageDigest;

/* renamed from: ev.b */
/* loaded from: classes.dex */
public interface InterfaceC14298b {

    /* renamed from: a */
    public static final Charset f42224a = Charset.forName(Constants.ENCODING);

    boolean equals(Object obj);

    int hashCode();

    void updateDiskCacheKey(MessageDigest messageDigest);
}
