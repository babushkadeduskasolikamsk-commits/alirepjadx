package com.alibaba.fastjson.serializer;

import androidx.datastore.preferences.protobuf.DescriptorProtos$Edition;
import com.adjust.sdk.Constants;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.parser.JSONLexer;
import com.taobao.tao.remotebusiness.p122js.MtopJSBridge;
import java.io.IOException;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.io.Writer;
import java.nio.charset.Charset;
import kotlin.UByte;
import kotlin.text.Typography;

/* loaded from: classes.dex */
public final class SerializeWriter extends Writer {
    public static final char[] DIGITS;
    static final byte[] specicalFlags_doubleQuotes;
    static final byte[] specicalFlags_singleQuotes;
    protected char[] buf;
    protected int count;
    protected int features;
    protected final Writer writer;
    private static final ThreadLocal<char[]> bufLocal = new ThreadLocal<>();
    static final int[] sizeTable = {9, 99, 999, 9999, DescriptorProtos$Edition.EDITION_99999_TEST_ONLY_VALUE, 999999, 9999999, 99999999, 999999999, Integer.MAX_VALUE};
    static final char[] digits = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z'};
    static final char[] DigitTens = {'0', '0', '0', '0', '0', '0', '0', '0', '0', '0', '1', '1', '1', '1', '1', '1', '1', '1', '1', '1', '2', '2', '2', '2', '2', '2', '2', '2', '2', '2', '3', '3', '3', '3', '3', '3', '3', '3', '3', '3', '4', '4', '4', '4', '4', '4', '4', '4', '4', '4', '5', '5', '5', '5', '5', '5', '5', '5', '5', '5', '6', '6', '6', '6', '6', '6', '6', '6', '6', '6', '7', '7', '7', '7', '7', '7', '7', '7', '7', '7', '8', '8', '8', '8', '8', '8', '8', '8', '8', '8', '9', '9', '9', '9', '9', '9', '9', '9', '9', '9'};
    static final char[] DigitOnes = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9'};
    static final char[] ascii_chars = {'0', '0', '0', '1', '0', '2', '0', '3', '0', '4', '0', '5', '0', '6', '0', '7', '0', '8', '0', '9', '0', 'A', '0', 'B', '0', 'C', '0', 'D', '0', 'E', '0', 'F', '1', '0', '1', '1', '1', '2', '1', '3', '1', '4', '1', '5', '1', '6', '1', '7', '1', '8', '1', '9', '1', 'A', '1', 'B', '1', 'C', '1', 'D', '1', 'E', '1', 'F', '2', '0', '2', '1', '2', '2', '2', '3', '2', '4', '2', '5', '2', '6', '2', '7', '2', '8', '2', '9', '2', 'A', '2', 'B', '2', 'C', '2', 'D', '2', 'E', '2', 'F'};
    static final char[] replaceChars = new char[93];

