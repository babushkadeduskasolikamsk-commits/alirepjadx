package com.google.protobuf;

import com.alibaba.wireless.security.SecExceptionCode;
import com.google.protobuf.ByteString;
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

    /* renamed from: com.google.protobuf.RopeByteString$a */
    public class C12510a extends ByteString.AbstractC12478c {

        /* renamed from: a */
        public final C12512c f37512a;

        /* renamed from: b */
        public ByteString.InterfaceC12481f f37513b = m45076b();

        public C12510a() {
            this.f37512a = new C12512c(RopeByteString.this, null);
        }

        /* JADX WARN: Type inference failed for: r0v5, types: [com.google.protobuf.ByteString$f] */
        /* renamed from: b */
        public final ByteString.InterfaceC12481f m45076b() {
            if (this.f37512a.hasNext()) {
                return this.f37512a.next().iterator2();
            }
            return null;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f37513b != null;
        }

        @Override // com.google.protobuf.ByteString.InterfaceC12481f
        public byte nextByte() {
            ByteString.InterfaceC12481f interfaceC12481f = this.f37513b;
            if (interfaceC12481f == null) {
                throw new NoSuchElementException();
            }
            byte bNextByte = interfaceC12481f.nextByte();
            if (!this.f37513b.hasNext()) {
                this.f37513b = m45076b();
            }
            return bNextByte;
        }
    }

    /* renamed from: com.google.protobuf.RopeByteString$c */
    public static final class C12512c implements Iterator {

        /* renamed from: a */
        public final ArrayDeque f37516a;

        /* renamed from: b */
        public ByteString.LeafByteString f37517b;

        public /* synthetic */ C12512c(ByteString byteString, C12510a c12510a) {
            this(byteString);
        }

        /* renamed from: a */
        public final ByteString.LeafByteString m45082a(ByteString byteString) {
            while (byteString instanceof RopeByteString) {
                RopeByteString ropeByteString = (RopeByteString) byteString;
                this.f37516a.push(ropeByteString);
                byteString = ropeByteString.left;
            }
            return (ByteString.LeafByteString) byteString;
        }

        /* renamed from: b */
        public final ByteString.LeafByteString m45083b() {
            ByteString.LeafByteString leafByteStringM45082a;
            do {
                ArrayDeque arrayDeque = this.f37516a;
                if (arrayDeque == null || arrayDeque.isEmpty()) {
                    return null;
                }
                leafByteStringM45082a = m45082a(((RopeByteString) this.f37516a.pop()).right);
            } while (leafByteStringM45082a.isEmpty());
            return leafByteStringM45082a;
        }

        @Override // java.util.Iterator
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public ByteString.LeafByteString next() {
            ByteString.LeafByteString leafByteString = this.f37517b;
            if (leafByteString == null) {
                throw new NoSuchElementException();
            }
            this.f37517b = m45083b();
            return leafByteString;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f37517b != null;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }

        public C12512c(ByteString byteString) {
            if (!(byteString instanceof RopeByteString)) {
                this.f37516a = null;
                this.f37517b = (ByteString.LeafByteString) byteString;
                return;
            }
            RopeByteString ropeByteString = (RopeByteString) byteString;
            ArrayDeque arrayDeque = new ArrayDeque(ropeByteString.getTreeDepth());
            this.f37516a = arrayDeque;
            arrayDeque.push(ropeByteString);
            this.f37517b = m45082a(ropeByteString.left);
        }
    }

    public /* synthetic */ RopeByteString(ByteString byteString, ByteString byteString2, C12510a c12510a) {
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
        return size >= minLength(Math.max(byteString.getTreeDepth(), byteString2.getTreeDepth()) + 1) ? new RopeByteString(byteString, byteString2) : new C12511b(null).m45078b(byteString, byteString2);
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
        C12510a c12510a = null;
        C12512c c12512c = new C12512c(this, c12510a);
        ByteString.LeafByteString leafByteString = (ByteString.LeafByteString) c12512c.next();
        C12512c c12512c2 = new C12512c(byteString, c12510a);
        ByteString.LeafByteString leafByteString2 = (ByteString.LeafByteString) c12512c2.next();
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
                leafByteString = (ByteString.LeafByteString) c12512c.next();
            } else {
                i11 += iMin;
                leafByteString = leafByteString;
            }
            if (iMin == size2) {
                leafByteString2 = (ByteString.LeafByteString) c12512c2.next();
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

    @Override // com.google.protobuf.ByteString
    public ByteBuffer asReadOnlyByteBuffer() {
        return ByteBuffer.wrap(toByteArray()).asReadOnlyBuffer();
    }

    @Override // com.google.protobuf.ByteString
    public List<ByteBuffer> asReadOnlyByteBufferList() {
        ArrayList arrayList = new ArrayList();
        C12512c c12512c = new C12512c(this, null);
        while (c12512c.hasNext()) {
            arrayList.add(c12512c.next().asReadOnlyByteBuffer());
        }
        return arrayList;
    }

    @Override // com.google.protobuf.ByteString
    public byte byteAt(int i11) {
        ByteString.checkIndex(i11, this.totalLength);
        return internalByteAt(i11);
    }

    @Override // com.google.protobuf.ByteString
    public void copyTo(ByteBuffer byteBuffer) {
        this.left.copyTo(byteBuffer);
        this.right.copyTo(byteBuffer);
    }

    @Override // com.google.protobuf.ByteString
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

    @Override // com.google.protobuf.ByteString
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

    @Override // com.google.protobuf.ByteString
    public int getTreeDepth() {
        return this.treeDepth;
    }

    @Override // com.google.protobuf.ByteString
    public byte internalByteAt(int i11) {
        int i12 = this.leftLength;
        return i11 < i12 ? this.left.internalByteAt(i11) : this.right.internalByteAt(i11 - i12);
    }

    @Override // com.google.protobuf.ByteString
    public boolean isBalanced() {
        return this.totalLength >= minLength(this.treeDepth);
    }

    @Override // com.google.protobuf.ByteString
    public boolean isValidUtf8() {
        int iPartialIsValidUtf8 = this.left.partialIsValidUtf8(0, 0, this.leftLength);
        ByteString byteString = this.right;
        return byteString.partialIsValidUtf8(iPartialIsValidUtf8, 0, byteString.size()) == 0;
    }

    @Override // com.google.protobuf.ByteString
    public AbstractC12552i newCodedInput() {
        return AbstractC12552i.m45439e(asReadOnlyByteBufferList(), true);
    }

    @Override // com.google.protobuf.ByteString
    public InputStream newInput() {
        return new C12513d();
    }

    @Override // com.google.protobuf.ByteString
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

    @Override // com.google.protobuf.ByteString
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

    @Override // com.google.protobuf.ByteString
    public int size() {
        return this.totalLength;
    }

    @Override // com.google.protobuf.ByteString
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

    @Override // com.google.protobuf.ByteString
    public String toStringInternal(Charset charset) {
        return new String(toByteArray(), charset);
    }

    public Object writeReplace() {
        return ByteString.wrap(toByteArray());
    }

    @Override // com.google.protobuf.ByteString
    public void writeTo(OutputStream outputStream) throws IOException {
        this.left.writeTo(outputStream);
        this.right.writeTo(outputStream);
    }

    @Override // com.google.protobuf.ByteString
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

    @Override // com.google.protobuf.ByteString
    public void writeToReverse(AbstractC12549h abstractC12549h) throws IOException {
        this.right.writeToReverse(abstractC12549h);
        this.left.writeToReverse(abstractC12549h);
    }

    /* renamed from: com.google.protobuf.RopeByteString$b */
    public static class C12511b {

        /* renamed from: a */
        public final ArrayDeque f37515a;

        public C12511b() {
            this.f37515a = new ArrayDeque();
        }

        /* renamed from: b */
        public final ByteString m45078b(ByteString byteString, ByteString byteString2) {
            m45079c(byteString);
            m45079c(byteString2);
            ByteString ropeByteString = (ByteString) this.f37515a.pop();
            while (!this.f37515a.isEmpty()) {
                ropeByteString = new RopeByteString((ByteString) this.f37515a.pop(), ropeByteString, null);
            }
            return ropeByteString;
        }

        /* renamed from: c */
        public final void m45079c(ByteString byteString) {
            if (byteString.isBalanced()) {
                m45081e(byteString);
                return;
            }
            if (byteString instanceof RopeByteString) {
                RopeByteString ropeByteString = (RopeByteString) byteString;
                m45079c(ropeByteString.left);
                m45079c(ropeByteString.right);
            } else {
                throw new IllegalArgumentException("Has a new type of ByteString been created? Found " + byteString.getClass());
            }
        }

        /* renamed from: d */
        public final int m45080d(int i11) {
            int iBinarySearch = Arrays.binarySearch(RopeByteString.minLengthByDepth, i11);
            return iBinarySearch < 0 ? (-(iBinarySearch + 1)) - 1 : iBinarySearch;
        }

        /* renamed from: e */
        public final void m45081e(ByteString byteString) {
            C12510a c12510a;
            int iM45080d = m45080d(byteString.size());
            int iMinLength = RopeByteString.minLength(iM45080d + 1);
            if (this.f37515a.isEmpty() || ((ByteString) this.f37515a.peek()).size() >= iMinLength) {
                this.f37515a.push(byteString);
                return;
            }
            int iMinLength2 = RopeByteString.minLength(iM45080d);
            ByteString ropeByteString = (ByteString) this.f37515a.pop();
            while (true) {
                c12510a = null;
                if (this.f37515a.isEmpty() || ((ByteString) this.f37515a.peek()).size() >= iMinLength2) {
                    break;
                } else {
                    ropeByteString = new RopeByteString((ByteString) this.f37515a.pop(), ropeByteString, c12510a);
                }
            }
            RopeByteString ropeByteString2 = new RopeByteString(ropeByteString, byteString, c12510a);
            while (!this.f37515a.isEmpty()) {
                if (((ByteString) this.f37515a.peek()).size() >= RopeByteString.minLength(m45080d(ropeByteString2.size()) + 1)) {
                    break;
                } else {
                    ropeByteString2 = new RopeByteString((ByteString) this.f37515a.pop(), ropeByteString2, c12510a);
                }
            }
            this.f37515a.push(ropeByteString2);
        }

        public /* synthetic */ C12511b(C12510a c12510a) {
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

    @Override // com.google.protobuf.ByteString, java.lang.Iterable
    /* renamed from: iterator */
    public Iterator<Byte> iterator2() {
        return new C12510a();
    }

    @Override // com.google.protobuf.ByteString
    public void writeTo(AbstractC12549h abstractC12549h) throws IOException {
        this.left.writeTo(abstractC12549h);
        this.right.writeTo(abstractC12549h);
    }

    /* renamed from: com.google.protobuf.RopeByteString$d */
    public class C12513d extends InputStream {

        /* renamed from: a */
        public C12512c f37518a;

        /* renamed from: b */
        public ByteString.LeafByteString f37519b;

        /* renamed from: c */
        public int f37520c;

        /* renamed from: d */
        public int f37521d;

        /* renamed from: e */
        public int f37522e;

        /* renamed from: f */
        public int f37523f;

        public C12513d() {
            m45087c();
        }

        /* renamed from: a */
        public final void m45085a() {
            if (this.f37519b != null) {
                int i11 = this.f37521d;
                int i12 = this.f37520c;
                if (i11 == i12) {
                    this.f37522e += i12;
                    this.f37521d = 0;
                    if (!this.f37518a.hasNext()) {
                        this.f37519b = null;
                        this.f37520c = 0;
                    } else {
                        ByteString.LeafByteString next = this.f37518a.next();
                        this.f37519b = next;
                        this.f37520c = next.size();
                    }
                }
            }
        }

        @Override // java.io.InputStream
        public int available() {
            return m45086b();
        }

        /* renamed from: b */
        public final int m45086b() {
            return RopeByteString.this.size() - (this.f37522e + this.f37521d);
        }

        /* renamed from: c */
        public final void m45087c() {
            C12512c c12512c = new C12512c(RopeByteString.this, null);
            this.f37518a = c12512c;
            ByteString.LeafByteString next = c12512c.next();
            this.f37519b = next;
            this.f37520c = next.size();
            this.f37521d = 0;
            this.f37522e = 0;
        }

        /* renamed from: e */
        public final int m45088e(byte[] bArr, int i11, int i12) {
            int i13 = i12;
            while (i13 > 0) {
                m45085a();
                if (this.f37519b == null) {
                    break;
                }
                int iMin = Math.min(this.f37520c - this.f37521d, i13);
                if (bArr != null) {
                    this.f37519b.copyTo(bArr, this.f37521d, i11, iMin);
                    i11 += iMin;
                }
                this.f37521d += iMin;
                i13 -= iMin;
            }
            return i12 - i13;
        }

        @Override // java.io.InputStream
        public void mark(int i11) {
            this.f37523f = this.f37522e + this.f37521d;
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
            int iM45088e = m45088e(bArr, i11, i12);
            if (iM45088e != 0) {
                return iM45088e;
            }
            if (i12 > 0 || m45086b() == 0) {
                return -1;
            }
            return iM45088e;
        }

        @Override // java.io.InputStream
        public synchronized void reset() {
            m45087c();
            m45088e(null, 0, this.f37523f);
        }

        @Override // java.io.InputStream
        public long skip(long j11) {
            if (j11 < 0) {
                throw new IndexOutOfBoundsException();
            }
            if (j11 > 2147483647L) {
                j11 = 2147483647L;
            }
            return m45088e(null, 0, (int) j11);
        }

        @Override // java.io.InputStream
        public int read() {
            m45085a();
            ByteString.LeafByteString leafByteString = this.f37519b;
            if (leafByteString == null) {
                return -1;
            }
            int i11 = this.f37521d;
            this.f37521d = i11 + 1;
            return leafByteString.byteAt(i11) & UByte.MAX_VALUE;
        }
    }
}
