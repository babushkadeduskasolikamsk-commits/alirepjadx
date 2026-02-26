package com.google.crypto.tink.shaded.protobuf;

import com.alibaba.wireless.security.SecExceptionCode;
import com.google.crypto.tink.shaded.protobuf.ByteString;
import java.io.IOException;
import java.io.InputStream;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.UByte;

/* loaded from: classes5.dex */
final class RopeByteString extends ByteString {
    static final int[] minLengthByDepth = {1, 1, 2, 3, 5, 8, 13, 21, 34, 55, 89, 144, 233, 377, SecExceptionCode.SEC_ERROR_SIGNATURE_INCORRECT_DATA_FILE_DATA, 987, 1597, 2584, 4181, 6765, 10946, 17711, 28657, 46368, 75025, 121393, 196418, 317811, 514229, 832040, 1346269, 2178309, 3524578, 5702887, 9227465, 14930352, 24157817, 39088169, 63245986, 102334155, 165580141, 267914296, 433494437, 701408733, 1134903170, 1836311903, Integer.MAX_VALUE};
    private static final long serialVersionUID = 1;
    private final ByteString left;
    private final int leftLength;
    private final ByteString right;
    private final int totalLength;
    private final int treeDepth;

    /* renamed from: com.google.crypto.tink.shaded.protobuf.RopeByteString$a */
    public class C11840a extends ByteString.AbstractC11820c {

        /* renamed from: a */
        public final C11842c f35839a;

        /* renamed from: b */
        public ByteString.InterfaceC11823f f35840b = m42193b();

        public C11840a() {
            this.f35839a = new C11842c(RopeByteString.this, null);
        }

        /* JADX WARN: Type inference failed for: r0v5, types: [com.google.crypto.tink.shaded.protobuf.ByteString$f] */
        /* renamed from: b */
        public final ByteString.InterfaceC11823f m42193b() {
            if (this.f35839a.hasNext()) {
                return this.f35839a.next().iterator2();
            }
            return null;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f35840b != null;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ByteString.InterfaceC11823f
        public byte nextByte() {
            ByteString.InterfaceC11823f interfaceC11823f = this.f35840b;
            if (interfaceC11823f == null) {
                throw new NoSuchElementException();
            }
            byte bNextByte = interfaceC11823f.nextByte();
            if (!this.f35840b.hasNext()) {
                this.f35840b = m42193b();
            }
            return bNextByte;
        }
    }

    /* renamed from: com.google.crypto.tink.shaded.protobuf.RopeByteString$c */
    public static final class C11842c implements Iterator {

        /* renamed from: a */
        public final ArrayDeque f35843a;

        /* renamed from: b */
        public ByteString.LeafByteString f35844b;

        public /* synthetic */ C11842c(ByteString byteString, C11840a c11840a) {
            this(byteString);
        }

        /* renamed from: a */
        public final ByteString.LeafByteString m42199a(ByteString byteString) {
            while (byteString instanceof RopeByteString) {
                RopeByteString ropeByteString = (RopeByteString) byteString;
                this.f35843a.push(ropeByteString);
                byteString = ropeByteString.left;
            }
            return (ByteString.LeafByteString) byteString;
        }

        /* renamed from: b */
        public final ByteString.LeafByteString m42200b() {
            ByteString.LeafByteString leafByteStringM42199a;
            do {
                ArrayDeque arrayDeque = this.f35843a;
                if (arrayDeque == null || arrayDeque.isEmpty()) {
                    return null;
                }
                leafByteStringM42199a = m42199a(((RopeByteString) this.f35843a.pop()).right);
            } while (leafByteStringM42199a.isEmpty());
            return leafByteStringM42199a;
        }

        @Override // java.util.Iterator
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public ByteString.LeafByteString next() {
            ByteString.LeafByteString leafByteString = this.f35844b;
            if (leafByteString == null) {
                throw new NoSuchElementException();
            }
            this.f35844b = m42200b();
            return leafByteString;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f35844b != null;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }

