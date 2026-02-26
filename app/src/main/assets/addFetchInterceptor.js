if (window.originFetch == null) {
    window.originFetch = window.fetch, window.fetch = function (e, t) {
        if (!window.AerWebViewBridge.isAliexpressUrl(e)) return originFetch.apply(this, arguments); {
            let r = generateUUID();
            return e = e + "(~)" + r + "(~)", window.AerWebViewBridge.saveFetchRequest(r, JSON.stringify(t)), originFetch.apply(this, arguments)
        }
    };
    let headers = {};
    XMLHttpRequest.prototype.reallySetRequestHeader = XMLHttpRequest.prototype.setRequestHeader, XMLHttpRequest.prototype.setRequestHeader = function (e, t) {
        headers = {
            ...headers,
            [e]: t
        }, this.reallySetRequestHeader(e, t)
    }, XMLHttpRequest.prototype.reallyOpen = XMLHttpRequest.prototype.open;
    let method = "";
    requestID = generateUUID(), XMLHttpRequest.prototype.open = function (e, t, r, i, s) {
        window.AerWebViewBridge.isAliexpressUrl(t) ? (method = e, this.reallyOpen(e, t + "(~)" + requestID + "(~)", r, i, s)) : this.reallyOpen(e, t, r, i, s)
    }, XMLHttpRequest.prototype.reallySend = XMLHttpRequest.prototype.send, XMLHttpRequest.prototype.send = function (e) {
        window.AerWebViewBridge.saveXhrRequest(requestID, method, e, JSON.stringify(headers)), this.reallySend(e)
    }
}
