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
package com.tencentcloudapi.cngw.v20230418.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class KongRoutePreview extends AbstractModel {

    /**
    * <p>Service ID.</p>
    */
    @SerializedName("ID")
    @Expose
    private String ID;

    /**
    * <p>Service name.</p>
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * <p>List of request methods.</p>
    */
    @SerializedName("Methods")
    @Expose
    private String [] Methods;

    /**
    * <p>List of route Paths.</p>
    */
    @SerializedName("Paths")
    @Expose
    private String [] Paths;

    /**
    * <p>List of route Hosts.</p>
    */
    @SerializedName("Hosts")
    @Expose
    private String [] Hosts;

    /**
    * <p>Protocol list.</p>
    */
    @SerializedName("Protocols")
    @Expose
    private String [] Protocols;

    /**
    * <p>Whether to retain the Host header.</p>
    */
    @SerializedName("PreserveHost")
    @Expose
    private Boolean PreserveHost;

    /**
    * <p>HTTPS redirect status code.</p>
    */
    @SerializedName("HttpsRedirectStatusCode")
    @Expose
    private Long HttpsRedirectStatusCode;

    /**
    * <p>Whether to remove the path prefix.</p>
    */
    @SerializedName("StripPath")
    @Expose
    private Boolean StripPath;

    /**
    * <p>Creation time.</p>
    */
    @SerializedName("CreatedTime")
    @Expose
    private String CreatedTime;

    /**
    * <p>Force https redirect.</p>
    */
    @SerializedName("ForceHttps")
    @Expose
    private Boolean ForceHttps;

    /**
    * <p>Service name.</p>
    */
    @SerializedName("ServiceName")
    @Expose
    private String ServiceName;

    /**
    * <p>Service ID.</p>
    */
    @SerializedName("ServiceID")
    @Expose
    private String ServiceID;

    /**
    * <p>Destination port.</p>
    */
    @SerializedName("DestinationPorts")
    @Expose
    private Long [] DestinationPorts;

    /**
    * <p>headers</p>
    */
    @SerializedName("Headers")
    @Expose
    private KVMapping [] Headers;

    /**
    * <p>Whether to cache the request body. Default value: true.</p>
    */
    @SerializedName("RequestBuffering")
    @Expose
    private Boolean RequestBuffering;

    /**
    * <p>Whether to cache the response body. Default value: true.</p>
    */
    @SerializedName("ResponseBuffering")
    @Expose
    private Boolean ResponseBuffering;

    /**
    * <p>Regular expression priority.</p>
    */
    @SerializedName("RegexPriority")
    @Expose
    private Long RegexPriority;

    /**
    * <p>Query string parameter.</p>
    */
    @SerializedName("QueryStringParameters")
    @Expose
    private KVMapping [] QueryStringParameters;

    /**
    * <p>Route source.</p>
    */
    @SerializedName("RouteSource")
    @Expose
    private String RouteSource;

    /**
    * <p>Business tags bound to the user (route/service tag grouping capability, excluding Kong internal tags). If no tags are bound, this field is an empty array or is not returned. Associated requirement: Route/service tag grouping management.</p>
    */
    @SerializedName("Tags")
    @Expose
    private KongUserTagKV [] Tags;

    /**
    * <p>Timeout period, in milliseconds.</p>
    */
    @SerializedName("Timeout")
    @Expose
    private Long Timeout;

    /**
    * <p>Source of the route timeout configuration.</p>
    */
    @SerializedName("TimeoutSource")
    @Expose
    private String TimeoutSource;

    /**
     * Get <p>Service ID.</p> 
     * @return ID <p>Service ID.</p>
     */
    public String getID() {
        return this.ID;
    }

    /**
     * Set <p>Service ID.</p>
     * @param ID <p>Service ID.</p>
     */
    public void setID(String ID) {
        this.ID = ID;
    }

    /**
     * Get <p>Service name.</p> 
     * @return Name <p>Service name.</p>
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Set <p>Service name.</p>
     * @param Name <p>Service name.</p>
     */
    public void setName(String Name) {
        this.Name = Name;
    }

    /**
     * Get <p>List of request methods.</p> 
     * @return Methods <p>List of request methods.</p>
     */
    public String [] getMethods() {
        return this.Methods;
    }

    /**
     * Set <p>List of request methods.</p>
     * @param Methods <p>List of request methods.</p>
     */
    public void setMethods(String [] Methods) {
        this.Methods = Methods;
    }

    /**
     * Get <p>List of route Paths.</p> 
     * @return Paths <p>List of route Paths.</p>
     */
    public String [] getPaths() {
        return this.Paths;
    }

    /**
     * Set <p>List of route Paths.</p>
     * @param Paths <p>List of route Paths.</p>
     */
    public void setPaths(String [] Paths) {
        this.Paths = Paths;
    }

    /**
     * Get <p>List of route Hosts.</p> 
     * @return Hosts <p>List of route Hosts.</p>
     */
    public String [] getHosts() {
        return this.Hosts;
    }

    /**
     * Set <p>List of route Hosts.</p>
     * @param Hosts <p>List of route Hosts.</p>
     */
    public void setHosts(String [] Hosts) {
        this.Hosts = Hosts;
    }

    /**
     * Get <p>Protocol list.</p> 
     * @return Protocols <p>Protocol list.</p>
     */
    public String [] getProtocols() {
        return this.Protocols;
    }

    /**
     * Set <p>Protocol list.</p>
     * @param Protocols <p>Protocol list.</p>
     */
    public void setProtocols(String [] Protocols) {
        this.Protocols = Protocols;
    }

    /**
     * Get <p>Whether to retain the Host header.</p> 
     * @return PreserveHost <p>Whether to retain the Host header.</p>
     */
    public Boolean getPreserveHost() {
        return this.PreserveHost;
    }

    /**
     * Set <p>Whether to retain the Host header.</p>
     * @param PreserveHost <p>Whether to retain the Host header.</p>
     */
    public void setPreserveHost(Boolean PreserveHost) {
        this.PreserveHost = PreserveHost;
    }

    /**
     * Get <p>HTTPS redirect status code.</p> 
     * @return HttpsRedirectStatusCode <p>HTTPS redirect status code.</p>
     */
    public Long getHttpsRedirectStatusCode() {
        return this.HttpsRedirectStatusCode;
    }

    /**
     * Set <p>HTTPS redirect status code.</p>
     * @param HttpsRedirectStatusCode <p>HTTPS redirect status code.</p>
     */
    public void setHttpsRedirectStatusCode(Long HttpsRedirectStatusCode) {
        this.HttpsRedirectStatusCode = HttpsRedirectStatusCode;
    }

    /**
     * Get <p>Whether to remove the path prefix.</p> 
     * @return StripPath <p>Whether to remove the path prefix.</p>
     */
    public Boolean getStripPath() {
        return this.StripPath;
    }

    /**
     * Set <p>Whether to remove the path prefix.</p>
     * @param StripPath <p>Whether to remove the path prefix.</p>
     */
    public void setStripPath(Boolean StripPath) {
        this.StripPath = StripPath;
    }

    /**
     * Get <p>Creation time.</p> 
     * @return CreatedTime <p>Creation time.</p>
     */
    public String getCreatedTime() {
        return this.CreatedTime;
    }

    /**
     * Set <p>Creation time.</p>
     * @param CreatedTime <p>Creation time.</p>
     */
    public void setCreatedTime(String CreatedTime) {
        this.CreatedTime = CreatedTime;
    }

    /**
     * Get <p>Force https redirect.</p> 
     * @return ForceHttps <p>Force https redirect.</p>
     * @deprecated
     */
    @Deprecated
    public Boolean getForceHttps() {
        return this.ForceHttps;
    }

    /**
     * Set <p>Force https redirect.</p>
     * @param ForceHttps <p>Force https redirect.</p>
     * @deprecated
     */
    @Deprecated
    public void setForceHttps(Boolean ForceHttps) {
        this.ForceHttps = ForceHttps;
    }

    /**
     * Get <p>Service name.</p> 
     * @return ServiceName <p>Service name.</p>
     */
    public String getServiceName() {
        return this.ServiceName;
    }

    /**
     * Set <p>Service name.</p>
     * @param ServiceName <p>Service name.</p>
     */
    public void setServiceName(String ServiceName) {
        this.ServiceName = ServiceName;
    }

    /**
     * Get <p>Service ID.</p> 
     * @return ServiceID <p>Service ID.</p>
     */
    public String getServiceID() {
        return this.ServiceID;
    }

    /**
     * Set <p>Service ID.</p>
     * @param ServiceID <p>Service ID.</p>
     */
    public void setServiceID(String ServiceID) {
        this.ServiceID = ServiceID;
    }

    /**
     * Get <p>Destination port.</p> 
     * @return DestinationPorts <p>Destination port.</p>
     */
    public Long [] getDestinationPorts() {
        return this.DestinationPorts;
    }

    /**
     * Set <p>Destination port.</p>
     * @param DestinationPorts <p>Destination port.</p>
     */
    public void setDestinationPorts(Long [] DestinationPorts) {
        this.DestinationPorts = DestinationPorts;
    }

    /**
     * Get <p>headers</p> 
     * @return Headers <p>headers</p>
     */
    public KVMapping [] getHeaders() {
        return this.Headers;
    }

    /**
     * Set <p>headers</p>
     * @param Headers <p>headers</p>
     */
    public void setHeaders(KVMapping [] Headers) {
        this.Headers = Headers;
    }

    /**
     * Get <p>Whether to cache the request body. Default value: true.</p> 
     * @return RequestBuffering <p>Whether to cache the request body. Default value: true.</p>
     */
    public Boolean getRequestBuffering() {
        return this.RequestBuffering;
    }

    /**
     * Set <p>Whether to cache the request body. Default value: true.</p>
     * @param RequestBuffering <p>Whether to cache the request body. Default value: true.</p>
     */
    public void setRequestBuffering(Boolean RequestBuffering) {
        this.RequestBuffering = RequestBuffering;
    }

    /**
     * Get <p>Whether to cache the response body. Default value: true.</p> 
     * @return ResponseBuffering <p>Whether to cache the response body. Default value: true.</p>
     */
    public Boolean getResponseBuffering() {
        return this.ResponseBuffering;
    }

    /**
     * Set <p>Whether to cache the response body. Default value: true.</p>
     * @param ResponseBuffering <p>Whether to cache the response body. Default value: true.</p>
     */
    public void setResponseBuffering(Boolean ResponseBuffering) {
        this.ResponseBuffering = ResponseBuffering;
    }

    /**
     * Get <p>Regular expression priority.</p> 
     * @return RegexPriority <p>Regular expression priority.</p>
     */
    public Long getRegexPriority() {
        return this.RegexPriority;
    }

    /**
     * Set <p>Regular expression priority.</p>
     * @param RegexPriority <p>Regular expression priority.</p>
     */
    public void setRegexPriority(Long RegexPriority) {
        this.RegexPriority = RegexPriority;
    }

    /**
     * Get <p>Query string parameter.</p> 
     * @return QueryStringParameters <p>Query string parameter.</p>
     */
    public KVMapping [] getQueryStringParameters() {
        return this.QueryStringParameters;
    }

    /**
     * Set <p>Query string parameter.</p>
     * @param QueryStringParameters <p>Query string parameter.</p>
     */
    public void setQueryStringParameters(KVMapping [] QueryStringParameters) {
        this.QueryStringParameters = QueryStringParameters;
    }

    /**
     * Get <p>Route source.</p> 
     * @return RouteSource <p>Route source.</p>
     */
    public String getRouteSource() {
        return this.RouteSource;
    }

    /**
     * Set <p>Route source.</p>
     * @param RouteSource <p>Route source.</p>
     */
    public void setRouteSource(String RouteSource) {
        this.RouteSource = RouteSource;
    }

    /**
     * Get <p>Business tags bound to the user (route/service tag grouping capability, excluding Kong internal tags). If no tags are bound, this field is an empty array or is not returned. Associated requirement: Route/service tag grouping management.</p> 
     * @return Tags <p>Business tags bound to the user (route/service tag grouping capability, excluding Kong internal tags). If no tags are bound, this field is an empty array or is not returned. Associated requirement: Route/service tag grouping management.</p>
     */
    public KongUserTagKV [] getTags() {
        return this.Tags;
    }

    /**
     * Set <p>Business tags bound to the user (route/service tag grouping capability, excluding Kong internal tags). If no tags are bound, this field is an empty array or is not returned. Associated requirement: Route/service tag grouping management.</p>
     * @param Tags <p>Business tags bound to the user (route/service tag grouping capability, excluding Kong internal tags). If no tags are bound, this field is an empty array or is not returned. Associated requirement: Route/service tag grouping management.</p>
     */
    public void setTags(KongUserTagKV [] Tags) {
        this.Tags = Tags;
    }

    /**
     * Get <p>Timeout period, in milliseconds.</p> 
     * @return Timeout <p>Timeout period, in milliseconds.</p>
     */
    public Long getTimeout() {
        return this.Timeout;
    }

    /**
     * Set <p>Timeout period, in milliseconds.</p>
     * @param Timeout <p>Timeout period, in milliseconds.</p>
     */
    public void setTimeout(Long Timeout) {
        this.Timeout = Timeout;
    }

    /**
     * Get <p>Source of the route timeout configuration.</p> 
     * @return TimeoutSource <p>Source of the route timeout configuration.</p>
     */
    public String getTimeoutSource() {
        return this.TimeoutSource;
    }

    /**
     * Set <p>Source of the route timeout configuration.</p>
     * @param TimeoutSource <p>Source of the route timeout configuration.</p>
     */
    public void setTimeoutSource(String TimeoutSource) {
        this.TimeoutSource = TimeoutSource;
    }

    public KongRoutePreview() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public KongRoutePreview(KongRoutePreview source) {
        if (source.ID != null) {
            this.ID = new String(source.ID);
        }
        if (source.Name != null) {
            this.Name = new String(source.Name);
        }
        if (source.Methods != null) {
            this.Methods = new String[source.Methods.length];
            for (int i = 0; i < source.Methods.length; i++) {
                this.Methods[i] = new String(source.Methods[i]);
            }
        }
        if (source.Paths != null) {
            this.Paths = new String[source.Paths.length];
            for (int i = 0; i < source.Paths.length; i++) {
                this.Paths[i] = new String(source.Paths[i]);
            }
        }
        if (source.Hosts != null) {
            this.Hosts = new String[source.Hosts.length];
            for (int i = 0; i < source.Hosts.length; i++) {
                this.Hosts[i] = new String(source.Hosts[i]);
            }
        }
        if (source.Protocols != null) {
            this.Protocols = new String[source.Protocols.length];
            for (int i = 0; i < source.Protocols.length; i++) {
                this.Protocols[i] = new String(source.Protocols[i]);
            }
        }
        if (source.PreserveHost != null) {
            this.PreserveHost = new Boolean(source.PreserveHost);
        }
        if (source.HttpsRedirectStatusCode != null) {
            this.HttpsRedirectStatusCode = new Long(source.HttpsRedirectStatusCode);
        }
        if (source.StripPath != null) {
            this.StripPath = new Boolean(source.StripPath);
        }
        if (source.CreatedTime != null) {
            this.CreatedTime = new String(source.CreatedTime);
        }
        if (source.ForceHttps != null) {
            this.ForceHttps = new Boolean(source.ForceHttps);
        }
        if (source.ServiceName != null) {
            this.ServiceName = new String(source.ServiceName);
        }
        if (source.ServiceID != null) {
            this.ServiceID = new String(source.ServiceID);
        }
        if (source.DestinationPorts != null) {
            this.DestinationPorts = new Long[source.DestinationPorts.length];
            for (int i = 0; i < source.DestinationPorts.length; i++) {
                this.DestinationPorts[i] = new Long(source.DestinationPorts[i]);
            }
        }
        if (source.Headers != null) {
            this.Headers = new KVMapping[source.Headers.length];
            for (int i = 0; i < source.Headers.length; i++) {
                this.Headers[i] = new KVMapping(source.Headers[i]);
            }
        }
        if (source.RequestBuffering != null) {
            this.RequestBuffering = new Boolean(source.RequestBuffering);
        }
        if (source.ResponseBuffering != null) {
            this.ResponseBuffering = new Boolean(source.ResponseBuffering);
        }
        if (source.RegexPriority != null) {
            this.RegexPriority = new Long(source.RegexPriority);
        }
        if (source.QueryStringParameters != null) {
            this.QueryStringParameters = new KVMapping[source.QueryStringParameters.length];
            for (int i = 0; i < source.QueryStringParameters.length; i++) {
                this.QueryStringParameters[i] = new KVMapping(source.QueryStringParameters[i]);
            }
        }
        if (source.RouteSource != null) {
            this.RouteSource = new String(source.RouteSource);
        }
        if (source.Tags != null) {
            this.Tags = new KongUserTagKV[source.Tags.length];
            for (int i = 0; i < source.Tags.length; i++) {
                this.Tags[i] = new KongUserTagKV(source.Tags[i]);
            }
        }
        if (source.Timeout != null) {
            this.Timeout = new Long(source.Timeout);
        }
        if (source.TimeoutSource != null) {
            this.TimeoutSource = new String(source.TimeoutSource);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ID", this.ID);
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamArraySimple(map, prefix + "Methods.", this.Methods);
        this.setParamArraySimple(map, prefix + "Paths.", this.Paths);
        this.setParamArraySimple(map, prefix + "Hosts.", this.Hosts);
        this.setParamArraySimple(map, prefix + "Protocols.", this.Protocols);
        this.setParamSimple(map, prefix + "PreserveHost", this.PreserveHost);
        this.setParamSimple(map, prefix + "HttpsRedirectStatusCode", this.HttpsRedirectStatusCode);
        this.setParamSimple(map, prefix + "StripPath", this.StripPath);
        this.setParamSimple(map, prefix + "CreatedTime", this.CreatedTime);
        this.setParamSimple(map, prefix + "ForceHttps", this.ForceHttps);
        this.setParamSimple(map, prefix + "ServiceName", this.ServiceName);
        this.setParamSimple(map, prefix + "ServiceID", this.ServiceID);
        this.setParamArraySimple(map, prefix + "DestinationPorts.", this.DestinationPorts);
        this.setParamArrayObj(map, prefix + "Headers.", this.Headers);
        this.setParamSimple(map, prefix + "RequestBuffering", this.RequestBuffering);
        this.setParamSimple(map, prefix + "ResponseBuffering", this.ResponseBuffering);
        this.setParamSimple(map, prefix + "RegexPriority", this.RegexPriority);
        this.setParamArrayObj(map, prefix + "QueryStringParameters.", this.QueryStringParameters);
        this.setParamSimple(map, prefix + "RouteSource", this.RouteSource);
        this.setParamArrayObj(map, prefix + "Tags.", this.Tags);
        this.setParamSimple(map, prefix + "Timeout", this.Timeout);
        this.setParamSimple(map, prefix + "TimeoutSource", this.TimeoutSource);

    }
}

