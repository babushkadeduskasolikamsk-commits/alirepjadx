package com.p125uc.webview.export.internal.setup;

import com.p125uc.webview.export.annotations.Api;

@Api
/* loaded from: classes5.dex */
public class UCMRepairInfo {
    public static final int REPAIR_RESULT_FAIL = 2;
    public static final int REPAIR_RESULT_INVALID = -1;
    public static final int REPAIR_RESULT_NONE = 1;
    public static final int REPAIR_RESULT_SUCC = 0;
    public static final int VERIFY_POLICY_MD5 = 1;
    public static final int VERIFY_POLICY_SIZE = 0;
    public int verifyPolicy;
    public int repairResult = -1;
    public String repairDir = "";

    public UCMRepairInfo(int i11) {
        this.verifyPolicy = i11;
    }
}
