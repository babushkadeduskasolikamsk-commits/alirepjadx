package p140ct;

import android.content.Context;
import android.text.TextUtils;
import com.aliexpress.module.share.service.IShareUnitFactory;
import com.aliexpress.module.share.service.unit.IShareUnit;
import com.aliexpress.module.share.service.unit.UnitInfo;
import com.aliexpress.module.share.service.unit.UnitInfoFactory;

/* renamed from: ct.g */
/* loaded from: classes4.dex */
public class C13840g implements IShareUnitFactory {
    @Override // com.aliexpress.module.share.service.IShareUnitFactory
    public IShareUnit buildCopyClickBoardShareUnit(Context context) {
        return new C13834a(context);
    }

    @Override // com.aliexpress.module.share.service.IShareUnitFactory
    public IShareUnit buildMoreShareUnit(Context context) {
        return new C13837d(context);
    }

    @Override // com.aliexpress.module.share.service.IShareUnitFactory
    public IShareUnit buildPinterestUnifyShareUnit() {
        return new C13835b(UnitInfoFactory.buildPinterestUnifyShareUnitInfo(), new C13841h(UnitInfoFactory.buildPinterestShareUnitInfo()), new C13838e());
    }

    @Override // com.aliexpress.module.share.service.IShareUnitFactory
    public IShareUnit buildQrCodeShareUnit(Context context) {
        return new C13839f(context);
    }

    @Override // com.aliexpress.module.share.service.IShareUnitFactory
    public IShareUnit buildSystemDefaultShareUnit(UnitInfo unitInfo) {
        if (unitInfo == null || TextUtils.isEmpty(unitInfo.getPkgId())) {
            return null;
        }
        return new C13841h(unitInfo);
    }

    @Override // com.aliexpress.module.share.service.IShareUnitFactory
    public IShareUnit buildTwitterUnifyShareUnit() {
        return new C13835b(UnitInfoFactory.buildTwitterUnifyShareUnitInfo(), new C13841h(UnitInfoFactory.buildTwitterShareUnitInfo()), new C13842i());
    }

    @Override // com.aliexpress.module.share.service.IShareUnitFactory
    public IShareUnit buildVkUnifyShareUnit() {
        return new C13835b(UnitInfoFactory.buildVkUnifyShareUnitInfo(), new C13841h(UnitInfoFactory.buildVkShareUnitInfo()), new C13843j());
    }
}
