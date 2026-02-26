package p601s5;

import android.util.SparseArray;
import io.appmetrica.analytics.coreutils.internal.StringUtils;

/* renamed from: s5.c */
/* loaded from: classes3.dex */
public abstract class AbstractC21430c {

    /* renamed from: a */
    public static SparseArray f63452a;

    static {
        SparseArray sparseArray = new SparseArray();
        f63452a = sparseArray;
        sparseArray.put(200, "请求成功");
        f63452a.put(-100, "未知错误");
        f63452a.put(-101, "发生异常");
        f63452a.put(-102, "非法参数");
        f63452a.put(-103, "远程调用失败");
        f63452a.put(-105, "ACCS自定义帧回调为空");
        f63452a.put(-108, "获取Process失败");
        f63452a.put(-200, "无网络");
        f63452a.put(-203, "无策略");
        f63452a.put(-202, "请求超时");
        f63452a.put(-204, "请求被取消");
        f63452a.put(-205, "请求后台被禁止");
        f63452a.put(-206, "请求收到的数据长度与Content-Length不匹配");
        f63452a.put(-300, "Tnet层抛出异常");
        f63452a.put(-301, "Session不可用");
        f63452a.put(-302, "鉴权异常");
        f63452a.put(-303, "自定义帧数据过大");
        f63452a.put(-304, "Tnet请求失败");
        f63452a.put(-400, "连接超时");
        f63452a.put(-401, "Socket超时");
        f63452a.put(-402, "SSL失败");
        f63452a.put(-403, "域名未认证");
        f63452a.put(-404, "IO异常");
        f63452a.put(-405, "域名不能解析");
        f63452a.put(-406, "连接异常");
    }

    /* renamed from: a */
    public static String m68799a(int i11, String str) {
        return AbstractC21441n.m68856e(m68800b(i11), StringUtils.PROCESS_POSTFIX_DELIMITER, str);
    }

    /* renamed from: b */
    public static String m68800b(int i11) {
        return AbstractC21441n.m68860i((String) f63452a.get(i11));
    }
}
