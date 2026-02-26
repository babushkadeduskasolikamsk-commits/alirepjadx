package kotlinx.serialization.json.internal;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.DeepRecursiveFunction;
import kotlin.DeepRecursiveKt;
import kotlin.KotlinNothingValueException;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.C18668a;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import va0.C22450e;
import va0.C22466u;

/* loaded from: classes3.dex */
public final class JsonTreeReader {

    /* renamed from: a */
    public final AbstractC18669a f54180a;

    /* renamed from: b */
    public final boolean f54181b;

    /* renamed from: c */
    public final boolean f54182c;

    /* renamed from: d */
    public int f54183d;

    public JsonTreeReader(C22450e configuration, AbstractC18669a lexer) {
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        Intrinsics.checkNotNullParameter(lexer, "lexer");
        this.f54180a = lexer;
        this.f54181b = configuration.m71693q();
        this.f54182c = configuration.m71680d();
    }

    /* renamed from: e */
    public final JsonElement m59982e() {
        byte bMo59997F = this.f54180a.mo59997F();
        if (bMo59997F == 1) {
            return m59987j(true);
        }
        if (bMo59997F == 0) {
            return m59987j(false);
        }
        if (bMo59997F == 6) {
            int i11 = this.f54183d + 1;
            this.f54183d = i11;
            this.f54183d--;
            return i11 == 200 ? m59984g() : m59986i();
        }
        if (bMo59997F == 8) {
            return m59983f();
        }
        AbstractC18669a.m59990x(this.f54180a, "Cannot read Json element because of unexpected " + AbstractC18671b.m60046c(bMo59997F), 0, null, 6, null);
        throw new KotlinNothingValueException();
    }

    /* renamed from: f */
    public final JsonElement m59983f() {
        byte bMo60017j = this.f54180a.mo60017j();
        if (this.f54180a.mo59997F() == 4) {
            AbstractC18669a.m59990x(this.f54180a, "Unexpected leading comma", 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
        ArrayList arrayList = new ArrayList();
        while (this.f54180a.mo60012e()) {
            arrayList.add(m59982e());
            bMo60017j = this.f54180a.mo60017j();
            if (bMo60017j != 4) {
                AbstractC18669a abstractC18669a = this.f54180a;
                boolean z11 = bMo60017j == 9;
                int i11 = abstractC18669a.f54184a;
                if (!z11) {
                    AbstractC18669a.m59990x(abstractC18669a, "Expected end of the array or comma", i11, null, 4, null);
                    throw new KotlinNothingValueException();
                }
            }
        }
        if (bMo60017j == 8) {
            this.f54180a.m60018k((byte) 9);
        } else if (bMo60017j == 4) {
            if (!this.f54182c) {
                AbstractC18717y.m60256h(this.f54180a, "array");
                throw new KotlinNothingValueException();
            }
            this.f54180a.m60018k((byte) 9);
        }
        return new JsonArray(arrayList);
    }

    /* renamed from: g */
    public final JsonElement m59984g() {
        return (JsonElement) DeepRecursiveKt.invoke(new DeepRecursiveFunction(new JsonTreeReader$readDeepRecursive$1(this, null)), Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x0096 -> B:27:0x00a0). Please report as a decompilation issue!!! */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m59985h(kotlin.DeepRecursiveScope r20, kotlin.coroutines.Continuation r21) {
        /*
            Method dump skipped, instructions count: 255
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.serialization.json.internal.JsonTreeReader.m59985h(kotlin.DeepRecursiveScope, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: i */
    public final JsonElement m59986i() {
        byte bM60018k = this.f54180a.m60018k((byte) 6);
        if (this.f54180a.mo59997F() == 4) {
            AbstractC18669a.m59990x(this.f54180a, "Unexpected leading comma", 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        while (true) {
            if (!this.f54180a.mo60012e()) {
                break;
            }
            String strM60023q = this.f54181b ? this.f54180a.m60023q() : this.f54180a.m60021o();
            this.f54180a.m60018k((byte) 5);
            linkedHashMap.put(strM60023q, m59982e());
            bM60018k = this.f54180a.mo60017j();
            if (bM60018k != 4) {
                if (bM60018k != 7) {
                    AbstractC18669a.m59990x(this.f54180a, "Expected end of the object or comma", 0, null, 6, null);
                    throw new KotlinNothingValueException();
                }
            }
        }
        if (bM60018k == 6) {
            this.f54180a.m60018k((byte) 7);
        } else if (bM60018k == 4) {
            if (!this.f54182c) {
                AbstractC18717y.m60257i(this.f54180a, null, 1, null);
                throw new KotlinNothingValueException();
            }
            this.f54180a.m60018k((byte) 7);
        }
        return new JsonObject(linkedHashMap);
    }

    /* renamed from: j */
    public final JsonPrimitive m59987j(boolean z11) {
        String strM60023q = (this.f54181b || !z11) ? this.f54180a.m60023q() : this.f54180a.m60021o();
        return (z11 || !Intrinsics.areEqual(strM60023q, "null")) ? new C22466u(strM60023q, z11, null, 4, null) : C18668a.INSTANCE;
    }
}
