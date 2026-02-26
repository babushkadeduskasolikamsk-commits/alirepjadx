package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.ByteString;
import com.alibaba.wireless.security.SecExceptionCode;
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

/* loaded from: classes3.dex */
final class RopeByteString extends ByteString {
    static final int[] minLengthByDepth = {1, 1, 2, 3, 5, 8, 13, 21, 34, 55, 89, 144, 233, 377, SecExceptionCode.SEC_ERROR_SIGNATURE_INCORRECT_DATA_FILE_DATA, 987, 1597, 2584, 4181, 6765, 10946, 17711, 28657, 46368, 75025, 121393, 196418, 317811, 514229, 832040, 1346269, 2178309, 3524578, 5702887, 9227465, 14930352, 24157817, 39088169, 63245986, 102334155, 165580141, 267914296, 433494437, 701408733, 1134903170, 1836311903, Integer.MAX_VALUE};
    private static final long serialVersionUID = 1;
    private final ByteString left;
    private final int leftLength;
    private final ByteString right;
    private final int totalLength;
    private final int treeDepth;

    /* renamed from: androidx.datastore.preferences.protobuf.RopeByteString$a */
    public class C1861a extends ByteString.AbstractC1804c {

        /* renamed from: a */
        public final C1863c f6684a;

        /* renamed from: b */
        public ByteString.InterfaceC1807f f6685b = m8312b();

        public C1861a() {
            this.f6684a = new C1863c(RopeByteString.this, null);
        }

        /* JADX WARN: Type inference failed for: r0v5, types: [androidx.datastore.preferences.protobuf.ByteString$f] */
        /* renamed from: b */
        public final ByteString.InterfaceC1807f m8312b() {
            if (this.f6684a.hasNext()) {
                return this.f6684a.next().iterator2();
            }
            return null;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f6685b != null;
        }

        @Override // androidx.datastore.preferences.protobuf.ByteString.InterfaceC1807f
        public byte nextByte() {
            ByteString.InterfaceC1807f interfaceC1807f = this.f6685b;
            if (interfaceC1807f == null) {
                throw new NoSuchElementException();
            }
            byte bNextByte = interfaceC1807f.nextByte();
            if (!this.f6685b.hasNext()) {
                this.f6685b = m8312b();
            }
            return bNextByte;
        }
    }

    /* renamed from: androidx.datastore.preferences.protobuf.RopeByteString$c */
    public static final class C1863c implements Iterator {

        /* renamed from: a */
        public final ArrayDeque f6688a;

        /* renamed from: b */
        public ByteString.LeafByteString f6689b;

        public /* synthetic */ C1863c(ByteString byteString, C1861a c1861a) {
            this(byteString);
        }

        /* renamed from: a */
        public final ByteString.LeafByteString m8318a(ByteString byteString) {
            while (byteString instanceof RopeByteString) {
                RopeByteString ropeByteString = (RopeByteString) byteString;
                this.f6688a.push(ropeByteString);
                byteString = ropeByteString.left;
            }
            return (ByteString.LeafByteString) byteString;
        }

        /* renamed from: b */
        public final ByteString.LeafByteString m8319b() {
            ByteString.LeafByteString leafByteStringM8318a;
            do {
                ArrayDeque arrayDeque = this.f6688a;
                if (arrayDeque == null || arrayDeque.isEmpty()) {
                    return null;
                }
                leafByteStringM8318a = m8318a(((RopeByteString) this.f6688a.pop()).right);
            } while (leafByteStringM8318a.isEmpty());
            return leafByteStringM8318a;
        }

        @Override // java.util.Iterator
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public ByteString.LeafByteString next() {
            ByteString.LeafByteString leafByteString = this.f6689b;
            if (leafByteString == null) {
                throw new NoSuchElementException();
            }
            this.f6689b = m8319b();
            return leafByteString;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f6689b != null;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }

