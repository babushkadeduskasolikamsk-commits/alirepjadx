package mtopsdk.instanceconfigs;

import mtopsdk.mtop.domain.BaseOutDo;

/* loaded from: classes6.dex */
public class MtopExternalInstanceConfigsGetResponse extends BaseOutDo {
    private MtopExternalInstanceConfigsData data;

    public void setData(MtopExternalInstanceConfigsData mtopExternalInstanceConfigsData) {
        this.data = mtopExternalInstanceConfigsData;
    }

    @Override // mtopsdk.mtop.domain.BaseOutDo
    public MtopExternalInstanceConfigsData getData() {
        return this.data;
    }
}
