package okhttp3;

import hc0.AbstractC15098b;
import java.io.File;
import java.nio.charset.Charset;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.ReplaceWith;
import kotlin.jvm.JvmName;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.p369io.CloseableKt;
import kotlin.text.Charsets;
import okio.AbstractC19818x;
import okio.ByteString;
import okio.InterfaceC19783f;
import okio.InterfaceC19802k0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: okhttp3.z */
/* loaded from: classes3.dex */
public abstract class AbstractC19771z {
    public static final a Companion = new a(null);

    /* renamed from: okhttp3.z$a */
    public static final class a {

        /* renamed from: okhttp3.z$a$a, reason: collision with other inner class name */
        /* loaded from: classes6.dex */
        public static final class C23803a extends AbstractC19771z {

            /* renamed from: a */
            public final /* synthetic */ File f58398a;

            /* renamed from: b */
            public final /* synthetic */ C19767v f58399b;

            public C23803a(File file, C19767v c19767v) {
                this.f58398a = file;
                this.f58399b = c19767v;
            }

            @Override // okhttp3.AbstractC19771z
            public long contentLength() {
                return this.f58398a.length();
            }

            @Override // okhttp3.AbstractC19771z
            public C19767v contentType() {
                return this.f58399b;
            }

            @Override // okhttp3.AbstractC19771z
            public void writeTo(InterfaceC19783f sink) {
                Intrinsics.checkNotNullParameter(sink, "sink");
                InterfaceC19802k0 interfaceC19802k0M64015j = AbstractC19818x.m64015j(this.f58398a);
                try {
                    sink.mo63828o0(interfaceC19802k0M64015j);
                    CloseableKt.closeFinally(interfaceC19802k0M64015j, null);
                } finally {
                }
            }
        }

        /* renamed from: okhttp3.z$a$b */
        /* loaded from: classes6.dex */
        public static final class b extends AbstractC19771z {

            /* renamed from: a */
            public final /* synthetic */ ByteString f58400a;

            /* renamed from: b */
            public final /* synthetic */ C19767v f58401b;

            public b(ByteString byteString, C19767v c19767v) {
                this.f58400a = byteString;
                this.f58401b = c19767v;
            }

            @Override // okhttp3.AbstractC19771z
            public long contentLength() {
                return this.f58400a.size();
            }

            @Override // okhttp3.AbstractC19771z
            public C19767v contentType() {
                return this.f58401b;
            }

            @Override // okhttp3.AbstractC19771z
            public void writeTo(InterfaceC19783f sink) {
                Intrinsics.checkNotNullParameter(sink, "sink");
                sink.mo63792M1(this.f58400a);
            }
        }

        /* renamed from: okhttp3.z$a$c */
        public static final class c extends AbstractC19771z {

            /* renamed from: a */
            public final /* synthetic */ byte[] f58402a;

            /* renamed from: b */
            public final /* synthetic */ C19767v f58403b;

            /* renamed from: c */
            public final /* synthetic */ int f58404c;

            /* renamed from: d */
            public final /* synthetic */ int f58405d;

            public c(byte[] bArr, C19767v c19767v, int i11, int i12) {
                this.f58402a = bArr;
                this.f58403b = c19767v;
                this.f58404c = i11;
                this.f58405d = i12;
            }

            @Override // okhttp3.AbstractC19771z
            public long contentLength() {
                return this.f58404c;
            }

            @Override // okhttp3.AbstractC19771z
            public C19767v contentType() {
                return this.f58403b;
            }

            @Override // okhttp3.AbstractC19771z
            public void writeTo(InterfaceC19783f sink) {
                Intrinsics.checkNotNullParameter(sink, "sink");
                sink.write(this.f58402a, this.f58405d, this.f58404c);
            }
        }

        public a() {
        }

        /* renamed from: i */
        public static /* synthetic */ AbstractC19771z m63680i(a aVar, String str, C19767v c19767v, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                c19767v = null;
            }
            return aVar.m63684b(str, c19767v);
        }

        /* renamed from: j */
        public static /* synthetic */ AbstractC19771z m63681j(a aVar, C19767v c19767v, byte[] bArr, int i11, int i12, int i13, Object obj) {
            if ((i13 & 4) != 0) {
                i11 = 0;
            }
            if ((i13 & 8) != 0) {
                i12 = bArr.length;
            }
            return aVar.m63688f(c19767v, bArr, i11, i12);
        }