    static {
        byte[] bArr = new byte[161];
        specicalFlags_doubleQuotes = bArr;
        byte[] bArr2 = new byte[161];
        specicalFlags_singleQuotes = bArr2;
        bArr[0] = 4;
        bArr[1] = 4;
        bArr[2] = 4;
        bArr[3] = 4;
        bArr[4] = 4;
        bArr[5] = 4;
        bArr[6] = 4;
        bArr[7] = 4;
        bArr[8] = 1;
        bArr[9] = 1;
        bArr[10] = 1;
        bArr[11] = 4;
        bArr[12] = 1;
        bArr[13] = 1;
        bArr[34] = 1;
        bArr[92] = 1;
        bArr2[0] = 4;
        bArr2[1] = 4;
        bArr2[2] = 4;
        bArr2[3] = 4;
        bArr2[4] = 4;
        bArr2[5] = 4;
        bArr2[6] = 4;
        bArr2[7] = 4;
        bArr2[8] = 1;
        bArr2[9] = 1;
        bArr2[10] = 1;
        bArr2[11] = 4;
        bArr2[12] = 1;
        bArr2[13] = 1;
        bArr2[92] = 1;
        bArr2[39] = 1;
        for (int i11 = 14; i11 <= 31; i11++) {
            specicalFlags_doubleQuotes[i11] = 4;
            specicalFlags_singleQuotes[i11] = 4;
        }
        for (int i12 = 127; i12 < 160; i12++) {
            specicalFlags_doubleQuotes[i12] = 4;
            specicalFlags_singleQuotes[i12] = 4;
        }
        char[] cArr = replaceChars;
        cArr[0] = '0';
        cArr[1] = '1';
        cArr[2] = '2';
        cArr[3] = '3';
        cArr[4] = '4';
        cArr[5] = '5';
        cArr[6] = '6';
        cArr[7] = '7';
        cArr[8] = 'b';
        cArr[9] = 't';
        cArr[10] = 'n';
        cArr[11] = 'v';
        cArr[12] = 'f';
        cArr[13] = 'r';
        cArr[34] = Typography.quote;
        cArr[39] = '\'';
        cArr[47] = '/';
        cArr[92] = '\\';
        DIGITS = new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
    }

    public SerializeWriter() {
        this((Writer) null);
    }

    public static void getChars(long j11, int i11, char[] cArr) {
        char c11;
        if (j11 < 0) {
            j11 = -j11;
            c11 = '-';
        } else {
            c11 = 0;
        }
        while (j11 > 2147483647L) {
            long j12 = j11 / 100;
            int i12 = (int) (j11 - (((j12 << 6) + (j12 << 5)) + (j12 << 2)));
            cArr[i11 - 1] = DigitOnes[i12];
            i11 -= 2;
            cArr[i11] = DigitTens[i12];
            j11 = j12;
        }
        int i13 = (int) j11;
        while (i13 >= 65536) {
            int i14 = i13 / 100;
            int i15 = i13 - (((i14 << 6) + (i14 << 5)) + (i14 << 2));
            cArr[i11 - 1] = DigitOnes[i15];
            i11 -= 2;
            cArr[i11] = DigitTens[i15];
            i13 = i14;
        }
        while (true) {
            int i16 = (52429 * i13) >>> 19;
            int i17 = i11 - 1;
            cArr[i17] = digits[i13 - ((i16 << 3) + (i16 << 1))];
            if (i16 == 0) {
                break;
            }
            i13 = i16;
            i11 = i17;
        }
        if (c11 != 0) {
            cArr[i11 - 2] = c11;
        }
    }

