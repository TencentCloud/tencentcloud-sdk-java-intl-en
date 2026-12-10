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
package com.tencentcloudapi.makers.v20261113.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class CloudFunctionStatusCodePoint extends AbstractModel {

    /**
    * <p>Bucket start UTC timestamp in milliseconds</p>
    */
    @SerializedName("Ts")
    @Expose
    private Long Ts;

    /**
    * <p>Number of 2xx responses</p>
    */
    @SerializedName("Code2xx")
    @Expose
    private Long Code2xx;

    /**
    * <p>Number of 3xx responses</p>
    */
    @SerializedName("Code3xx")
    @Expose
    private Long Code3xx;

    /**
    * <p>Number of 4xx responses</p>
    */
    @SerializedName("Code4xx")
    @Expose
    private Long Code4xx;

    /**
    * <p>Number of 5xx responses</p>
    */
    @SerializedName("Code5xx")
    @Expose
    private Long Code5xx;

    /**
     * Get <p>Bucket start UTC timestamp in milliseconds</p> 
     * @return Ts <p>Bucket start UTC timestamp in milliseconds</p>
     */
    public Long getTs() {
        return this.Ts;
    }

    /**
     * Set <p>Bucket start UTC timestamp in milliseconds</p>
     * @param Ts <p>Bucket start UTC timestamp in milliseconds</p>
     */
    public void setTs(Long Ts) {
        this.Ts = Ts;
    }

    /**
     * Get <p>Number of 2xx responses</p> 
     * @return Code2xx <p>Number of 2xx responses</p>
     */
    public Long getCode2xx() {
        return this.Code2xx;
    }

    /**
     * Set <p>Number of 2xx responses</p>
     * @param Code2xx <p>Number of 2xx responses</p>
     */
    public void setCode2xx(Long Code2xx) {
        this.Code2xx = Code2xx;
    }

    /**
     * Get <p>Number of 3xx responses</p> 
     * @return Code3xx <p>Number of 3xx responses</p>
     */
    public Long getCode3xx() {
        return this.Code3xx;
    }

    /**
     * Set <p>Number of 3xx responses</p>
     * @param Code3xx <p>Number of 3xx responses</p>
     */
    public void setCode3xx(Long Code3xx) {
        this.Code3xx = Code3xx;
    }

    /**
     * Get <p>Number of 4xx responses</p> 
     * @return Code4xx <p>Number of 4xx responses</p>
     */
    public Long getCode4xx() {
        return this.Code4xx;
    }

    /**
     * Set <p>Number of 4xx responses</p>
     * @param Code4xx <p>Number of 4xx responses</p>
     */
    public void setCode4xx(Long Code4xx) {
        this.Code4xx = Code4xx;
    }

    /**
     * Get <p>Number of 5xx responses</p> 
     * @return Code5xx <p>Number of 5xx responses</p>
     */
    public Long getCode5xx() {
        return this.Code5xx;
    }

    /**
     * Set <p>Number of 5xx responses</p>
     * @param Code5xx <p>Number of 5xx responses</p>
     */
    public void setCode5xx(Long Code5xx) {
        this.Code5xx = Code5xx;
    }

    public CloudFunctionStatusCodePoint() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CloudFunctionStatusCodePoint(CloudFunctionStatusCodePoint source) {
        if (source.Ts != null) {
            this.Ts = new Long(source.Ts);
        }
        if (source.Code2xx != null) {
            this.Code2xx = new Long(source.Code2xx);
        }
        if (source.Code3xx != null) {
            this.Code3xx = new Long(source.Code3xx);
        }
        if (source.Code4xx != null) {
            this.Code4xx = new Long(source.Code4xx);
        }
        if (source.Code5xx != null) {
            this.Code5xx = new Long(source.Code5xx);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Ts", this.Ts);
        this.setParamSimple(map, prefix + "Code2xx", this.Code2xx);
        this.setParamSimple(map, prefix + "Code3xx", this.Code3xx);
        this.setParamSimple(map, prefix + "Code4xx", this.Code4xx);
        this.setParamSimple(map, prefix + "Code5xx", this.Code5xx);

    }
}