        public C11842c(ByteString byteString) {
            if (!(byteString instanceof RopeByteString)) {
                this.f35843a = null;
                this.f35844b = (ByteString.LeafByteString) byteString;
                return;
            }
            RopeByteString ropeByteString = (RopeByteString) byteString;
            ArrayDeque arrayDeque = new ArrayDeque(ropeByteString.getTreeDepth());
            this.f35843a = arrayDeque;
            arrayDeque.push(ropeByteString);
            this.f35844b = m42199a(ropeByteString.left);
        }
    }

    public /* synthetic */ RopeByteString(ByteString byteString, ByteString byteString2, C11840a c11840a) {
        this(byteString, byteString2);
    }

    public static ByteString concatenate(ByteString byteString, ByteString byteString2) {
        if (byteString2.size() == 0) {
            return byteString;
        }
        if (byteString.size() == 0) {
            return byteString2;
        }
        int size = byteString.size() + byteString2.size();
        if (size < 128) {
            return concatenateBytes(byteString, byteString2);
        }
        if (byteString instanceof RopeByteString) {
            RopeByteString ropeByteString = (RopeByteString) byteString;
            if (ropeByteString.right.size() + byteString2.size() < 128) {
                return new RopeByteString(ropeByteString.left, concatenateBytes(ropeByteString.right, byteString2));
            }
            if (ropeByteString.left.getTreeDepth() > ropeByteString.right.getTreeDepth() && ropeByteString.getTreeDepth() > byteString2.getTreeDepth()) {
                return new RopeByteString(ropeByteString.left, new RopeByteString(ropeByteString.right, byteString2));
            }
        }
        return size >= minLength(Math.max(byteString.getTreeDepth(), byteString2.getTreeDepth()) + 1) ? new RopeByteString(byteString, byteString2) : new C11841b(null).m42195b(byteString, byteString2);
    }

    private static ByteString concatenateBytes(ByteString byteString, ByteString byteString2) {
        int size = byteString.size();
        int size2 = byteString2.size();
        byte[] bArr = new byte[size + size2];
        byteString.copyTo(bArr, 0, 0, size);
        byteString2.copyTo(bArr, 0, size, size2);
        return ByteString.wrap(bArr);
    }

    private boolean equalsFragments(ByteString byteString) {
        C11840a c11840a = null;
        C11842c c11842c = new C11842c(this, c11840a);
        ByteString.LeafByteString leafByteString = (ByteString.LeafByteString) c11842c.next();
        C11842c c11842c2 = new C11842c(byteString, c11840a);
        ByteString.LeafByteString leafByteString2 = (ByteString.LeafByteString) c11842c2.next();
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        while (true) {
            int size = leafByteString.size() - i11;
            int size2 = leafByteString2.size() - i12;
            int iMin = Math.min(size, size2);
            if (!(i11 == 0 ? leafByteString.equalsRange(leafByteString2, i12, iMin) : leafByteString2.equalsRange(leafByteString, i11, iMin))) {
                return false;
            }
            i13 += iMin;
            int i14 = this.totalLength;
            if (i13 >= i14) {
                if (i13 == i14) {
                    return true;
                }
                throw new IllegalStateException();
            }
            if (iMin == size) {
                i11 = 0;
                leafByteString = (ByteString.LeafByteString) c11842c.next();
            } else {
                i11 += iMin;
                leafByteString = leafByteString;
            }
            if (iMin == size2) {
                leafByteString2 = (ByteString.LeafByteString) c11842c2.next();
                i12 = 0;
            } else {
                i12 += iMin;
            }
        }
    }

    public static int minLength(int i11) {
        int[] iArr = minLengthByDepth;
        if (i11 >= iArr.length) {
            return Integer.MAX_VALUE;
        }
        return iArr[i11];
    }

