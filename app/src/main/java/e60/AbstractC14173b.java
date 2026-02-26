package e60;

import java.io.InputStream;
import java.nio.charset.Charset;
import kotlin.jvm.internal.Intrinsics;
import kotlin.p369io.CloseableKt;
import kotlin.text.Charsets;
import okio.AbstractC19818x;
import okio.InterfaceC19785g;

/* renamed from: e60.b */
/* loaded from: classes5.dex */
public abstract class AbstractC14173b {
    /* renamed from: a */
    public static final String m50127a(InputStream inputStream, Charset charset) {
        Intrinsics.checkNotNullParameter(inputStream, "<this>");
        Intrinsics.checkNotNullParameter(charset, "charset");
        try {
            InterfaceC19785g interfaceC19785gM64009d = AbstractC19818x.m64009d(AbstractC19818x.m64016k(inputStream));
            try {
                String strMo63835t1 = interfaceC19785gM64009d.mo63835t1(charset);
                CloseableKt.closeFinally(interfaceC19785gM64009d, null);
                CloseableKt.closeFinally(inputStream, null);
                return strMo63835t1;
            } finally {
            }
        } finally {
        }
    }

    /* renamed from: b */
    public static /* synthetic */ String m50128b(InputStream inputStream, Charset charset, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            charset = Charsets.UTF_8;
        }
        return m50127a(inputStream, charset);
    }
}
