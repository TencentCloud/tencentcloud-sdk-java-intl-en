/*
 * Copyright (c) 2017-2025 Tencent. All Rights Reserved.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *    http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package com.tencentcloudapi.teo.v20220901.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class ZoneConfig extends AbstractModel {

    /**
    * <p>Intelligent acceleration configuration.</p>
    */
    @SerializedName("SmartRouting")
    @Expose
    private SmartRoutingParameters SmartRouting;

    /**
    * <p>Cache expiration time configuration.</p>
    */
    @SerializedName("Cache")
    @Expose
    private CacheConfigParameters Cache;

    /**
    * <p>Browser cache configuration.</p>
    */
    @SerializedName("MaxAge")
    @Expose
    private MaxAgeParameters MaxAge;

    /**
    * <p>Node cache key configuration.</p>
    */
    @SerializedName("CacheKey")
    @Expose
    private CacheKeyConfigParameters CacheKey;

    /**
    * <p>Cache prefresh configuration.</p>
    */
    @SerializedName("CachePrefresh")
    @Expose
    private CachePrefreshParameters CachePrefresh;

    /**
    * <p>Offline cache configuration.</p>
    */
    @SerializedName("OfflineCache")
    @Expose
    private OfflineCacheParameters OfflineCache;

    /**
    * <p>Intelligent compression configuration.</p>
    */
    @SerializedName("Compression")
    @Expose
    private CompressionParameters Compression;

    /**
    * <p>Forced HTTPS redirect configuration for access protocols.</p>
    */
    @SerializedName("ForceRedirectHTTPS")
    @Expose
    private ForceRedirectHTTPSParameters ForceRedirectHTTPS;

    /**
    * <p>HSTS-related configuration.</p>
    */
    @SerializedName("HSTS")
    @Expose
    private HSTSParameters HSTS;

    /**
    * <p>TLS-related configuration.</p>
    */
    @SerializedName("TLSConfig")
    @Expose
    private TLSConfigParameters TLSConfig;

    /**
    * <p>OCSP stapling configuration.</p>
    */
    @SerializedName("OCSPStapling")
    @Expose
    private OCSPStaplingParameters OCSPStapling;

    /**
    * <p>HTTP/2-related configuration.</p>
    */
    @SerializedName("HTTP2")
    @Expose
    private HTTP2Parameters HTTP2;

    /**
    * <p>QUIC access configuration.</p>
    */
    @SerializedName("QUIC")
    @Expose
    private QUICParameters QUIC;

    /**
    * <p>HTTP/2 origin-pull configuration.</p>
    */
    @SerializedName("UpstreamHTTP2")
    @Expose
    private UpstreamHTTP2Parameters UpstreamHTTP2;

    /**
    * <p>IPv6 access configuration.</p>
    */
    @SerializedName("IPv6")
    @Expose
    private IPv6Parameters IPv6;

    /**
    * <p>WebSocket configuration.</p>
    */
    @SerializedName("WebSocket")
    @Expose
    private WebSocketParameters WebSocket;

    /**
    * <p>POST request transmission configuration.</p>
    */
    @SerializedName("PostMaxSize")
    @Expose
    private PostMaxSizeParameters PostMaxSize;

    /**
    * <p>Client IP origin-pull request header configuration.</p>
    */
    @SerializedName("ClientIPHeader")
    @Expose
    private ClientIPHeaderParameters ClientIPHeader;

    /**
    * <p>Configuration of whether to include the region information of the client IP during origin-pull.</p>
    */
    @SerializedName("ClientIPCountry")
    @Expose
    private ClientIPCountryParameters ClientIPCountry;

    /**
    * <p>gRPC protocol support configuration.</p>
    */
    @SerializedName("Grpc")
    @Expose
    private GrpcParameters Grpc;

    /**
    * <p>Network error logging configuration.</p>
    */
    @SerializedName("NetworkErrorLogging")
    @Expose
    private NetworkErrorLoggingParameters NetworkErrorLogging;

    /**
    * <p>Acceleration optimization configuration for the Chinese mainland.</p>
    */
    @SerializedName("AccelerateMainland")
    @Expose
    private AccelerateMainlandParameters AccelerateMainland;

    /**
    * <p>Standard Debug configuration.</p>
    */
    @SerializedName("StandardDebug")
    @Expose
    private StandardDebugParameters StandardDebug;

    /**
    * <p>URL normalization configuration.</p>
    */
    @SerializedName("URLNormalization")
    @Expose
    private URLNormalizationParameters URLNormalization;

    /**
     * Get <p>Intelligent acceleration configuration.</p> 
     * @return SmartRouting <p>Intelligent acceleration configuration.</p>
     */
    public SmartRoutingParameters getSmartRouting() {
        return this.SmartRouting;
    }

    /**
     * Set <p>Intelligent acceleration configuration.</p>
     * @param SmartRouting <p>Intelligent acceleration configuration.</p>
     */
    public void setSmartRouting(SmartRoutingParameters SmartRouting) {
        this.SmartRouting = SmartRouting;
    }

    /**
     * Get <p>Cache expiration time configuration.</p> 
     * @return Cache <p>Cache expiration time configuration.</p>
     */
    public CacheConfigParameters getCache() {
        return this.Cache;
    }

    /**
     * Set <p>Cache expiration time configuration.</p>
     * @param Cache <p>Cache expiration time configuration.</p>
     */
    public void setCache(CacheConfigParameters Cache) {
        this.Cache = Cache;
    }

    /**
     * Get <p>Browser cache configuration.</p> 
     * @return MaxAge <p>Browser cache configuration.</p>
     */
    public MaxAgeParameters getMaxAge() {
        return this.MaxAge;
    }

    /**
     * Set <p>Browser cache configuration.</p>
     * @param MaxAge <p>Browser cache configuration.</p>
     */
    public void setMaxAge(MaxAgeParameters MaxAge) {
        this.MaxAge = MaxAge;
    }

    /**
     * Get <p>Node cache key configuration.</p> 
     * @return CacheKey <p>Node cache key configuration.</p>
     */
    public CacheKeyConfigParameters getCacheKey() {
        return this.CacheKey;
    }

    /**
     * Set <p>Node cache key configuration.</p>
     * @param CacheKey <p>Node cache key configuration.</p>
     */
    public void setCacheKey(CacheKeyConfigParameters CacheKey) {
        this.CacheKey = CacheKey;
    }

    /**
     * Get <p>Cache prefresh configuration.</p> 
     * @return CachePrefresh <p>Cache prefresh configuration.</p>
     */
    public CachePrefreshParameters getCachePrefresh() {
        return this.CachePrefresh;
    }

    /**
     * Set <p>Cache prefresh configuration.</p>
     * @param CachePrefresh <p>Cache prefresh configuration.</p>
     */
    public void setCachePrefresh(CachePrefreshParameters CachePrefresh) {
        this.CachePrefresh = CachePrefresh;
    }

    /**
     * Get <p>Offline cache configuration.</p> 
     * @return OfflineCache <p>Offline cache configuration.</p>
     */
    public OfflineCacheParameters getOfflineCache() {
        return this.OfflineCache;
    }

    /**
     * Set <p>Offline cache configuration.</p>
     * @param OfflineCache <p>Offline cache configuration.</p>
     */
    public void setOfflineCache(OfflineCacheParameters OfflineCache) {
        this.OfflineCache = OfflineCache;
    }

    /**
     * Get <p>Intelligent compression configuration.</p> 
     * @return Compression <p>Intelligent compression configuration.</p>
     */
    public CompressionParameters getCompression() {
        return this.Compression;
    }

    /**
     * Set <p>Intelligent compression configuration.</p>
     * @param Compression <p>Intelligent compression configuration.</p>
     */
    public void setCompression(CompressionParameters Compression) {
        this.Compression = Compression;
    }

    /**
     * Get <p>Forced HTTPS redirect configuration for access protocols.</p> 
     * @return ForceRedirectHTTPS <p>Forced HTTPS redirect configuration for access protocols.</p>
     */
    public ForceRedirectHTTPSParameters getForceRedirectHTTPS() {
        return this.ForceRedirectHTTPS;
    }

    /**
     * Set <p>Forced HTTPS redirect configuration for access protocols.</p>
     * @param ForceRedirectHTTPS <p>Forced HTTPS redirect configuration for access protocols.</p>
     */
    public void setForceRedirectHTTPS(ForceRedirectHTTPSParameters ForceRedirectHTTPS) {
        this.ForceRedirectHTTPS = ForceRedirectHTTPS;
    }

    /**
     * Get <p>HSTS-related configuration.</p> 
     * @return HSTS <p>HSTS-related configuration.</p>
     */
    public HSTSParameters getHSTS() {
        return this.HSTS;
    }

    /**
     * Set <p>HSTS-related configuration.</p>
     * @param HSTS <p>HSTS-related configuration.</p>
     */
    public void setHSTS(HSTSParameters HSTS) {
        this.HSTS = HSTS;
    }

    /**
     * Get <p>TLS-related configuration.</p> 
     * @return TLSConfig <p>TLS-related configuration.</p>
     */
    public TLSConfigParameters getTLSConfig() {
        return this.TLSConfig;
    }

    /**
     * Set <p>TLS-related configuration.</p>
     * @param TLSConfig <p>TLS-related configuration.</p>
     */
    public void setTLSConfig(TLSConfigParameters TLSConfig) {
        this.TLSConfig = TLSConfig;
    }

    /**
     * Get <p>OCSP stapling configuration.</p> 
     * @return OCSPStapling <p>OCSP stapling configuration.</p>
     */
    public OCSPStaplingParameters getOCSPStapling() {
        return this.OCSPStapling;
    }

    /**
     * Set <p>OCSP stapling configuration.</p>
     * @param OCSPStapling <p>OCSP stapling configuration.</p>
     */
    public void setOCSPStapling(OCSPStaplingParameters OCSPStapling) {
        this.OCSPStapling = OCSPStapling;
    }

    /**
     * Get <p>HTTP/2-related configuration.</p> 
     * @return HTTP2 <p>HTTP/2-related configuration.</p>
     */
    public HTTP2Parameters getHTTP2() {
        return this.HTTP2;
    }

    /**
     * Set <p>HTTP/2-related configuration.</p>
     * @param HTTP2 <p>HTTP/2-related configuration.</p>
     */
    public void setHTTP2(HTTP2Parameters HTTP2) {
        this.HTTP2 = HTTP2;
    }

    /**
     * Get <p>QUIC access configuration.</p> 
     * @return QUIC <p>QUIC access configuration.</p>
     */
    public QUICParameters getQUIC() {
        return this.QUIC;
    }

    /**
     * Set <p>QUIC access configuration.</p>
     * @param QUIC <p>QUIC access configuration.</p>
     */
    public void setQUIC(QUICParameters QUIC) {
        this.QUIC = QUIC;
    }

    /**
     * Get <p>HTTP/2 origin-pull configuration.</p> 
     * @return UpstreamHTTP2 <p>HTTP/2 origin-pull configuration.</p>
     */
    public UpstreamHTTP2Parameters getUpstreamHTTP2() {
        return this.UpstreamHTTP2;
    }

    /**
     * Set <p>HTTP/2 origin-pull configuration.</p>
     * @param UpstreamHTTP2 <p>HTTP/2 origin-pull configuration.</p>
     */
    public void setUpstreamHTTP2(UpstreamHTTP2Parameters UpstreamHTTP2) {
        this.UpstreamHTTP2 = UpstreamHTTP2;
    }

    /**
     * Get <p>IPv6 access configuration.</p> 
     * @return IPv6 <p>IPv6 access configuration.</p>
     */
    public IPv6Parameters getIPv6() {
        return this.IPv6;
    }

    /**
     * Set <p>IPv6 access configuration.</p>
     * @param IPv6 <p>IPv6 access configuration.</p>
     */
    public void setIPv6(IPv6Parameters IPv6) {
        this.IPv6 = IPv6;
    }

    /**
     * Get <p>WebSocket configuration.</p> 
     * @return WebSocket <p>WebSocket configuration.</p>
     */
    public WebSocketParameters getWebSocket() {
        return this.WebSocket;
    }

    /**
     * Set <p>WebSocket configuration.</p>
     * @param WebSocket <p>WebSocket configuration.</p>
     */
    public void setWebSocket(WebSocketParameters WebSocket) {
        this.WebSocket = WebSocket;
    }

    /**
     * Get <p>POST request transmission configuration.</p> 
     * @return PostMaxSize <p>POST request transmission configuration.</p>
     */
    public PostMaxSizeParameters getPostMaxSize() {
        return this.PostMaxSize;
    }

    /**
     * Set <p>POST request transmission configuration.</p>
     * @param PostMaxSize <p>POST request transmission configuration.</p>
     */
    public void setPostMaxSize(PostMaxSizeParameters PostMaxSize) {
        this.PostMaxSize = PostMaxSize;
    }

    /**
     * Get <p>Client IP origin-pull request header configuration.</p> 
     * @return ClientIPHeader <p>Client IP origin-pull request header configuration.</p>
     */
    public ClientIPHeaderParameters getClientIPHeader() {
        return this.ClientIPHeader;
    }

    /**
     * Set <p>Client IP origin-pull request header configuration.</p>
     * @param ClientIPHeader <p>Client IP origin-pull request header configuration.</p>
     */
    public void setClientIPHeader(ClientIPHeaderParameters ClientIPHeader) {
        this.ClientIPHeader = ClientIPHeader;
    }

    /**
     * Get <p>Configuration of whether to include the region information of the client IP during origin-pull.</p> 
     * @return ClientIPCountry <p>Configuration of whether to include the region information of the client IP during origin-pull.</p>
     */
    public ClientIPCountryParameters getClientIPCountry() {
        return this.ClientIPCountry;
    }

    /**
     * Set <p>Configuration of whether to include the region information of the client IP during origin-pull.</p>
     * @param ClientIPCountry <p>Configuration of whether to include the region information of the client IP during origin-pull.</p>
     */
    public void setClientIPCountry(ClientIPCountryParameters ClientIPCountry) {
        this.ClientIPCountry = ClientIPCountry;
    }

    /**
     * Get <p>gRPC protocol support configuration.</p> 
     * @return Grpc <p>gRPC protocol support configuration.</p>
     */
    public GrpcParameters getGrpc() {
        return this.Grpc;
    }

    /**
     * Set <p>gRPC protocol support configuration.</p>
     * @param Grpc <p>gRPC protocol support configuration.</p>
     */
    public void setGrpc(GrpcParameters Grpc) {
        this.Grpc = Grpc;
    }

    /**
     * Get <p>Network error logging configuration.</p> 
     * @return NetworkErrorLogging <p>Network error logging configuration.</p>
     */
    public NetworkErrorLoggingParameters getNetworkErrorLogging() {
        return this.NetworkErrorLogging;
    }

    /**
     * Set <p>Network error logging configuration.</p>
     * @param NetworkErrorLogging <p>Network error logging configuration.</p>
     */
    public void setNetworkErrorLogging(NetworkErrorLoggingParameters NetworkErrorLogging) {
        this.NetworkErrorLogging = NetworkErrorLogging;
    }

    /**
     * Get <p>Acceleration optimization configuration for the Chinese mainland.</p> 
     * @return AccelerateMainland <p>Acceleration optimization configuration for the Chinese mainland.</p>
     */
    public AccelerateMainlandParameters getAccelerateMainland() {
        return this.AccelerateMainland;
    }

    /**
     * Set <p>Acceleration optimization configuration for the Chinese mainland.</p>
     * @param AccelerateMainland <p>Acceleration optimization configuration for the Chinese mainland.</p>
     */
    public void setAccelerateMainland(AccelerateMainlandParameters AccelerateMainland) {
        this.AccelerateMainland = AccelerateMainland;
    }

    /**
     * Get <p>Standard Debug configuration.</p> 
     * @return StandardDebug <p>Standard Debug configuration.</p>
     */
    public StandardDebugParameters getStandardDebug() {
        return this.StandardDebug;
    }

    /**
     * Set <p>Standard Debug configuration.</p>
     * @param StandardDebug <p>Standard Debug configuration.</p>
     */
    public void setStandardDebug(StandardDebugParameters StandardDebug) {
        this.StandardDebug = StandardDebug;
    }

    /**
     * Get <p>URL normalization configuration.</p> 
     * @return URLNormalization <p>URL normalization configuration.</p>
     */
    public URLNormalizationParameters getURLNormalization() {
        return this.URLNormalization;
    }

    /**
     * Set <p>URL normalization configuration.</p>
     * @param URLNormalization <p>URL normalization configuration.</p>
     */
    public void setURLNormalization(URLNormalizationParameters URLNormalization) {
        this.URLNormalization = URLNormalization;
    }

    public ZoneConfig() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ZoneConfig(ZoneConfig source) {
        if (source.SmartRouting != null) {
            this.SmartRouting = new SmartRoutingParameters(source.SmartRouting);
        }
        if (source.Cache != null) {
            this.Cache = new CacheConfigParameters(source.Cache);
        }
        if (source.MaxAge != null) {
            this.MaxAge = new MaxAgeParameters(source.MaxAge);
        }
        if (source.CacheKey != null) {
            this.CacheKey = new CacheKeyConfigParameters(source.CacheKey);
        }
        if (source.CachePrefresh != null) {
            this.CachePrefresh = new CachePrefreshParameters(source.CachePrefresh);
        }
        if (source.OfflineCache != null) {
            this.OfflineCache = new OfflineCacheParameters(source.OfflineCache);
        }
        if (source.Compression != null) {
            this.Compression = new CompressionParameters(source.Compression);
        }
        if (source.ForceRedirectHTTPS != null) {
            this.ForceRedirectHTTPS = new ForceRedirectHTTPSParameters(source.ForceRedirectHTTPS);
        }
        if (source.HSTS != null) {
            this.HSTS = new HSTSParameters(source.HSTS);
        }
        if (source.TLSConfig != null) {
            this.TLSConfig = new TLSConfigParameters(source.TLSConfig);
        }
        if (source.OCSPStapling != null) {
            this.OCSPStapling = new OCSPStaplingParameters(source.OCSPStapling);
        }
        if (source.HTTP2 != null) {
            this.HTTP2 = new HTTP2Parameters(source.HTTP2);
        }
        if (source.QUIC != null) {
            this.QUIC = new QUICParameters(source.QUIC);
        }
        if (source.UpstreamHTTP2 != null) {
            this.UpstreamHTTP2 = new UpstreamHTTP2Parameters(source.UpstreamHTTP2);
        }
        if (source.IPv6 != null) {
            this.IPv6 = new IPv6Parameters(source.IPv6);
        }
        if (source.WebSocket != null) {
            this.WebSocket = new WebSocketParameters(source.WebSocket);
        }
        if (source.PostMaxSize != null) {
            this.PostMaxSize = new PostMaxSizeParameters(source.PostMaxSize);
        }
        if (source.ClientIPHeader != null) {
            this.ClientIPHeader = new ClientIPHeaderParameters(source.ClientIPHeader);
        }
        if (source.ClientIPCountry != null) {
            this.ClientIPCountry = new ClientIPCountryParameters(source.ClientIPCountry);
        }
        if (source.Grpc != null) {
            this.Grpc = new GrpcParameters(source.Grpc);
        }
        if (source.NetworkErrorLogging != null) {
            this.NetworkErrorLogging = new NetworkErrorLoggingParameters(source.NetworkErrorLogging);
        }
        if (source.AccelerateMainland != null) {
            this.AccelerateMainland = new AccelerateMainlandParameters(source.AccelerateMainland);
        }
        if (source.StandardDebug != null) {
            this.StandardDebug = new StandardDebugParameters(source.StandardDebug);
        }
        if (source.URLNormalization != null) {
            this.URLNormalization = new URLNormalizationParameters(source.URLNormalization);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamObj(map, prefix + "SmartRouting.", this.SmartRouting);
        this.setParamObj(map, prefix + "Cache.", this.Cache);
        this.setParamObj(map, prefix + "MaxAge.", this.MaxAge);
        this.setParamObj(map, prefix + "CacheKey.", this.CacheKey);
        this.setParamObj(map, prefix + "CachePrefresh.", this.CachePrefresh);
        this.setParamObj(map, prefix + "OfflineCache.", this.OfflineCache);
        this.setParamObj(map, prefix + "Compression.", this.Compression);
        this.setParamObj(map, prefix + "ForceRedirectHTTPS.", this.ForceRedirectHTTPS);
        this.setParamObj(map, prefix + "HSTS.", this.HSTS);
        this.setParamObj(map, prefix + "TLSConfig.", this.TLSConfig);
        this.setParamObj(map, prefix + "OCSPStapling.", this.OCSPStapling);
        this.setParamObj(map, prefix + "HTTP2.", this.HTTP2);
        this.setParamObj(map, prefix + "QUIC.", this.QUIC);
        this.setParamObj(map, prefix + "UpstreamHTTP2.", this.UpstreamHTTP2);
        this.setParamObj(map, prefix + "IPv6.", this.IPv6);
        this.setParamObj(map, prefix + "WebSocket.", this.WebSocket);
        this.setParamObj(map, prefix + "PostMaxSize.", this.PostMaxSize);
        this.setParamObj(map, prefix + "ClientIPHeader.", this.ClientIPHeader);
        this.setParamObj(map, prefix + "ClientIPCountry.", this.ClientIPCountry);
        this.setParamObj(map, prefix + "Grpc.", this.Grpc);
        this.setParamObj(map, prefix + "NetworkErrorLogging.", this.NetworkErrorLogging);
        this.setParamObj(map, prefix + "AccelerateMainland.", this.AccelerateMainland);
        this.setParamObj(map, prefix + "StandardDebug.", this.StandardDebug);
        this.setParamObj(map, prefix + "URLNormalization.", this.URLNormalization);

    }
}

