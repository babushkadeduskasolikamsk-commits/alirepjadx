package mr;

import com.alibaba.aliexpress.masonry.track.TrackUtil;
import com.aliexpress.common.apibase.exception.AeBusinessException;
import com.aliexpress.common.apibase.exception.AeNeedLoginException;
import com.aliexpress.common.apibase.exception.AeResultException;
import com.aliexpress.common.apibase.pojo.OceanParam2ServerError;
import com.aliexpress.common.p085io.net.akita.exception.AkInvokeException;
import com.aliexpress.common.p085io.net.akita.exception.AkServerStatusException;
import com.aliexpress.service.utils.AbstractC8190i;
import com.aliexpress.service.utils.concurrent.FixedSizeBlockingDeque;
import java.util.HashMap;
import p224fq.C14533a;
import p224fq.C14534b;
import p426n7.AbstractC19397a;

/* renamed from: mr.a */
/* loaded from: classes.dex */
public abstract class AbstractC19203a {
    /* renamed from: a */
    public static void m61508a(String str, String str2, Exception exc) {
        String str3;
        try {
            if (((exc instanceof AkInvokeException) && 65530 == ((AkInvokeException) exc).code) || (exc instanceof AeNeedLoginException)) {
                return;
            }
            if ((exc instanceof AkServerStatusException) && 401 == ((AkServerStatusException) exc).code) {
                return;
            }
            HashMap map = new HashMap();
            C14533a c14533aM61509b = m61509b(exc);
            if (c14533aM61509b != null && (str3 = c14533aM61509b.f42923a) != null) {
                map.put("Type", str3);
            }
            map.put("Desc", c14533aM61509b != null ? AbstractC19397a.m62159c(c14533aM61509b).replace(",", FixedSizeBlockingDeque.SEPERATOR_1) : "");
            if (str2 != null) {
                map.put("TAG", str2);
            }
            C14534b c14534bM61510a = AbstractC19204b.m61510a();
            map.put("UserInfo", c14534bM61510a != null ? AbstractC19397a.m62159c(c14534bM61510a).replace(",", FixedSizeBlockingDeque.SEPERATOR_1) : "");
            TrackUtil.onCommitEvent(str, map);
        } catch (Exception e11) {
            AbstractC8190i.m30866d("ExceptionTrack", e11, new Object[0]);
        }
    }

    /* renamed from: b */
    public static C14533a m61509b(Exception exc) {
        C14533a c14533a = new C14533a();
        try {
            String string = "";
            if (exc instanceof AkInvokeException) {
                c14533a.f42923a = "InvokeExp";
                AkInvokeException akInvokeException = (AkInvokeException) exc;
                String message = akInvokeException.getMessage() == null ? "" : akInvokeException.getMessage();
                if (akInvokeException.getCause() != null) {
                    string = akInvokeException.getCause().toString();
                }
                c14533a.f42924b = akInvokeException.code + FixedSizeBlockingDeque.SEPERATOR_1 + message + FixedSizeBlockingDeque.SEPERATOR_1 + string;
                c14533a.f42926d = ((AkInvokeException) exc).apiName;
                return c14533a;
            }
            if (exc instanceof AkServerStatusException) {
                c14533a.f42923a = "ServerStatusExp";
                OceanParam2ServerError oceanParam2ServerError = (OceanParam2ServerError) ((AkServerStatusException) exc).getServerError(OceanParam2ServerError.class);
                if (oceanParam2ServerError != null) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(oceanParam2ServerError.error_code);
                    sb2.append(FixedSizeBlockingDeque.SEPERATOR_1);
                    String str = oceanParam2ServerError.error_message;
                    if (str != null) {
                        string = str;
                    }
                    sb2.append(string);
                    c14533a.f42924b = sb2.toString();
                }
                c14533a.f42926d = ((AkServerStatusException) exc).apiName;
                return c14533a;
            }
            if (exc instanceof AeResultException) {
                c14533a.f42923a = "ResultExp";
                c14533a.f42925c = ((AeResultException) exc).traceId;
                StringBuilder sb3 = new StringBuilder();
                sb3.append(((AeResultException) exc).serverErrorCode == null ? "" : ((AeResultException) exc).serverErrorCode);
                sb3.append(FixedSizeBlockingDeque.SEPERATOR_1);
                sb3.append(((AeResultException) exc).code == null ? "" : ((AeResultException) exc).code);
                sb3.append(FixedSizeBlockingDeque.SEPERATOR_1);
                if (exc.getMessage() != null) {
                    string = exc.getMessage();
                }
                sb3.append(string);
                c14533a.f42924b = sb3.toString();
                c14533a.f42926d = ((AeResultException) exc).apiName;
                return c14533a;
            }
            if (exc instanceof AeBusinessException) {
                c14533a.f42923a = "BusinessExp";
                c14533a.f42924b = exc.toString();
                c14533a.f42926d = ((AeBusinessException) exc).scene;
                return c14533a;
            }
            c14533a.f42923a = "OtherExp";
            StringBuilder sb4 = new StringBuilder();
            sb4.append(exc.toString());
            if (exc.getCause() != null) {
                string = exc.getCause().toString();
            }
            sb4.append(string);
            c14533a.f42924b = sb4.toString();
            return c14533a;
        } catch (Exception e11) {
            AbstractC8190i.m30866d("ExceptionTrack", e11, new Object[0]);
            return c14533a;
        }
    }
}
