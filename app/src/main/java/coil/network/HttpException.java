package coil.network;

import kotlin.Metadata;
import okhttp3.C19687a0;
import org.jetbrains.annotations.NotNull;

@Metadata(m57990d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, m57991d2 = {"Lcoil/network/HttpException;", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", "Lokhttp3/a0;", "response", "<init>", "(Lokhttp3/a0;)V", "Lokhttp3/a0;", "getResponse", "()Lokhttp3/a0;", "coil-base_release"}, m57992k = 1, m57993mv = {1, 7, 1}, m57995xi = 48)
/* loaded from: classes3.dex */
public final class HttpException extends RuntimeException {

    @NotNull
    private final C19687a0 response;

    public HttpException(@NotNull C19687a0 c19687a0) {
        super("HTTP " + c19687a0.m62863g() + ": " + c19687a0.m62869s());
        this.response = c19687a0;
    }

    @NotNull
    public final C19687a0 getResponse() {
        return this.response;
    }
}
