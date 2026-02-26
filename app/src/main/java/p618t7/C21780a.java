package p618t7;

import com.alibaba.aliexpress.painter.util.AbstractC4100e;
import java.io.IOException;
import java.io.InputStream;

/* renamed from: t7.a */
/* loaded from: classes4.dex */
public class C21780a {

    /* renamed from: a */
    public String f64216a;

    /* renamed from: b */
    public long f64217b;

    /* renamed from: c */
    public AbstractC4100e.a f64218c;

    public C21780a(String str) {
        this.f64216a = str;
        this.f64218c = AbstractC4100e.m17307b(str);
    }

    /* renamed from: a */
    public static C21780a m69648a(InputStream inputStream) throws IOException {
        int iM69650b = AbstractC21781b.m69650b(inputStream);
        if (iM69650b != 538051844 && iM69650b != 538051845) {
            throw new IOException();
        }
        C21780a c21780a = new C21780a(AbstractC21781b.m69652d(inputStream));
        if (iM69650b == 538051845) {
            c21780a.f64217b = AbstractC21781b.m69651c(inputStream);
        }
        c21780a.f64218c = AbstractC4100e.m17307b(c21780a.f64216a);
        return c21780a;
    }
}
