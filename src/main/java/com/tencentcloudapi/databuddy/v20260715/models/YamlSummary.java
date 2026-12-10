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
package com.tencentcloudapi.databuddy.v20260715.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class YamlSummary extends AbstractModel {

    /**
    * Total number.
    */
    @SerializedName("TotalItems")
    @Expose
    private Long TotalItems;

    /**
    * Successful Request
    */
    @SerializedName("SuccessCount")
    @Expose
    private Long SuccessCount;

    /**
    * Failed Request
    */
    @SerializedName("FailedCount")
    @Expose
    private Long FailedCount;

    /**
    * Operation type.
    */
    @SerializedName("OperationType")
    @Expose
    private String OperationType;

    /**
     * Get Total number. 
     * @return TotalItems Total number.
     */
    public Long getTotalItems() {
        return this.TotalItems;
    }

    /**
     * Set Total number.
     * @param TotalItems Total number.
     */
    public void setTotalItems(Long TotalItems) {
        this.TotalItems = TotalItems;
    }

    /**
     * Get Successful Request 
     * @return SuccessCount Successful Request
     */
    public Long getSuccessCount() {
        return this.SuccessCount;
    }

    /**
     * Set Successful Request
     * @param SuccessCount Successful Request
     */
    public void setSuccessCount(Long SuccessCount) {
        this.SuccessCount = SuccessCount;
    }

    /**
     * Get Failed Request 
     * @return FailedCount Failed Request
     */
    public Long getFailedCount() {
        return this.FailedCount;
    }

    /**
     * Set Failed Request
     * @param FailedCount Failed Request
     */
    public void setFailedCount(Long FailedCount) {
        this.FailedCount = FailedCount;
    }

    /**
     * Get Operation type. 
     * @return OperationType Operation type.
     */
    public String getOperationType() {
        return this.OperationType;
    }

    /**
     * Set Operation type.
     * @param OperationType Operation type.
     */
    public void setOperationType(String OperationType) {
        this.OperationType = OperationType;
    }

    public YamlSummary() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public YamlSummary(YamlSummary source) {
        if (source.TotalItems != null) {
            this.TotalItems = new Long(source.TotalItems);
        }
        if (source.SuccessCount != null) {
            this.SuccessCount = new Long(source.SuccessCount);
        }
        if (source.FailedCount != null) {
            this.FailedCount = new Long(source.FailedCount);
        }
        if (source.OperationType != null) {
            this.OperationType = new String(source.OperationType);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "TotalItems", this.TotalItems);
        this.setParamSimple(map, prefix + "SuccessCount", this.SuccessCount);
        this.setParamSimple(map, prefix + "FailedCount", this.FailedCount);
        this.setParamSimple(map, prefix + "OperationType", this.OperationType);

    }
}

