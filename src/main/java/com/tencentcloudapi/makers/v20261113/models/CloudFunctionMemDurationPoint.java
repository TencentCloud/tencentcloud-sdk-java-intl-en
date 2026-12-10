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

public class CloudFunctionMemDurationPoint extends AbstractModel {

    /**
    * <p>Bucket start UTC millisecond timestamp</p>
    */
    @SerializedName("Ts")
    @Expose
    private Long Ts;

    /**
    * <p>Resource usage (MB·ms)</p>
    */
    @SerializedName("Sum")
    @Expose
    private Float Sum;

    /**
    * <p>Billing metric GB·s</p>
    */
    @SerializedName("GbSeconds")
    @Expose
    private Float GbSeconds;

    /**
     * Get <p>Bucket start UTC millisecond timestamp</p> 
     * @return Ts <p>Bucket start UTC millisecond timestamp</p>
     */
    public Long getTs() {
        return this.Ts;
    }

    /**
     * Set <p>Bucket start UTC millisecond timestamp</p>
     * @param Ts <p>Bucket start UTC millisecond timestamp</p>
     */
    public void setTs(Long Ts) {
        this.Ts = Ts;
    }

    /**
     * Get <p>Resource usage (MB·ms)</p> 
     * @return Sum <p>Resource usage (MB·ms)</p>
     */
    public Float getSum() {
        return this.Sum;
    }

    /**
     * Set <p>Resource usage (MB·ms)</p>
     * @param Sum <p>Resource usage (MB·ms)</p>
     */
    public void setSum(Float Sum) {
        this.Sum = Sum;
    }

    /**
     * Get <p>Billing metric GB·s</p> 
     * @return GbSeconds <p>Billing metric GB·s</p>
     */
    public Float getGbSeconds() {
        return this.GbSeconds;
    }

    /**
     * Set <p>Billing metric GB·s</p>
     * @param GbSeconds <p>Billing metric GB·s</p>
     */
    public void setGbSeconds(Float GbSeconds) {
        this.GbSeconds = GbSeconds;
    }

    public CloudFunctionMemDurationPoint() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CloudFunctionMemDurationPoint(CloudFunctionMemDurationPoint source) {
        if (source.Ts != null) {
            this.Ts = new Long(source.Ts);
        }
        if (source.Sum != null) {
            this.Sum = new Float(source.Sum);
        }
        if (source.GbSeconds != null) {
            this.GbSeconds = new Float(source.GbSeconds);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Ts", this.Ts);
        this.setParamSimple(map, prefix + "Sum", this.Sum);
        this.setParamSimple(map, prefix + "GbSeconds", this.GbSeconds);

    }
}

