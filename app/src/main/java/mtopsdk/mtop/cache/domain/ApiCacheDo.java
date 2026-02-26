package mtopsdk.mtop.cache.domain;

import com.taobao.accs.flowcontrol.FlowControl;
import java.io.Serializable;
import java.util.List;
import p315j$.util.Objects;
import ya0.AbstractC23171c;

/* loaded from: classes6.dex */
public class ApiCacheDo implements Serializable {
    private static final long serialVersionUID = -6169477447314447135L;
    public String api;
    public String blockName;
    public String cacheControlHeader;
    public List<String> cacheKeyItems;

    /* renamed from: v */
    public String f56116v;
    public boolean privateScope = true;
    public boolean offline = false;
    public String cacheKeyType = FlowControl.SERVICE_ALL;

    public ApiCacheDo(String str, String str2, String str3) {
        this.api = str;
        this.f56116v = str2;
        this.blockName = str3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ApiCacheDo)) {
            return false;
        }
        ApiCacheDo apiCacheDo = (ApiCacheDo) obj;
        return this.privateScope == apiCacheDo.privateScope && this.offline == apiCacheDo.offline && Objects.equals(this.api, apiCacheDo.api) && Objects.equals(this.f56116v, apiCacheDo.f56116v) && Objects.equals(this.blockName, apiCacheDo.blockName) && Objects.equals(this.cacheControlHeader, apiCacheDo.cacheControlHeader) && Objects.equals(this.cacheKeyType, apiCacheDo.cacheKeyType) && Objects.equals(this.cacheKeyItems, apiCacheDo.cacheKeyItems);
    }

    public String getKey() {
        return AbstractC23171c.m73455b(this.api, this.f56116v);
    }

    public int hashCode() {
        return Objects.hash(this.api, this.f56116v, this.blockName, this.cacheControlHeader, Boolean.valueOf(this.privateScope), Boolean.valueOf(this.offline), this.cacheKeyType, this.cacheKeyItems);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(64);
        sb2.append("ApiCacheDo [ api=");
        sb2.append(this.api);
        sb2.append(", v=");
        sb2.append(this.f56116v);
        sb2.append(", blockName=");
        sb2.append(this.blockName);
        sb2.append(", cacheControlHeader=");
        sb2.append(this.cacheControlHeader);
        sb2.append(", privateScope=");
        sb2.append(this.privateScope);
        sb2.append(", offline=");
        sb2.append(this.offline);
        sb2.append(", cacheKeyType=");
        sb2.append(this.cacheKeyType);
        sb2.append(", cacheKeyItems=");
        sb2.append(this.cacheKeyItems);
        sb2.append("]");
        return sb2.toString();
    }
}
