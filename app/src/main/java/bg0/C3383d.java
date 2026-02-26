package bg0;

import ag0.C0225i;
import ag0.C0231o;
import android.text.TextUtils;
import cg0.AbstractC3686a;
import dg0.C14039d;
import f90.InterfaceC14459a;
import gh0.C14855c;
import hh0.AbstractC15131a;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.util.Locale;
import lf0.AbstractC18921a;
import ru.mail.libverify.p588t.InterfaceC21267y;
import ru.mail.libverify.p589v.C21270a;
import ru.mail.libverify.p589v.C21273d;
import ru.mail.libverify.p589v.InterfaceC21271b;
import ru.mail.verify.core.utils.C21282a;
import ru.mail.verify.core.utils.ClientException;
import vg0.AbstractC22499a;

/* renamed from: bg0.d */
/* loaded from: classes6.dex */
public final class C3383d extends AbstractC3385f {

    /* renamed from: m */
    public static final C14855c.d f11924m = AbstractC18921a.m60818a().m52114n();

    /* renamed from: j */
    public final InterfaceC14459a f11925j;

    /* renamed from: k */
    public int f11926k;

    /* renamed from: l */
    public String f11927l;

    public C3383d(InterfaceC21267y interfaceC21267y, InterfaceC14459a interfaceC14459a, String str, String str2) {
        super(interfaceC21267y.getContext(), interfaceC21267y.getNetwork(), f11924m, new C0225i(str, str2));
        this.f11927l = "";
        this.f11925j = interfaceC14459a;
        this.f11926k = 10000;
    }

