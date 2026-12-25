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
package com.tencentcloudapi.csip.v20221121.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class WebhookAssetScope extends AbstractModel {

    /**
    * <p>Asset scope type (aligned with NotifyAssetRange)<br>Enumeration values:<br>1: All hosts (removable)<br>2: Selected hosts<br>3: Select by tag</p>
    */
    @SerializedName("AssetRange")
    @Expose
    private Long AssetRange;

    /**
    * <p>List of selected host QUUIDs. It takes effect only when AssetRange=2.</p>
    */
    @SerializedName("InstanceIds")
    @Expose
    private String [] InstanceIds;

    /**
    * <p>List of excluded host QUUIDs. It takes effect only when AssetRange=1</p>
    */
    @SerializedName("ExcludedInstanceIds")
    @Expose
    private String [] ExcludedInstanceIds;

    /**
    * <p>Security center tag ID list. It takes effect only when AssetRange=3.</p>
    */
    @SerializedName("TagIds")
    @Expose
    private Long [] TagIds;

    /**
    * <p>Tencent Cloud tag list. It takes effect only when AssetRange=3<br>Input limit: When AssetRange=3, TagIds and CloudTags cannot be empty at the same time</p>
    */
    @SerializedName("CloudTags")
    @Expose
    private String [] CloudTags;

    /**
    * <p>Project ID</p>
    */
    @SerializedName("ProjectIds")
    @Expose
    private Long [] ProjectIds;

    /**
     * Get <p>Asset scope type (aligned with NotifyAssetRange)<br>Enumeration values:<br>1: All hosts (removable)<br>2: Selected hosts<br>3: Select by tag</p> 
     * @return AssetRange <p>Asset scope type (aligned with NotifyAssetRange)<br>Enumeration values:<br>1: All hosts (removable)<br>2: Selected hosts<br>3: Select by tag</p>
     */
    public Long getAssetRange() {
        return this.AssetRange;
    }

    /**
     * Set <p>Asset scope type (aligned with NotifyAssetRange)<br>Enumeration values:<br>1: All hosts (removable)<br>2: Selected hosts<br>3: Select by tag</p>
     * @param AssetRange <p>Asset scope type (aligned with NotifyAssetRange)<br>Enumeration values:<br>1: All hosts (removable)<br>2: Selected hosts<br>3: Select by tag</p>
     */
    public void setAssetRange(Long AssetRange) {
        this.AssetRange = AssetRange;
    }

    /**
     * Get <p>List of selected host QUUIDs. It takes effect only when AssetRange=2.</p> 
     * @return InstanceIds <p>List of selected host QUUIDs. It takes effect only when AssetRange=2.</p>
     */
    public String [] getInstanceIds() {
        return this.InstanceIds;
    }

    /**
     * Set <p>List of selected host QUUIDs. It takes effect only when AssetRange=2.</p>
     * @param InstanceIds <p>List of selected host QUUIDs. It takes effect only when AssetRange=2.</p>
     */
    public void setInstanceIds(String [] InstanceIds) {
        this.InstanceIds = InstanceIds;
    }

    /**
     * Get <p>List of excluded host QUUIDs. It takes effect only when AssetRange=1</p> 
     * @return ExcludedInstanceIds <p>List of excluded host QUUIDs. It takes effect only when AssetRange=1</p>
     */
    public String [] getExcludedInstanceIds() {
        return this.ExcludedInstanceIds;
    }

    /**
     * Set <p>List of excluded host QUUIDs. It takes effect only when AssetRange=1</p>
     * @param ExcludedInstanceIds <p>List of excluded host QUUIDs. It takes effect only when AssetRange=1</p>
     */
    public void setExcludedInstanceIds(String [] ExcludedInstanceIds) {
        this.ExcludedInstanceIds = ExcludedInstanceIds;
    }

    /**
     * Get <p>Security center tag ID list. It takes effect only when AssetRange=3.</p> 
     * @return TagIds <p>Security center tag ID list. It takes effect only when AssetRange=3.</p>
     */
    public Long [] getTagIds() {
        return this.TagIds;
    }

    /**
     * Set <p>Security center tag ID list. It takes effect only when AssetRange=3.</p>
     * @param TagIds <p>Security center tag ID list. It takes effect only when AssetRange=3.</p>
     */
    public void setTagIds(Long [] TagIds) {
        this.TagIds = TagIds;
    }

    /**
     * Get <p>Tencent Cloud tag list. It takes effect only when AssetRange=3<br>Input limit: When AssetRange=3, TagIds and CloudTags cannot be empty at the same time</p> 
     * @return CloudTags <p>Tencent Cloud tag list. It takes effect only when AssetRange=3<br>Input limit: When AssetRange=3, TagIds and CloudTags cannot be empty at the same time</p>
     */
    public String [] getCloudTags() {
        return this.CloudTags;
    }

    /**
     * Set <p>Tencent Cloud tag list. It takes effect only when AssetRange=3<br>Input limit: When AssetRange=3, TagIds and CloudTags cannot be empty at the same time</p>
     * @param CloudTags <p>Tencent Cloud tag list. It takes effect only when AssetRange=3<br>Input limit: When AssetRange=3, TagIds and CloudTags cannot be empty at the same time</p>
     */
    public void setCloudTags(String [] CloudTags) {
        this.CloudTags = CloudTags;
    }

    /**
     * Get <p>Project ID</p> 
     * @return ProjectIds <p>Project ID</p>
     */
    public Long [] getProjectIds() {
        return this.ProjectIds;
    }

    /**
     * Set <p>Project ID</p>
     * @param ProjectIds <p>Project ID</p>
     */
    public void setProjectIds(Long [] ProjectIds) {
        this.ProjectIds = ProjectIds;
    }

    public WebhookAssetScope() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public WebhookAssetScope(WebhookAssetScope source) {
        if (source.AssetRange != null) {
            this.AssetRange = new Long(source.AssetRange);
        }
        if (source.InstanceIds != null) {
            this.InstanceIds = new String[source.InstanceIds.length];
            for (int i = 0; i < source.InstanceIds.length; i++) {
                this.InstanceIds[i] = new String(source.InstanceIds[i]);
            }
        }
        if (source.ExcludedInstanceIds != null) {
            this.ExcludedInstanceIds = new String[source.ExcludedInstanceIds.length];
            for (int i = 0; i < source.ExcludedInstanceIds.length; i++) {
                this.ExcludedInstanceIds[i] = new String(source.ExcludedInstanceIds[i]);
            }
        }
        if (source.TagIds != null) {
            this.TagIds = new Long[source.TagIds.length];
            for (int i = 0; i < source.TagIds.length; i++) {
                this.TagIds[i] = new Long(source.TagIds[i]);
            }
        }
        if (source.CloudTags != null) {
            this.CloudTags = new String[source.CloudTags.length];
            for (int i = 0; i < source.CloudTags.length; i++) {
                this.CloudTags[i] = new String(source.CloudTags[i]);
            }
        }
        if (source.ProjectIds != null) {
            this.ProjectIds = new Long[source.ProjectIds.length];
            for (int i = 0; i < source.ProjectIds.length; i++) {
                this.ProjectIds[i] = new Long(source.ProjectIds[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "AssetRange", this.AssetRange);
        this.setParamArraySimple(map, prefix + "InstanceIds.", this.InstanceIds);
        this.setParamArraySimple(map, prefix + "ExcludedInstanceIds.", this.ExcludedInstanceIds);
        this.setParamArraySimple(map, prefix + "TagIds.", this.TagIds);
        this.setParamArraySimple(map, prefix + "CloudTags.", this.CloudTags);
        this.setParamArraySimple(map, prefix + "ProjectIds.", this.ProjectIds);

    }
}