    private void writeKeyWithDoubleQuoteIfHasSpecial(String str) {
        int length = str.length();
        boolean z11 = true;
        int i11 = this.count + length + 1;
        if (i11 > this.buf.length) {
            if (this.writer != null) {
                if (length == 0) {
                    write(34);
                    write(34);
                    write(58);
                    return;
                }
                int i12 = 0;
                while (true) {
                    if (i12 >= length) {
                        z11 = false;
                        break;
                    }
                    char cCharAt = str.charAt(i12);
                    byte[] bArr = specicalFlags_doubleQuotes;
                    if (cCharAt < bArr.length && bArr[cCharAt] != 0) {
                        break;
                    } else {
                        i12++;
                    }
                }
                if (z11) {
                    write(34);
                }
                for (int i13 = 0; i13 < length; i13++) {
                    char cCharAt2 = str.charAt(i13);
                    byte[] bArr2 = specicalFlags_doubleQuotes;
                    if (cCharAt2 >= bArr2.length || bArr2[cCharAt2] == 0) {
                        write(cCharAt2);
                    } else {
                        write(92);
                        write(replaceChars[cCharAt2]);
                    }
                }
                if (z11) {
                    write(34);
                }
                write(58);
                return;
            }
            expandCapacity(i11);
        }
        if (length == 0) {
            int i14 = this.count;
            if (i14 + 3 > this.buf.length) {
                expandCapacity(i14 + 3);
            }
            char[] cArr = this.buf;
            int i15 = this.count;
            int i16 = i15 + 1;
            this.count = i16;
            cArr[i15] = Typography.quote;
            int i17 = i15 + 2;
            this.count = i17;
            cArr[i16] = Typography.quote;
            this.count = i15 + 3;
            cArr[i17] = ':';
            return;
        }
        int i18 = this.count;
        int i19 = i18 + length;
        str.getChars(0, length, this.buf, i18);
        this.count = i11;
        int i21 = i18;
        boolean z12 = false;
        while (i21 < i19) {
            char[] cArr2 = this.buf;
            char c11 = cArr2[i21];
            byte[] bArr3 = specicalFlags_doubleQuotes;
            if (c11 < bArr3.length && bArr3[c11] != 0) {
                if (z12) {
                    i11++;
                    if (i11 > cArr2.length) {
                        expandCapacity(i11);
                    }
                    this.count = i11;
                    char[] cArr3 = this.buf;
                    int i22 = i21 + 1;
                    System.arraycopy(cArr3, i22, cArr3, i21 + 2, i19 - i21);
                    char[] cArr4 = this.buf;
                    cArr4[i21] = '\\';
                    cArr4[i22] = replaceChars[c11];
                    i19++;
                    i21 = i22;
                } else {
                    i11 += 3;
                    if (i11 > cArr2.length) {
                        expandCapacity(i11);
                    }
                    this.count = i11;
                    char[] cArr5 = this.buf;
                    int i23 = i21 + 1;
                    System.arraycopy(cArr5, i23, cArr5, i21 + 3, (i19 - i21) - 1);
                    char[] cArr6 = this.buf;
                    System.arraycopy(cArr6, 0, cArr6, 1, i21);
                    char[] cArr7 = this.buf;
                    cArr7[i18] = Typography.quote;
                    cArr7[i23] = '\\';
                    i21 += 2;
                    cArr7[i21] = replaceChars[c11];
                    i19 += 2;
                    cArr7[this.count - 2] = Typography.quote;
                    z12 = true;
                }
            }
            i21++;
        }
        this.buf[this.count - 1] = ':';
    }

