package io.appmetrica.analytics.protobuf.nano;

import java.io.IOException;
import java.nio.BufferOverflowException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.ReadOnlyBufferException;

/* loaded from: classes6.dex */
public final class CodedOutputByteBufferNano {
    public static final int LITTLE_ENDIAN_32_SIZE = 4;
    public static final int LITTLE_ENDIAN_64_SIZE = 8;
    private static final int MAX_UTF8_EXPANSION = 3;
    private final ByteBuffer buffer;

    public static class OutOfSpaceException extends IOException {
        private static final long serialVersionUID = -6947486886997889499L;

        public OutOfSpaceException(int i11, int i12) {
            super("CodedOutputStream was writing to a flat byte array and ran out of space (pos " + i11 + " limit " + i12 + ").");
        }
    }

    private CodedOutputByteBufferNano(byte[] bArr, int i11, int i12) {
        this(ByteBuffer.wrap(bArr, i11, i12));
    }

    public static int computeBoolSize(int i11, boolean z11) {
        return computeBoolSizeNoTag(z11) + computeTagSize(i11);
    }

    public static int computeBoolSizeNoTag(boolean z11) {
        return 1;
    }

    public static int computeBytesSize(int i11, byte[] bArr) {
        return computeBytesSizeNoTag(bArr) + computeTagSize(i11);
    }

    public static int computeBytesSizeNoTag(byte[] bArr) {
        return computeRawVarint32Size(bArr.length) + bArr.length;
    }

    public static int computeDoubleSize(int i11, double d11) {
        return computeDoubleSizeNoTag(d11) + computeTagSize(i11);
    }

    public static int computeDoubleSizeNoTag(double d11) {
        return 8;
    }

    public static int computeEnumSize(int i11, int i12) {
        return computeEnumSizeNoTag(i12) + computeTagSize(i11);
    }

    public static int computeEnumSizeNoTag(int i11) {
        return computeRawVarint32Size(i11);
    }

    public static int computeFieldSize(int i11, int i12, Object obj) {
        switch (i12) {
            case 1:
                return computeDoubleSize(i11, ((Double) obj).doubleValue());
            case 2:
                return computeFloatSize(i11, ((Float) obj).floatValue());
            case 3:
                return computeInt64Size(i11, ((Long) obj).longValue());
            case 4:
                return computeUInt64Size(i11, ((Long) obj).longValue());
            case 5:
                return computeInt32Size(i11, ((Integer) obj).intValue());
            case 6:
                return computeFixed64Size(i11, ((Long) obj).longValue());
            case 7:
                return computeFixed32Size(i11, ((Integer) obj).intValue());
            case 8:
                return computeBoolSize(i11, ((Boolean) obj).booleanValue());
            case 9:
                return computeStringSize(i11, (String) obj);
            case 10:
                return computeGroupSize(i11, (MessageNano) obj);
            case 11:
                return computeMessageSize(i11, (MessageNano) obj);
            case 12:
                return computeBytesSize(i11, (byte[]) obj);
            case 13:
                return computeUInt32Size(i11, ((Integer) obj).intValue());
            case 14:
                return computeEnumSize(i11, ((Integer) obj).intValue());
            case 15:
                return computeSFixed32Size(i11, ((Integer) obj).intValue());
            case 16:
                return computeSFixed64Size(i11, ((Long) obj).longValue());
            case 17:
                return computeSInt32Size(i11, ((Integer) obj).intValue());
            case 18:
                return computeSInt64Size(i11, ((Long) obj).longValue());
            default:
                throw new IllegalArgumentException("Unknown type: " + i12);
        }
    }

    public static int computeFixed32Size(int i11, int i12) {
        return computeFixed32SizeNoTag(i12) + computeTagSize(i11);
    }

    public static int computeFixed32SizeNoTag(int i11) {
        return 4;
    }

    public static int computeFixed64Size(int i11, long j11) {
        return computeFixed64SizeNoTag(j11) + computeTagSize(i11);
    }

    public static int computeFixed64SizeNoTag(long j11) {
        return 8;
    }

    public static int computeFloatSize(int i11, float f11) {
        return computeFloatSizeNoTag(f11) + computeTagSize(i11);
    }

    public static int computeFloatSizeNoTag(float f11) {
        return 4;
    }

