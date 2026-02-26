package k30;

import java.security.KeyFactory;
import java.security.KeyPairGenerator;
import java.security.MessageDigest;
import java.security.Provider;
import java.security.Signature;
import javax.crypto.Cipher;
import javax.crypto.KeyAgreement;
import javax.crypto.Mac;

/* renamed from: k30.j */
/* loaded from: classes.dex */
public interface InterfaceC17664j {

    /* renamed from: k30.j$a */
    public static class a implements InterfaceC17664j {
        @Override // k30.InterfaceC17664j
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Cipher mo57557a(String str, Provider provider) {
            return provider == null ? Cipher.getInstance(str) : Cipher.getInstance(str, provider);
        }
    }

    /* renamed from: k30.j$b */
    public static class b implements InterfaceC17664j {
        @Override // k30.InterfaceC17664j
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public KeyAgreement mo57557a(String str, Provider provider) {
            return provider == null ? KeyAgreement.getInstance(str) : KeyAgreement.getInstance(str, provider);
        }
    }

    /* renamed from: k30.j$c */
    public static class c implements InterfaceC17664j {
        @Override // k30.InterfaceC17664j
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public KeyFactory mo57557a(String str, Provider provider) {
            return provider == null ? KeyFactory.getInstance(str) : KeyFactory.getInstance(str, provider);
        }
    }

    /* renamed from: k30.j$d */
    public static class d implements InterfaceC17664j {
        @Override // k30.InterfaceC17664j
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public KeyPairGenerator mo57557a(String str, Provider provider) {
            return provider == null ? KeyPairGenerator.getInstance(str) : KeyPairGenerator.getInstance(str, provider);
        }
    }

    /* renamed from: k30.j$e */
    public static class e implements InterfaceC17664j {
        @Override // k30.InterfaceC17664j
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Mac mo57557a(String str, Provider provider) {
            return provider == null ? Mac.getInstance(str) : Mac.getInstance(str, provider);
        }
    }

    /* renamed from: k30.j$f */
    public static class f implements InterfaceC17664j {
        @Override // k30.InterfaceC17664j
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public MessageDigest mo57557a(String str, Provider provider) {
            return provider == null ? MessageDigest.getInstance(str) : MessageDigest.getInstance(str, provider);
        }
    }

    /* renamed from: k30.j$g */
    public static class g implements InterfaceC17664j {
        @Override // k30.InterfaceC17664j
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Signature mo57557a(String str, Provider provider) {
            return provider == null ? Signature.getInstance(str) : Signature.getInstance(str, provider);
        }
    }

    /* renamed from: a */
    Object mo57557a(String str, Provider provider);
}