    private void writeKeyWithSingleQuoteIfHasSpecial(String str) {
        int length = str.length();
        boolean z11 = true;
        int i11 = this.count + length + 1;
        if (i11 > this.buf.length) {
            if (this.writer != null) {
                if (length == 0) {
                    write(39);
                    write(39);
                    write(58);
                    return;
                }
                int i12 = 0;
                while (true) {
                    if (i12 >= length) {
                        z11 = false;
                        break;
                    }
                    char cCharAt = str.charAt(i12);
                    byte[] bArr = specicalFlags_singleQuotes;
                    if (cCharAt < bArr.length && bArr[cCharAt] != 0) {
                        break;
                    } else {
                        i12++;
                    }
                }
                if (z11) {
                    write(39);
                }
                for (int i13 = 0; i13 < length; i13++) {
                    char cCharAt2 = str.charAt(i13);
                    byte[] bArr2 = specicalFlags_singleQuotes;
                    if (cCharAt2 >= bArr2.length || bArr2[cCharAt2] == 0) {
                        write(cCharAt2);
                    } else {
                        write(92);
                        write(replaceChars[cCharAt2]);
                    }
                }
                if (z11) {
                    write(39);
                }
                write(58);
                return;
            }
            expandCapacity(i11);
        }
        if (length == 0) {
            int i14 = this.count;
            if (i14 + 3 > this.buf.length) {
                expandCapacity(i14 + 3);
            }
            char[] cArr = this.buf;
            int i15 = this.count;
            int i16 = i15 + 1;
            this.count = i16;
            cArr[i15] = '\'';
            int i17 = i15 + 2;
            this.count = i17;
            cArr[i16] = '\'';
            this.count = i15 + 3;
            cArr[i17] = ':';
            return;
        }
        int i18 = this.count;
        int i19 = i18 + length;
        str.getChars(0, length, this.buf, i18);
        this.count = i11;
        int i21 = i18;
        boolean z12 = false;
        while (i21 < i19) {
            char[] cArr2 = this.buf;
            char c11 = cArr2[i21];
            byte[] bArr3 = specicalFlags_singleQuotes;
            if (c11 < bArr3.length && bArr3[c11] != 0) {
                if (z12) {
                    i11++;
                    if (i11 > cArr2.length) {
                        expandCapacity(i11);
                    }
                    this.count = i11;
                    char[] cArr3 = this.buf;
                    int i22 = i21 + 1;
                    System.arraycopy(cArr3, i22, cArr3, i21 + 2, i19 - i21);
                    char[] cArr4 = this.buf;
                    cArr4[i21] = '\\';
                    cArr4[i22] = replaceChars[c11];
                    i19++;
                    i21 = i22;
                } else {
                    i11 += 3;
                    if (i11 > cArr2.length) {
                        expandCapacity(i11);
                    }
                    this.count = i11;
                    char[] cArr5 = this.buf;
                    int i23 = i21 + 1;
                    System.arraycopy(cArr5, i23, cArr5, i21 + 3, (i19 - i21) - 1);
                    char[] cArr6 = this.buf;
                    System.arraycopy(cArr6, 0, cArr6, 1, i21);
                    char[] cArr7 = this.buf;
                    cArr7[i18] = '\'';
                    cArr7[i23] = '\\';
                    i21 += 2;
                    cArr7[i21] = replaceChars[c11];
                    i19 += 2;
                    cArr7[this.count - 2] = '\'';
                    z12 = true;
                }
            }
            i21++;
        }
        this.buf[i11 - 1] = ':';
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.writer != null && this.count > 0) {
            flush();
        }
        char[] cArr = this.buf;
        if (cArr.length <= 8192) {
            bufLocal.set(cArr);
        }
        this.buf = null;
    }

    public void config(SerializerFeature serializerFeature, boolean z11) {
        if (z11) {
            this.features = serializerFeature.mask | this.features;
        } else {
            this.features = (~serializerFeature.mask) & this.features;
        }
    }

    public void expandCapacity(int i11) {
        char[] cArr = this.buf;
        int length = ((cArr.length * 3) / 2) + 1;
        if (length >= i11) {
            i11 = length;
        }
        char[] cArr2 = new char[i11];
        System.arraycopy(cArr, 0, cArr2, 0, this.count);
        this.buf = cArr2;
    }

    @Override // java.io.Writer, java.io.Flushable
    public void flush() throws IOException {
        Writer writer = this.writer;
        if (writer == null) {
            return;
        }
        try {
            writer.write(this.buf, 0, this.count);
            this.writer.flush();
            this.count = 0;
        } catch (IOException e11) {
            throw new JSONException(e11.getMessage(), e11);
        }
    }

    public boolean isEnabled(SerializerFeature serializerFeature) {
        return (serializerFeature.mask & this.features) != 0;
    }

    public byte[] toBytes(String str) {
        if (this.writer != null) {
            throw new UnsupportedOperationException("writer not null");
        }
        if (str == null) {
            str = Constants.ENCODING;
        }
        try {
            return new String(this.buf, 0, this.count).getBytes(str);
        } catch (UnsupportedEncodingException e11) {
            throw new JSONException("toBytes error", e11);
        }
    }

    public String toString() {
        return new String(this.buf, 0, this.count);
    }

    @Override // java.io.Writer
    public void write(int i11) {
        int i12 = 1;
        int i13 = this.count + 1;
        if (i13 <= this.buf.length) {
            i12 = i13;
        } else if (this.writer == null) {
            expandCapacity(i13);
            i12 = i13;
        } else {
            flush();
        }
        this.buf[this.count] = (char) i11;
        this.count = i12;
    }

    public void writeByteArray(byte[] bArr) {
        int length = bArr.length;
        boolean z11 = (this.features & SerializerFeature.UseSingleQuotes.mask) != 0;
        char c11 = z11 ? '\'' : Typography.quote;
        if (length == 0) {
            write(z11 ? "''" : "\"\"");
            return;
        }
        char[] cArr = JSONLexer.f14490CA;
        int i11 = (length / 3) * 3;
        int i12 = length - 1;
        int i13 = this.count;
        int i14 = (((i12 / 3) + 1) << 2) + i13;
        int i15 = i14 + 2;
        if (i15 > this.buf.length) {
            if (this.writer != null) {
                write(c11);
                int i16 = 0;
                while (i16 < i11) {
                    int i17 = i16 + 2;
                    int i18 = ((bArr[i16 + 1] & UByte.MAX_VALUE) << 8) | ((bArr[i16] & UByte.MAX_VALUE) << 16);
                    i16 += 3;
                    int i19 = i18 | (bArr[i17] & UByte.MAX_VALUE);
                    write(cArr[(i19 >>> 18) & 63]);
                    write(cArr[(i19 >>> 12) & 63]);
                    write(cArr[(i19 >>> 6) & 63]);
                    write(cArr[i19 & 63]);
                }
                int i21 = length - i11;
                if (i21 > 0) {
                    int i22 = ((bArr[i11] & UByte.MAX_VALUE) << 10) | (i21 == 2 ? (bArr[i12] & UByte.MAX_VALUE) << 2 : 0);
                    write(cArr[i22 >> 12]);
                    write(cArr[(i22 >>> 6) & 63]);
                    write(i21 == 2 ? cArr[i22 & 63] : '=');
                    write(61);
                }
                write(c11);
                return;
            }
            expandCapacity(i15);
        }
        this.count = i15;
        int i23 = i13 + 1;
        this.buf[i13] = c11;
        int i24 = 0;
        while (i24 < i11) {
            int i25 = i24 + 2;
            int i26 = ((bArr[i24 + 1] & UByte.MAX_VALUE) << 8) | ((bArr[i24] & UByte.MAX_VALUE) << 16);
            i24 += 3;
            int i27 = i26 | (bArr[i25] & UByte.MAX_VALUE);
            char[] cArr2 = this.buf;
            cArr2[i23] = cArr[(i27 >>> 18) & 63];
            cArr2[i23 + 1] = cArr[(i27 >>> 12) & 63];
            int i28 = i23 + 3;
            cArr2[i23 + 2] = cArr[(i27 >>> 6) & 63];
            i23 += 4;
            cArr2[i28] = cArr[i27 & 63];
        }
        int i29 = length - i11;
        if (i29 > 0) {
            int i31 = ((bArr[i11] & UByte.MAX_VALUE) << 10) | (i29 == 2 ? (bArr[i12] & UByte.MAX_VALUE) << 2 : 0);
            char[] cArr3 = this.buf;
            cArr3[i14 - 3] = cArr[i31 >> 12];
            cArr3[i14 - 2] = cArr[(i31 >>> 6) & 63];
            cArr3[i14 - 1] = i29 == 2 ? cArr[i31 & 63] : '=';
            cArr3[i14] = '=';
        }
        this.buf[i14 + 1] = c11;
    }

    public void writeFieldName(String str, boolean z11) {
        int i11 = this.features;
        if ((SerializerFeature.UseSingleQuotes.mask & i11) == 0) {
            if ((i11 & SerializerFeature.QuoteFieldNames.mask) != 0) {
                writeStringWithDoubleQuote(str, ':', z11);
                return;
            } else {
                writeKeyWithDoubleQuoteIfHasSpecial(str);
                return;
            }
        }
        if ((SerializerFeature.QuoteFieldNames.mask & i11) == 0) {
            writeKeyWithSingleQuoteIfHasSpecial(str);
        } else {
            writeStringWithSingleQuote(str);
            write(58);
        }
    }

    public void writeInt(int i11) throws IOException {
        if (i11 == Integer.MIN_VALUE) {
            write("-2147483648");
            return;
        }
        int i12 = 0;
        while ((i11 < 0 ? -i11 : i11) > sizeTable[i12]) {
            i12++;
        }
        int i13 = i12 + 1;
        if (i11 < 0) {
            i13 = i12 + 2;
        }
        int i14 = this.count + i13;
        if (i14 > this.buf.length) {
            if (this.writer != null) {
                char[] cArr = new char[i13];
                getChars(i11, i13, cArr);
                write(cArr, 0, i13);
                return;
            }
            expandCapacity(i14);
        }
        getChars(i11, i14, this.buf);
        this.count = i14;
    }

    public void writeLong(long j11) throws IOException {
        if (j11 == Long.MIN_VALUE) {
            write("-9223372036854775808");
            return;
        }
        long j12 = j11 < 0 ? -j11 : j11;
        int i11 = 1;
        long j13 = 10;
        while (true) {
            if (i11 >= 19) {
                i11 = 0;
                break;
            } else {
                if (j12 < j13) {
                    break;
                }
                j13 *= 10;
                i11++;
            }
        }
        int i12 = i11 != 0 ? i11 : 19;
        if (j11 < 0) {
            i12++;
        }
        int i13 = this.count + i12;
        if (i13 > this.buf.length) {
            if (this.writer != null) {
                char[] cArr = new char[i12];
                getChars(j11, i12, cArr);
                write(cArr, 0, i12);
                return;
            }
            expandCapacity(i13);
        }
        getChars(j11, i13, this.buf);
        this.count = i13;
    }

    public void writeNull() {
        write("null");
    }

    public void writeString(String str) {
        if ((this.features & SerializerFeature.UseSingleQuotes.mask) != 0) {
            writeStringWithSingleQuote(str);
        } else {
            writeStringWithDoubleQuote(str, (char) 0, true);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0092 A[PHI: r5 r7
  0x0092: PHI (r5v20 int) = (r5v15 int), (r5v21 int) binds: [B:74:0x00dd, B:41:0x0090] A[DONT_GENERATE, DONT_INLINE]
  0x0092: PHI (r7v13 int) = (r7v9 int), (r7v14 int) binds: [B:74:0x00dd, B:41:0x0090] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0096 A[PHI: r5 r7 r14
  0x0096: PHI (r5v18 int) = (r5v15 int), (r5v17 int), (r5v21 int) binds: [B:74:0x00dd, B:52:0x00a8, B:41:0x0090] A[DONT_GENERATE, DONT_INLINE]
  0x0096: PHI (r7v11 int) = (r7v9 int), (r7v10 int), (r7v14 int) binds: [B:74:0x00dd, B:52:0x00a8, B:41:0x0090] A[DONT_GENERATE, DONT_INLINE]
  0x0096: PHI (r14v10 int) = (r14v1 int), (r14v8 int), (r14v1 int) binds: [B:74:0x00dd, B:52:0x00a8, B:41:0x0090] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void writeStringWithDoubleQuote(java.lang.String r19, char r20, boolean r21) {
        /*
            Method dump skipped, instructions count: 591
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson.serializer.SerializeWriter.writeStringWithDoubleQuote(java.lang.String, char, boolean):void");
    }

    public void writeStringWithSingleQuote(String str) {
        int i11 = 0;
        if (str == null) {
            int i12 = this.count + 4;
            if (i12 > this.buf.length) {
                expandCapacity(i12);
            }
            "null".getChars(0, 4, this.buf, this.count);
            this.count = i12;
            return;
        }
        int length = str.length();
        int i13 = this.count + length + 2;
        if (i13 > this.buf.length) {
            if (this.writer != null) {
                write(39);
                while (i11 < str.length()) {
                    char cCharAt = str.charAt(i11);
                    if (cCharAt <= '\r' || cCharAt == '\\' || cCharAt == '\'' || (cCharAt == '/' && (this.features & SerializerFeature.WriteSlashAsSpecial.mask) != 0)) {
                        write(92);
                        write(replaceChars[cCharAt]);
                    } else {
                        write(cCharAt);
                    }
                    i11++;
                }
                write(39);
                return;
            }
            expandCapacity(i13);
        }
        int i14 = this.count;
        int i15 = i14 + 1;
        int i16 = i15 + length;
        char[] cArr = this.buf;
        cArr[i14] = '\'';
        str.getChars(0, length, cArr, i15);
        this.count = i13;
        char c11 = 0;
        int i17 = -1;
        for (int i18 = i15; i18 < i16; i18++) {
            char c12 = this.buf[i18];
            if (c12 <= '\r' || c12 == '\\' || c12 == '\'' || (c12 == '/' && (this.features & SerializerFeature.WriteSlashAsSpecial.mask) != 0)) {
                i11++;
                i17 = i18;
                c11 = c12;
            }
        }
        int i19 = i13 + i11;
        if (i19 > this.buf.length) {
            expandCapacity(i19);
        }
        this.count = i19;
        if (i11 == 1) {
            char[] cArr2 = this.buf;
            int i21 = i17 + 1;
            System.arraycopy(cArr2, i21, cArr2, i17 + 2, (i16 - i17) - 1);
            char[] cArr3 = this.buf;
            cArr3[i17] = '\\';
            cArr3[i21] = replaceChars[c11];
        } else if (i11 > 1) {
            char[] cArr4 = this.buf;
            int i22 = i17 + 1;
            System.arraycopy(cArr4, i22, cArr4, i17 + 2, (i16 - i17) - 1);
            char[] cArr5 = this.buf;
            cArr5[i17] = '\\';
            cArr5[i22] = replaceChars[c11];
            int i23 = i16 + 1;
            for (int i24 = i17 - 1; i24 >= i15; i24--) {
                char[] cArr6 = this.buf;
                char c13 = cArr6[i24];
                if (c13 <= '\r' || c13 == '\\' || c13 == '\'' || (c13 == '/' && (this.features & SerializerFeature.WriteSlashAsSpecial.mask) != 0)) {
                    int i25 = i24 + 1;
                    System.arraycopy(cArr6, i25, cArr6, i24 + 2, (i23 - i24) - 1);
                    char[] cArr7 = this.buf;
                    cArr7[i24] = '\\';
                    cArr7[i25] = replaceChars[c13];
                    i23++;
                }
            }
        }
        this.buf[this.count - 1] = '\'';
    }

    public void writeTo(Writer writer) throws IOException {
        if (this.writer != null) {
            throw new UnsupportedOperationException("writer not null");
        }
        writer.write(this.buf, 0, this.count);
    }

    public SerializeWriter(Writer writer) {
        this.writer = writer;
        this.features = JSON.DEFAULT_GENERATE_FEATURE;
        ThreadLocal<char[]> threadLocal = bufLocal;
        this.buf = threadLocal.get();
        if (threadLocal != null) {
            threadLocal.set(null);
        }
        if (this.buf == null) {
            this.buf = new char[1024];
        }
    }

    public void writeTo(OutputStream outputStream, String str) throws IOException {
        writeTo(outputStream, Charset.forName(str));
    }

    public void writeTo(OutputStream outputStream, Charset charset) throws IOException {
        if (this.writer == null) {
            outputStream.write(new String(this.buf, 0, this.count).getBytes(charset.name()));
            return;
        }
        throw new UnsupportedOperationException("writer not null");
    }

    @Override // java.io.Writer, java.lang.Appendable
    public SerializeWriter append(CharSequence charSequence) throws IOException {
        String string = charSequence == null ? "null" : charSequence.toString();
        write(string, 0, string.length());
        return this;
    }

    @Override // java.io.Writer
    public void write(char[] cArr, int i11, int i12) throws IOException {
        int i13;
        if (i11 < 0 || i11 > cArr.length || i12 < 0 || (i13 = i11 + i12) > cArr.length || i13 < 0) {
            throw new IndexOutOfBoundsException();
        }
        if (i12 == 0) {
            return;
        }
        int i14 = this.count + i12;
        if (i14 > this.buf.length) {
            if (this.writer == null) {
                expandCapacity(i14);
            } else {
                do {
                    char[] cArr2 = this.buf;
                    int length = cArr2.length;
                    int i15 = this.count;
                    int i16 = length - i15;
                    System.arraycopy(cArr, i11, cArr2, i15, i16);
                    this.count = this.buf.length;
                    flush();
                    i12 -= i16;
                    i11 += i16;
                } while (i12 > this.buf.length);
                i14 = i12;
            }
        }
        System.arraycopy(cArr, i11, this.buf, this.count, i12);
        this.count = i14;
    }

    public SerializeWriter(SerializerFeature... serializerFeatureArr) {
        this(null, 0, serializerFeatureArr);
    }

    @Override // java.io.Writer, java.lang.Appendable
    public SerializeWriter append(CharSequence charSequence, int i11, int i12) throws IOException {
        if (charSequence == null) {
            charSequence = "null";
        }
        String string = charSequence.subSequence(i11, i12).toString();
        write(string, 0, string.length());
        return this;
    }

    public SerializeWriter(Writer writer, int i11, SerializerFeature[] serializerFeatureArr) {
        this.writer = writer;
        ThreadLocal<char[]> threadLocal = bufLocal;
        char[] cArr = threadLocal.get();
        this.buf = cArr;
        if (cArr != null) {
            threadLocal.set(null);
        }
        if (this.buf == null) {
            this.buf = new char[1024];
        }
        for (SerializerFeature serializerFeature : serializerFeatureArr) {
            i11 |= serializerFeature.mask;
        }
        this.features = i11;
    }

    @Override // java.io.Writer, java.lang.Appendable
    public SerializeWriter append(char c11) {
        write(c11);
        return this;
    }

    public SerializeWriter(int i11) {
        this(null, i11);
    }

    public SerializeWriter(Writer writer, int i11) {
        this.writer = writer;
        if (i11 > 0) {
            this.buf = new char[i11];
            return;
        }
        throw new IllegalArgumentException("Negative initial size: " + i11);
    }

    @Override // java.io.Writer
    public void write(String str, int i11, int i12) throws IOException {
        int i13;
        int i14 = this.count + i12;
        if (i14 > this.buf.length) {
            if (this.writer == null) {
                expandCapacity(i14);
            } else {
                while (true) {
                    char[] cArr = this.buf;
                    int length = cArr.length;
                    int i15 = this.count;
                    int i16 = length - i15;
                    i13 = i11 + i16;
                    str.getChars(i11, i13, cArr, i15);
                    this.count = this.buf.length;
                    flush();
                    i12 -= i16;
                    if (i12 <= this.buf.length) {
                        break;
                    } else {
                        i11 = i13;
                    }
                }
                i14 = i12;
                i11 = i13;
            }
        }
        str.getChars(i11, i12 + i11, this.buf, this.count);
        this.count = i14;
    }

    @Override // java.io.Writer
    public void write(String str) {
        if (str == null) {
            writeNull();
        } else {
            write(str, 0, str.length());
        }
    }

    public void write(boolean z11) {
        write(z11 ? MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES : "false");
    }
}
