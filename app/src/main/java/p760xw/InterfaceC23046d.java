package p760xw;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: xw.d */
/* loaded from: classes.dex */
public interface InterfaceC23046d {

    /* renamed from: xw.d$a */
    public static final class a implements InterfaceC23046d {

        /* renamed from: a */
        public final byte[] f68414a;

        public /* synthetic */ a(byte[] bArr) {
            this.f68414a = bArr;
        }

        /* renamed from: a */
        public static final /* synthetic */ a m72979a(byte[] bArr) {
            return new a(bArr);
        }

        /* renamed from: b */
        public static byte[] m72980b(byte[] bytes) {
            Intrinsics.checkNotNullParameter(bytes, "bytes");
            return bytes;
        }

        /* renamed from: c */
        public static boolean m72981c(byte[] bArr, Object obj) {
            return (obj instanceof a) && Intrinsics.areEqual(bArr, ((a) obj).m72984f());
        }

        /* renamed from: d */
        public static int m72982d(byte[] bArr) {
            return Arrays.hashCode(bArr);
        }

        /* renamed from: e */
        public static String m72983e(byte[] bArr) {
            return "Asset(bytes=" + Arrays.toString(bArr) + ")";
        }

        public boolean equals(Object obj) {
            return m72981c(this.f68414a, obj);
        }

        /* renamed from: f */
        public final /* synthetic */ byte[] m72984f() {
            return this.f68414a;
        }

        public int hashCode() {
            return m72982d(this.f68414a);
        }

        public String toString() {
            return m72983e(this.f68414a);
        }
    }

    /* renamed from: xw.d$b */
    /* loaded from: classes4.dex */
    public static final class b implements InterfaceC23046d {

        /* renamed from: a */
        public final String f68415a;

        public /* synthetic */ b(String str) {
            this.f68415a = str;
        }

        /* renamed from: a */
        public static final /* synthetic */ b m72985a(String str) {
            return new b(str);
        }

        /* renamed from: b */
        public static String m72986b(String data) {
            Intrinsics.checkNotNullParameter(data, "data");
            return data;
        }

        /* renamed from: c */
        public static boolean m72987c(String str, Object obj) {
            return (obj instanceof b) && Intrinsics.areEqual(str, ((b) obj).m72990f());
        }

        /* renamed from: d */
        public static int m72988d(String str) {
            return str.hashCode();
        }

        /* renamed from: e */
        public static String m72989e(String str) {
            return "Base64(data=" + str + ")";
        }

        public boolean equals(Object obj) {
            return m72987c(this.f68415a, obj);
        }

        /* renamed from: f */
        public final /* synthetic */ String m72990f() {
            return this.f68415a;
        }

        public int hashCode() {
            return m72988d(this.f68415a);
        }

        public String toString() {
            return m72989e(this.f68415a);
        }
    }

    /* renamed from: xw.d$d */
    public static final class d implements InterfaceC23046d {

        /* renamed from: a */
        public final String f68417a;

        public /* synthetic */ d(String str) {
            this.f68417a = str;
        }

        /* renamed from: a */
        public static final /* synthetic */ d m72997a(String str) {
            return new d(str);
        }

        /* renamed from: b */
        public static String m72998b(String url) {
            Intrinsics.checkNotNullParameter(url, "url");
            return url;
        }

        /* renamed from: c */
        public static boolean m72999c(String str, Object obj) {
            return (obj instanceof d) && Intrinsics.areEqual(str, ((d) obj).m73002f());
        }

        /* renamed from: d */
        public static int m73000d(String str) {
            return str.hashCode();
        }

        /* renamed from: e */
        public static String m73001e(String str) {
            return "Url(url=" + str + ")";
        }

        public boolean equals(Object obj) {
            return m72999c(this.f68417a, obj);
        }

        /* renamed from: f */
        public final /* synthetic */ String m73002f() {
            return this.f68417a;
        }

        public int hashCode() {
            return m73000d(this.f68417a);
        }

        public String toString() {
            return m73001e(this.f68417a);
        }
    }

    /* renamed from: xw.d$c */
    /* loaded from: classes4.dex */
    public static final class c implements InterfaceC23046d {

        /* renamed from: a */
        public final int f68416a;

        public /* synthetic */ c(int i11) {
            this.f68416a = i11;
        }

        /* renamed from: a */
        public static final /* synthetic */ c m72991a(int i11) {
            return new c(i11);
        }

        /* renamed from: c */
        public static boolean m72993c(int i11, Object obj) {
            return (obj instanceof c) && i11 == ((c) obj).m72996f();
        }

        /* renamed from: e */
        public static String m72995e(int i11) {
            return "Resource(id=" + i11 + ")";
        }

        public boolean equals(Object obj) {
            return m72993c(this.f68416a, obj);
        }

        /* renamed from: f */
        public final /* synthetic */ int m72996f() {
            return this.f68416a;
        }

        public int hashCode() {
            return m72994d(this.f68416a);
        }

        public String toString() {
            return m72995e(this.f68416a);
        }

        /* renamed from: b */
        public static int m72992b(int i11) {
            return i11;
        }

        /* renamed from: d */
        public static int m72994d(int i11) {
            return i11;
        }
    }
}