        public C1863c(ByteString byteString) {
            if (!(byteString instanceof RopeByteString)) {
                this.f6688a = null;
                this.f6689b = (ByteString.LeafByteString) byteString;
                return;
            }
            RopeByteString ropeByteString = (RopeByteString) byteString;
            ArrayDeque arrayDeque = new ArrayDeque(ropeByteString.getTreeDepth());
            this.f6688a = arrayDeque;
            arrayDeque.push(ropeByteString);
            this.f6689b = m8318a(ropeByteString.left);
        }
    }

    public /* synthetic */ RopeByteString(ByteString byteString, ByteString byteString2, C1861a c1861a) {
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
        return size >= minLength(Math.max(byteString.getTreeDepth(), byteString2.getTreeDepth()) + 1) ? new RopeByteString(byteString, byteString2) : new C1862b(null).m8314b(byteString, byteString2);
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
        C1861a c1861a = null;
        C1863c c1863c = new C1863c(this, c1861a);
        ByteString.LeafByteString leafByteString = (ByteString.LeafByteString) c1863c.next();
        C1863c c1863c2 = new C1863c(byteString, c1861a);
        ByteString.LeafByteString leafByteString2 = (ByteString.LeafByteString) c1863c2.next();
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
                leafByteString = (ByteString.LeafByteString) c1863c.next();
            } else {
                i11 += iMin;
                leafByteString = leafByteString;
            }
            if (iMin == size2) {
                leafByteString2 = (ByteString.LeafByteString) c1863c2.next();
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

    @Override // androidx.datastore.preferences.protobuf.ByteString
    public ByteBuffer asReadOnlyByteBuffer() {
        return ByteBuffer.wrap(toByteArray()).asReadOnlyBuffer();
    }

    @Override // androidx.datastore.preferences.protobuf.ByteString
    public List<ByteBuffer> asReadOnlyByteBufferList() {
        ArrayList arrayList = new ArrayList();
        C1863c c1863c = new C1863c(this, null);
        while (c1863c.hasNext()) {
            arrayList.add(c1863c.next().asReadOnlyByteBuffer());
        }
        return arrayList;
    }

    @Override // androidx.datastore.preferences.protobuf.ByteString
    public byte byteAt(int i11) {
        ByteString.checkIndex(i11, this.totalLength);
        return internalByteAt(i11);
    }

    @Override // androidx.datastore.preferences.protobuf.ByteString
    public void copyTo(ByteBuffer byteBuffer) {
        this.left.copyTo(byteBuffer);
        this.right.copyTo(byteBuffer);
    }

    @Override // androidx.datastore.preferences.protobuf.ByteString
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

    @Override // androidx.datastore.preferences.protobuf.ByteString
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

    @Override // androidx.datastore.preferences.protobuf.ByteString
    public int getTreeDepth() {
        return this.treeDepth;
    }

    @Override // androidx.datastore.preferences.protobuf.ByteString
    public byte internalByteAt(int i11) {
        int i12 = this.leftLength;
        return i11 < i12 ? this.left.internalByteAt(i11) : this.right.internalByteAt(i11 - i12);
    }

    @Override // androidx.datastore.preferences.protobuf.ByteString
    public boolean isBalanced() {
        return this.totalLength >= minLength(this.treeDepth);
    }

    @Override // androidx.datastore.preferences.protobuf.ByteString
    public boolean isValidUtf8() {
        int iPartialIsValidUtf8 = this.left.partialIsValidUtf8(0, 0, this.leftLength);
        ByteString byteString = this.right;
        return byteString.partialIsValidUtf8(iPartialIsValidUtf8, 0, byteString.size()) == 0;
    }

    @Override // androidx.datastore.preferences.protobuf.ByteString
    public AbstractC1903i newCodedInput() {
        return AbstractC1903i.m8667i(asReadOnlyByteBufferList(), true);
    }

    @Override // androidx.datastore.preferences.protobuf.ByteString
    public InputStream newInput() {
        return new C1864d();
    }

    @Override // androidx.datastore.preferences.protobuf.ByteString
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

    @Override // androidx.datastore.preferences.protobuf.ByteString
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

    @Override // androidx.datastore.preferences.protobuf.ByteString
    public int size() {
        return this.totalLength;
    }

    @Override // androidx.datastore.preferences.protobuf.ByteString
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

    @Override // androidx.datastore.preferences.protobuf.ByteString
    public String toStringInternal(Charset charset) {
        return new String(toByteArray(), charset);
    }

    public Object writeReplace() {
        return ByteString.wrap(toByteArray());
    }

    @Override // androidx.datastore.preferences.protobuf.ByteString
    public void writeTo(OutputStream outputStream) throws IOException {
        this.left.writeTo(outputStream);
        this.right.writeTo(outputStream);
    }

    @Override // androidx.datastore.preferences.protobuf.ByteString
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

    @Override // androidx.datastore.preferences.protobuf.ByteString
    public void writeToReverse(AbstractC1900h abstractC1900h) throws IOException {
        this.right.writeToReverse(abstractC1900h);
        this.left.writeToReverse(abstractC1900h);
    }

    /* renamed from: androidx.datastore.preferences.protobuf.RopeByteString$b */
    public static class C1862b {

        /* renamed from: a */
        public final ArrayDeque f6687a;

        public C1862b() {
            this.f6687a = new ArrayDeque();
        }

        /* renamed from: b */
        public final ByteString m8314b(ByteString byteString, ByteString byteString2) {
            m8315c(byteString);
            m8315c(byteString2);
            ByteString ropeByteString = (ByteString) this.f6687a.pop();
            while (!this.f6687a.isEmpty()) {
                ropeByteString = new RopeByteString((ByteString) this.f6687a.pop(), ropeByteString, null);
            }
            return ropeByteString;
        }

        /* renamed from: c */
        public final void m8315c(ByteString byteString) {
            if (byteString.isBalanced()) {
                m8317e(byteString);
                return;
            }
            if (byteString instanceof RopeByteString) {
                RopeByteString ropeByteString = (RopeByteString) byteString;
                m8315c(ropeByteString.left);
                m8315c(ropeByteString.right);
            } else {
                throw new IllegalArgumentException("Has a new type of ByteString been created? Found " + byteString.getClass());
            }
        }

        /* renamed from: d */
        public final int m8316d(int i11) {
            int iBinarySearch = Arrays.binarySearch(RopeByteString.minLengthByDepth, i11);
            return iBinarySearch < 0 ? (-(iBinarySearch + 1)) - 1 : iBinarySearch;
        }

        /* renamed from: e */
        public final void m8317e(ByteString byteString) {
            C1861a c1861a;
            int iM8316d = m8316d(byteString.size());
            int iMinLength = RopeByteString.minLength(iM8316d + 1);
            if (this.f6687a.isEmpty() || ((ByteString) this.f6687a.peek()).size() >= iMinLength) {
                this.f6687a.push(byteString);
                return;
            }
            int iMinLength2 = RopeByteString.minLength(iM8316d);
            ByteString ropeByteString = (ByteString) this.f6687a.pop();
            while (true) {
                c1861a = null;
                if (this.f6687a.isEmpty() || ((ByteString) this.f6687a.peek()).size() >= iMinLength2) {
                    break;
                } else {
                    ropeByteString = new RopeByteString((ByteString) this.f6687a.pop(), ropeByteString, c1861a);
                }
            }
            RopeByteString ropeByteString2 = new RopeByteString(ropeByteString, byteString, c1861a);
            while (!this.f6687a.isEmpty()) {
                if (((ByteString) this.f6687a.peek()).size() >= RopeByteString.minLength(m8316d(ropeByteString2.size()) + 1)) {
                    break;
                } else {
                    ropeByteString2 = new RopeByteString((ByteString) this.f6687a.pop(), ropeByteString2, c1861a);
                }
            }
            this.f6687a.push(ropeByteString2);
        }

        public /* synthetic */ C1862b(C1861a c1861a) {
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

    @Override // androidx.datastore.preferences.protobuf.ByteString, java.lang.Iterable
    /* renamed from: iterator */
    public Iterator<Byte> iterator2() {
        return new C1861a();
    }

    @Override // androidx.datastore.preferences.protobuf.ByteString
    public void writeTo(AbstractC1900h abstractC1900h) throws IOException {
        this.left.writeTo(abstractC1900h);
        this.right.writeTo(abstractC1900h);
    }

    /* renamed from: androidx.datastore.preferences.protobuf.RopeByteString$d */
    public class C1864d extends InputStream {

        /* renamed from: a */
        public C1863c f6690a;

        /* renamed from: b */
        public ByteString.LeafByteString f6691b;

        /* renamed from: c */
        public int f6692c;

        /* renamed from: d */
        public int f6693d;

        /* renamed from: e */
        public int f6694e;

        /* renamed from: f */
        public int f6695f;

        public C1864d() {
            m8323c();
        }

        /* renamed from: a */
        public final void m8321a() {
            if (this.f6691b != null) {
                int i11 = this.f6693d;
                int i12 = this.f6692c;
                if (i11 == i12) {
                    this.f6694e += i12;
                    this.f6693d = 0;
                    if (!this.f6690a.hasNext()) {
                        this.f6691b = null;
                        this.f6692c = 0;
                    } else {
                        ByteString.LeafByteString next = this.f6690a.next();
                        this.f6691b = next;
                        this.f6692c = next.size();
                    }
                }
            }
        }

        @Override // java.io.InputStream
        public int available() {
            return m8322b();
        }

        /* renamed from: b */
        public final int m8322b() {
            return RopeByteString.this.size() - (this.f6694e + this.f6693d);
        }

        /* renamed from: c */
        public final void m8323c() {
            C1863c c1863c = new C1863c(RopeByteString.this, null);
            this.f6690a = c1863c;
            ByteString.LeafByteString next = c1863c.next();
            this.f6691b = next;
            this.f6692c = next.size();
            this.f6693d = 0;
            this.f6694e = 0;
        }

        /* renamed from: e */
        public final int m8324e(byte[] bArr, int i11, int i12) {
            int i13 = i12;
            while (i13 > 0) {
                m8321a();
                if (this.f6691b == null) {
                    break;
                }
                int iMin = Math.min(this.f6692c - this.f6693d, i13);
                if (bArr != null) {
                    this.f6691b.copyTo(bArr, this.f6693d, i11, iMin);
                    i11 += iMin;
                }
                this.f6693d += iMin;
                i13 -= iMin;
            }
            return i12 - i13;
        }

        @Override // java.io.InputStream
        public void mark(int i11) {
            this.f6695f = this.f6694e + this.f6693d;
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
            int iM8324e = m8324e(bArr, i11, i12);
            if (iM8324e != 0) {
                return iM8324e;
            }
            if (i12 > 0 || m8322b() == 0) {
                return -1;
            }
            return iM8324e;
        }

        @Override // java.io.InputStream
        public synchronized void reset() {
            m8323c();
            m8324e(null, 0, this.f6695f);
        }

        @Override // java.io.InputStream
        public long skip(long j11) {
            if (j11 < 0) {
                throw new IndexOutOfBoundsException();
            }
            if (j11 > 2147483647L) {
                j11 = 2147483647L;
            }
            return m8324e(null, 0, (int) j11);
        }

        @Override // java.io.InputStream
        public int read() {
            m8321a();
            ByteString.LeafByteString leafByteString = this.f6691b;
            if (leafByteString == null) {
                return -1;
            }
            int i11 = this.f6693d;
            this.f6693d = i11 + 1;
            return leafByteString.byteAt(i11) & UByte.MAX_VALUE;
        }
    }
}
