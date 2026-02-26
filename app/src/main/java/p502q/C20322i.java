package p502q;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

/* renamed from: q.i */
/* loaded from: classes.dex */
public class C20322i {

    /* renamed from: v */
    public String f59794v = "0";
    public b stat = new b();
    public boolean isErrorBlacklist = true;
    public List<a> errorRule = new ArrayList();
    public double perfCheckSampleRate = 0.0d;
    public String perfCheckURL = "";

    /* renamed from: q.i$a */
    /* loaded from: classes3.dex */
    public class a {
        public String url = "";
        public Pattern urlPattern = null;
        public String msg = "";
        public Pattern msgPattern = null;
        public String code = "";

        public a() {
        }
    }

    /* renamed from: q.i$b */
    public class b {
        public int resSample;
        public long onLoad = 0;
        public long onDomLoad = 0;
        public long resTime = 0;
        public boolean netstat = false;

        public b() {
        }
    }

    public a newErrorRuleInstance(String str, String str2, String str3) {
        a aVar = new a();
        aVar.url = str;
        aVar.msg = str2;
        aVar.code = str3;
        return aVar;
    }
}
