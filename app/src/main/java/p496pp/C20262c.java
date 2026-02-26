package p496pp;

import android.text.TextUtils;
import com.alibaba.aliexpress.gundam.ocean.exception.GdmRequestException;
import com.aliexpress.common.api.pojo.FileServerUploadResult;
import com.aliexpress.module.share.service.ShareConstants;
import java.io.File;
import java.util.Map;
import p562rp.AbstractC20854a;

/* renamed from: pp.c */
/* loaded from: classes4.dex */
public class C20262c extends AbstractC20854a<FileServerUploadResult> {

    /* renamed from: a */
    private String f59599a;

    public C20262c() {
        super("NSUploadPhoto", "", "", "POST");
    }

    @Override // com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanNetScene
    public boolean checkLogin() {
        return false;
    }

    @Override // p562rp.AbstractC20854a, com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanNetScene
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public FileServerUploadResult getResponse() throws GdmRequestException {
        Object obj = this.f13900rr.f13894b.f13897a;
        if (obj != null) {
            return (FileServerUploadResult) obj;
        }
        return null;
    }

    @Override // com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanNetScene
    public String getProfile() {
        return "com.alibaba.aliexpress.gundam.ocean.net.GdmNetPhotoImpl";
    }

    @Override // com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanNetScene
    public Class<?> getResultType() {
        return FileServerUploadResult.class;
    }

    @Override // com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanNetScene, com.alibaba.aliexpress.gundam.ocean.netscene.AbstractC4077e
    public String getUrl() {
        return !TextUtils.isEmpty(this.f59599a) ? this.f59599a : "https://kfupload.alibaba.com/mupload";
    }

    /* renamed from: h */
    public void m64847h(Map<String, File> map) {
        this.f13900rr.f13893a.m17136f(map);
    }

    /* renamed from: i */
    public void m64848i(String str) {
        putRequest("name", str);
    }

    /* renamed from: j */
    public void m64849j(String str) {
        putRequest(ShareConstants.SHARE_SCENE, str);
    }

    @Override // com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanNetScene
    public boolean needToken() {
        return false;
    }
}
