package com.taobao.accs.utl;

import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* loaded from: classes5.dex */
public class MessageStreamBuilder extends ByteArrayOutputStream {
    public MessageStreamBuilder(int i11) {
        super(i11);
    }

    public MessageStreamBuilder writeByte(byte b11) throws IOException {
        write(b11);
        return this;
    }

    public MessageStreamBuilder writeInt(int i11) throws IOException {
        write(i11 >> 24);
        write(i11 >> 16);
        write(i11 >> 8);
        write(i11);
        return this;
    }

    public MessageStreamBuilder writeLong(long j11) throws IOException {
        writeInt((int) (j11 >> 32));
        writeInt((int) j11);
        return this;
    }

    public MessageStreamBuilder writeShort(short s11) throws IOException {
        write(s11 >> 8);
        write(s11);
        return this;
    }

    public MessageStreamBuilder() {
    }
}