    public static int computeGroupSize(int i11, MessageNano messageNano) {
        return computeGroupSizeNoTag(messageNano) + (computeTagSize(i11) * 2);
    }

    public static int computeGroupSizeNoTag(MessageNano messageNano) {
        return messageNano.getSerializedSize();
    }

    public static int computeInt32Size(int i11, int i12) {
        return computeInt32SizeNoTag(i12) + computeTagSize(i11);
    }

    public static int computeInt32SizeNoTag(int i11) {
        if (i11 >= 0) {
            return computeRawVarint32Size(i11);
        }
        return 10;
    }

    public static int computeInt64Size(int i11, long j11) {
        return computeInt64SizeNoTag(j11) + computeTagSize(i11);
    }

    public static int computeInt64SizeNoTag(long j11) {
        return computeRawVarint64Size(j11);
    }

    public static int computeMessageSize(int i11, MessageNano messageNano) {
        return computeMessageSizeNoTag(messageNano) + computeTagSize(i11);
    }

    public static int computeMessageSizeNoTag(MessageNano messageNano) {
        int serializedSize = messageNano.getSerializedSize();
        return computeRawVarint32Size(serializedSize) + serializedSize;
    }

    public static int computeRawVarint32Size(int i11) {
        if ((i11 & (-128)) == 0) {
            return 1;
        }
        if ((i11 & (-16384)) == 0) {
            return 2;
        }
        if (((-2097152) & i11) == 0) {
            return 3;
        }
        return (i11 & (-268435456)) == 0 ? 4 : 5;
    }

    public static int computeRawVarint64Size(long j11) {
        if (((-128) & j11) == 0) {
            return 1;
        }
        if (((-16384) & j11) == 0) {
            return 2;
        }
        if (((-2097152) & j11) == 0) {
            return 3;
        }
        if (((-268435456) & j11) == 0) {
            return 4;
        }
        if (((-34359738368L) & j11) == 0) {
            return 5;
        }
        if (((-4398046511104L) & j11) == 0) {
            return 6;
        }
        if (((-562949953421312L) & j11) == 0) {
            return 7;
        }
        if (((-72057594037927936L) & j11) == 0) {
            return 8;
        }
        return (j11 & Long.MIN_VALUE) == 0 ? 9 : 10;
    }

    public static int computeSFixed32Size(int i11, int i12) {
        return computeSFixed32SizeNoTag(i12) + computeTagSize(i11);
    }

    public static int computeSFixed32SizeNoTag(int i11) {
        return 4;
    }

    public static int computeSFixed64Size(int i11, long j11) {
        return computeSFixed64SizeNoTag(j11) + computeTagSize(i11);
    }

    public static int computeSFixed64SizeNoTag(long j11) {
        return 8;
    }

    public static int computeSInt32Size(int i11, int i12) {
        return computeSInt32SizeNoTag(i12) + computeTagSize(i11);
    }

    public static int computeSInt32SizeNoTag(int i11) {
        return computeRawVarint32Size(encodeZigZag32(i11));
    }

    public static int computeSInt64Size(int i11, long j11) {
        return computeSInt64SizeNoTag(j11) + computeTagSize(i11);
    }

    public static int computeSInt64SizeNoTag(long j11) {
        return computeRawVarint64Size(encodeZigZag64(j11));
    }

    public static int computeStringSize(int i11, String str) {
        return computeStringSizeNoTag(str) + computeTagSize(i11);
    }

    public static int computeStringSizeNoTag(String str) {
        int iEncodedLength = encodedLength(str);
        return computeRawVarint32Size(iEncodedLength) + iEncodedLength;
    }

    public static int computeTagSize(int i11) {
        return computeRawVarint32Size(WireFormatNano.makeTag(i11, 0));
    }

    public static int computeUInt32Size(int i11, int i12) {
        return computeUInt32SizeNoTag(i12) + computeTagSize(i11);
    }

    public static int computeUInt32SizeNoTag(int i11) {
        return computeRawVarint32Size(i11);
    }

    public static int computeUInt64Size(int i11, long j11) {
        return computeUInt64SizeNoTag(j11) + computeTagSize(i11);
    }

    public static int computeUInt64SizeNoTag(long j11) {
        return computeRawVarint64Size(j11);
    }

