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

public class AgentMetricPoint extends AbstractModel {

    /**
    * <p>Unix timestamp in seconds</p>
    */
    @SerializedName("Name")
    @Expose
    private Long Name;

    /**
    * <p>Metric value</p>
    */
    @SerializedName("Data")
    @Expose
    private Float Data;

    /**
    * <p>Series name in multi-curve scenarios</p>
    */
    @SerializedName("Type")
    @Expose
    private String Type;

    /**
     * Get <p>Unix timestamp in seconds</p> 
     * @return Name <p>Unix timestamp in seconds</p>
     */
    public Long getName() {
        return this.Name;
    }

    /**
     * Set <p>Unix timestamp in seconds</p>
     * @param Name <p>Unix timestamp in seconds</p>
     */
    public void setName(Long Name) {
        this.Name = Name;
    }

    /**
     * Get <p>Metric value</p> 
     * @return Data <p>Metric value</p>
     */
    public Float getData() {
        return this.Data;
    }

    /**
     * Set <p>Metric value</p>
     * @param Data <p>Metric value</p>
     */
    public void setData(Float Data) {
        this.Data = Data;
    }

    /**
     * Get <p>Series name in multi-curve scenarios</p> 
     * @return Type <p>Series name in multi-curve scenarios</p>
     */
    public String getType() {
        return this.Type;
    }

    /**
     * Set <p>Series name in multi-curve scenarios</p>
     * @param Type <p>Series name in multi-curve scenarios</p>
     */
    public void setType(String Type) {
        this.Type = Type;
    }

    public AgentMetricPoint() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AgentMetricPoint(AgentMetricPoint source) {
        if (source.Name != null) {
            this.Name = new Long(source.Name);
        }
        if (source.Data != null) {
            this.Data = new Float(source.Data);
        }
        if (source.Type != null) {
            this.Type = new String(source.Type);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamSimple(map, prefix + "Data", this.Data);
        this.setParamSimple(map, prefix + "Type", this.Type);

    }
}

