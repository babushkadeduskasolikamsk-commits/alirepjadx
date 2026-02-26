package io.appmetrica.analytics.protobuf.nano;

import java.io.IOException;
import kotlin.UByte;
import kotlin.jvm.internal.ByteCompanionObject;

/* loaded from: classes6.dex */
public final class CodedInputByteBufferNano {
    private static final int DEFAULT_RECURSION_LIMIT = 64;
    private static final int DEFAULT_SIZE_LIMIT = 67108864;
    private final byte[] buffer;
    private int bufferPos;
    private int bufferSize;
    private int bufferSizeAfterLimit;
    private int bufferStart;
    private int lastTag;
    private int recursionDepth;
    private int currentLimit = Integer.MAX_VALUE;
    private int recursionLimit = 64;
    private int sizeLimit = DEFAULT_SIZE_LIMIT;

    private CodedInputByteBufferNano(byte[] bArr, int i11, int i12) {
        this.buffer = bArr;
        this.bufferStart = i11;
        this.bufferSize = i12 + i11;
        this.bufferPos = i11;
    }

    public static int decodeZigZag32(int i11) {
        return (-(i11 & 1)) ^ (i11 >>> 1);
    }

    public static long decodeZigZag64(long j11) {
        return (-(j11 & 1)) ^ (j11 >>> 1);
    }

    public static CodedInputByteBufferNano newInstance(byte[] bArr) {
        return newInstance(bArr, 0, bArr.length);
    }

    private void recomputeBufferSizeAfterLimit() {
        int i11 = this.bufferSize + this.bufferSizeAfterLimit;
        this.bufferSize = i11;
        int i12 = this.currentLimit;
        if (i11 <= i12) {
            this.bufferSizeAfterLimit = 0;
            return;
        }
        int i13 = i11 - i12;
        this.bufferSizeAfterLimit = i13;
        this.bufferSize = i11 - i13;
    }

    public void checkLastTagWas(int i11) throws InvalidProtocolBufferNanoException {
        if (this.lastTag != i11) {
            throw InvalidProtocolBufferNanoException.invalidEndTag();
        }
    }

    public int getBytesUntilLimit() {
        int i11 = this.currentLimit;
        if (i11 == Integer.MAX_VALUE) {
            return -1;
        }
        return i11 - this.bufferPos;
    }

    public byte[] getData(int i11, int i12) {
        if (i12 == 0) {
            return WireFormatNano.EMPTY_BYTES;
        }
        byte[] bArr = new byte[i12];
        System.arraycopy(this.buffer, this.bufferStart + i11, bArr, 0, i12);
        return bArr;
    }

    public int getPosition() {
        return this.bufferPos - this.bufferStart;
    }

    public boolean isAtEnd() {
        return this.bufferPos == this.bufferSize;
    }

    public void popLimit(int i11) {
        this.currentLimit = i11;
        recomputeBufferSizeAfterLimit();
    }

    public int pushLimit(int i11) throws InvalidProtocolBufferNanoException {
        if (i11 < 0) {
            throw InvalidProtocolBufferNanoException.negativeSize();
        }
        int i12 = i11 + this.bufferPos;
        int i13 = this.currentLimit;
        if (i12 > i13) {
            throw InvalidProtocolBufferNanoException.truncatedMessage();
        }
        this.currentLimit = i12;
        recomputeBufferSizeAfterLimit();
        return i13;
    }

    public boolean readBool() throws IOException {
        return readRawVarint32() != 0;
    }

    public byte[] readBytes() throws IOException {
        int rawVarint32 = readRawVarint32();
        int i11 = this.bufferSize;
        int i12 = this.bufferPos;
        if (rawVarint32 > i11 - i12 || rawVarint32 <= 0) {
            return rawVarint32 == 0 ? WireFormatNano.EMPTY_BYTES : readRawBytes(rawVarint32);
        }
        byte[] bArr = new byte[rawVarint32];
        System.arraycopy(this.buffer, i12, bArr, 0, rawVarint32);
        this.bufferPos += rawVarint32;
        return bArr;
    }

    public double readDouble() throws IOException {
        return Double.longBitsToDouble(readRawLittleEndian64());
    }

    public int readEnum() throws IOException {
        return readRawVarint32();
    }

    public int readFixed32() throws IOException {
        return readRawLittleEndian32();
    }

    public long readFixed64() throws IOException {
        return readRawLittleEndian64();
    }

    public float readFloat() throws IOException {
        return Float.intBitsToFloat(readRawLittleEndian32());
    }

    public void readGroup(MessageNano messageNano, int i11) throws IOException {
        int i12 = this.recursionDepth;
        if (i12 >= this.recursionLimit) {
            throw InvalidProtocolBufferNanoException.recursionLimitExceeded();
        }
        this.recursionDepth = i12 + 1;
        messageNano.mergeFrom(this);
        checkLastTagWas(WireFormatNano.makeTag(i11, 4));
        this.recursionDepth--;
    }

