package yg0;

import android.text.TextUtils;
import com.adjust.sdk.Constants;
import hh0.AbstractC15131a;
import java.io.UnsupportedEncodingException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyFactory;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.PKCS8EncodedKeySpec;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import rg0.InterfaceC20816a;
import ru.mail.libverify.p582o0.AbstractC21222f;
import ru.mail.libverify.p582o0.AbstractC21225i;
import ru.mail.libverify.p582o0.AbstractC21229m;
import ru.mail.libverify.storage.DecryptionError;

/* renamed from: yg0.g */
/* loaded from: classes6.dex */
public final class C23218g {

    /* renamed from: a */
    public final InterfaceC20816a f69196a;

    public C23218g(InterfaceC20816a interfaceC20816a) {
        this.f69196a = interfaceC20816a;
    }

    /* renamed from: c */
    public static PrivateKey m73558c(String str) {
        byte[] bArrM68284n = AbstractC21229m.m68284n(str);
        if (bArrM68284n == null) {
            throw new IllegalStateException("Failed to extract encoded key");
        }
        return KeyFactory.getInstance("RSA").generatePrivate(new PKCS8EncodedKeySpec(bArrM68284n));
    }

    /* renamed from: a */
    public final synchronized String m73559a() {
        String value = this.f69196a.getValue("server_key_manager_private_data");
        String value2 = this.f69196a.getValue("server_key_manager_public_data");
        if (!TextUtils.isEmpty(value2) && !TextUtils.isEmpty(value)) {
            return value2;
        }
        try {
            AbstractC15131a.m52861j("ServerKeyManager", "key generation started");
            AbstractC21225i.m68261b();
            KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("RSA");
            keyPairGenerator.initialize(2048);
            KeyPair keyPairGenerateKeyPair = keyPairGenerator.generateKeyPair();
            AbstractC15131a.m52861j("ServerKeyManager", "key generation completed");
            String strM68281k = AbstractC21229m.m68281k(keyPairGenerateKeyPair.getPrivate().getEncoded());
            String strM68281k2 = AbstractC21229m.m68281k(keyPairGenerateKeyPair.getPublic().getEncoded());
            this.f69196a.mo50320d("server_key_manager_private_data", strM68281k).mo50320d("server_key_manager_public_data", strM68281k2).commit();
            return strM68281k2;
        } catch (InvalidAlgorithmParameterException | NoSuchAlgorithmException e11) {
            AbstractC15131a.m52858g("ServerKeyManager", "failed to generate key pair", e11);
            return null;
        }
    }

    /* renamed from: b */
    public final synchronized String m73560b(String str, String str2) {
        byte[] bArrM68284n;
        Cipher cipher;
        AbstractC15131a.m52861j("ServerKeyManager", "decrypt message started");
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            throw new IllegalArgumentException();
        }
        String value = this.f69196a.getValue("server_key_manager_private_data");
        try {
            if (TextUtils.isEmpty(value)) {
                throw new DecryptionError("No private key found");
            }
            try {
                PrivateKey privateKeyM73558c = m73558c(value);
                Cipher cipher2 = Cipher.getInstance("RSA/ECB/PKCS1PADDING");
                cipher2.init(2, privateKeyM73558c);
                byte[] bArrM68284n2 = AbstractC21229m.m68284n(str2);
                if (bArrM68284n2 == null) {
                    throw new DecryptionError("Wrong base64 key text");
                }
                byte[] bArrDoFinal = cipher2.doFinal(bArrM68284n2);
                bArrM68284n = AbstractC21229m.m68284n(str);
                if (bArrM68284n == null) {
                    throw new DecryptionError("Wrong base64 message text");
                }
                cipher = Cipher.getInstance("AES/CBC/PKCS5PADDING");
                cipher.init(2, new SecretKeySpec(bArrDoFinal, "AES"), new IvParameterSpec(bArrM68284n, 0, 16));
            } catch (UnsupportedEncodingException e11) {
                e = e11;
                AbstractC15131a.m52858g("ServerKeyManager", "failed to decrypt server message", e);
                this.f69196a.removeValue("server_key_manager_private_data").removeValue("server_key_manager_public_data").commit();
                throw new DecryptionError(e);
            } catch (InvalidKeyException e12) {
                e = e12;
                AbstractC15131a.m52858g("ServerKeyManager", "failed to decrypt server message", e);
                this.f69196a.removeValue("server_key_manager_private_data").removeValue("server_key_manager_public_data").commit();
                throw new DecryptionError(e);
            } catch (NoSuchAlgorithmException e13) {
                e = e13;
                AbstractC15131a.m52858g("ServerKeyManager", "failed to decrypt server message", e);
                this.f69196a.removeValue("server_key_manager_private_data").removeValue("server_key_manager_public_data").commit();
                throw new DecryptionError(e);
            } catch (InvalidKeySpecException e14) {
                e = e14;
                AbstractC15131a.m52858g("ServerKeyManager", "failed to decrypt server message", e);
                this.f69196a.removeValue("server_key_manager_private_data").removeValue("server_key_manager_public_data").commit();
                throw new DecryptionError(e);
            } catch (BadPaddingException e15) {
                e = e15;
                AbstractC15131a.m52858g("ServerKeyManager", "failed to decrypt server message", e);
                this.f69196a.removeValue("server_key_manager_private_data").removeValue("server_key_manager_public_data").commit();
                throw new DecryptionError(e);
            } catch (IllegalBlockSizeException e16) {
                e = e16;
                AbstractC15131a.m52858g("ServerKeyManager", "failed to decrypt server message", e);
                this.f69196a.removeValue("server_key_manager_private_data").removeValue("server_key_manager_public_data").commit();
                throw new DecryptionError(e);
            } catch (NoSuchPaddingException e17) {
                e = e17;
                AbstractC15131a.m52858g("ServerKeyManager", "failed to decrypt server message", e);
                this.f69196a.removeValue("server_key_manager_private_data").removeValue("server_key_manager_public_data").commit();
                throw new DecryptionError(e);
            } catch (Exception e18) {
                AbstractC21222f.m68250c("ServerKeyManager", "failed to decrypt server message", e18);
                this.f69196a.removeValue("server_key_manager_private_data").removeValue("server_key_manager_public_data").commit();
                throw new DecryptionError(e18);
            }
        } finally {
            AbstractC15131a.m52861j("ServerKeyManager", "decrypt message completed");
        }
        return new String(cipher.doFinal(bArrM68284n, 16, bArrM68284n.length - 16), Constants.ENCODING);
    }

    /* renamed from: d */
    public final synchronized void m73561d() {
        this.f69196a.removeValue("server_key_manager_private_data").removeValue("server_key_manager_public_data").commit();
    }
}
