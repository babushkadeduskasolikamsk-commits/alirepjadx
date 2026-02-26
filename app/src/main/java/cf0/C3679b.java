package cf0;

import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: cf0.b */
/* loaded from: classes6.dex */
public final class C3679b implements InterfaceC3680c {

    /* renamed from: a */
    public static final a f12550a = new a(null);

    /* renamed from: cf0.b$a */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // cf0.InterfaceC3680c
    /* renamed from: a */
    public Mac mo15911a(byte[] bArr) throws NoSuchAlgorithmException, InvalidKeyException {
        Mac mac = Mac.getInstance("HmacSHA256");
        Intrinsics.checkNotNullExpressionValue(mac, "getInstance(ALGORITHM)");
        if (bArr == null || bArr.length == 0) {
            mac.init(new SecretKeySpec(new byte[mac.getMacLength()], "HmacSHA256"));
            return mac;
        }
        mac.init(new SecretKeySpec(bArr, "HmacSHA256"));
        return mac;
    }
}
