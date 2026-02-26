package okio;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.util.logging.Logger;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* renamed from: okio.y */
/* loaded from: classes3.dex */
public abstract /* synthetic */ class AbstractC19819y {

    /* renamed from: a */
    public static final Logger f58552a = Logger.getLogger("okio.Okio");

    /* renamed from: b */
    public static final InterfaceC19790i0 m64019b(File file) {
        Intrinsics.checkNotNullParameter(file, "<this>");
        return AbstractC19818x.m64012g(new FileOutputStream(file, true));
    }

    /* renamed from: c */
    public static final boolean m64020c(AssertionError assertionError) {
        Intrinsics.checkNotNullParameter(assertionError, "<this>");
        if (assertionError.getCause() != null) {
            String message = assertionError.getMessage();
            if (message != null ? StringsKt.contains$default((CharSequence) message, (CharSequence) "getsockname failed", false, 2, (Object) null) : false) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: d */
    public static final InterfaceC19790i0 m64021d(File file, boolean z11) {
        Intrinsics.checkNotNullParameter(file, "<this>");
        return AbstractC19818x.m64012g(new FileOutputStream(file, z11));
    }

    /* renamed from: e */
    public static final InterfaceC19790i0 m64022e(OutputStream outputStream) {
        Intrinsics.checkNotNullParameter(outputStream, "<this>");
        return new C19776b0(outputStream, new C19804l0());
    }

    /* renamed from: f */
    public static final InterfaceC19790i0 m64023f(Socket socket) throws IOException {
        Intrinsics.checkNotNullParameter(socket, "<this>");
        C19800j0 c19800j0 = new C19800j0(socket);
        OutputStream outputStream = socket.getOutputStream();
        Intrinsics.checkNotNullExpressionValue(outputStream, "getOutputStream()");
        return c19800j0.m63745z(new C19776b0(outputStream, c19800j0));
    }

    /* renamed from: g */
    public static /* synthetic */ InterfaceC19790i0 m64024g(File file, boolean z11, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z11 = false;
        }
        return AbstractC19818x.m64011f(file, z11);
    }

    /* renamed from: h */
    public static final InterfaceC19802k0 m64025h(File file) {
        Intrinsics.checkNotNullParameter(file, "<this>");
        return new C19813s(new FileInputStream(file), C19804l0.f58522e);
    }

    /* renamed from: i */
    public static final InterfaceC19802k0 m64026i(InputStream inputStream) {
        Intrinsics.checkNotNullParameter(inputStream, "<this>");
        return new C19813s(inputStream, new C19804l0());
    }

    /* renamed from: j */
    public static final InterfaceC19802k0 m64027j(Socket socket) throws IOException {
        Intrinsics.checkNotNullParameter(socket, "<this>");
        C19800j0 c19800j0 = new C19800j0(socket);
        InputStream inputStream = socket.getInputStream();
        Intrinsics.checkNotNullExpressionValue(inputStream, "getInputStream()");
        return c19800j0.m63740A(new C19813s(inputStream, c19800j0));
    }
}
