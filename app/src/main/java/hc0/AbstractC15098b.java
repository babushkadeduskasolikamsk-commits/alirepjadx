package hc0;

import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.lang.reflect.Field;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.net.SocketAddress;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import kotlin.ExceptionsKt;
import kotlin.KotlinVersion;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.LongCompanionObject;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.p369io.CloseableKt;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import mc0.C19090a;
import nc0.InterfaceC19427a;
import okhttp3.AbstractC19689b0;
import okhttp3.AbstractC19727q;
import okhttp3.AbstractC19771z;
import okhttp3.C19687a0;
import okhttp3.C19729s;
import okhttp3.C19730t;
import okhttp3.C19769x;
import okhttp3.InterfaceC19693e;
import okio.ByteString;
import okio.C19774a0;
import okio.C19781e;
import okio.InterfaceC19783f;
import okio.InterfaceC19785g;
import okio.InterfaceC19790i0;
import okio.InterfaceC19802k0;
import p315j$.util.DesugarTimeZone;

/* renamed from: hc0.b */
/* loaded from: classes3.dex */
public abstract class AbstractC15098b {

    /* renamed from: a */
    public static final byte[] f44675a;

    /* renamed from: b */
    public static final C19729s f44676b = C19729s.f58158b.m63288h(new String[0]);

    /* renamed from: c */
    public static final AbstractC19689b0 f44677c;

    /* renamed from: d */
    public static final AbstractC19771z f44678d;

    /* renamed from: e */
    public static final C19774a0 f44679e;

    /* renamed from: f */
    public static final TimeZone f44680f;

    /* renamed from: g */
    public static final Regex f44681g;

    /* renamed from: h */
    public static final boolean f44682h;

    /* renamed from: i */
    public static final String f44683i;

    /* renamed from: hc0.b$a */
    public static final class a implements AbstractC19727q.c {

        /* renamed from: a */
        public final /* synthetic */ AbstractC19727q f44684a;

        public a(AbstractC19727q abstractC19727q) {
            this.f44684a = abstractC19727q;
        }

        @Override // okhttp3.AbstractC19727q.c
        /* renamed from: a */
        public final AbstractC19727q mo52779a(InterfaceC19693e it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return this.f44684a;
        }
    }

    /* renamed from: hc0.b$b */
    public static final class b implements ThreadFactory {

        /* renamed from: a */
        public final /* synthetic */ String f44685a;

        /* renamed from: b */
        public final /* synthetic */ boolean f44686b;