        /* renamed from: k */
        public static /* synthetic */ AbstractC19771z m63682k(a aVar, byte[] bArr, C19767v c19767v, int i11, int i12, int i13, Object obj) {
            if ((i13 & 1) != 0) {
                c19767v = null;
            }
            if ((i13 & 2) != 0) {
                i11 = 0;
            }
            if ((i13 & 4) != 0) {
                i12 = bArr.length;
            }
            return aVar.m63690h(bArr, c19767v, i11, i12);
        }

        /* renamed from: a */
        public final AbstractC19771z m63683a(File asRequestBody, C19767v c19767v) {
            Intrinsics.checkNotNullParameter(asRequestBody, "$this$asRequestBody");
            return new C23803a(asRequestBody, c19767v);
        }

        /* renamed from: b */
        public final AbstractC19771z m63684b(String toRequestBody, C19767v c19767v) {
            Intrinsics.checkNotNullParameter(toRequestBody, "$this$toRequestBody");
            Charset charset = Charsets.UTF_8;
            if (c19767v != null) {
                Charset charsetM63546d = C19767v.m63546d(c19767v, null, 1, null);
                if (charsetM63546d == null) {
                    c19767v = C19767v.f58299g.m63553b(c19767v + "; charset=utf-8");
                } else {
                    charset = charsetM63546d;
                }
            }
            byte[] bytes = toRequestBody.getBytes(charset);
            Intrinsics.checkNotNullExpressionValue(bytes, "(this as java.lang.String).getBytes(charset)");
            return m63690h(bytes, c19767v, 0, bytes.length);
        }

        /* renamed from: c */
        public final AbstractC19771z m63685c(C19767v c19767v, File file) {
            Intrinsics.checkNotNullParameter(file, "file");
            return m63683a(file, c19767v);
        }

        /* renamed from: d */
        public final AbstractC19771z m63686d(C19767v c19767v, String content) {
            Intrinsics.checkNotNullParameter(content, "content");
            return m63684b(content, c19767v);
        }

        /* renamed from: e */
        public final AbstractC19771z m63687e(C19767v c19767v, ByteString content) {
            Intrinsics.checkNotNullParameter(content, "content");
            return m63689g(content, c19767v);
        }

        /* renamed from: f */
        public final AbstractC19771z m63688f(C19767v c19767v, byte[] content, int i11, int i12) {
            Intrinsics.checkNotNullParameter(content, "content");
            return m63690h(content, c19767v, i11, i12);
        }

        /* renamed from: g */
        public final AbstractC19771z m63689g(ByteString toRequestBody, C19767v c19767v) {
            Intrinsics.checkNotNullParameter(toRequestBody, "$this$toRequestBody");
            return new b(toRequestBody, c19767v);
        }