    public int readInt32() throws IOException {
        return readRawVarint32();
    }

    public long readInt64() throws IOException {
        return readRawVarint64();
    }

    public void readMessage(MessageNano messageNano) throws IOException {
        int rawVarint32 = readRawVarint32();
        if (this.recursionDepth >= this.recursionLimit) {
            throw InvalidProtocolBufferNanoException.recursionLimitExceeded();
        }
        int iPushLimit = pushLimit(rawVarint32);
        this.recursionDepth++;
        messageNano.mergeFrom(this);
        checkLastTagWas(0);
        this.recursionDepth--;
        popLimit(iPushLimit);
    }

    public Object readPrimitiveField(int i11) throws IOException {
        switch (i11) {
            case 1:
                return Double.valueOf(readDouble());
            case 2:
                return Float.valueOf(readFloat());
            case 3:
                return Long.valueOf(readInt64());
            case 4:
                return Long.valueOf(readUInt64());
            case 5:
                return Integer.valueOf(readInt32());
            case 6:
                return Long.valueOf(readFixed64());
            case 7:
                return Integer.valueOf(readFixed32());
            case 8:
                return Boolean.valueOf(readBool());
            case 9:
                return readString();
            case 10:
            case 11:
            default:
                throw new IllegalArgumentException("Unknown type " + i11);
            case 12:
                return readBytes();
            case 13:
                return Integer.valueOf(readUInt32());
            case 14:
                return Integer.valueOf(readEnum());
            case 15:
                return Integer.valueOf(readSFixed32());
            case 16:
                return Long.valueOf(readSFixed64());
            case 17:
                return Integer.valueOf(readSInt32());
            case 18:
                return Long.valueOf(readSInt64());
        }
    }

    public byte readRawByte() throws IOException {
        int i11 = this.bufferPos;
        if (i11 == this.bufferSize) {
            throw InvalidProtocolBufferNanoException.truncatedMessage();
        }
        byte[] bArr = this.buffer;
        this.bufferPos = i11 + 1;
        return bArr[i11];
    }

    public byte[] readRawBytes(int i11) throws IOException {
        if (i11 < 0) {
            throw InvalidProtocolBufferNanoException.negativeSize();
        }
        int i12 = this.bufferPos;
        int i13 = i12 + i11;
        int i14 = this.currentLimit;
        if (i13 > i14) {
            skipRawBytes(i14 - i12);
            throw InvalidProtocolBufferNanoException.truncatedMessage();
        }
        if (i11 > this.bufferSize - i12) {
            throw InvalidProtocolBufferNanoException.truncatedMessage();
        }
        byte[] bArr = new byte[i11];
        System.arraycopy(this.buffer, i12, bArr, 0, i11);
        this.bufferPos += i11;
        return bArr;
    }

    public int readRawLittleEndian32() throws IOException {
        return (readRawByte() & UByte.MAX_VALUE) | ((readRawByte() & UByte.MAX_VALUE) << 8) | ((readRawByte() & UByte.MAX_VALUE) << 16) | ((readRawByte() & UByte.MAX_VALUE) << 24);
    }

    public long readRawLittleEndian64() throws IOException {
        return ((readRawByte() & 255) << 8) | (readRawByte() & 255) | ((readRawByte() & 255) << 16) | ((readRawByte() & 255) << 24) | ((readRawByte() & 255) << 32) | ((readRawByte() & 255) << 40) | ((readRawByte() & 255) << 48) | ((readRawByte() & 255) << 56);
    }

    public int readRawVarint32() throws IOException {
        int i11;
        byte rawByte = readRawByte();
        if (rawByte >= 0) {
            return rawByte;
        }
        int i12 = rawByte & ByteCompanionObject.MAX_VALUE;
        byte rawByte2 = readRawByte();
        if (rawByte2 >= 0) {
            i11 = rawByte2 << 7;
        } else {
            i12 |= (rawByte2 & ByteCompanionObject.MAX_VALUE) << 7;
            byte rawByte3 = readRawByte();
            if (rawByte3 >= 0) {
                i11 = rawByte3 << 14;
            } else {
                i12 |= (rawByte3 & ByteCompanionObject.MAX_VALUE) << 14;
                byte rawByte4 = readRawByte();
                if (rawByte4 < 0) {
                    int i13 = i12 | ((rawByte4 & ByteCompanionObject.MAX_VALUE) << 21);
                    byte rawByte5 = readRawByte();
                    int i14 = i13 | (rawByte5 << 28);
                    if (rawByte5 < 0) {
                        for (int i15 = 0; i15 < 5; i15++) {
                            if (readRawByte() < 0) {
                            }
                        }
                        throw InvalidProtocolBufferNanoException.malformedVarint();
                    }
                    return i14;
                }
                i11 = rawByte4 << 21;
            }
        }
        return i12 | i11;
    }

