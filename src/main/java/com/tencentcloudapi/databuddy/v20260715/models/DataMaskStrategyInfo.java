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

public class DataMaskStrategyInfo extends AbstractModel {

    /**
    * Policy name. Required. It must be 1 to 128 characters in length and unique within the same project.
    */
    @SerializedName("StrategyName")
    @Expose
    private String StrategyName;

    /**
    * List of masking rules for user groups. Required. It must contain at least one rule. Each rule describes the masking method for a user group.
    */
    @SerializedName("Groups")
    @Expose
    private DataMaskGroup [] Groups;

    /**
    * Policy type. Required. It is directly passed through to DLC. Valid values: MASK_SHOW_FIRST_4 (retain the first four characters), MASK_SHOW_LAST_4 (retain the last four characters), MASK_HASH (hash masking), MASK_DATE_SHOW_YEAR (date masking retaining the year), MASK_NULL (set to NULL), and MASK_DEFAULT (default masking).
    */
    @SerializedName("StrategyType")
    @Expose
    private String StrategyType;

    /**
    * Policy description. Optional. It can contain up to 512 characters.
    */
    @SerializedName("StrategyDesc")
    @Expose
    private String StrategyDesc;

    /**
    * Policy ID
    */
    @SerializedName("StrategyId")
    @Expose
    private String StrategyId;

    /**
    * List of sensitive labels currently bound to the masking policy. Use case: In the table details pop-up, it displays "which sensitive labels are associated with this policy", and the frontend can show it on hover. Data source: meta_label_mask_policy_rel JOIN meta_biz_label in the catalog-manager domain, queried by policy_id. It is an empty array when no sensitive label is associated. Precondition: It is meaningful to query only when the parent ColumnInfo.DataMaskStrategyInfo is not empty.
    */
    @SerializedName("Labels")
    @Expose
    private DataMaskLabelInfo [] Labels;

    /**
     * Get Policy name. Required. It must be 1 to 128 characters in length and unique within the same project. 
     * @return StrategyName Policy name. Required. It must be 1 to 128 characters in length and unique within the same project.
     */
    public String getStrategyName() {
        return this.StrategyName;
    }

    /**
     * Set Policy name. Required. It must be 1 to 128 characters in length and unique within the same project.
     * @param StrategyName Policy name. Required. It must be 1 to 128 characters in length and unique within the same project.
     */
    public void setStrategyName(String StrategyName) {
        this.StrategyName = StrategyName;
    }

    /**
     * Get List of masking rules for user groups. Required. It must contain at least one rule. Each rule describes the masking method for a user group. 
     * @return Groups List of masking rules for user groups. Required. It must contain at least one rule. Each rule describes the masking method for a user group.
     */
    public DataMaskGroup [] getGroups() {
        return this.Groups;
    }

    /**
     * Set List of masking rules for user groups. Required. It must contain at least one rule. Each rule describes the masking method for a user group.
     * @param Groups List of masking rules for user groups. Required. It must contain at least one rule. Each rule describes the masking method for a user group.
     */
    public void setGroups(DataMaskGroup [] Groups) {
        this.Groups = Groups;
    }

    /**
     * Get Policy type. Required. It is directly passed through to DLC. Valid values: MASK_SHOW_FIRST_4 (retain the first four characters), MASK_SHOW_LAST_4 (retain the last four characters), MASK_HASH (hash masking), MASK_DATE_SHOW_YEAR (date masking retaining the year), MASK_NULL (set to NULL), and MASK_DEFAULT (default masking). 
     * @return StrategyType Policy type. Required. It is directly passed through to DLC. Valid values: MASK_SHOW_FIRST_4 (retain the first four characters), MASK_SHOW_LAST_4 (retain the last four characters), MASK_HASH (hash masking), MASK_DATE_SHOW_YEAR (date masking retaining the year), MASK_NULL (set to NULL), and MASK_DEFAULT (default masking).
     */
    public String getStrategyType() {
        return this.StrategyType;
    }

    /**
     * Set Policy type. Required. It is directly passed through to DLC. Valid values: MASK_SHOW_FIRST_4 (retain the first four characters), MASK_SHOW_LAST_4 (retain the last four characters), MASK_HASH (hash masking), MASK_DATE_SHOW_YEAR (date masking retaining the year), MASK_NULL (set to NULL), and MASK_DEFAULT (default masking).
     * @param StrategyType Policy type. Required. It is directly passed through to DLC. Valid values: MASK_SHOW_FIRST_4 (retain the first four characters), MASK_SHOW_LAST_4 (retain the last four characters), MASK_HASH (hash masking), MASK_DATE_SHOW_YEAR (date masking retaining the year), MASK_NULL (set to NULL), and MASK_DEFAULT (default masking).
     */
    public void setStrategyType(String StrategyType) {
        this.StrategyType = StrategyType;
    }