        public b(String str, boolean z11) {
            this.f44685a = str;
            this.f44686b = z11;
        }

        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable, this.f44685a);
            thread.setDaemon(this.f44686b);
            return thread;
        }
    }

    static {
        byte[] bArr = new byte[0];
        f44675a = bArr;
        f44677c = AbstractC19689b0.b.m62896e(AbstractC19689b0.f57722b, bArr, null, 1, null);
        f44678d = AbstractC19771z.a.m63682k(AbstractC19771z.Companion, bArr, null, 0, 0, 7, null);
        C19774a0.a aVar = C19774a0.f58408c;
        ByteString.Companion c19772a = ByteString.INSTANCE;
        f44679e = aVar.m63717d(c19772a.m63696b("efbbbf"), c19772a.m63696b("feff"), c19772a.m63696b("fffe"), c19772a.m63696b("0000ffff"), c19772a.m63696b("ffff0000"));
        TimeZone timeZone = DesugarTimeZone.getTimeZone("GMT");
        Intrinsics.checkNotNull(timeZone);
        f44680f = timeZone;
        f44681g = new Regex("([0-9a-fA-F]*:[0-9a-fA-F:.]*)|([\\d.]+)");
        f44682h = false;
        String name = C19769x.class.getName();
        Intrinsics.checkNotNullExpressionValue(name, "OkHttpClient::class.java.name");
        f44683i = StringsKt.removeSuffix(StringsKt.removePrefix(name, (CharSequence) "okhttp3."), (CharSequence) "Client");
    }

    /* renamed from: A */
    public static final int m52729A(String indexOfNonWhitespace, int i11) {
        Intrinsics.checkNotNullParameter(indexOfNonWhitespace, "$this$indexOfNonWhitespace");
        int length = indexOfNonWhitespace.length();
        while (i11 < length) {
            char cCharAt = indexOfNonWhitespace.charAt(i11);
            if (cCharAt != ' ' && cCharAt != '\t') {
                return i11;
            }
            i11++;
        }
        return indexOfNonWhitespace.length();
    }

    /* renamed from: B */
    public static final String[] m52730B(String[] intersect, String[] other, Comparator comparator) {
        Intrinsics.checkNotNullParameter(intersect, "$this$intersect");
        Intrinsics.checkNotNullParameter(other, "other");
        Intrinsics.checkNotNullParameter(comparator, "comparator");
        ArrayList arrayList = new ArrayList();
        for (String str : intersect) {
            int length = other.length;
            int i11 = 0;
            while (true) {
                if (i11 >= length) {
                    break;
                }
                if (comparator.compare(str, other[i11]) == 0) {
                    arrayList.add(str);
                    break;
                }
                i11++;
            }
        }
        Object[] array = arrayList.toArray(new String[0]);
        if (array != null) {
            return (String[]) array;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
    }

    /* renamed from: C */
    public static final boolean m52731C(InterfaceC19427a isCivilized, File file) {
        Intrinsics.checkNotNullParameter(isCivilized, "$this$isCivilized");
        Intrinsics.checkNotNullParameter(file, "file");
        InterfaceC19790i0 interfaceC19790i0Mo62321f = isCivilized.mo62321f(file);
        try {
            try {
                isCivilized.mo62323h(file);
                CloseableKt.closeFinally(interfaceC19790i0Mo62321f, null);
                return true;
            } finally {
            }
        } catch (IOException unused) {
            Unit unit = Unit.INSTANCE;
            CloseableKt.closeFinally(interfaceC19790i0Mo62321f, null);
            isCivilized.mo62323h(file);
            return false;
        }
    }

    /* renamed from: D */
    public static final boolean m52732D(Socket isHealthy, InterfaceC19785g source) throws SocketException {
        Intrinsics.checkNotNullParameter(isHealthy, "$this$isHealthy");
        Intrinsics.checkNotNullParameter(source, "source");
        try {
            int soTimeout = isHealthy.getSoTimeout();
            try {
                isHealthy.setSoTimeout(1);
                return !source.mo63811c1();
            } finally {
                isHealthy.setSoTimeout(soTimeout);
            }
        } catch (SocketTimeoutException unused) {
            return true;
        } catch (IOException unused2) {
            return false;
        }
    }

    /* renamed from: E */
    public static final int m52733E(char c11) {
        if ('0' <= c11 && '9' >= c11) {
            return c11 - '0';
        }
        if ('a' <= c11 && 'f' >= c11) {
            return c11 - 'W';
        }
        if ('A' <= c11 && 'F' >= c11) {
            return c11 - '7';
        }
        return -1;
    }

    /* renamed from: F */
    public static final String m52734F(Socket peerName) {
        Intrinsics.checkNotNullParameter(peerName, "$this$peerName");
        SocketAddress remoteSocketAddress = peerName.getRemoteSocketAddress();
        if (!(remoteSocketAddress instanceof InetSocketAddress)) {
            return remoteSocketAddress.toString();
        }
        String hostName = ((InetSocketAddress) remoteSocketAddress).getHostName();
        Intrinsics.checkNotNullExpressionValue(hostName, "address.hostName");
        return hostName;
    }

    /* renamed from: G */
    public static final Charset m52735G(InterfaceC19785g readBomAsCharset, Charset charset) {
        Intrinsics.checkNotNullParameter(readBomAsCharset, "$this$readBomAsCharset");
        Intrinsics.checkNotNullParameter(charset, "default");
        int iMo63813d2 = readBomAsCharset.mo63813d2(f44679e);
        if (iMo63813d2 == -1) {
            return charset;
        }
        if (iMo63813d2 == 0) {
            Charset UTF_8 = StandardCharsets.UTF_8;
            Intrinsics.checkNotNullExpressionValue(UTF_8, "UTF_8");
            return UTF_8;
        }
        if (iMo63813d2 == 1) {
            Charset UTF_16BE = StandardCharsets.UTF_16BE;
            Intrinsics.checkNotNullExpressionValue(UTF_16BE, "UTF_16BE");
            return UTF_16BE;
        }
        if (iMo63813d2 == 2) {
            Charset UTF_16LE = StandardCharsets.UTF_16LE;
            Intrinsics.checkNotNullExpressionValue(UTF_16LE, "UTF_16LE");
            return UTF_16LE;
        }
        if (iMo63813d2 == 3) {
            return Charsets.INSTANCE.UTF32_BE();
        }
        if (iMo63813d2 == 4) {
            return Charsets.INSTANCE.UTF32_LE();
        }
        throw new AssertionError();
    }

    /* renamed from: H */
    public static final Object m52736H(Object instance, Class fieldType, String fieldName) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        Object objCast;
        Object objM52736H;
        Intrinsics.checkNotNullParameter(instance, "instance");
        Intrinsics.checkNotNullParameter(fieldType, "fieldType");
        Intrinsics.checkNotNullParameter(fieldName, "fieldName");
        Class<?> superclass = instance.getClass();
        while (true) {
            objCast = null;
            if (Intrinsics.areEqual(superclass, Object.class)) {
                if (Intrinsics.areEqual(fieldName, "delegate") || (objM52736H = m52736H(instance, Object.class, "delegate")) == null) {
                    return null;
                }
                return m52736H(objM52736H, fieldType, fieldName);
            }
            try {
                Field field = superclass.getDeclaredField(fieldName);
                Intrinsics.checkNotNullExpressionValue(field, "field");
                field.setAccessible(true);
                Object obj = field.get(instance);
                if (!fieldType.isInstance(obj)) {
                    break;
                }
                objCast = fieldType.cast(obj);
                break;
            } catch (NoSuchFieldException unused) {
                superclass = superclass.getSuperclass();
                Intrinsics.checkNotNullExpressionValue(superclass, "c.superclass");
            }
        }
        return objCast;
    }

    /* renamed from: I */
    public static final int m52737I(InterfaceC19785g readMedium) {
        Intrinsics.checkNotNullParameter(readMedium, "$this$readMedium");
        return m52754b(readMedium.readByte(), KotlinVersion.MAX_COMPONENT_VALUE) | (m52754b(readMedium.readByte(), KotlinVersion.MAX_COMPONENT_VALUE) << 16) | (m52754b(readMedium.readByte(), KotlinVersion.MAX_COMPONENT_VALUE) << 8);
    }

    /* renamed from: J */
    public static final int m52738J(C19781e skipAll, byte b11) {
        Intrinsics.checkNotNullParameter(skipAll, "$this$skipAll");
        int i11 = 0;
        while (!skipAll.mo63811c1() && skipAll.m63825n(0L) == b11) {
            i11++;
            skipAll.readByte();
        }
        return i11;
    }

    /* renamed from: K */
    public static final boolean m52739K(InterfaceC19802k0 skipAll, int i11, TimeUnit timeUnit) {
        Intrinsics.checkNotNullParameter(skipAll, "$this$skipAll");
        Intrinsics.checkNotNullParameter(timeUnit, "timeUnit");
        long jNanoTime = System.nanoTime();
        long jMo63977c = skipAll.mo60810o().mo63979e() ? skipAll.mo60810o().mo63977c() - jNanoTime : Long.MAX_VALUE;
        skipAll.mo60810o().mo63978d(Math.min(jMo63977c, timeUnit.toNanos(i11)) + jNanoTime);
        try {
            C19781e c19781e = new C19781e();
            while (skipAll.mo16137Q1(c19781e, 8192L) != -1) {
                c19781e.m63806a();
            }
            if (jMo63977c == LongCompanionObject.MAX_VALUE) {
                skipAll.mo60810o().mo63975a();
                return true;
            }
            skipAll.mo60810o().mo63978d(jNanoTime + jMo63977c);
            return true;
        } catch (InterruptedIOException unused) {
            if (jMo63977c == LongCompanionObject.MAX_VALUE) {
                skipAll.mo60810o().mo63975a();
                return false;
            }
            skipAll.mo60810o().mo63978d(jNanoTime + jMo63977c);
            return false;
        } catch (Throwable th2) {
            if (jMo63977c == LongCompanionObject.MAX_VALUE) {
                skipAll.mo60810o().mo63975a();
            } else {
                skipAll.mo60810o().mo63978d(jNanoTime + jMo63977c);
            }
            throw th2;
        }
    }

    /* renamed from: L */
    public static final ThreadFactory m52740L(String name, boolean z11) {
        Intrinsics.checkNotNullParameter(name, "name");
        return new b(name, z11);
    }

    /* renamed from: M */
    public static final List m52741M(C19729s toHeaderList) {
        Intrinsics.checkNotNullParameter(toHeaderList, "$this$toHeaderList");
        IntRange intRangeUntil = RangesKt.until(0, toHeaderList.size());
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRangeUntil, 10));
        Iterator<Integer> it = intRangeUntil.iterator();
        while (it.hasNext()) {
            int iNextInt = ((IntIterator) it).nextInt();
            arrayList.add(new C19090a(toHeaderList.m63264f(iNextInt), toHeaderList.m63268p(iNextInt)));
        }
        return arrayList;
    }

    /* renamed from: N */
    public static final C19729s m52742N(List toHeaders) {
        Intrinsics.checkNotNullParameter(toHeaders, "$this$toHeaders");
        C19729s.a aVar = new C19729s.a();
        Iterator it = toHeaders.iterator();
        while (it.hasNext()) {
            C19090a c19090a = (C19090a) it.next();
            aVar.m63274e(c19090a.m61215a().utf8(), c19090a.m61216b().utf8());
        }
        return aVar.m63276g();
    }

    /* renamed from: O */
    public static final String m52743O(C19730t toHostHeader, boolean z11) {
        String strM63298i;
        Intrinsics.checkNotNullParameter(toHostHeader, "$this$toHostHeader");
        if (StringsKt.contains$default((CharSequence) toHostHeader.m63298i(), (CharSequence) StringUtils.PROCESS_POSTFIX_DELIMITER, false, 2, (Object) null)) {
            strM63298i = '[' + toHostHeader.m63298i() + ']';
        } else {
            strM63298i = toHostHeader.m63298i();
        }
        if (!z11 && toHostHeader.m63303o() == C19730t.f58162l.m63353c(toHostHeader.m63310v())) {
            return strM63298i;
        }
        return strM63298i + ':' + toHostHeader.m63303o();
    }

    /* renamed from: P */
    public static /* synthetic */ String m52744P(C19730t c19730t, boolean z11, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z11 = false;
        }
        return m52743O(c19730t, z11);
    }

    /* renamed from: Q */
    public static final List m52745Q(List toImmutableList) {
        Intrinsics.checkNotNullParameter(toImmutableList, "$this$toImmutableList");
        List listUnmodifiableList = Collections.unmodifiableList(CollectionsKt.toMutableList((Collection) toImmutableList));
        Intrinsics.checkNotNullExpressionValue(listUnmodifiableList, "Collections.unmodifiableList(toMutableList())");
        return listUnmodifiableList;
    }

    /* renamed from: R */
    public static final Map m52746R(Map toImmutableMap) {
        Intrinsics.checkNotNullParameter(toImmutableMap, "$this$toImmutableMap");
        if (toImmutableMap.isEmpty()) {
            return MapsKt.emptyMap();
        }
        Map mapUnmodifiableMap = Collections.unmodifiableMap(new LinkedHashMap(toImmutableMap));
        Intrinsics.checkNotNullExpressionValue(mapUnmodifiableMap, "Collections.unmodifiableMap(LinkedHashMap(this))");
        return mapUnmodifiableMap;
    }

    /* renamed from: S */
    public static final long m52747S(String toLongOrDefault, long j11) {
        Intrinsics.checkNotNullParameter(toLongOrDefault, "$this$toLongOrDefault");
        try {
            return Long.parseLong(toLongOrDefault);
        } catch (NumberFormatException unused) {
            return j11;
        }
    }

    /* renamed from: T */
    public static final int m52748T(String str, int i11) throws NumberFormatException {
        if (str == null) {
            return i11;
        }
        try {
            long j11 = Long.parseLong(str);
            if (j11 > Integer.MAX_VALUE) {
                return Integer.MAX_VALUE;
            }
            if (j11 < 0) {
                return 0;
            }
            return (int) j11;
        } catch (NumberFormatException unused) {
            return i11;
        }
    }

    /* renamed from: U */
    public static final String m52749U(String trimSubstring, int i11, int i12) {
        Intrinsics.checkNotNullParameter(trimSubstring, "$this$trimSubstring");
        int iM52775w = m52775w(trimSubstring, i11, i12);
        String strSubstring = trimSubstring.substring(iM52775w, m52777y(trimSubstring, iM52775w, i12));
        Intrinsics.checkNotNullExpressionValue(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        return strSubstring;
    }

    /* renamed from: V */
    public static /* synthetic */ String m52750V(String str, int i11, int i12, int i13, Object obj) {
        if ((i13 & 1) != 0) {
            i11 = 0;
        }
        if ((i13 & 2) != 0) {
            i12 = str.length();
        }
        return m52749U(str, i11, i12);
    }

    /* renamed from: W */
    public static final Throwable m52751W(Exception withSuppressed, List suppressed) {
        Intrinsics.checkNotNullParameter(withSuppressed, "$this$withSuppressed");
        Intrinsics.checkNotNullParameter(suppressed, "suppressed");
        if (suppressed.size() > 1) {
            System.out.println(suppressed);
        }
        Iterator it = suppressed.iterator();
        while (it.hasNext()) {
            ExceptionsKt.addSuppressed(withSuppressed, (Exception) it.next());
        }
        return withSuppressed;
    }

    /* renamed from: X */
    public static final void m52752X(InterfaceC19783f writeMedium, int i11) {
        Intrinsics.checkNotNullParameter(writeMedium, "$this$writeMedium");
        writeMedium.writeByte((i11 >>> 16) & KotlinVersion.MAX_COMPONENT_VALUE);
        writeMedium.writeByte((i11 >>> 8) & KotlinVersion.MAX_COMPONENT_VALUE);
        writeMedium.writeByte(i11 & KotlinVersion.MAX_COMPONENT_VALUE);
    }

    /* renamed from: a */
    public static final void m52753a(List addIfAbsent, Object obj) {
        Intrinsics.checkNotNullParameter(addIfAbsent, "$this$addIfAbsent");
        if (addIfAbsent.contains(obj)) {
            return;
        }
        addIfAbsent.add(obj);
    }

    /* renamed from: b */
    public static final int m52754b(byte b11, int i11) {
        return b11 & i11;
    }

    /* renamed from: c */
    public static final int m52755c(short s11, int i11) {
        return s11 & i11;
    }

    /* renamed from: d */
    public static final long m52756d(int i11, long j11) {
        return j11 & i11;
    }

    /* renamed from: e */
    public static final AbstractC19727q.c m52757e(AbstractC19727q asFactory) {
        Intrinsics.checkNotNullParameter(asFactory, "$this$asFactory");
        return new a(asFactory);
    }

    /* renamed from: f */
    public static final boolean m52758f(String canParseAsIpAddress) {
        Intrinsics.checkNotNullParameter(canParseAsIpAddress, "$this$canParseAsIpAddress");
        return f44681g.matches(canParseAsIpAddress);
    }

    /* renamed from: g */
    public static final boolean m52759g(C19730t canReuseConnectionFor, C19730t other) {
        Intrinsics.checkNotNullParameter(canReuseConnectionFor, "$this$canReuseConnectionFor");
        Intrinsics.checkNotNullParameter(other, "other");
        return Intrinsics.areEqual(canReuseConnectionFor.m63298i(), other.m63298i()) && canReuseConnectionFor.m63303o() == other.m63303o() && Intrinsics.areEqual(canReuseConnectionFor.m63310v(), other.m63310v());
    }

    /* renamed from: h */
    public static final int m52760h(String name, long j11, TimeUnit timeUnit) {
        Intrinsics.checkNotNullParameter(name, "name");
        if (!(j11 >= 0)) {
            throw new IllegalStateException((name + " < 0").toString());
        }
        if (!(timeUnit != null)) {
            throw new IllegalStateException("unit == null");
        }
        long millis = timeUnit.toMillis(j11);
        if (!(millis <= ((long) Integer.MAX_VALUE))) {
            throw new IllegalArgumentException((name + " too large.").toString());
        }
        if (millis != 0 || j11 <= 0) {
            return (int) millis;
        }
        throw new IllegalArgumentException((name + " too small.").toString());
    }

    /* renamed from: i */
    public static final void m52761i(long j11, long j12, long j13) {
        if ((j12 | j13) < 0 || j12 > j11 || j11 - j12 < j13) {
            throw new ArrayIndexOutOfBoundsException();
        }
    }

    /* renamed from: j */
    public static final void m52762j(Closeable closeQuietly) throws IOException {
        Intrinsics.checkNotNullParameter(closeQuietly, "$this$closeQuietly");
        try {
            closeQuietly.close();
        } catch (RuntimeException e11) {
            throw e11;
        } catch (Exception unused) {
        }
    }

    /* renamed from: k */
    public static final void m52763k(Socket closeQuietly) throws IOException {
        Intrinsics.checkNotNullParameter(closeQuietly, "$this$closeQuietly");
        try {
            closeQuietly.close();
        } catch (AssertionError e11) {
            throw e11;
        } catch (RuntimeException e12) {
            if (!Intrinsics.areEqual(e12.getMessage(), "bio == null")) {
                throw e12;
            }
        } catch (Exception unused) {
        }
    }

    /* renamed from: l */
    public static final String[] m52764l(String[] concat, String value) {
        Intrinsics.checkNotNullParameter(concat, "$this$concat");
        Intrinsics.checkNotNullParameter(value, "value");
        Object[] objArrCopyOf = Arrays.copyOf(concat, concat.length + 1);
        Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "java.util.Arrays.copyOf(this, newSize)");
        String[] strArr = (String[]) objArrCopyOf;
        strArr[ArraysKt.getLastIndex(strArr)] = value;
        return strArr;
    }

    /* renamed from: m */
    public static final int m52765m(String delimiterOffset, char c11, int i11, int i12) {
        Intrinsics.checkNotNullParameter(delimiterOffset, "$this$delimiterOffset");
        while (i11 < i12) {
            if (delimiterOffset.charAt(i11) == c11) {
                return i11;
            }
            i11++;
        }
        return i12;
    }

    /* renamed from: n */
    public static final int m52766n(String delimiterOffset, String delimiters, int i11, int i12) {
        Intrinsics.checkNotNullParameter(delimiterOffset, "$this$delimiterOffset");
        Intrinsics.checkNotNullParameter(delimiters, "delimiters");
        while (i11 < i12) {
            if (StringsKt.contains$default((CharSequence) delimiters, delimiterOffset.charAt(i11), false, 2, (Object) null)) {
                return i11;
            }
            i11++;
        }
        return i12;
    }

    /* renamed from: o */
    public static /* synthetic */ int m52767o(String str, char c11, int i11, int i12, int i13, Object obj) {
        if ((i13 & 2) != 0) {
            i11 = 0;
        }
        if ((i13 & 4) != 0) {
            i12 = str.length();
        }
        return m52765m(str, c11, i11, i12);
    }

    /* renamed from: p */
    public static final boolean m52768p(InterfaceC19802k0 discard, int i11, TimeUnit timeUnit) {
        Intrinsics.checkNotNullParameter(discard, "$this$discard");
        Intrinsics.checkNotNullParameter(timeUnit, "timeUnit");
        try {
            return m52739K(discard, i11, timeUnit);
        } catch (IOException unused) {
            return false;
        }
    }

    /* renamed from: q */
    public static final String m52769q(String format, Object... args) {
        Intrinsics.checkNotNullParameter(format, "format");
        Intrinsics.checkNotNullParameter(args, "args");
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        Locale locale = Locale.US;
        Object[] objArrCopyOf = Arrays.copyOf(args, args.length);
        String str = String.format(locale, format, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
        Intrinsics.checkNotNullExpressionValue(str, "java.lang.String.format(locale, format, *args)");
        return str;
    }

    /* renamed from: r */
    public static final boolean m52770r(String[] hasIntersection, String[] strArr, Comparator comparator) {
        Intrinsics.checkNotNullParameter(hasIntersection, "$this$hasIntersection");
        Intrinsics.checkNotNullParameter(comparator, "comparator");
        if (hasIntersection.length != 0 && strArr != null && strArr.length != 0) {
            for (String str : hasIntersection) {
                for (String str2 : strArr) {
                    if (comparator.compare(str, str2) == 0) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /* renamed from: s */
    public static final long m52771s(C19687a0 headersContentLength) {
        Intrinsics.checkNotNullParameter(headersContentLength, "$this$headersContentLength");
        String strM63262b = headersContentLength.m62868n().m63262b("Content-Length");
        if (strM63262b != null) {
            return m52747S(strM63262b, -1L);
        }
        return -1L;
    }

    /* renamed from: t */
    public static final List m52772t(Object... elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        Object[] objArr = (Object[]) elements.clone();
        List listUnmodifiableList = Collections.unmodifiableList(CollectionsKt.listOf(Arrays.copyOf(objArr, objArr.length)));
        Intrinsics.checkNotNullExpressionValue(listUnmodifiableList, "Collections.unmodifiable…istOf(*elements.clone()))");
        return listUnmodifiableList;
    }

    /* renamed from: u */
    public static final int m52773u(String[] indexOf, String value, Comparator comparator) {
        Intrinsics.checkNotNullParameter(indexOf, "$this$indexOf");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(comparator, "comparator");
        int length = indexOf.length;
        for (int i11 = 0; i11 < length; i11++) {
            if (comparator.compare(indexOf[i11], value) == 0) {
                return i11;
            }
        }
        return -1;
    }

    /* renamed from: v */
    public static final int m52774v(String indexOfControlOrNonAscii) {
        Intrinsics.checkNotNullParameter(indexOfControlOrNonAscii, "$this$indexOfControlOrNonAscii");
        int length = indexOfControlOrNonAscii.length();
        for (int i11 = 0; i11 < length; i11++) {
            char cCharAt = indexOfControlOrNonAscii.charAt(i11);
            if (Intrinsics.compare((int) cCharAt, 31) <= 0 || Intrinsics.compare((int) cCharAt, 127) >= 0) {
                return i11;
            }
        }
        return -1;
    }

    /* renamed from: w */
    public static final int m52775w(String indexOfFirstNonAsciiWhitespace, int i11, int i12) {
        Intrinsics.checkNotNullParameter(indexOfFirstNonAsciiWhitespace, "$this$indexOfFirstNonAsciiWhitespace");
        while (i11 < i12) {
            char cCharAt = indexOfFirstNonAsciiWhitespace.charAt(i11);
            if (cCharAt != '\t' && cCharAt != '\n' && cCharAt != '\f' && cCharAt != '\r' && cCharAt != ' ') {
                return i11;
            }
            i11++;
        }
        return i12;
    }

    /* renamed from: x */
    public static /* synthetic */ int m52776x(String str, int i11, int i12, int i13, Object obj) {
        if ((i13 & 1) != 0) {
            i11 = 0;
        }
        if ((i13 & 2) != 0) {
            i12 = str.length();
        }
        return m52775w(str, i11, i12);
    }

    /* renamed from: y */
    public static final int m52777y(String indexOfLastNonAsciiWhitespace, int i11, int i12) {
        Intrinsics.checkNotNullParameter(indexOfLastNonAsciiWhitespace, "$this$indexOfLastNonAsciiWhitespace");
        int i13 = i12 - 1;
        if (i13 >= i11) {
            while (true) {
                char cCharAt = indexOfLastNonAsciiWhitespace.charAt(i13);
                if (cCharAt != '\t' && cCharAt != '\n' && cCharAt != '\f' && cCharAt != '\r' && cCharAt != ' ') {
                    return i13 + 1;
                }
                if (i13 == i11) {
                    break;
                }
                i13--;
            }
        }
        return i11;
    }

    /* renamed from: z */
    public static /* synthetic */ int m52778z(String str, int i11, int i12, int i13, Object obj) {
        if ((i13 & 1) != 0) {
            i11 = 0;
        }
        if ((i13 & 2) != 0) {
            i12 = str.length();
        }
        return m52777y(str, i11, i12);
    }
}