    public static RopeByteString newInstanceForTest(ByteString byteString, ByteString byteString2) {
        return new RopeByteString(byteString, byteString2);
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException {
        throw new InvalidObjectException("RopeByteStream instances are not to be serialized directly");
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ByteString
    public ByteBuffer asReadOnlyByteBuffer() {
        return ByteBuffer.wrap(toByteArray()).asReadOnlyBuffer();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ByteString
    public List<ByteBuffer> asReadOnlyByteBufferList() {
        ArrayList arrayList = new ArrayList();
        C11842c c11842c = new C11842c(this, null);
        while (c11842c.hasNext()) {
            arrayList.add(c11842c.next().asReadOnlyByteBuffer());
        }
        return arrayList;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ByteString
    public byte byteAt(int i11) {
        ByteString.checkIndex(i11, this.totalLength);
        return internalByteAt(i11);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ByteString
    public void copyTo(ByteBuffer byteBuffer) {
        this.left.copyTo(byteBuffer);
        this.right.copyTo(byteBuffer);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ByteString
    public void copyToInternal(byte[] bArr, int i11, int i12, int i13) {
        int i14 = i11 + i13;
        int i15 = this.leftLength;
        if (i14 <= i15) {
            this.left.copyToInternal(bArr, i11, i12, i13);
        } else {
            if (i11 >= i15) {
                this.right.copyToInternal(bArr, i11 - i15, i12, i13);
                return;
            }
            int i16 = i15 - i11;
            this.left.copyToInternal(bArr, i11, i12, i16);
            this.right.copyToInternal(bArr, 0, i12 + i16, i13 - i16);
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ByteString
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ByteString)) {
            return false;
        }
        ByteString byteString = (ByteString) obj;
        if (this.totalLength != byteString.size()) {
            return false;
        }
        if (this.totalLength == 0) {
            return true;
        }
        int iPeekCachedHashCode = peekCachedHashCode();
        int iPeekCachedHashCode2 = byteString.peekCachedHashCode();
        if (iPeekCachedHashCode == 0 || iPeekCachedHashCode2 == 0 || iPeekCachedHashCode == iPeekCachedHashCode2) {
            return equalsFragments(byteString);
        }
        return false;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ByteString
    public int getTreeDepth() {
        return this.treeDepth;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ByteString
    public byte internalByteAt(int i11) {
        int i12 = this.leftLength;
        return i11 < i12 ? this.left.internalByteAt(i11) : this.right.internalByteAt(i11 - i12);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ByteString
    public boolean isBalanced() {
        return this.totalLength >= minLength(this.treeDepth);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ByteString
    public boolean isValidUtf8() {
        int iPartialIsValidUtf8 = this.left.partialIsValidUtf8(0, 0, this.leftLength);
        ByteString byteString = this.right;
        return byteString.partialIsValidUtf8(iPartialIsValidUtf8, 0, byteString.size()) == 0;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ByteString
    public AbstractC11881i newCodedInput() {
        return AbstractC11881i.m42553h(asReadOnlyByteBufferList(), true);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ByteString
    public InputStream newInput() {
        return new C11843d();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ByteString
    public int partialHash(int i11, int i12, int i13) {
        int i14 = i12 + i13;
        int i15 = this.leftLength;
        if (i14 <= i15) {
            return this.left.partialHash(i11, i12, i13);
        }
        if (i12 >= i15) {
            return this.right.partialHash(i11, i12 - i15, i13);
        }
        int i16 = i15 - i12;
        return this.right.partialHash(this.left.partialHash(i11, i12, i16), 0, i13 - i16);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ByteString
    public int partialIsValidUtf8(int i11, int i12, int i13) {
        int i14 = i12 + i13;
        int i15 = this.leftLength;
        if (i14 <= i15) {
            return this.left.partialIsValidUtf8(i11, i12, i13);
        }
        if (i12 >= i15) {
            return this.right.partialIsValidUtf8(i11, i12 - i15, i13);
        }
        int i16 = i15 - i12;
        return this.right.partialIsValidUtf8(this.left.partialIsValidUtf8(i11, i12, i16), 0, i13 - i16);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ByteString
    public int size() {
        return this.totalLength;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ByteString
    public ByteString substring(int i11, int i12) {
        int iCheckRange = ByteString.checkRange(i11, i12, this.totalLength);
        if (iCheckRange == 0) {
            return ByteString.EMPTY;
        }
        if (iCheckRange == this.totalLength) {
            return this;
        }
        int i13 = this.leftLength;
        return i12 <= i13 ? this.left.substring(i11, i12) : i11 >= i13 ? this.right.substring(i11 - i13, i12 - i13) : new RopeByteString(this.left.substring(i11), this.right.substring(0, i12 - this.leftLength));
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ByteString
    public String toStringInternal(Charset charset) {
        return new String(toByteArray(), charset);
    }

    public Object writeReplace() {
        return ByteString.wrap(toByteArray());
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ByteString
    public void writeTo(OutputStream outputStream) throws IOException {
        this.left.writeTo(outputStream);
        this.right.writeTo(outputStream);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ByteString
    public void writeToInternal(OutputStream outputStream, int i11, int i12) throws IOException {
        int i13 = i11 + i12;
        int i14 = this.leftLength;
        if (i13 <= i14) {
            this.left.writeToInternal(outputStream, i11, i12);
        } else {
            if (i11 >= i14) {
                this.right.writeToInternal(outputStream, i11 - i14, i12);
                return;
            }
            int i15 = i14 - i11;
            this.left.writeToInternal(outputStream, i11, i15);
            this.right.writeToInternal(outputStream, 0, i12 - i15);
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ByteString
    public void writeToReverse(AbstractC11879h abstractC11879h) throws IOException {
        this.right.writeToReverse(abstractC11879h);
        this.left.writeToReverse(abstractC11879h);
    }

    /* renamed from: com.google.crypto.tink.shaded.protobuf.RopeByteString$b */
    public static class C11841b {

        /* renamed from: a */
        public final ArrayDeque f35842a;

        public C11841b() {
            this.f35842a = new ArrayDeque();
        }

        /* renamed from: b */
        public final ByteString m42195b(ByteString byteString, ByteString byteString2) {
            m42196c(byteString);
            m42196c(byteString2);
            ByteString ropeByteString = (ByteString) this.f35842a.pop();
            while (!this.f35842a.isEmpty()) {
                ropeByteString = new RopeByteString((ByteString) this.f35842a.pop(), ropeByteString, null);
            }
            return ropeByteString;
        }

        /* renamed from: c */
        public final void m42196c(ByteString byteString) {
            if (byteString.isBalanced()) {
                m42198e(byteString);
                return;
            }
            if (byteString instanceof RopeByteString) {
                RopeByteString ropeByteString = (RopeByteString) byteString;
                m42196c(ropeByteString.left);
                m42196c(ropeByteString.right);
            } else {
                throw new IllegalArgumentException("Has a new type of ByteString been created? Found " + byteString.getClass());
            }
        }

        /* renamed from: d */
        public final int m42197d(int i11) {
            int iBinarySearch = Arrays.binarySearch(RopeByteString.minLengthByDepth, i11);
            return iBinarySearch < 0 ? (-(iBinarySearch + 1)) - 1 : iBinarySearch;
        }

        /* renamed from: e */
        public final void m42198e(ByteString byteString) {
            C11840a c11840a;
            int iM42197d = m42197d(byteString.size());
            int iMinLength = RopeByteString.minLength(iM42197d + 1);
            if (this.f35842a.isEmpty() || ((ByteString) this.f35842a.peek()).size() >= iMinLength) {
                this.f35842a.push(byteString);
                return;
            }
            int iMinLength2 = RopeByteString.minLength(iM42197d);
            ByteString ropeByteString = (ByteString) this.f35842a.pop();
            while (true) {
                c11840a = null;
                if (this.f35842a.isEmpty() || ((ByteString) this.f35842a.peek()).size() >= iMinLength2) {
                    break;
                } else {
                    ropeByteString = new RopeByteString((ByteString) this.f35842a.pop(), ropeByteString, c11840a);
                }
            }
            RopeByteString ropeByteString2 = new RopeByteString(ropeByteString, byteString, c11840a);
            while (!this.f35842a.isEmpty()) {
                if (((ByteString) this.f35842a.peek()).size() >= RopeByteString.minLength(m42197d(ropeByteString2.size()) + 1)) {
                    break;
                } else {
                    ropeByteString2 = new RopeByteString((ByteString) this.f35842a.pop(), ropeByteString2, c11840a);
                }
            }
            this.f35842a.push(ropeByteString2);
        }

        public /* synthetic */ C11841b(C11840a c11840a) {
            this();
        }
    }

    private RopeByteString(ByteString byteString, ByteString byteString2) {
        this.left = byteString;
        this.right = byteString2;
        int size = byteString.size();
        this.leftLength = size;
        this.totalLength = size + byteString2.size();
        this.treeDepth = Math.max(byteString.getTreeDepth(), byteString2.getTreeDepth()) + 1;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ByteString, java.lang.Iterable
    /* renamed from: iterator */
    public Iterator<Byte> iterator2() {
        return new C11840a();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ByteString
    public void writeTo(AbstractC11879h abstractC11879h) throws IOException {
        this.left.writeTo(abstractC11879h);
        this.right.writeTo(abstractC11879h);
    }

    /* renamed from: com.google.crypto.tink.shaded.protobuf.RopeByteString$d */
    public class C11843d extends InputStream {

        /* renamed from: a */
        public C11842c f35845a;

        /* renamed from: b */
        public ByteString.LeafByteString f35846b;

        /* renamed from: c */
        public int f35847c;

        /* renamed from: d */
        public int f35848d;

        /* renamed from: e */
        public int f35849e;

        /* renamed from: f */
        public int f35850f;

        public C11843d() {
            m42204c();
        }

        /* renamed from: a */
        public final void m42202a() {
            if (this.f35846b != null) {
                int i11 = this.f35848d;
                int i12 = this.f35847c;
                if (i11 == i12) {
                    this.f35849e += i12;
                    this.f35848d = 0;
                    if (!this.f35845a.hasNext()) {
                        this.f35846b = null;
                        this.f35847c = 0;
                    } else {
                        ByteString.LeafByteString next = this.f35845a.next();
                        this.f35846b = next;
                        this.f35847c = next.size();
                    }
                }
            }
        }

        @Override // java.io.InputStream
        public int available() {
            return m42203b();
        }

        /* renamed from: b */
        public final int m42203b() {
            return RopeByteString.this.size() - (this.f35849e + this.f35848d);
        }

        /* renamed from: c */
        public final void m42204c() {
            C11842c c11842c = new C11842c(RopeByteString.this, null);
            this.f35845a = c11842c;
            ByteString.LeafByteString next = c11842c.next();
            this.f35846b = next;
            this.f35847c = next.size();
            this.f35848d = 0;
            this.f35849e = 0;
        }

        /* renamed from: e */
        public final int m42205e(byte[] bArr, int i11, int i12) {
            int i13 = i12;
            while (i13 > 0) {
                m42202a();
                if (this.f35846b == null) {
                    break;
                }
                int iMin = Math.min(this.f35847c - this.f35848d, i13);
                if (bArr != null) {
                    this.f35846b.copyTo(bArr, this.f35848d, i11, iMin);
                    i11 += iMin;
                }
                this.f35848d += iMin;
                i13 -= iMin;
            }
            return i12 - i13;
        }

        @Override // java.io.InputStream
        public void mark(int i11) {
            this.f35850f = this.f35849e + this.f35848d;
        }

        @Override // java.io.InputStream
        public boolean markSupported() {
            return true;
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i11, int i12) {
            bArr.getClass();
            if (i11 < 0 || i12 < 0 || i12 > bArr.length - i11) {
                throw new IndexOutOfBoundsException();
            }
            int iM42205e = m42205e(bArr, i11, i12);
            if (iM42205e != 0) {
                return iM42205e;
            }
            if (i12 > 0 || m42203b() == 0) {
                return -1;
            }
            return iM42205e;
        }

        @Override // java.io.InputStream
        public synchronized void reset() {
            m42204c();
            m42205e(null, 0, this.f35850f);
        }

        @Override // java.io.InputStream
        public long skip(long j11) {
            if (j11 < 0) {
                throw new IndexOutOfBoundsException();
            }
            if (j11 > 2147483647L) {
                j11 = 2147483647L;
            }
            return m42205e(null, 0, (int) j11);
        }

        @Override // java.io.InputStream
        public int read() {
            m42202a();
            ByteString.LeafByteString leafByteString = this.f35846b;
            if (leafByteString == null) {
                return -1;
            }
            int i11 = this.f35848d;
            this.f35848d = i11 + 1;
            return leafByteString.byteAt(i11) & UByte.MAX_VALUE;
        }
    }
}
