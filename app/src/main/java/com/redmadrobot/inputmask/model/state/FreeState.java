package com.redmadrobot.inputmask.model.state;

import com.aliexpress.aer.webview.data.pojo.AerWebViewHeaders;
import com.redmadrobot.inputmask.model.Next;
import com.redmadrobot.inputmask.model.State;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\f\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0012\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u0004H\u0016J\n\u0010\u000b\u001a\u0004\u0018\u00010\tH\u0016J\b\u0010\f\u001a\u00020\rH\u0016R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u000e"}, m57991d2 = {"Lcom/redmadrobot/inputmask/model/state/FreeState;", "Lcom/redmadrobot/inputmask/model/State;", "child", "ownCharacter", "", "(Lcom/redmadrobot/inputmask/model/State;C)V", "getOwnCharacter", "()C", AerWebViewHeaders.HEADER_KEY_ACCEPT, "Lcom/redmadrobot/inputmask/model/Next;", "character", "autocomplete", "toString", "", "input-mask-android_release"}, m57992k = 1, m57993mv = {1, 5, 1}, m57995xi = 48)
/* loaded from: classes5.dex */
public final class FreeState extends State {
    private final char ownCharacter;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FreeState(@NotNull State child, char c11) {
        super(child);
        Intrinsics.checkNotNullParameter(child, "child");
        this.ownCharacter = c11;
    }

    @Override // com.redmadrobot.inputmask.model.State
    @Nullable
    public Next accept(char character) {
        return this.ownCharacter == character ? new Next(nextState(), Character.valueOf(character), true, null) : new Next(nextState(), Character.valueOf(this.ownCharacter), false, null);
    }

    @Override // com.redmadrobot.inputmask.model.State
    @Nullable
    public Next autocomplete() {
        return new Next(nextState(), Character.valueOf(this.ownCharacter), false, null);
    }

    public final char getOwnCharacter() {
        return this.ownCharacter;
    }

    @Override // com.redmadrobot.inputmask.model.State
    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("");
        sb2.append(this.ownCharacter);
        sb2.append(" -> ");
        sb2.append(getChild() == null ? "null" : getChild().toString());
        return sb2.toString();
    }
}