    public long readRawVarint64() throws IOException {
        long j11 = 0;
        for (int i11 = 0; i11 < 64; i11 += 7) {
            j11 |= (r3 & ByteCompanionObject.MAX_VALUE) << i11;
            if ((readRawByte() & ByteCompanionObject.MIN_VALUE) == 0) {
                return j11;
            }
        }
        throw InvalidProtocolBufferNanoException.malformedVarint();
    }

    public int readSFixed32() throws IOException {
        return readRawLittleEndian32();
    }

    public long readSFixed64() throws IOException {
        return readRawLittleEndian64();
    }

    public int readSInt32() throws IOException {
        return decodeZigZag32(readRawVarint32());
    }

    public long readSInt64() throws IOException {
        return decodeZigZag64(readRawVarint64());
    }

    public String readString() throws IOException {
        int rawVarint32 = readRawVarint32();
        int i11 = this.bufferSize;
        int i12 = this.bufferPos;
        if (rawVarint32 > i11 - i12 || rawVarint32 <= 0) {
            return new String(readRawBytes(rawVarint32), InternalNano.UTF_8);
        }
        String str = new String(this.buffer, i12, rawVarint32, InternalNano.UTF_8);
        this.bufferPos += rawVarint32;
        return str;
    }

    public int readTag() throws IOException {
        if (isAtEnd()) {
            this.lastTag = 0;
            return 0;
        }
        int rawVarint32 = readRawVarint32();
        this.lastTag = rawVarint32;
        if (rawVarint32 != 0) {
            return rawVarint32;
        }
        throw InvalidProtocolBufferNanoException.invalidTag();
    }

    public int readUInt32() throws IOException {
        return readRawVarint32();
    }

    public long readUInt64() throws IOException {
        return readRawVarint64();
    }

    public void resetSizeCounter() {
    }

    public void rewindToPosition(int i11) {
        int i12 = this.bufferPos;
        int i13 = this.bufferStart;
        if (i11 > i12 - i13) {
            throw new IllegalArgumentException("Position " + i11 + " is beyond current " + (this.bufferPos - this.bufferStart));
        }
        if (i11 >= 0) {
            this.bufferPos = i13 + i11;
        } else {
            throw new IllegalArgumentException("Bad position " + i11);
        }
    }

    public int setRecursionLimit(int i11) {
        if (i11 >= 0) {
            int i12 = this.recursionLimit;
            this.recursionLimit = i11;
            return i12;
        }
        throw new IllegalArgumentException("Recursion limit cannot be negative: " + i11);
    }

    public int setSizeLimit(int i11) {
        if (i11 >= 0) {
            int i12 = this.sizeLimit;
            this.sizeLimit = i11;
            return i12;
        }
        throw new IllegalArgumentException("Size limit cannot be negative: " + i11);
    }

    public boolean skipField(int i11) throws IOException {
        int tagWireType = WireFormatNano.getTagWireType(i11);
        if (tagWireType == 0) {
            readInt32();
            return true;
        }
        if (tagWireType == 1) {
            readRawLittleEndian64();
            return true;
        }
        if (tagWireType == 2) {
            skipRawBytes(readRawVarint32());
            return true;
        }
        if (tagWireType == 3) {
            skipMessage();
            checkLastTagWas(WireFormatNano.makeTag(WireFormatNano.getTagFieldNumber(i11), 4));
            return true;
        }
        if (tagWireType == 4) {
            return false;
        }
        if (tagWireType != 5) {
            throw InvalidProtocolBufferNanoException.invalidWireType();
        }
        readRawLittleEndian32();
        return true;
    }

    public void skipMessage() throws IOException {
        int tag;
        do {
            tag = readTag();
            if (tag == 0) {
                return;
            }
        } while (skipField(tag));
    }

    public void skipRawBytes(int i11) throws IOException {
        if (i11 < 0) {
            throw InvalidProtocolBufferNanoException.negativeSize();
        }
        int i12 = this.bufferPos;
        int i13 = i12 + i11;
        int i14 = this.currentLimit;
        if (i13 > i14) {
            skipRawBytes(i14 - i12);
            throw InvalidProtocolBufferNanoException.truncatedMessage();
        }
        if (i11 > this.bufferSize - i12) {
            throw InvalidProtocolBufferNanoException.truncatedMessage();
        }
        this.bufferPos = i13;
    }

    public static CodedInputByteBufferNano newInstance(byte[] bArr, int i11, int i12) {
        return new CodedInputByteBufferNano(bArr, i11, i12);
    }
}
