package com.google.android.datatransport.cct;

import androidx.annotation.Keep;
import cz.AbstractC13860f;
import cz.InterfaceC13857c;
import cz.InterfaceC13865k;
import p831zy.C23457d;

@Keep
/* loaded from: classes.dex */
public class CctBackendFactory implements InterfaceC13857c {
    @Override // cz.InterfaceC13857c
    public InterfaceC13865k create(AbstractC13860f abstractC13860f) {
        return new C23457d(abstractC13860f.mo49155b(), abstractC13860f.mo49158e(), abstractC13860f.mo49157d());
    }
}
