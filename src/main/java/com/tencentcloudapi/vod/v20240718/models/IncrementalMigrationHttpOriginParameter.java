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
package com.tencentcloudapi.vod.v20240718.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class IncrementalMigrationHttpOriginParameter extends AbstractModel {

    /**
    * HTTP header transparent transmission info.
    */
    @SerializedName("HttpHeaderInfo")
    @Expose
    private IncrementalMigrationHttpHeaderInfo HttpHeaderInfo;

    /**
    * Origin-pull protocol. Valid values:
<li>HTTP: Force HTTP;</li>
<li>HTTPS: Force HTTPS;</li>
<li>FOLLOW: Follow request protocol.</li>If left blank, the default value is `FOLLOW`.
    */
    @SerializedName("Protocol")
    @Expose
    private String Protocol;

    /**
    * Request parameter passthrough mode. Valid values:
<li>FOLLOW: All passthrough;</li>
<li>IGNORE: Ignore, no passthrough for all.</li> Default value `FOLLOW`.
    */
    @SerializedName("QueryStringFollowMode")
    @Expose
    private String QueryStringFollowMode;

    /**
    * HTTP Code for redirection, currently only support `301`, `302` and `307`. Default value is `302`.
    */
    @SerializedName("HttpRedirectCode")
    @Expose
    private Long HttpRedirectCode;

    /**
    * Origin server redirection follow mode. Valid values:
<li>FOLLOW: Follow origin redirection;</li>
<li>IGNORE: Ignore origin server redirection.</li> Default value `FOLLOW` follows origin server redirection, meaning when the origin server returns `3xx`, it will follow to the corresponding origin server to pull data by default.
    */
    @SerializedName("OriginRedirectionFollowMode")
    @Expose
    private String OriginRedirectionFollowMode;

    /**
     * Get HTTP header transparent transmission info. 
     * @return HttpHeaderInfo HTTP header transparent transmission info.
     */
    public IncrementalMigrationHttpHeaderInfo getHttpHeaderInfo() {
        return this.HttpHeaderInfo;
    }

    /**
     * Set HTTP header transparent transmission info.
     * @param HttpHeaderInfo HTTP header transparent transmission info.
     */
    public void setHttpHeaderInfo(IncrementalMigrationHttpHeaderInfo HttpHeaderInfo) {
        this.HttpHeaderInfo = HttpHeaderInfo;
    }

    /**
     * Get Origin-pull protocol. Valid values:
<li>HTTP: Force HTTP;</li>
<li>HTTPS: Force HTTPS;</li>
<li>FOLLOW: Follow request protocol.</li>If left blank, the default value is `FOLLOW`. 
     * @return Protocol Origin-pull protocol. Valid values:
<li>HTTP: Force HTTP;</li>
<li>HTTPS: Force HTTPS;</li>
<li>FOLLOW: Follow request protocol.</li>If left blank, the default value is `FOLLOW`.
     */
    public String getProtocol() {
        return this.Protocol;
    }

    /**
     * Set Origin-pull protocol. Valid values:
<li>HTTP: Force HTTP;</li>
<li>HTTPS: Force HTTPS;</li>
<li>FOLLOW: Follow request protocol.</li>If left blank, the default value is `FOLLOW`.
     * @param Protocol Origin-pull protocol. Valid values:
<li>HTTP: Force HTTP;</li>
<li>HTTPS: Force HTTPS;</li>
<li>FOLLOW: Follow request protocol.</li>If left blank, the default value is `FOLLOW`.
     */
    public void setProtocol(String Protocol) {
        this.Protocol = Protocol;
    }

    /**
     * Get Request parameter passthrough mode. Valid values:
<li>FOLLOW: All passthrough;</li>
<li>IGNORE: Ignore, no passthrough for all.</li> Default value `FOLLOW`. 
     * @return QueryStringFollowMode Request parameter passthrough mode. Valid values:
<li>FOLLOW: All passthrough;</li>
<li>IGNORE: Ignore, no passthrough for all.</li> Default value `FOLLOW`.
     */
    public String getQueryStringFollowMode() {
        return this.QueryStringFollowMode;
    }

    /**
     * Set Request parameter passthrough mode. Valid values:
<li>FOLLOW: All passthrough;</li>
<li>IGNORE: Ignore, no passthrough for all.</li> Default value `FOLLOW`.
     * @param QueryStringFollowMode Request parameter passthrough mode. Valid values:
<li>FOLLOW: All passthrough;</li>
<li>IGNORE: Ignore, no passthrough for all.</li> Default value `FOLLOW`.
     */
    public void setQueryStringFollowMode(String QueryStringFollowMode) {
        this.QueryStringFollowMode = QueryStringFollowMode;
    }

    /**
     * Get HTTP Code for redirection, currently only support `301`, `302` and `307`. Default value is `302`. 
     * @return HttpRedirectCode HTTP Code for redirection, currently only support `301`, `302` and `307`. Default value is `302`.
     */
    public Long getHttpRedirectCode() {
        return this.HttpRedirectCode;
    }

    /**
     * Set HTTP Code for redirection, currently only support `301`, `302` and `307`. Default value is `302`.
     * @param HttpRedirectCode HTTP Code for redirection, currently only support `301`, `302` and `307`. Default value is `302`.
     */
    public void setHttpRedirectCode(Long HttpRedirectCode) {
        this.HttpRedirectCode = HttpRedirectCode;
    }

    /**
     * Get Origin server redirection follow mode. Valid values:
<li>FOLLOW: Follow origin redirection;</li>
<li>IGNORE: Ignore origin server redirection.</li> Default value `FOLLOW` follows origin server redirection, meaning when the origin server returns `3xx`, it will follow to the corresponding origin server to pull data by default. 
     * @return OriginRedirectionFollowMode Origin server redirection follow mode. Valid values:
<li>FOLLOW: Follow origin redirection;</li>
<li>IGNORE: Ignore origin server redirection.</li> Default value `FOLLOW` follows origin server redirection, meaning when the origin server returns `3xx`, it will follow to the corresponding origin server to pull data by default.
     */
    public String getOriginRedirectionFollowMode() {
        return this.OriginRedirectionFollowMode;
    }

    /**
     * Set Origin server redirection follow mode. Valid values:
<li>FOLLOW: Follow origin redirection;</li>
<li>IGNORE: Ignore origin server redirection.</li> Default value `FOLLOW` follows origin server redirection, meaning when the origin server returns `3xx`, it will follow to the corresponding origin server to pull data by default.
     * @param OriginRedirectionFollowMode Origin server redirection follow mode. Valid values:
<li>FOLLOW: Follow origin redirection;</li>
<li>IGNORE: Ignore origin server redirection.</li> Default value `FOLLOW` follows origin server redirection, meaning when the origin server returns `3xx`, it will follow to the corresponding origin server to pull data by default.
     */
    public void setOriginRedirectionFollowMode(String OriginRedirectionFollowMode) {
        this.OriginRedirectionFollowMode = OriginRedirectionFollowMode;
    }

    public IncrementalMigrationHttpOriginParameter() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public IncrementalMigrationHttpOriginParameter(IncrementalMigrationHttpOriginParameter source) {
        if (source.HttpHeaderInfo != null) {
            this.HttpHeaderInfo = new IncrementalMigrationHttpHeaderInfo(source.HttpHeaderInfo);
        }
        if (source.Protocol != null) {
            this.Protocol = new String(source.Protocol);
        }
        if (source.QueryStringFollowMode != null) {
            this.QueryStringFollowMode = new String(source.QueryStringFollowMode);
        }
        if (source.HttpRedirectCode != null) {
            this.HttpRedirectCode = new Long(source.HttpRedirectCode);
        }
        if (source.OriginRedirectionFollowMode != null) {
            this.OriginRedirectionFollowMode = new String(source.OriginRedirectionFollowMode);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamObj(map, prefix + "HttpHeaderInfo.", this.HttpHeaderInfo);
        this.setParamSimple(map, prefix + "Protocol", this.Protocol);
        this.setParamSimple(map, prefix + "QueryStringFollowMode", this.QueryStringFollowMode);
        this.setParamSimple(map, prefix + "HttpRedirectCode", this.HttpRedirectCode);
        this.setParamSimple(map, prefix + "OriginRedirectionFollowMode", this.OriginRedirectionFollowMode);

    }
}