    private static void encode(CharSequence charSequence, ByteBuffer byteBuffer) {
        if (byteBuffer.isReadOnly()) {
            throw new ReadOnlyBufferException();
        }
        if (!byteBuffer.hasArray()) {
            encodeDirect(charSequence, byteBuffer);
            return;
        }
        try {
            byteBuffer.position(encode(charSequence, byteBuffer.array(), byteBuffer.arrayOffset() + byteBuffer.position(), byteBuffer.remaining()) - byteBuffer.arrayOffset());
        } catch (ArrayIndexOutOfBoundsException e11) {
            BufferOverflowException bufferOverflowException = new BufferOverflowException();
            bufferOverflowException.initCause(e11);
            throw bufferOverflowException;
        }
    }

    private static void encodeDirect(CharSequence charSequence, ByteBuffer byteBuffer) {
        int length = charSequence.length();
        int i11 = 0;
        while (i11 < length) {
            char cCharAt = charSequence.charAt(i11);
            if (cCharAt < 128) {
                byteBuffer.put((byte) cCharAt);
            } else if (cCharAt < 2048) {
                byteBuffer.put((byte) ((cCharAt >>> 6) | 960));
                byteBuffer.put((byte) ((cCharAt & '?') | 128));
            } else {
                if (cCharAt >= 55296 && 57343 >= cCharAt) {
                    int i12 = i11 + 1;
                    if (i12 != charSequence.length()) {
                        char cCharAt2 = charSequence.charAt(i12);
                        if (Character.isSurrogatePair(cCharAt, cCharAt2)) {
                            int codePoint = Character.toCodePoint(cCharAt, cCharAt2);
                            byteBuffer.put((byte) ((codePoint >>> 18) | 240));
                            byteBuffer.put((byte) (((codePoint >>> 12) & 63) | 128));
                            byteBuffer.put((byte) (((codePoint >>> 6) & 63) | 128));
                            byteBuffer.put((byte) ((codePoint & 63) | 128));
                            i11 = i12;
                        } else {
                            i11 = i12;
                        }
                    }
                    StringBuilder sb2 = new StringBuilder("Unpaired surrogate at index ");
                    sb2.append(i11 - 1);
                    throw new IllegalArgumentException(sb2.toString());
                }
                byteBuffer.put((byte) ((cCharAt >>> '\f') | 480));
                byteBuffer.put((byte) (((cCharAt >>> 6) & 63) | 128));
                byteBuffer.put((byte) ((cCharAt & '?') | 128));
            }
            i11++;
        }
    }

    public static int encodeZigZag32(int i11) {
        return (i11 >> 31) ^ (i11 << 1);
    }

    public static long encodeZigZag64(long j11) {
        return (j11 >> 63) ^ (j11 << 1);
    }

    private static int encodedLength(CharSequence charSequence) {
        int length = charSequence.length();
        int i11 = 0;
        while (i11 < length && charSequence.charAt(i11) < 128) {
            i11++;
        }
        int iEncodedLengthGeneral = length;
        while (true) {
            if (i11 < length) {
                char cCharAt = charSequence.charAt(i11);
                if (cCharAt >= 2048) {
                    iEncodedLengthGeneral += encodedLengthGeneral(charSequence, i11);
                    break;
                }
                iEncodedLengthGeneral += (127 - cCharAt) >>> 31;
                i11++;
            } else {
                break;
            }
        }
        if (iEncodedLengthGeneral >= length) {
            return iEncodedLengthGeneral;
        }
        throw new IllegalArgumentException("UTF-8 length does not fit in int: " + (iEncodedLengthGeneral + 4294967296L));
    }

    private static int encodedLengthGeneral(CharSequence charSequence, int i11) {
        int length = charSequence.length();
        int i12 = 0;
        while (i11 < length) {
            char cCharAt = charSequence.charAt(i11);
            if (cCharAt < 2048) {
                i12 += (127 - cCharAt) >>> 31;
            } else {
                i12 += 2;
                if (55296 <= cCharAt && cCharAt <= 57343) {
                    if (Character.codePointAt(charSequence, i11) < 65536) {
                        throw new IllegalArgumentException("Unpaired surrogate at index " + i11);
                    }
                    i11++;
                }
            }
            i11++;
        }
        return i12;
    }

    public static CodedOutputByteBufferNano newInstance(byte[] bArr) {
        return newInstance(bArr, 0, bArr.length);
    }

