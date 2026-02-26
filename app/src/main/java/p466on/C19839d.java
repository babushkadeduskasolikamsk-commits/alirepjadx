package p466on;

import com.aliexpress.aer.search.image.mixer.events.BaseResponse;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlinx.serialization.json.JsonObject;
import org.jetbrains.annotations.NotNull;
import va0.AbstractC22443a;
import va0.AbstractC22465t;
import va0.C22449d;
import zd0.InterfaceC23395a;

/* renamed from: on.d */
/* loaded from: classes4.dex */
public final class C19839d implements InterfaceC23395a {

    /* renamed from: a */
    public final Function1 f58572a;

    /* renamed from: b */
    public final AbstractC22443a f58573b;

    /* renamed from: c */
    public final String f58574c;

    /* renamed from: d */
    public final String f58575d;

    /* renamed from: e */
    public final String f58576e;

    /* renamed from: f */
    public final KClass f58577f;

    public C19839d(Function1 onResult, AbstractC22443a json) {
        Intrinsics.checkNotNullParameter(onResult, "onResult");
        Intrinsics.checkNotNullParameter(json, "json");
        this.f58572a = onResult;
        this.f58573b = json;
        this.f58574c = Reflection.getOrCreateKotlinClass(C19839d.class).toString();
        this.f58575d = "searchImage.uploadImageResult";
        this.f58577f = Reflection.getOrCreateKotlinClass(Object.class);
    }

    /* renamed from: d */
    public static final Unit m64063d(C22449d Json) {
        Intrinsics.checkNotNullParameter(Json, "$this$Json");
        Json.m71675e(true);
        return Unit.INSTANCE;
    }

    @Override // zd0.InterfaceC23395a
    /* renamed from: a */
    public KClass mo698a() {
        return this.f58577f;
    }

    @Override // zd0.InterfaceC23395a
    /* renamed from: b */
    public String mo699b() {
        return this.f58576e;
    }

    @Override // zd0.InterfaceC23395a
    public String getId() {
        return this.f58574c;
    }

    @Override // zd0.InterfaceC23395a
    public String getKey() {
        return this.f58575d;
    }

    @Override // zd0.InterfaceC23395a
    public void onEvent(@NotNull Object params) {
        Intrinsics.checkNotNullParameter(params, "params");
        JsonObject jsonObject = params instanceof JsonObject ? (JsonObject) params : null;
        if (jsonObject == null) {
            return;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            AbstractC22443a abstractC22443a = this.f58573b;
            String string = jsonObject.toString();
            abstractC22443a.mo65355a();
            this.f58572a.invoke((BaseResponse) abstractC22443a.mo65389c(BaseResponse.INSTANCE.serializer(), string));
            Result.m74317constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m74317constructorimpl(ResultKt.createFailure(th2));
        }
    }

    public /* synthetic */ C19839d(Function1 function1, AbstractC22443a abstractC22443a, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(function1, (i11 & 2) != 0 ? AbstractC22465t.m71739b(null, new Function1() { // from class: on.c
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C19839d.m64063d((C22449d) obj);
            }
        }, 1, null) : abstractC22443a);
    }
}
