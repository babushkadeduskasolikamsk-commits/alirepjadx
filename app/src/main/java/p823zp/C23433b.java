package p823zp;

import android.app.Activity;
import android.text.TextUtils;
import aq.C3082b;
import com.alibaba.aliexpress.gundam.ocean.exception.GdmBaseException;
import com.alibaba.aliexpress.gundam.ocean.exception.GdmRequestException;
import com.alibaba.aliexpress.gundam.ocean.exception.GdmServerStatusException;
import com.alibaba.aliexpress.painter.util.AbstractC4101f;
import com.aliexpress.common.api.pojo.FileServerUploadResult3;
import com.aliexpress.common.p085io.net.akita.exception.AkException;
import com.aliexpress.common.util.AbstractC7860b;
import com.aliexpress.module.share.service.ShareConstants;
import com.aliexpress.service.app.AbstractC8160a;
import com.aliexpress.service.utils.AbstractC8188g;
import com.aliexpress.service.utils.AbstractC8190i;
import com.aliexpress.service.utils.AbstractC8194m;
import com.taobao.orange.util.MD5Util;
import java.io.File;
import java.util.HashMap;
import p035b7.C3316g;
import p180e7.C14175b;
import p426n7.AbstractC19397a;
import p473ou.InterfaceC19972b;
import p496pp.C20261b;
import p498pu.C20288a;
import p532qu.AbstractC20524f;
import s30.C21415i;

/* renamed from: zp.b */
/* loaded from: classes4.dex */
public class C23433b extends C3082b {

    /* renamed from: A */
    public String f69827A;

    /* renamed from: B */
    public String f69828B;

    /* renamed from: C */
    public int f69829C;

    /* renamed from: D */
    public int f69830D;

    /* renamed from: E */
    public String f69831E;

    /* renamed from: F */
    public String f69832F;

    /* renamed from: G */
    public boolean f69833G;

    /* renamed from: H */
    public String f69834H;

    /* renamed from: y */
    public boolean f69835y;

    /* renamed from: z */
    public Activity f69836z;

    public C23433b(C20288a c20288a, int i11, InterfaceC19972b interfaceC19972b, boolean z11) {
        super(c20288a, i11, null, interfaceC19972b, z11);
        this.f69835y = true;
        this.f69829C = 204800;
        this.f69830D = 1000;
    }

    /* renamed from: E */
    public final void m74158E(String str, String str2) {
        C21415i.m68740b().m68743e(new Exception("module: AEMedia_Uploader, monitorPoint: uploadResult, floorName: " + this.f69831E + "errorMessage = " + str2));
    }

    /* renamed from: F */
    public C23433b m74159F(boolean z11) {
        this.f69833G = z11;
        return this;
    }

    /* renamed from: G */
    public final /* synthetic */ void m74160G(AbstractC4101f.a aVar, File file, C3316g c3316g, long j11) {
        FileServerUploadResult3 fileServerUploadResult3;
        GdmBaseException gdmRequestException;
        if (c3316g.m15025c()) {
            try {
                fileServerUploadResult3 = (FileServerUploadResult3) AbstractC19397a.m62158b(c3316g.f11775h, FileServerUploadResult3.class);
            } catch (Exception e11) {
                e11.printStackTrace();
                fileServerUploadResult3 = null;
            }
            if (fileServerUploadResult3 == null || AbstractC8194m.m30883d(fileServerUploadResult3.code) || !fileServerUploadResult3.code.equals("0")) {
                AkException akException = new AkException(fileServerUploadResult3 != null ? fileServerUploadResult3.code : ShareConstants.PARAMS_INVALID);
                C14175b c14175b = new C14175b();
                c14175b.m50137e(akException);
                m64234o(false, c14175b);
                StringBuilder sb2 = new StringBuilder();
                sb2.append("upload photo failed bizCode: ");
                sb2.append(this.f69831E);
                sb2.append(" uploadResultCode: ");
                String str = ShareConstants.NOT_SUPPORTED;
                sb2.append(fileServerUploadResult3 != null ? fileServerUploadResult3.code : ShareConstants.NOT_SUPPORTED);
                AbstractC8190i.m30865c("UploadSinglePhotoTask3", sb2.toString(), new Object[0]);
                StringBuilder sb3 = new StringBuilder();
                sb3.append("uploadResult_");
                if (fileServerUploadResult3 != null) {
                    str = fileServerUploadResult3.code;
                }
                sb3.append(str);
                m74158E(sb3.toString(), "upload photos failed");
            } else {
                C14175b c14175b2 = new C14175b();
                c14175b2.m50139g(fileServerUploadResult3);
                m64217u().put("localSourceFilePath", this.f69827A);
                m64217u().put("uploadScaleFactor", Integer.valueOf(aVar != null ? aVar.f14029a : 1));
                m64234o(true, c14175b2);
                AbstractC8190i.m30865c("UploadSinglePhotoTask3", "upload photo success", new Object[0]);
            }
        } else {
            if (!c3316g.m15023a() || c3316g.m15024b()) {
                gdmRequestException = new GdmRequestException(c3316g.f11772e, c3316g.f11775h, this.f69828B);
                AbstractC8190i.m30865c("UploadSinglePhotoTask3", "upload photo failed bizCode: " + this.f69831E + " code: " + c3316g.f11772e + " body: " + c3316g.f11775h, new Object[0]);
                StringBuilder sb4 = new StringBuilder();
                sb4.append("code_");
                sb4.append(c3316g.f11772e);
                m74158E(sb4.toString(), gdmRequestException.getMessage());
            } else {
                gdmRequestException = new GdmServerStatusException(c3316g.f11771d, c3316g.f11775h, this.f69828B);
                AbstractC8190i.m30865c("UploadSinglePhotoTask3", "upload photo failed bizCode: " + this.f69831E + " statusCode: " + c3316g.f11771d + " body: " + c3316g.f11775h, new Object[0]);
                StringBuilder sb5 = new StringBuilder();
                sb5.append("statusCode_");
                sb5.append(c3316g.f11771d);
                m74158E(sb5.toString(), gdmRequestException.getMessage());
            }
            C14175b c14175b3 = new C14175b();
            c14175b3.m50137e(gdmRequestException);
            m64234o(false, c14175b3);
        }
        if (file == null || !file.exists()) {
            return;
        }
        file.delete();
    }