    public void checkNoSpaceLeft() {
        if (spaceLeft() != 0) {
            throw new IllegalStateException("Did not write as much data as expected.");
        }
    }

    public int position() {
        return this.buffer.position();
    }

    public void reset() {
        this.buffer.clear();
    }

    public int spaceLeft() {
        return this.buffer.remaining();
    }

    public void writeBool(int i11, boolean z11) throws IOException {
        writeTag(i11, 0);
        writeBoolNoTag(z11);
    }

    public void writeBoolNoTag(boolean z11) throws IOException {
        writeRawByte(z11 ? 1 : 0);
    }

    public void writeBytes(int i11, byte[] bArr) throws IOException {
        writeTag(i11, 2);
        writeBytesNoTag(bArr);
    }

    public void writeBytesNoTag(byte[] bArr) throws IOException {
        writeRawVarint32(bArr.length);
        writeRawBytes(bArr);
    }

    public void writeDouble(int i11, double d11) throws IOException {
        writeTag(i11, 1);
        writeDoubleNoTag(d11);
    }

    public void writeDoubleNoTag(double d11) throws IOException {
        writeRawLittleEndian64(Double.doubleToLongBits(d11));
    }

    public void writeEnum(int i11, int i12) throws IOException {
        writeTag(i11, 0);
        writeEnumNoTag(i12);
    }

    public void writeEnumNoTag(int i11) throws IOException {
        writeRawVarint32(i11);
    }

    public void writeField(int i11, int i12, Object obj) throws IOException {
        switch (i12) {
            case 1:
                writeDouble(i11, ((Double) obj).doubleValue());
                return;
            case 2:
                writeFloat(i11, ((Float) obj).floatValue());
                return;
            case 3:
                writeInt64(i11, ((Long) obj).longValue());
                return;
            case 4:
                writeUInt64(i11, ((Long) obj).longValue());
                return;
            case 5:
                writeInt32(i11, ((Integer) obj).intValue());
                return;
            case 6:
                writeFixed64(i11, ((Long) obj).longValue());
                return;
            case 7:
                writeFixed32(i11, ((Integer) obj).intValue());
                return;
            case 8:
                writeBool(i11, ((Boolean) obj).booleanValue());
                return;
            case 9:
                writeString(i11, (String) obj);
                return;
            case 10:
                writeGroup(i11, (MessageNano) obj);
                return;
            case 11:
                writeMessage(i11, (MessageNano) obj);
                return;
            case 12:
                writeBytes(i11, (byte[]) obj);
                return;
            case 13:
                writeUInt32(i11, ((Integer) obj).intValue());
                return;
            case 14:
                writeEnum(i11, ((Integer) obj).intValue());
                return;
            case 15:
                writeSFixed32(i11, ((Integer) obj).intValue());
                return;
            case 16:
                writeSFixed64(i11, ((Long) obj).longValue());
                return;
            case 17:
                writeSInt32(i11, ((Integer) obj).intValue());
                return;
            case 18:
                writeSInt64(i11, ((Long) obj).longValue());
                return;
            default:
                throw new IOException("Unknown type: " + i12);
        }
    }

    public void writeFixed32(int i11, int i12) throws IOException {
        writeTag(i11, 5);
        writeFixed32NoTag(i12);
    }

    public void writeFixed32NoTag(int i11) throws IOException {
        writeRawLittleEndian32(i11);
    }

    public void writeFixed64(int i11, long j11) throws IOException {
        writeTag(i11, 1);
        writeFixed64NoTag(j11);
    }

    public void writeFixed64NoTag(long j11) throws IOException {
        writeRawLittleEndian64(j11);
    }

    public void writeFloat(int i11, float f11) throws IOException {
        writeTag(i11, 5);
        writeFloatNoTag(f11);
    }

    public void writeFloatNoTag(float f11) throws IOException {
        writeRawLittleEndian32(Float.floatToIntBits(f11));
    }

    public void writeGroup(int i11, MessageNano messageNano) throws IOException {
        writeTag(i11, 3);
        writeGroupNoTag(messageNano);
        writeTag(i11, 4);
    }

    public void writeGroupNoTag(MessageNano messageNano) throws IOException {
        messageNano.writeTo(this);
    }

