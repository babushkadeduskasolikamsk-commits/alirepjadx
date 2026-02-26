package com.redmadrobot.inputmask.model.state;

import com.aliexpress.aer.webview.data.pojo.AerWebViewHeaders;
import com.redmadrobot.inputmask.model.Next;
import com.redmadrobot.inputmask.model.State;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\f\n\u0000\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\b\u0010\u0007\u001a\u00020\bH\u0016¨\u0006\t"}, m57991d2 = {"Lcom/redmadrobot/inputmask/model/state/EOLState;", "Lcom/redmadrobot/inputmask/model/State;", "()V", AerWebViewHeaders.HEADER_KEY_ACCEPT, "Lcom/redmadrobot/inputmask/model/Next;", "character", "", "toString", "", "input-mask-android_release"}, m57992k = 1, m57993mv = {1, 5, 1}, m57995xi = 48)
/* loaded from: classes5.dex */
public final class EOLState extends State {
    public EOLState() {
        super(null);
    }

    @Override // com.redmadrobot.inputmask.model.State
    @Nullable
    public Next accept(char character) {
        return null;
    }

    @Override // com.redmadrobot.inputmask.model.State
    @NotNull
    public String toString() {
        return "EOL";
    }
}
