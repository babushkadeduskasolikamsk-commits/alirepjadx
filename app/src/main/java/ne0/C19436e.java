package ne0;

import com.fusion.functions.FusionFunction;
import com.fusion.json.identifiers.C8788b;
import com.fusion.nodes.FusionScope;
import cy.AbstractC13850a;
import cy.AbstractC13851b;
import cy.AbstractC13853d;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonObject;

/* renamed from: ne0.e */
/* loaded from: classes3.dex */
public final class C19436e {

    /* renamed from: a */
    public final String f57047a;

    /* renamed from: b */
    public final C19443l f57048b;

    /* renamed from: c */
    public Object f57049c;

    /* renamed from: d */
    public Object f57050d;

    public /* synthetic */ C19436e(String str, C19443l c19443l, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, c19443l);
    }

    /* renamed from: a */
    public final String m62338a() {
        return this.f57047a;
    }

    /* renamed from: b */
    public final C19443l m62339b() {
        return this.f57048b;
    }

    /* renamed from: c */
    public final Object m62340c(C8788b c8788b) {
        if (c8788b == null) {
            return this.f57049c;
        }
        Object obj = this.f57049c;
        Object objM49144a = obj instanceof JsonObject ? AbstractC13853d.m49144a((JsonObject) obj, c8788b) : obj instanceof JsonArray ? AbstractC13851b.m49139a((JsonArray) obj, c8788b) : null;
        this.f57050d = objM49144a;
        this.f57049c = null;
        return objM49144a;
    }

    /* renamed from: d */
    public final Object m62341d(FusionFunction.Args args, FusionScope fusionScope) {
        Intrinsics.checkNotNullParameter(args, "args");
        if (this.f57049c == null) {
            return this.f57050d;
        }
        Object objM32868b = args.m32868b(0, fusionScope);
        byte[] bArr = objM32868b instanceof byte[] ? (byte[]) objM32868b : null;
        return m62340c(bArr != null ? AbstractC13850a.m49138a(bArr) : null);
    }

    /* renamed from: e */
    public final void m62342e(JsonElement jsonElement) {
        this.f57049c = jsonElement;
        this.f57050d = null;
    }

    public C19436e(String screenId, C19443l sharedStatesHolder) {
        Intrinsics.checkNotNullParameter(screenId, "screenId");
        Intrinsics.checkNotNullParameter(sharedStatesHolder, "sharedStatesHolder");
        this.f57047a = screenId;
        this.f57048b = sharedStatesHolder;
    }
}