        /* renamed from: h */
        public final AbstractC19771z m63690h(byte[] toRequestBody, C19767v c19767v, int i11, int i12) {
            Intrinsics.checkNotNullParameter(toRequestBody, "$this$toRequestBody");
            AbstractC15098b.m52761i(toRequestBody.length, i11, i12);
            return new c(toRequestBody, c19767v, i12, i11);
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @JvmStatic
    @JvmName(name = "create")
    @NotNull
    public static final AbstractC19771z create(@NotNull File file, @Nullable C19767v c19767v) {
        return Companion.m63683a(file, c19767v);
    }

    public abstract long contentLength();

    public abstract C19767v contentType();

    public boolean isDuplex() {
        return false;
    }

    public boolean isOneShot() {
        return false;
    }

    public abstract void writeTo(InterfaceC19783f interfaceC19783f);

    @JvmStatic
    @JvmName(name = "create")
    @NotNull
    public static final AbstractC19771z create(@NotNull String str, @Nullable C19767v c19767v) {
        return Companion.m63684b(str, c19767v);
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "Moved to extension function. Put the 'file' argument first to fix Java", replaceWith = @ReplaceWith(expression = "file.asRequestBody(contentType)", imports = {"okhttp3.RequestBody.Companion.asRequestBody"}))
    @JvmStatic
    @NotNull
    public static final AbstractC19771z create(@Nullable C19767v c19767v, @NotNull File file) {
        return Companion.m63685c(c19767v, file);
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "Moved to extension function. Put the 'content' argument first to fix Java", replaceWith = @ReplaceWith(expression = "content.toRequestBody(contentType)", imports = {"okhttp3.RequestBody.Companion.toRequestBody"}))
    @JvmStatic
    @NotNull
    public static final AbstractC19771z create(@Nullable C19767v c19767v, @NotNull String str) {
        return Companion.m63686d(c19767v, str);
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "Moved to extension function. Put the 'content' argument first to fix Java", replaceWith = @ReplaceWith(expression = "content.toRequestBody(contentType)", imports = {"okhttp3.RequestBody.Companion.toRequestBody"}))
    @JvmStatic
    @NotNull
    public static final AbstractC19771z create(@Nullable C19767v c19767v, @NotNull ByteString byteString) {
        return Companion.m63687e(c19767v, byteString);
    }

    @JvmStatic
    @NotNull
    @Deprecated(level = DeprecationLevel.WARNING, message = "Moved to extension function. Put the 'content' argument first to fix Java", replaceWith = @ReplaceWith(expression = "content.toRequestBody(contentType, offset, byteCount)", imports = {"okhttp3.RequestBody.Companion.toRequestBody"}))
    @JvmOverloads
    public static final AbstractC19771z create(@Nullable C19767v c19767v, @NotNull byte[] bArr) {
        return a.m63681j(Companion, c19767v, bArr, 0, 0, 12, null);
    }

    @JvmStatic
    @NotNull
    @Deprecated(level = DeprecationLevel.WARNING, message = "Moved to extension function. Put the 'content' argument first to fix Java", replaceWith = @ReplaceWith(expression = "content.toRequestBody(contentType, offset, byteCount)", imports = {"okhttp3.RequestBody.Companion.toRequestBody"}))
    @JvmOverloads
    public static final AbstractC19771z create(@Nullable C19767v c19767v, @NotNull byte[] bArr, int i11) {
        return a.m63681j(Companion, c19767v, bArr, i11, 0, 8, null);
    }

    @JvmStatic
    @NotNull
    @Deprecated(level = DeprecationLevel.WARNING, message = "Moved to extension function. Put the 'content' argument first to fix Java", replaceWith = @ReplaceWith(expression = "content.toRequestBody(contentType, offset, byteCount)", imports = {"okhttp3.RequestBody.Companion.toRequestBody"}))
    @JvmOverloads
    public static final AbstractC19771z create(@Nullable C19767v c19767v, @NotNull byte[] bArr, int i11, int i12) {
        return Companion.m63688f(c19767v, bArr, i11, i12);
    }

    @JvmStatic
    @JvmName(name = "create")
    @NotNull
    public static final AbstractC19771z create(@NotNull ByteString byteString, @Nullable C19767v c19767v) {
        return Companion.m63689g(byteString, c19767v);
    }

    @JvmStatic
    @JvmName(name = "create")
    @NotNull
    @JvmOverloads
    public static final AbstractC19771z create(@NotNull byte[] bArr) {
        return a.m63682k(Companion, bArr, null, 0, 0, 7, null);
    }

    @JvmStatic
    @JvmName(name = "create")
    @NotNull
    @JvmOverloads
    public static final AbstractC19771z create(@NotNull byte[] bArr, @Nullable C19767v c19767v) {
        return a.m63682k(Companion, bArr, c19767v, 0, 0, 6, null);
    }

    @JvmStatic
    @JvmName(name = "create")
    @NotNull
    @JvmOverloads
    public static final AbstractC19771z create(@NotNull byte[] bArr, @Nullable C19767v c19767v, int i11) {
        return a.m63682k(Companion, bArr, c19767v, i11, 0, 4, null);
    }

    @JvmStatic
    @JvmName(name = "create")
    @NotNull
    @JvmOverloads
    public static final AbstractC19771z create(@NotNull byte[] bArr, @Nullable C19767v c19767v, int i11, int i12) {
        return Companion.m63690h(bArr, c19767v, i11, i12);
    }
}