    public void writeInt32(int i11, int i12) throws IOException {
        writeTag(i11, 0);
        writeInt32NoTag(i12);
    }

    public void writeInt32NoTag(int i11) throws IOException {
        if (i11 >= 0) {
            writeRawVarint32(i11);
        } else {
            writeRawVarint64(i11);
        }
    }

    public void writeInt64(int i11, long j11) throws IOException {
        writeTag(i11, 0);
        writeInt64NoTag(j11);
    }

    public void writeInt64NoTag(long j11) throws IOException {
        writeRawVarint64(j11);
    }

    public void writeMessage(int i11, MessageNano messageNano) throws IOException {
        writeTag(i11, 2);
        writeMessageNoTag(messageNano);
    }

    public void writeMessageNoTag(MessageNano messageNano) throws IOException {
        writeRawVarint32(messageNano.getCachedSize());
        messageNano.writeTo(this);
    }

    public void writeRawByte(byte b11) throws IOException {
        if (!this.buffer.hasRemaining()) {
            throw new OutOfSpaceException(this.buffer.position(), this.buffer.limit());
        }
        this.buffer.put(b11);
    }

    public void writeRawBytes(byte[] bArr) throws IOException {
        writeRawBytes(bArr, 0, bArr.length);
    }

    public void writeRawLittleEndian32(int i11) throws IOException {
        if (this.buffer.remaining() < 4) {
            throw new OutOfSpaceException(this.buffer.position(), this.buffer.limit());
        }
        this.buffer.putInt(i11);
    }

    public void writeRawLittleEndian64(long j11) throws IOException {
        if (this.buffer.remaining() < 8) {
            throw new OutOfSpaceException(this.buffer.position(), this.buffer.limit());
        }
        this.buffer.putLong(j11);
    }

    public void writeRawVarint32(int i11) throws IOException {
        while ((i11 & (-128)) != 0) {
            writeRawByte((i11 & 127) | 128);
            i11 >>>= 7;
        }
        writeRawByte(i11);
    }

    public void writeRawVarint64(long j11) throws IOException {
        while (((-128) & j11) != 0) {
            writeRawByte((((int) j11) & 127) | 128);
            j11 >>>= 7;
        }
        writeRawByte((int) j11);
    }

    public void writeSFixed32(int i11, int i12) throws IOException {
        writeTag(i11, 5);
        writeSFixed32NoTag(i12);
    }

    public void writeSFixed32NoTag(int i11) throws IOException {
        writeRawLittleEndian32(i11);
    }

    public void writeSFixed64(int i11, long j11) throws IOException {
        writeTag(i11, 1);
        writeSFixed64NoTag(j11);
    }

    public void writeSFixed64NoTag(long j11) throws IOException {
        writeRawLittleEndian64(j11);
    }

    public void writeSInt32(int i11, int i12) throws IOException {
        writeTag(i11, 0);
        writeSInt32NoTag(i12);
    }

    public void writeSInt32NoTag(int i11) throws IOException {
        writeRawVarint32(encodeZigZag32(i11));
    }

    public void writeSInt64(int i11, long j11) throws IOException {
        writeTag(i11, 0);
        writeSInt64NoTag(j11);
    }

    public void writeSInt64NoTag(long j11) throws IOException {
        writeRawVarint64(encodeZigZag64(j11));
    }

    public void writeString(int i11, String str) throws IOException {
        writeTag(i11, 2);
        writeStringNoTag(str);
    }

    public void writeStringNoTag(String str) throws IOException {
        try {
            int iComputeRawVarint32Size = computeRawVarint32Size(str.length());
            if (iComputeRawVarint32Size != computeRawVarint32Size(str.length() * 3)) {
                writeRawVarint32(encodedLength(str));
                encode(str, this.buffer);
                return;
            }
            int iPosition = this.buffer.position();
            if (this.buffer.remaining() < iComputeRawVarint32Size) {
                throw new OutOfSpaceException(iPosition + iComputeRawVarint32Size, this.buffer.limit());
            }
            this.buffer.position(iPosition + iComputeRawVarint32Size);
            encode(str, this.buffer);
            int iPosition2 = this.buffer.position();
            this.buffer.position(iPosition);
            writeRawVarint32((iPosition2 - iPosition) - iComputeRawVarint32Size);
            this.buffer.position(iPosition2);
        } catch (BufferOverflowException e11) {
            OutOfSpaceException outOfSpaceException = new OutOfSpaceException(this.buffer.position(), this.buffer.limit());
            outOfSpaceException.initCause(e11);
            throw outOfSpaceException;
        }
    }

