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

public class DataMaskGroup extends AbstractModel {

    /**
    * Workgroup ID, corresponding to the WeData user group ID. Required. String type. Example value: "17738042827013749"
    */
    @SerializedName("GroupId")
    @Expose
    private String GroupId;

    /**
    * Desensitization method (policy type). Required. Passed through directly to DLC. Valid values: MASK_SHOW_FIRST_4 (keep the first four characters), MASK_SHOW_LAST_4 (keep the last four characters), MASK_HASH (hash desensitization), MASK_DATE_SHOW_YEAR (date desensitization keeping the year), MASK_NULL (set to NULL), MASK_DEFAULT (default desensitization).
    */
    @SerializedName("StrategyType")
    @Expose
    private String StrategyType;

    /**
    * User group name.
    */
    @SerializedName("GroupName")
    @Expose
    private String GroupName;

    /**
     * Get Workgroup ID, corresponding to the WeData user group ID. Required. String type. Example value: "17738042827013749" 
     * @return GroupId Workgroup ID, corresponding to the WeData user group ID. Required. String type. Example value: "17738042827013749"
     */
    public String getGroupId() {
        return this.GroupId;
    }

    /**
     * Set Workgroup ID, corresponding to the WeData user group ID. Required. String type. Example value: "17738042827013749"
     * @param GroupId Workgroup ID, corresponding to the WeData user group ID. Required. String type. Example value: "17738042827013749"
     */
    public void setGroupId(String GroupId) {
        this.GroupId = GroupId;
    }

    /**
     * Get Desensitization method (policy type). Required. Passed through directly to DLC. Valid values: MASK_SHOW_FIRST_4 (keep the first four characters), MASK_SHOW_LAST_4 (keep the last four characters), MASK_HASH (hash desensitization), MASK_DATE_SHOW_YEAR (date desensitization keeping the year), MASK_NULL (set to NULL), MASK_DEFAULT (default desensitization). 
     * @return StrategyType Desensitization method (policy type). Required. Passed through directly to DLC. Valid values: MASK_SHOW_FIRST_4 (keep the first four characters), MASK_SHOW_LAST_4 (keep the last four characters), MASK_HASH (hash desensitization), MASK_DATE_SHOW_YEAR (date desensitization keeping the year), MASK_NULL (set to NULL), MASK_DEFAULT (default desensitization).
     */
    public String getStrategyType() {
        return this.StrategyType;
    }

    /**
     * Set Desensitization method (policy type). Required. Passed through directly to DLC. Valid values: MASK_SHOW_FIRST_4 (keep the first four characters), MASK_SHOW_LAST_4 (keep the last four characters), MASK_HASH (hash desensitization), MASK_DATE_SHOW_YEAR (date desensitization keeping the year), MASK_NULL (set to NULL), MASK_DEFAULT (default desensitization).
     * @param StrategyType Desensitization method (policy type). Required. Passed through directly to DLC. Valid values: MASK_SHOW_FIRST_4 (keep the first four characters), MASK_SHOW_LAST_4 (keep the last four characters), MASK_HASH (hash desensitization), MASK_DATE_SHOW_YEAR (date desensitization keeping the year), MASK_NULL (set to NULL), MASK_DEFAULT (default desensitization).
     */
    public void setStrategyType(String StrategyType) {
        this.StrategyType = StrategyType;
    }

    /**
     * Get User group name. 
     * @return GroupName User group name.
     */
    public String getGroupName() {
        return this.GroupName;
    }

    /**
     * Set User group name.
     * @param GroupName User group name.
     */
    public void setGroupName(String GroupName) {
        this.GroupName = GroupName;
    }

    public DataMaskGroup() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DataMaskGroup(DataMaskGroup source) {
        if (source.GroupId != null) {
            this.GroupId = new String(source.GroupId);
        }
        if (source.StrategyType != null) {
            this.StrategyType = new String(source.StrategyType);
        }
        if (source.GroupName != null) {
            this.GroupName = new String(source.GroupName);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "GroupId", this.GroupId);
        this.setParamSimple(map, prefix + "StrategyType", this.StrategyType);
        this.setParamSimple(map, prefix + "GroupName", this.GroupName);

    }
}