    @Override // ag0.AbstractC0229m
    /* renamed from: C */
    public final C0231o mo740C() {
        return new C0231o(AbstractC22499a.m71810q(this.f11929i));
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x009e  */
    @Override // ag0.AbstractC0229m
    /* renamed from: F, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final dg0.C14039d mo749i() throws java.lang.Throwable {
        /*
            r7 = this;
            f90.a r0 = r7.f11925j
            java.lang.Object r0 = r0.get()
            ru.mail.libverify.v.b r0 = (ru.mail.libverify.p589v.InterfaceC21271b) r0
            ag0.i r1 = r7.f11929i
            java.lang.String r1 = r1.m724a()
            java.io.InputStream r0 = r0.mo68353a(r1)
            java.lang.String r1 = "ContentApiRequest"
            if (r0 != 0) goto L2e
            ag0.i r0 = r7.f11929i
            java.lang.String r0 = r0.m724a()
            r2 = 1
            java.lang.Object[] r2 = new java.lang.Object[r2]
            r3 = 0
            r2[r3] = r0
            java.lang.String r0 = "Cache not found for key: %s"
            hh0.AbstractC15131a.m52855d(r1, r0, r2)
            cg0.a r0 = super.mo749i()
            dg0.d r0 = (dg0.C14039d) r0
            return r0
        L2e:
            r2 = 0
            java.io.ObjectInputStream r3 = new java.io.ObjectInputStream     // Catch: java.lang.Throwable -> L4b java.net.SocketTimeoutException -> L51 ru.mail.verify.core.utils.ServerException -> L56
            r3.<init>(r0)     // Catch: java.lang.Throwable -> L4b java.net.SocketTimeoutException -> L51 ru.mail.verify.core.utils.ServerException -> L56
            java.lang.Object r0 = r3.readObject()     // Catch: java.lang.Throwable -> L4b java.net.SocketTimeoutException -> L51 ru.mail.verify.core.utils.ServerException -> L56
            ru.mail.libverify.v.a r0 = (ru.mail.libverify.p589v.C21270a) r0     // Catch: java.lang.Throwable -> L4b java.net.SocketTimeoutException -> L51 ru.mail.verify.core.utils.ServerException -> L56
            java.lang.String r2 = r0.m68352b()     // Catch: java.lang.Throwable -> L4b java.net.SocketTimeoutException -> L4d ru.mail.verify.core.utils.ServerException -> L4f
            r7.f11927l = r2     // Catch: java.lang.Throwable -> L4b java.net.SocketTimeoutException -> L4d ru.mail.verify.core.utils.ServerException -> L4f
            r2 = 3000(0xbb8, float:4.204E-42)
            r7.f11926k = r2     // Catch: java.lang.Throwable -> L4b java.net.SocketTimeoutException -> L4d ru.mail.verify.core.utils.ServerException -> L4f
            cg0.a r2 = super.mo749i()     // Catch: java.lang.Throwable -> L4b java.net.SocketTimeoutException -> L4d ru.mail.verify.core.utils.ServerException -> L4f
            dg0.d r2 = (dg0.C14039d) r2     // Catch: java.lang.Throwable -> L4b java.net.SocketTimeoutException -> L4d ru.mail.verify.core.utils.ServerException -> L4f
            return r2
        L4b:
            r0 = move-exception
            goto L58
        L4d:
            r2 = move-exception
            goto L62
        L4f:
            r2 = move-exception
            goto L62
        L51:
            r0 = move-exception
        L52:
            r6 = r2
            r2 = r0
            r0 = r6
            goto L62
        L56:
            r0 = move-exception
            goto L52
        L58:
            r0.printStackTrace()
            cg0.a r0 = super.mo749i()
            dg0.d r0 = (dg0.C14039d) r0
            return r0
        L62:
            if (r0 == 0) goto L9e
            boolean r3 = r2 instanceof java.net.SocketTimeoutException
            if (r3 != 0) goto L75
            r4 = r2
            ru.mail.verify.core.utils.ServerException r4 = (ru.mail.verify.core.utils.ServerException) r4
            int r4 = r4.m68370a()
            r5 = 304(0x130, float:4.26E-43)
            if (r4 != r5) goto L74
            goto L75
        L74:
            throw r2
        L75:
            if (r3 == 0) goto L7a
            java.lang.String r2 = "Timeout expired. Use content from cache."
            goto L7c
        L7a:
            java.lang.String r2 = "Server returned 304. Use content from cache."
        L7c:
            hh0.AbstractC15131a.m52853b(r1, r2)
            dg0.d r1 = new dg0.d
            r1.<init>()
            java.io.ByteArrayInputStream r2 = new java.io.ByteArrayInputStream
            byte[] r3 = r0.m68351a()
            r2.<init>(r3)
            r1.m49644g(r2)
            java.lang.String r0 = r0.m68352b()
            r1.m49645h(r0)
            r1.m15935c(r7)
            r1.m49647j()
            return r1
        L9e:
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: bg0.C3383d.mo749i():dg0.d");
    }

    @Override // ag0.AbstractC0229m
    /* renamed from: b */
    public final /* bridge */ /* synthetic */ AbstractC3686a mo743b(String str) {
        return null;
    }

    @Override // ag0.AbstractC0229m
    /* renamed from: k */
    public final AbstractC3686a mo751k(C21282a c21282a) throws ClientException, NumberFormatException, IOException {
        String strM68384a = c21282a.m68384a("Content-Length", false);
        if (TextUtils.isEmpty(strM68384a)) {
            throw new ClientException("Empty content length", ClientException.EnumC21280a.DEFAULT);
        }
        try {
            long j11 = Long.parseLong(strM68384a);
            AbstractC15131a.m52863l("ContentApiRequest", "Expected content length for id: %s is %d", this.f11929i.m724a(), Long.valueOf(j11));
            if (j11 > 5000000) {
                Locale locale = Locale.US;
                AbstractC15131a.m52857f("ContentApiRequest", "Too big content length " + j11 + " (max: 5000000)");
                throw new ClientException("Too big content length", ClientException.EnumC21280a.DEFAULT);
            }
            C21273d c21273dMo68354b = ((InterfaceC21271b) this.f11925j.get()).mo68354b(this.f11929i.m724a());
            if (c21273dMo68354b == null) {
                AbstractC15131a.m52859h("ContentApiRequest", "Failed to get an editor for id: %s", this.f11929i.m724a());
                AbstractC15131a.m52855d("ContentApiRequest", "Download content to memory for id: %s", this.f11929i.m724a());
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                c21282a.m68386d(byteArrayOutputStream);
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                String strM68384a2 = c21282a.m68384a("ETag", false);
                C14039d c14039d = new C14039d();
                c14039d.m49644g(new ByteArrayInputStream(byteArray));
                c14039d.m49645h(strM68384a2 != null ? strM68384a2 : "");
                return c14039d;
            }
            try {
                ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                c21282a.m68386d(byteArrayOutputStream2);
                ByteArrayOutputStream byteArrayOutputStream3 = new ByteArrayOutputStream();
                new ObjectOutputStream(byteArrayOutputStream3).writeObject(new C21270a(c21282a.m68384a("ETag", false), byteArrayOutputStream2.toByteArray()));
                if (c21273dMo68354b.m68358c() != null) {
                    c21273dMo68354b.m68358c().write(byteArrayOutputStream3.toByteArray());
                    c21273dMo68354b.m68357b();
                }
                byte[] byteArray2 = byteArrayOutputStream2.toByteArray();
                String strM68384a3 = c21282a.m68384a("ETag", false);
                C14039d c14039d2 = new C14039d();
                c14039d2.m49644g(new ByteArrayInputStream(byteArray2));
                c14039d2.m49645h(strM68384a3 != null ? strM68384a3 : "");
                return c14039d2;
            } catch (Throwable th2) {
                c21273dMo68354b.m68356a();
                throw th2;
            }
        } catch (NumberFormatException unused) {
            throw new ClientException("Wrong content length format", ClientException.EnumC21280a.DEFAULT);
        }
    }

    @Override // ag0.AbstractC0229m
    /* renamed from: o */
    public final Integer mo755o() {
        return Integer.valueOf(this.f11926k);
    }

    @Override // ag0.AbstractC0229m
    /* renamed from: t */
    public final String mo759t() {
        if (TextUtils.isEmpty(this.f11927l)) {
            return null;
        }
        return this.f11927l;
    }

    @Override // ag0.AbstractC0229m
    /* renamed from: z */
    public final Integer mo765z() {
        return Integer.valueOf(this.f11926k);
    }
}
