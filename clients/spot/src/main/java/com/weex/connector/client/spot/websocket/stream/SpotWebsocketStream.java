package com.weex.connector.client.spot.websocket.stream;

import com.weex.connector.client.common.BaseWebSocketClient;
import com.weex.connector.client.common.ClientConfiguration;
import java.util.Map;

public final class SpotWebsocketStream {
    private final BaseWebSocketClient client;

    public SpotWebsocketStream(ClientConfiguration clientConfiguration) {
        this.client = new BaseWebSocketClient(clientConfiguration.getBaseUrl(), clientConfiguration.getTimeoutMillis(), 1500L, () -> Map.of("User-Agent", clientConfiguration.getUserAgent()));
    }

    public void connect() { client.connect(); }
    public void subscribe(String channel) { client.subscribeChannel(channel); }
    public void unsubscribe(String channel) { client.unsubscribeChannel(channel); }
    public Object receive() { return client.receive(); }
    public void close() { client.close(); }

    public void subscribeTicker(String symbol) { subscribe(symbol + "@ticker"); }
    public void subscribeBookTicker(String symbol) { subscribe(symbol + "@bookTicker"); }
    public void subscribeTrades(String symbol) { subscribe(symbol + "@trade"); }
    public void subscribeDepth(String symbol, int level) { subscribe(symbol + "@depth" + level); }
    public void subscribeKline(String symbol, String interval, String priceType) { subscribe(symbol + "@kline_" + interval + "_" + priceType); }
}
