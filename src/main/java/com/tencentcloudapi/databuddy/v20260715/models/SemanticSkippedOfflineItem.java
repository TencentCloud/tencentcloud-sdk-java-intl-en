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

public class SemanticSkippedOfflineItem extends AbstractModel {

    /**
    * <p>Object type: METRIC / MODEL / DIMENSION / ENTITY</p>
    */
    @SerializedName("ItemType")
    @Expose
    private String ItemType;

    /**
    * <p>Object ID</p>
    */
    @SerializedName("ItemId")
    @Expose
    private Long ItemId;

    /**
    * <p>Object name (label first, name as fallback), used for frontend display</p>
    */
    @SerializedName("ItemName")
    @Expose
    private String ItemName;

    /**
    * <p>Skip reason (for example, "The current user does not have Manage permission on this metric. Offline skipped"), a readable message for frontend prompts</p>
    */
    @SerializedName("Reason")
    @Expose
    private String Reason;

    /**
     * Get <p>Object type: METRIC / MODEL / DIMENSION / ENTITY</p> 
     * @return ItemType <p>Object type: METRIC / MODEL / DIMENSION / ENTITY</p>
     */
    public String getItemType() {
        return this.ItemType;
    }

    /**
     * Set <p>Object type: METRIC / MODEL / DIMENSION / ENTITY</p>
     * @param ItemType <p>Object type: METRIC / MODEL / DIMENSION / ENTITY</p>
     */
    public void setItemType(String ItemType) {
        this.ItemType = ItemType;
    }

    /**
     * Get <p>Object ID</p> 
     * @return ItemId <p>Object ID</p>
     */
    public Long getItemId() {
        return this.ItemId;
    }

    /**
     * Set <p>Object ID</p>
     * @param ItemId <p>Object ID</p>
     */
    public void setItemId(Long ItemId) {
        this.ItemId = ItemId;
    }

    /**
     * Get <p>Object name (label first, name as fallback), used for frontend display</p> 
     * @return ItemName <p>Object name (label first, name as fallback), used for frontend display</p>
     */
    public String getItemName() {
        return this.ItemName;
    }

    /**
     * Set <p>Object name (label first, name as fallback), used for frontend display</p>
     * @param ItemName <p>Object name (label first, name as fallback), used for frontend display</p>
     */
    public void setItemName(String ItemName) {
        this.ItemName = ItemName;
    }

    /**
     * Get <p>Skip reason (for example, "The current user does not have Manage permission on this metric. Offline skipped"), a readable message for frontend prompts</p> 
     * @return Reason <p>Skip reason (for example, "The current user does not have Manage permission on this metric. Offline skipped"), a readable message for frontend prompts</p>
     */
    public String getReason() {
        return this.Reason;
    }

    /**
     * Set <p>Skip reason (for example, "The current user does not have Manage permission on this metric. Offline skipped"), a readable message for frontend prompts</p>
     * @param Reason <p>Skip reason (for example, "The current user does not have Manage permission on this metric. Offline skipped"), a readable message for frontend prompts</p>
     */
    public void setReason(String Reason) {
        this.Reason = Reason;
    }

    public SemanticSkippedOfflineItem() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public SemanticSkippedOfflineItem(SemanticSkippedOfflineItem source) {
        if (source.ItemType != null) {
            this.ItemType = new String(source.ItemType);
        }
        if (source.ItemId != null) {
            this.ItemId = new Long(source.ItemId);
        }
        if (source.ItemName != null) {
            this.ItemName = new String(source.ItemName);
        }
        if (source.Reason != null) {
            this.Reason = new String(source.Reason);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ItemType", this.ItemType);
        this.setParamSimple(map, prefix + "ItemId", this.ItemId);
        this.setParamSimple(map, prefix + "ItemName", this.ItemName);
        this.setParamSimple(map, prefix + "Reason", this.Reason);

    }
}

