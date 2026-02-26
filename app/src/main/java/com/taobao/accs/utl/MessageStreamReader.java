package com.taobao.accs.utl;

import com.taobao.orange.OConstant;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import kotlin.KotlinVersion;

/* loaded from: classes5.dex */
public class MessageStreamReader extends ByteArrayInputStream {
    public MessageStreamReader(byte[] bArr) {
        super(bArr);
    }

    public byte[] readAll() throws IOException {
        byte[] bArr = new byte[available()];
        read(bArr);
        return bArr;
    }

    public String readAllString() throws IOException {
        return new String(readAll(), OConstant.UTF_8);
    }

    public int readByte() {
        return read() & KotlinVersion.MAX_COMPONENT_VALUE;
    }

    public int readInt() {
        return (readShort() << 16) | readShort();
    }

    public long readLong() {
        return (readInt() << 32) | readInt();
    }

    public int readShort() {
        return (readByte() << 8) | readByte();
    }

    public String readString(int i11) throws IOException {
        byte[] bArr = new byte[i11];
        int i12 = read(bArr);
        if (i12 == i11) {
            return new String(bArr, OConstant.UTF_8);
        }
        throw new IOException("read len not match. ask for " + i11 + " but read for " + i12);
    }
}
