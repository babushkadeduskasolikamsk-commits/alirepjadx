package l40;

import android.util.Base64;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.UUID;

/* renamed from: l40.l */
/* loaded from: classes.dex */
public class C18863l {

    /* renamed from: a */
    public static final byte f55001a = Byte.parseByte("01110000", 2);

    /* renamed from: b */
    public static final byte f55002b = Byte.parseByte("00001111", 2);

    /* renamed from: b */
    public static String m60591b(byte[] bArr) {
        return new String(Base64.encode(bArr, 11), Charset.defaultCharset()).substring(0, 22);
    }

    /* renamed from: c */
    public static byte[] m60592c(UUID uuid, byte[] bArr) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        byteBufferWrap.putLong(uuid.getMostSignificantBits());
        byteBufferWrap.putLong(uuid.getLeastSignificantBits());
        return byteBufferWrap.array();
    }

    /* renamed from: a */
    public String m60593a() {
        byte[] bArrM60592c = m60592c(UUID.randomUUID(), new byte[17]);
        byte b11 = bArrM60592c[0];
        bArrM60592c[16] = b11;
        bArrM60592c[0] = (byte) ((b11 & f55002b) | f55001a);
        return m60591b(bArrM60592c);
    }
}