    public void writeTag(int i11, int i12) throws IOException {
        writeRawVarint32(WireFormatNano.makeTag(i11, i12));
    }

    public void writeUInt32(int i11, int i12) throws IOException {
        writeTag(i11, 0);
        writeUInt32NoTag(i12);
    }

    public void writeUInt32NoTag(int i11) throws IOException {
        writeRawVarint32(i11);
    }

    public void writeUInt64(int i11, long j11) throws IOException {
        writeTag(i11, 0);
        writeUInt64NoTag(j11);
    }

    public void writeUInt64NoTag(long j11) throws IOException {
        writeRawVarint64(j11);
    }

    private CodedOutputByteBufferNano(ByteBuffer byteBuffer) {
        this.buffer = byteBuffer;
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
    }

    public static CodedOutputByteBufferNano newInstance(byte[] bArr, int i11, int i12) {
        return new CodedOutputByteBufferNano(bArr, i11, i12);
    }

    public void writeRawBytes(byte[] bArr, int i11, int i12) throws IOException {
        if (this.buffer.remaining() < i12) {
            throw new OutOfSpaceException(this.buffer.position(), this.buffer.limit());
        }
        this.buffer.put(bArr, i11, i12);
    }

    public void writeRawByte(int i11) throws IOException {
        writeRawByte((byte) i11);
    }

    private static int encode(CharSequence charSequence, byte[] bArr, int i11, int i12) {
        int i13;
        char cCharAt;
        int length = charSequence.length();
        int i14 = i12 + i11;
        int i15 = 0;
        while (i15 < length && (i13 = i15 + i11) < i14 && (cCharAt = charSequence.charAt(i15)) < 128) {
            bArr[i13] = (byte) cCharAt;
            i15++;
        }
        if (i15 == length) {
            return i11 + length;
        }
        int i16 = i11 + i15;
        while (i15 < length) {
            char cCharAt2 = charSequence.charAt(i15);
            if (cCharAt2 < 128 && i16 < i14) {
                bArr[i16] = (byte) cCharAt2;
                i16++;
            } else if (cCharAt2 < 2048 && i16 <= i14 - 2) {
                int i17 = i16 + 1;
                bArr[i16] = (byte) ((cCharAt2 >>> 6) | 960);
                i16 += 2;
                bArr[i17] = (byte) ((cCharAt2 & '?') | 128);
            } else {
                if ((cCharAt2 >= 55296 && 57343 >= cCharAt2) || i16 > i14 - 3) {
                    if (i16 <= i14 - 4) {
                        int i18 = i15 + 1;
                        if (i18 != charSequence.length()) {
                            char cCharAt3 = charSequence.charAt(i18);
                            if (Character.isSurrogatePair(cCharAt2, cCharAt3)) {
                                int codePoint = Character.toCodePoint(cCharAt2, cCharAt3);
                                bArr[i16] = (byte) ((codePoint >>> 18) | 240);
                                bArr[i16 + 1] = (byte) (((codePoint >>> 12) & 63) | 128);
                                int i19 = i16 + 3;
                                bArr[i16 + 2] = (byte) (((codePoint >>> 6) & 63) | 128);
                                i16 += 4;
                                bArr[i19] = (byte) ((codePoint & 63) | 128);
                                i15 = i18;
                            } else {
                                i15 = i18;
                            }
                        }
                        StringBuilder sb2 = new StringBuilder("Unpaired surrogate at index ");
                        sb2.append(i15 - 1);
                        throw new IllegalArgumentException(sb2.toString());
                    }
                    throw new ArrayIndexOutOfBoundsException("Failed writing " + cCharAt2 + " at index " + i16);
                }
                bArr[i16] = (byte) ((cCharAt2 >>> '\f') | 480);
                int i21 = i16 + 2;
                bArr[i16 + 1] = (byte) (((cCharAt2 >>> 6) & 63) | 128);
                i16 += 3;
                bArr[i21] = (byte) ((cCharAt2 & '?') | 128);
            }
            i15++;
        }
        return i16;
    }
}
