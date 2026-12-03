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
package com.tencentcloudapi.antiddos.v20250903.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class ProtectionInfo extends AbstractModel {

    /**
    * <p>ID of the protection instance.</p>
    */
    @SerializedName("ProtectionId")
    @Expose
    private String ProtectionId;

    /**
    * <p>Name of the protection instance.</p>
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * <p>Protection level of the protection instance.</p><p>Valid values:</p><ul><li>advanced: Advanced protection;</li><li>ultimate: Ultimate protection.</li></ul>
    */
    @SerializedName("ProtectionLevel")
    @Expose
    private String ProtectionLevel;

    /**
    * <p>Status of the protection instance.</p><p>Valid values:</p><ul><li>protecting: Protecting;</li><li>processing: Processing;</li><li>disabling: Disabling;</li><li>disabled: Disabled.</li></ul>
    */
    @SerializedName("Status")
    @Expose
    private String Status;

    /**
    * <p>List of resource tags.</p>
    */
    @SerializedName("Tags")
    @Expose
    private TagInfo [] Tags;

    /**
    * <p>Number of protected resources in the protection instance.</p>
    */
    @SerializedName("ResourceCount")
    @Expose
    private Long ResourceCount;

    /**
     * Get <p>ID of the protection instance.</p> 
     * @return ProtectionId <p>ID of the protection instance.</p>
     */
    public String getProtectionId() {
        return this.ProtectionId;
    }

    /**
     * Set <p>ID of the protection instance.</p>
     * @param ProtectionId <p>ID of the protection instance.</p>
     */
    public void setProtectionId(String ProtectionId) {
        this.ProtectionId = ProtectionId;
    }

    /**
     * Get <p>Name of the protection instance.</p> 
     * @return Name <p>Name of the protection instance.</p>
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Set <p>Name of the protection instance.</p>
     * @param Name <p>Name of the protection instance.</p>
     */
    public void setName(String Name) {
        this.Name = Name;
    }

    /**
     * Get <p>Protection level of the protection instance.</p><p>Valid values:</p><ul><li>advanced: Advanced protection;</li><li>ultimate: Ultimate protection.</li></ul> 
     * @return ProtectionLevel <p>Protection level of the protection instance.</p><p>Valid values:</p><ul><li>advanced: Advanced protection;</li><li>ultimate: Ultimate protection.</li></ul>
     */
    public String getProtectionLevel() {
        return this.ProtectionLevel;
    }

    /**
     * Set <p>Protection level of the protection instance.</p><p>Valid values:</p><ul><li>advanced: Advanced protection;</li><li>ultimate: Ultimate protection.</li></ul>
     * @param ProtectionLevel <p>Protection level of the protection instance.</p><p>Valid values:</p><ul><li>advanced: Advanced protection;</li><li>ultimate: Ultimate protection.</li></ul>
     */
    public void setProtectionLevel(String ProtectionLevel) {
        this.ProtectionLevel = ProtectionLevel;
    }

    /**
     * Get <p>Status of the protection instance.</p><p>Valid values:</p><ul><li>protecting: Protecting;</li><li>processing: Processing;</li><li>disabling: Disabling;</li><li>disabled: Disabled.</li></ul> 
     * @return Status <p>Status of the protection instance.</p><p>Valid values:</p><ul><li>protecting: Protecting;</li><li>processing: Processing;</li><li>disabling: Disabling;</li><li>disabled: Disabled.</li></ul>
     */
    public String getStatus() {
        return this.Status;
    }

    /**
     * Set <p>Status of the protection instance.</p><p>Valid values:</p><ul><li>protecting: Protecting;</li><li>processing: Processing;</li><li>disabling: Disabling;</li><li>disabled: Disabled.</li></ul>
     * @param Status <p>Status of the protection instance.</p><p>Valid values:</p><ul><li>protecting: Protecting;</li><li>processing: Processing;</li><li>disabling: Disabling;</li><li>disabled: Disabled.</li></ul>
     */
    public void setStatus(String Status) {
        this.Status = Status;
    }

    /**
     * Get <p>List of resource tags.</p> 
     * @return Tags <p>List of resource tags.</p>
     */
    public TagInfo [] getTags() {
        return this.Tags;
    }

    /**
     * Set <p>List of resource tags.</p>
     * @param Tags <p>List of resource tags.</p>
     */
    public void setTags(TagInfo [] Tags) {
        this.Tags = Tags;
    }

    /**
     * Get <p>Number of protected resources in the protection instance.</p> 
     * @return ResourceCount <p>Number of protected resources in the protection instance.</p>
     */
    public Long getResourceCount() {
        return this.ResourceCount;
    }

    /**
     * Set <p>Number of protected resources in the protection instance.</p>
     * @param ResourceCount <p>Number of protected resources in the protection instance.</p>
     */
    public void setResourceCount(Long ResourceCount) {
        this.ResourceCount = ResourceCount;
    }

    public ProtectionInfo() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ProtectionInfo(ProtectionInfo source) {
        if (source.ProtectionId != null) {
            this.ProtectionId = new String(source.ProtectionId);
        }
        if (source.Name != null) {
            this.Name = new String(source.Name);
        }
        if (source.ProtectionLevel != null) {
            this.ProtectionLevel = new String(source.ProtectionLevel);
        }
        if (source.Status != null) {
            this.Status = new String(source.Status);
        }
        if (source.Tags != null) {
            this.Tags = new TagInfo[source.Tags.length];
            for (int i = 0; i < source.Tags.length; i++) {
                this.Tags[i] = new TagInfo(source.Tags[i]);
            }
        }
        if (source.ResourceCount != null) {
            this.ResourceCount = new Long(source.ResourceCount);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ProtectionId", this.ProtectionId);
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamSimple(map, prefix + "ProtectionLevel", this.ProtectionLevel);
        this.setParamSimple(map, prefix + "Status", this.Status);
        this.setParamArrayObj(map, prefix + "Tags.", this.Tags);
        this.setParamSimple(map, prefix + "ResourceCount", this.ResourceCount);

    }
}

