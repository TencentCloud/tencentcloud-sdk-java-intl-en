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

public class CloudFunctionRequestCountPoint extends AbstractModel {

    /**
    * <p>Bucket start UTC millisecond timestamp</p>
    */
    @SerializedName("Ts")
    @Expose
    private Long Ts;

    /**
    * <p>Number of calls</p>
    */
    @SerializedName("Value")
    @Expose
    private Long Value;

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
     * Get <p>Number of calls</p> 
     * @return Value <p>Number of calls</p>
     */
    public Long getValue() {
        return this.Value;
    }

    /**
     * Set <p>Number of calls</p>
     * @param Value <p>Number of calls</p>
     */
    public void setValue(Long Value) {
        this.Value = Value;
    }

    public CloudFunctionRequestCountPoint() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CloudFunctionRequestCountPoint(CloudFunctionRequestCountPoint source) {
        if (source.Ts != null) {
            this.Ts = new Long(source.Ts);
        }
        if (source.Value != null) {
            this.Value = new Long(source.Value);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Ts", this.Ts);
        this.setParamSimple(map, prefix + "Value", this.Value);

    }
}