    /**
     * Get Policy description. Optional. It can contain up to 512 characters. 
     * @return StrategyDesc Policy description. Optional. It can contain up to 512 characters.
     */
    public String getStrategyDesc() {
        return this.StrategyDesc;
    }

    /**
     * Set Policy description. Optional. It can contain up to 512 characters.
     * @param StrategyDesc Policy description. Optional. It can contain up to 512 characters.
     */
    public void setStrategyDesc(String StrategyDesc) {
        this.StrategyDesc = StrategyDesc;
    }

    /**
     * Get Policy ID 
     * @return StrategyId Policy ID
     */
    public String getStrategyId() {
        return this.StrategyId;
    }

    /**
     * Set Policy ID
     * @param StrategyId Policy ID
     */
    public void setStrategyId(String StrategyId) {
        this.StrategyId = StrategyId;
    }

    /**
     * Get List of sensitive labels currently bound to the masking policy. Use case: In the table details pop-up, it displays "which sensitive labels are associated with this policy", and the frontend can show it on hover. Data source: meta_label_mask_policy_rel JOIN meta_biz_label in the catalog-manager domain, queried by policy_id. It is an empty array when no sensitive label is associated. Precondition: It is meaningful to query only when the parent ColumnInfo.DataMaskStrategyInfo is not empty. 
     * @return Labels List of sensitive labels currently bound to the masking policy. Use case: In the table details pop-up, it displays "which sensitive labels are associated with this policy", and the frontend can show it on hover. Data source: meta_label_mask_policy_rel JOIN meta_biz_label in the catalog-manager domain, queried by policy_id. It is an empty array when no sensitive label is associated. Precondition: It is meaningful to query only when the parent ColumnInfo.DataMaskStrategyInfo is not empty.
     */
    public DataMaskLabelInfo [] getLabels() {
        return this.Labels;
    }

    /**
     * Set List of sensitive labels currently bound to the masking policy. Use case: In the table details pop-up, it displays "which sensitive labels are associated with this policy", and the frontend can show it on hover. Data source: meta_label_mask_policy_rel JOIN meta_biz_label in the catalog-manager domain, queried by policy_id. It is an empty array when no sensitive label is associated. Precondition: It is meaningful to query only when the parent ColumnInfo.DataMaskStrategyInfo is not empty.
     * @param Labels List of sensitive labels currently bound to the masking policy. Use case: In the table details pop-up, it displays "which sensitive labels are associated with this policy", and the frontend can show it on hover. Data source: meta_label_mask_policy_rel JOIN meta_biz_label in the catalog-manager domain, queried by policy_id. It is an empty array when no sensitive label is associated. Precondition: It is meaningful to query only when the parent ColumnInfo.DataMaskStrategyInfo is not empty.
     */
    public void setLabels(DataMaskLabelInfo [] Labels) {
        this.Labels = Labels;
    }

    public DataMaskStrategyInfo() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DataMaskStrategyInfo(DataMaskStrategyInfo source) {
        if (source.StrategyName != null) {
            this.StrategyName = new String(source.StrategyName);
        }
        if (source.Groups != null) {
            this.Groups = new DataMaskGroup[source.Groups.length];
            for (int i = 0; i < source.Groups.length; i++) {
                this.Groups[i] = new DataMaskGroup(source.Groups[i]);
            }
        }
        if (source.StrategyType != null) {
            this.StrategyType = new String(source.StrategyType);
        }
        if (source.StrategyDesc != null) {
            this.StrategyDesc = new String(source.StrategyDesc);
        }
        if (source.StrategyId != null) {
            this.StrategyId = new String(source.StrategyId);
        }
        if (source.Labels != null) {
            this.Labels = new DataMaskLabelInfo[source.Labels.length];
            for (int i = 0; i < source.Labels.length; i++) {
                this.Labels[i] = new DataMaskLabelInfo(source.Labels[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "StrategyName", this.StrategyName);
        this.setParamArrayObj(map, prefix + "Groups.", this.Groups);
        this.setParamSimple(map, prefix + "StrategyType", this.StrategyType);
        this.setParamSimple(map, prefix + "StrategyDesc", this.StrategyDesc);
        this.setParamSimple(map, prefix + "StrategyId", this.StrategyId);
        this.setParamArrayObj(map, prefix + "Labels.", this.Labels);

    }
}

