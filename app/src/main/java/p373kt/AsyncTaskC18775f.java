package p373kt;

import androidx.view.ComponentActivity;
import com.alibaba.aliexpress.gundam.ocean.exception.GdmBaseException;
import com.aliexpress.common.api.pojo.FileServerUploadResult;
import com.aliexpress.framework.module.common.async.AbstractAsyncTaskC7945a;
import com.aliexpress.service.utils.AbstractC8190i;
import com.aliexpress.service.utils.AbstractC8194m;
import java.util.Map;
import kr.AbstractC18764d;
import mt.C19207a;
import p496pp.C20262c;
import st.AbstractC21595c;

/* renamed from: kt.f */
/* loaded from: classes4.dex */
public class AsyncTaskC18775f extends AbstractAsyncTaskC7945a {

    /* renamed from: a */
    public ComponentActivity f54365a;

    /* renamed from: b */
    public Map f54366b;

    /* renamed from: c */
    public C19207a f54367c;

    public AsyncTaskC18775f(ComponentActivity componentActivity, Map map, C19207a c19207a) {
        this.f54365a = componentActivity;
        this.f54366b = map;
        this.f54367c = c19207a;
    }

    @Override // com.aliexpress.framework.module.common.async.AbstractAsyncTaskC7945a
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public FileServerUploadResult onDoAsync() throws GdmBaseException {
        C20262c c20262c = new C20262c();
        c20262c.m64849j("iTaoAppImageRule");
        c20262c.m64848i(AbstractC18764d.m60387d(this.f54365a));
        c20262c.m64847h(this.f54366b);
        FileServerUploadResult fileServerUploadResultRequest = c20262c.request();
        if (fileServerUploadResultRequest == null || AbstractC8194m.m30883d(fileServerUploadResultRequest.code) || !fileServerUploadResultRequest.code.equals("0")) {
            return null;
        }
        return fileServerUploadResultRequest;
    }

    @Override // com.aliexpress.framework.module.common.async.AbstractAsyncTaskC7945a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void onUIAfter(FileServerUploadResult fileServerUploadResult) {
        if (fileServerUploadResult != null) {
            try {
                this.f54367c.m61523m(fileServerUploadResult.url);
                AbstractC18770a.m60394a(this.f54365a, this.f54367c);
                AbstractC21595c.m69267b(this.f54367c);
            } catch (Exception e11) {
                AbstractC8190i.m30866d("", e11, new Object[0]);
            }
        }
    }

    @Override // com.aliexpress.framework.module.common.async.AbstractAsyncTaskC7945a
    public void onUIBefore() {
    }
}
