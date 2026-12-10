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

public class GroupedTypeValueItem extends AbstractModel {

    /**
    * <p>Group identifier, such as 1XX–5XX or total/ok/exception</p>
    */
    @SerializedName("Type")
    @Expose
    private String Type;

    /**
    * <p>Curve legend name</p>
    */
    @SerializedName("Legend")
    @Expose
    private String Legend;

    /**
    * <p>List of metric time series in this group</p>
    */
    @SerializedName("TypeValue")
    @Expose
    private MetricTypeValue [] TypeValue;

    /**
     * Get <p>Group identifier, such as 1XX–5XX or total/ok/exception</p> 
     * @return Type <p>Group identifier, such as 1XX–5XX or total/ok/exception</p>
     */
    public String getType() {
        return this.Type;
    }

    /**
     * Set <p>Group identifier, such as 1XX–5XX or total/ok/exception</p>
     * @param Type <p>Group identifier, such as 1XX–5XX or total/ok/exception</p>
     */
    public void setType(String Type) {
        this.Type = Type;
    }

    /**
     * Get <p>Curve legend name</p> 
     * @return Legend <p>Curve legend name</p>
     */
    public String getLegend() {
        return this.Legend;
    }

    /**
     * Set <p>Curve legend name</p>
     * @param Legend <p>Curve legend name</p>
     */
    public void setLegend(String Legend) {
        this.Legend = Legend;
    }

    /**
     * Get <p>List of metric time series in this group</p> 
     * @return TypeValue <p>List of metric time series in this group</p>
     */
    public MetricTypeValue [] getTypeValue() {
        return this.TypeValue;
    }

    /**
     * Set <p>List of metric time series in this group</p>
     * @param TypeValue <p>List of metric time series in this group</p>
     */
    public void setTypeValue(MetricTypeValue [] TypeValue) {
        this.TypeValue = TypeValue;
    }

    public GroupedTypeValueItem() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public GroupedTypeValueItem(GroupedTypeValueItem source) {
        if (source.Type != null) {
            this.Type = new String(source.Type);
        }
        if (source.Legend != null) {
            this.Legend = new String(source.Legend);
        }
        if (source.TypeValue != null) {
            this.TypeValue = new MetricTypeValue[source.TypeValue.length];
            for (int i = 0; i < source.TypeValue.length; i++) {
                this.TypeValue[i] = new MetricTypeValue(source.TypeValue[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Type", this.Type);
        this.setParamSimple(map, prefix + "Legend", this.Legend);
        this.setParamArrayObj(map, prefix + "TypeValue.", this.TypeValue);

    }
}

