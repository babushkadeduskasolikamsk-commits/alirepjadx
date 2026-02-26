package com.taobao.accs.utl;

/* loaded from: classes.dex */
public class HuaWeiRomCollecter extends RomInfoCollecter {
    @Override // com.taobao.accs.utl.RomInfoCollecter
    public String collect() throws ClassNotFoundException {
        RomInfoCollecter romInfoCollecter;
        String emuiVersion = UtilityImpl.getEmuiVersion();
        return (emuiVersion != null || (romInfoCollecter = this.mNextCollecter) == null) ? emuiVersion : romInfoCollecter.collect();
    }
}
