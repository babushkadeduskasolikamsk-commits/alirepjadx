package th0;

import java.io.IOException;
import java.io.OutputStream;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: th0.f */
/* loaded from: classes6.dex */
public final class C21867f {

    /* renamed from: a */
    public final InterfaceC21869h f64950a;

    /* renamed from: b */
    public final String f64951b;

    public C21867f(String name, String str, String str2, InterfaceC21869h body) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(body, "body");
        this.f64950a = body;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Content-Disposition: form-data; name=");
        AbstractC21866e.m69885f(sb2, name);
        if (str != null) {
            sb2.append("; filename=");
            AbstractC21866e.m69885f(sb2, str);
        }
        sb2.append("\r\n");
        if (str2 != null) {
            sb2.append("Content-Type: ");
            sb2.append(str2);
            sb2.append("\r\n");
        }
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "StringBuilder().apply(builderAction).toString()");
        this.f64951b = string;
    }

    /* renamed from: a */
    public final InterfaceC21869h m69888a() {
        return this.f64950a;
    }

    /* renamed from: b */
    public final long m69889b() {
        if (this.f64950a.getContentLength() < 0) {
            return -1L;
        }
        return AbstractC21866e.m69886g(this.f64951b) + AbstractC21866e.f64948a.length + this.f64950a.getContentLength() + AbstractC21866e.f64948a.length;
    }

    /* renamed from: c */
    public final void m69890c(OutputStream stream) throws IOException {
        Intrinsics.checkNotNullParameter(stream, "stream");
        AbstractC21866e.m69887h(stream, this.f64951b);
        stream.write(AbstractC21866e.f64948a);
        this.f64950a.writeTo(stream);
        stream.write(AbstractC21866e.f64948a);
    }

    public /* synthetic */ C21867f(String str, String str2, String str3, InterfaceC21869h interfaceC21869h, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i11 & 2) != 0 ? null : str2, (i11 & 4) != 0 ? null : str3, interfaceC21869h);
    }
}
