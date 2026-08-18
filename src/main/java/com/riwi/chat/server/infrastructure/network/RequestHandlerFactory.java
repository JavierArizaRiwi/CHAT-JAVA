package com.riwi.chat.server.infrastructure.network;

import com.riwi.chat.shared.RequestType;
import java.util.Map;

/**
 * Factory: selecciona el handler según el tipo de solicitud.
 */
public class RequestHandlerFactory {
    private final Map<RequestType, RequestHandler> handlers;

    public RequestHandlerFactory(Map<RequestType, RequestHandler> handlers) {
        this.handlers = Map.copyOf(handlers);
    }

    public RequestHandler get(RequestType type) {
        RequestHandler handler = handlers.get(type);
        if (handler == null) {
            throw new IllegalArgumentException("Solicitud no soportada.");
        }
        return handler;
    }
}