    /* renamed from: H */
    public C23433b m74161H(String str) {
        this.f69831E = str;
        return this;
    }

    /* renamed from: I */
    public C23433b m74162I(Activity activity) {
        this.f69836z = activity;
        return this;
    }

    /* renamed from: J */
    public C23433b m74163J(String str) {
        this.f69832F = str;
        return this;
    }

    /* renamed from: K */
    public C23433b m74164K(int i11) {
        this.f69830D = i11;
        return this;
    }

    /* renamed from: L */
    public C23433b m74165L(int i11) {
        this.f69829C = i11;
        return this;
    }

    /* renamed from: M */
    public C23433b m74166M(boolean z11) {
        this.f69835y = z11;
        return this;
    }

    /* renamed from: N */
    public C23433b m74167N(String str) {
        this.f69828B = str;
        return this;
    }

    /* renamed from: O */
    public C23433b m74168O(String str) {
        this.f69834H = str;
        return this;
    }

    /* renamed from: P */
    public C23433b m74169P(String str) {
        this.f69827A = str;
        return this;
    }

    @Override // p180e7.C14177d, p473ou.AbstractC19974d
    /* renamed from: k */
    public void mo50144k(AbstractC20524f.b bVar) {
        String str;
        GdmBaseException gdmBaseException;
        final AbstractC4101f.a aVarM17310b;
        File file = new File(this.f69827A);
        String strMd5 = MD5Util.md5((System.currentTimeMillis() + Math.random() + 95.0d) + file.getName());
        if (TextUtils.isEmpty(strMd5)) {
            strMd5 = String.valueOf(System.currentTimeMillis());
        }
        if (this.f69827A.endsWith(".mp4")) {
            str = strMd5 + ".mp4";
        } else if (this.f69827A.endsWith(".aac")) {
            str = strMd5 + ".aac";
        } else if (this.f69827A.endsWith(".xml")) {
            str = strMd5 + ".xml";
        } else {
            str = strMd5 + ".jpg";
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        final File file2 = null;
        try {
            if (this.f69835y && (this.f69827A.endsWith(".gif") || AbstractC7860b.m29430a(file))) {
                aVarM17310b = AbstractC4101f.m17311c(AbstractC8160a.m30717b(), this.f69827A, str, this.f69830D, this.f69829C);
                file2 = aVarM17310b.f14031c;
            } else if (this.f69835y && AbstractC4101f.m17317i(this.f69827A, this.f69830D, this.f69829C)) {
                aVarM17310b = AbstractC4101f.m17310b(AbstractC8160a.m30717b(), this.f69827A, str, this.f69830D, this.f69829C);
                if (aVarM17310b != null) {
                    file2 = aVarM17310b.f14031c;
                }
            } else {
                File file3 = new File(AbstractC8188g.m30861c(AbstractC8160a.m30717b()), str);
                try {
                    if (file3.getParentFile() != null) {
                        file3.getParentFile().mkdirs();
                    }
                    if (file3.exists()) {
                        file3.delete();
                    }
                    try {
                        AbstractC8188g.m30859a(new File(this.f69827A), file3);
                        aVarM17310b = null;
                        file2 = file3;
                    } catch (Exception unused) {
                        aVarM17310b = null;
                    }
                } catch (Exception e11) {
                    e = e11;
                    file2 = file3;
                    if (file2 != null && file2.exists()) {
                        file2.delete();
                    }
                    if (e instanceof GdmBaseException) {
                        gdmBaseException = (GdmBaseException) e;
                    } else {
                        gdmBaseException = new GdmBaseException(e.getMessage() != null ? e.getMessage() : "");
                    }
                    C14175b c14175b = new C14175b();
                    c14175b.m50137e(gdmBaseException);
                    m64234o(false, c14175b);
                    AbstractC8190i.m30865c("UploadSinglePhotoTask3", "upload photo failed bizCode: " + this.f69831E + " exception: " + gdmBaseException.getMessage(), new Object[0]);
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("upload total time ");
                    sb2.append(System.currentTimeMillis() - jCurrentTimeMillis);
                    AbstractC8190i.m30865c("UploadSinglePhotoTask3", sb2.toString(), new Object[0]);
                    m74158E("exception_1", gdmBaseException.getMessage());
                    return;
                }
            }
            if (file2 != null) {
                file = file2;
            }
            HashMap map = new HashMap();
            map.put(file.getName(), file);
            AbstractC8190i.m30865c("UploadSinglePhotoTask3", "start upload photo file: " + file.getName() + " fileSize: " + file.length(), new Object[0]);
            new C20261b.c().m64840d(this.f69836z).m64838b(this.f69833G).m64839c(this.f69831E).m64841e(map).m64842f(this.f69832F).m64843g(this.f69834H).m64844h(new C20261b.d() { // from class: zp.a
                @Override // p496pp.C20261b.d
                /* renamed from: a */
                public final void mo64845a(C3316g c3316g, long j11) {
                    this.f69824a.m74160G(aVarM17310b, file2, c3316g, j11);
                }
            }).m64837a().request();
        } catch (Exception e12) {
            e = e12;
        }
    }
}
