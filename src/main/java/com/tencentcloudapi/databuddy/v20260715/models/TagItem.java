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

public class TagItem extends AbstractModel {

    /**
    * Primary key ID of the tag.
    */
    @SerializedName("TagId")
    @Expose
    private String TagId;

    /**
    * Tag name.
    */
    @SerializedName("TagName")
    @Expose
    private String TagName;

    /**
    * Tag description.
    */
    @SerializedName("Description")
    @Expose
    private String Description;

    /**
    * Workspace: all - across workspaces; other values - workspace isolation.
    */
    @SerializedName("WorkspaceId")
    @Expose
    private String WorkspaceId;

    /**
    * Management status. Valid values: 1 - UNCONTROLLED: unmanaged; 2 - SYSTEM_CONTROLLED: system-defined and managed; 3 - CUSTOMER_CONTROLLED: user-defined and managed.
    */
    @SerializedName("Control")
    @Expose
    private Long Control;

    /**
    * UIN of the Tencent Cloud sub-account that created the tag.
    */
    @SerializedName("CreateUserUin")
    @Expose
    private String CreateUserUin;

    /**
    * UIN of the Tencent Cloud sub-account that last modified the tag.
    */
    @SerializedName("UpdateUserUin")
    @Expose
    private String UpdateUserUin;

    /**
    * Creation time (a millisecond timestamp).
    */
    @SerializedName("CreateTime")
    @Expose
    private String CreateTime;

    /**
    * Update time (a millisecond timestamp).
    */
    @SerializedName("ModifyTime")
    @Expose
    private String ModifyTime;

    /**
    * List of tag values. This parameter can be empty when TagType=4 (desensitized tag).
    */
    @SerializedName("TagValues")
    @Expose
    private TagValueItem [] TagValues;

    /**
    * Tag type. Valid values: 1 - GOVERNANCE_LABEL: Governance tag; 2 - CUSTOM_LABEL: Custom tag; 3 - PROPERTY_LABEL: Property tag; 4 - DESENSITIZATION_LABEL: Desensitized tag.
    */
    @SerializedName("Type")
    @Expose
    private Long Type;

    /**
    * Tag source type. Valid values: 1 - system; 2 - custom.
    */
    @SerializedName("SourceType")
    @Expose
    private Long SourceType;

    /**
    * Security compliance type (valid only when Type=4). Valid values: PII/GDPR/HIPAA/PCI-DSS/CCPA/PDPA.
    */
    @SerializedName("SecurityTypes")
    @Expose
    private String [] SecurityTypes;

    /**
    * Brief information of the associated desensitization policy (returned only when Type=4).
    */
    @SerializedName("MaskPolicy")
    @Expose
    private TagMaskPolicyBrief MaskPolicy;

    /**
     * Get Primary key ID of the tag. 
     * @return TagId Primary key ID of the tag.
     */
    public String getTagId() {
        return this.TagId;
    }

    /**
     * Set Primary key ID of the tag.
     * @param TagId Primary key ID of the tag.
     */
    public void setTagId(String TagId) {
        this.TagId = TagId;
    }

    /**
     * Get Tag name. 
     * @return TagName Tag name.
     */
    public String getTagName() {
        return this.TagName;
    }

    /**
     * Set Tag name.
     * @param TagName Tag name.
     */
    public void setTagName(String TagName) {
        this.TagName = TagName;
    }

    /**
     * Get Tag description. 
     * @return Description Tag description.
     */
    public String getDescription() {
        return this.Description;
    }

    /**
     * Set Tag description.
     * @param Description Tag description.
     */
    public void setDescription(String Description) {
        this.Description = Description;
    }

    /**
     * Get Workspace: all - across workspaces; other values - workspace isolation. 
     * @return WorkspaceId Workspace: all - across workspaces; other values - workspace isolation.
     */
    public String getWorkspaceId() {
        return this.WorkspaceId;
    }

    /**
     * Set Workspace: all - across workspaces; other values - workspace isolation.
     * @param WorkspaceId Workspace: all - across workspaces; other values - workspace isolation.
     */
    public void setWorkspaceId(String WorkspaceId) {
        this.WorkspaceId = WorkspaceId;
    }

    /**
     * Get Management status. Valid values: 1 - UNCONTROLLED: unmanaged; 2 - SYSTEM_CONTROLLED: system-defined and managed; 3 - CUSTOMER_CONTROLLED: user-defined and managed. 
     * @return Control Management status. Valid values: 1 - UNCONTROLLED: unmanaged; 2 - SYSTEM_CONTROLLED: system-defined and managed; 3 - CUSTOMER_CONTROLLED: user-defined and managed.
     */
    public Long getControl() {
        return this.Control;
    }

    /**
     * Set Management status. Valid values: 1 - UNCONTROLLED: unmanaged; 2 - SYSTEM_CONTROLLED: system-defined and managed; 3 - CUSTOMER_CONTROLLED: user-defined and managed.
     * @param Control Management status. Valid values: 1 - UNCONTROLLED: unmanaged; 2 - SYSTEM_CONTROLLED: system-defined and managed; 3 - CUSTOMER_CONTROLLED: user-defined and managed.
     */
    public void setControl(Long Control) {
        this.Control = Control;
    }

    /**
     * Get UIN of the Tencent Cloud sub-account that created the tag. 
     * @return CreateUserUin UIN of the Tencent Cloud sub-account that created the tag.
     */
    public String getCreateUserUin() {
        return this.CreateUserUin;
    }

    /**
     * Set UIN of the Tencent Cloud sub-account that created the tag.
     * @param CreateUserUin UIN of the Tencent Cloud sub-account that created the tag.
     */
    public void setCreateUserUin(String CreateUserUin) {
        this.CreateUserUin = CreateUserUin;
    }

    /**
     * Get UIN of the Tencent Cloud sub-account that last modified the tag. 
     * @return UpdateUserUin UIN of the Tencent Cloud sub-account that last modified the tag.
     */
    public String getUpdateUserUin() {
        return this.UpdateUserUin;
    }

    /**
     * Set UIN of the Tencent Cloud sub-account that last modified the tag.
     * @param UpdateUserUin UIN of the Tencent Cloud sub-account that last modified the tag.
     */
    public void setUpdateUserUin(String UpdateUserUin) {
        this.UpdateUserUin = UpdateUserUin;
    }

    /**
     * Get Creation time (a millisecond timestamp). 
     * @return CreateTime Creation time (a millisecond timestamp).
     */
    public String getCreateTime() {
        return this.CreateTime;
    }

    /**
     * Set Creation time (a millisecond timestamp).
     * @param CreateTime Creation time (a millisecond timestamp).
     */
    public void setCreateTime(String CreateTime) {
        this.CreateTime = CreateTime;
    }

    /**
     * Get Update time (a millisecond timestamp). 
     * @return ModifyTime Update time (a millisecond timestamp).
     */
    public String getModifyTime() {
        return this.ModifyTime;
    }

    /**
     * Set Update time (a millisecond timestamp).
     * @param ModifyTime Update time (a millisecond timestamp).
     */
    public void setModifyTime(String ModifyTime) {
        this.ModifyTime = ModifyTime;
    }

    /**
     * Get List of tag values. This parameter can be empty when TagType=4 (desensitized tag). 
     * @return TagValues List of tag values. This parameter can be empty when TagType=4 (desensitized tag).
     */
    public TagValueItem [] getTagValues() {
        return this.TagValues;
    }

    /**
     * Set List of tag values. This parameter can be empty when TagType=4 (desensitized tag).
     * @param TagValues List of tag values. This parameter can be empty when TagType=4 (desensitized tag).
     */
    public void setTagValues(TagValueItem [] TagValues) {
        this.TagValues = TagValues;
    }

    /**
     * Get Tag type. Valid values: 1 - GOVERNANCE_LABEL: Governance tag; 2 - CUSTOM_LABEL: Custom tag; 3 - PROPERTY_LABEL: Property tag; 4 - DESENSITIZATION_LABEL: Desensitized tag. 
     * @return Type Tag type. Valid values: 1 - GOVERNANCE_LABEL: Governance tag; 2 - CUSTOM_LABEL: Custom tag; 3 - PROPERTY_LABEL: Property tag; 4 - DESENSITIZATION_LABEL: Desensitized tag.
     */
    public Long getType() {
        return this.Type;
    }

    /**
     * Set Tag type. Valid values: 1 - GOVERNANCE_LABEL: Governance tag; 2 - CUSTOM_LABEL: Custom tag; 3 - PROPERTY_LABEL: Property tag; 4 - DESENSITIZATION_LABEL: Desensitized tag.
     * @param Type Tag type. Valid values: 1 - GOVERNANCE_LABEL: Governance tag; 2 - CUSTOM_LABEL: Custom tag; 3 - PROPERTY_LABEL: Property tag; 4 - DESENSITIZATION_LABEL: Desensitized tag.
     */
    public void setType(Long Type) {
        this.Type = Type;
    }

    /**
     * Get Tag source type. Valid values: 1 - system; 2 - custom. 
     * @return SourceType Tag source type. Valid values: 1 - system; 2 - custom.
     */
    public Long getSourceType() {
        return this.SourceType;
    }

    /**
     * Set Tag source type. Valid values: 1 - system; 2 - custom.
     * @param SourceType Tag source type. Valid values: 1 - system; 2 - custom.
     */
    public void setSourceType(Long SourceType) {
        this.SourceType = SourceType;
    }

    /**
     * Get Security compliance type (valid only when Type=4). Valid values: PII/GDPR/HIPAA/PCI-DSS/CCPA/PDPA. 
     * @return SecurityTypes Security compliance type (valid only when Type=4). Valid values: PII/GDPR/HIPAA/PCI-DSS/CCPA/PDPA.
     */
    public String [] getSecurityTypes() {
        return this.SecurityTypes;
    }

    /**
     * Set Security compliance type (valid only when Type=4). Valid values: PII/GDPR/HIPAA/PCI-DSS/CCPA/PDPA.
     * @param SecurityTypes Security compliance type (valid only when Type=4). Valid values: PII/GDPR/HIPAA/PCI-DSS/CCPA/PDPA.
     */
    public void setSecurityTypes(String [] SecurityTypes) {
        this.SecurityTypes = SecurityTypes;
    }

    /**
     * Get Brief information of the associated desensitization policy (returned only when Type=4). 
     * @return MaskPolicy Brief information of the associated desensitization policy (returned only when Type=4).
     */
    public TagMaskPolicyBrief getMaskPolicy() {
        return this.MaskPolicy;
    }

    /**
     * Set Brief information of the associated desensitization policy (returned only when Type=4).
     * @param MaskPolicy Brief information of the associated desensitization policy (returned only when Type=4).
     */
    public void setMaskPolicy(TagMaskPolicyBrief MaskPolicy) {
        this.MaskPolicy = MaskPolicy;
    }

    public TagItem() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public TagItem(TagItem source) {
        if (source.TagId != null) {
            this.TagId = new String(source.TagId);
        }
        if (source.TagName != null) {
            this.TagName = new String(source.TagName);
        }
        if (source.Description != null) {
            this.Description = new String(source.Description);
        }
        if (source.WorkspaceId != null) {
            this.WorkspaceId = new String(source.WorkspaceId);
        }
        if (source.Control != null) {
            this.Control = new Long(source.Control);
        }
        if (source.CreateUserUin != null) {
            this.CreateUserUin = new String(source.CreateUserUin);
        }
        if (source.UpdateUserUin != null) {
            this.UpdateUserUin = new String(source.UpdateUserUin);
        }
        if (source.CreateTime != null) {
            this.CreateTime = new String(source.CreateTime);
        }
        if (source.ModifyTime != null) {
            this.ModifyTime = new String(source.ModifyTime);
        }
        if (source.TagValues != null) {
            this.TagValues = new TagValueItem[source.TagValues.length];
            for (int i = 0; i < source.TagValues.length; i++) {
                this.TagValues[i] = new TagValueItem(source.TagValues[i]);
            }
        }
        if (source.Type != null) {
            this.Type = new Long(source.Type);
        }
        if (source.SourceType != null) {
            this.SourceType = new Long(source.SourceType);
        }
        if (source.SecurityTypes != null) {
            this.SecurityTypes = new String[source.SecurityTypes.length];
            for (int i = 0; i < source.SecurityTypes.length; i++) {
                this.SecurityTypes[i] = new String(source.SecurityTypes[i]);
            }
        }
        if (source.MaskPolicy != null) {
            this.MaskPolicy = new TagMaskPolicyBrief(source.MaskPolicy);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "TagId", this.TagId);
        this.setParamSimple(map, prefix + "TagName", this.TagName);
        this.setParamSimple(map, prefix + "Description", this.Description);
        this.setParamSimple(map, prefix + "WorkspaceId", this.WorkspaceId);
        this.setParamSimple(map, prefix + "Control", this.Control);
        this.setParamSimple(map, prefix + "CreateUserUin", this.CreateUserUin);
        this.setParamSimple(map, prefix + "UpdateUserUin", this.UpdateUserUin);
        this.setParamSimple(map, prefix + "CreateTime", this.CreateTime);
        this.setParamSimple(map, prefix + "ModifyTime", this.ModifyTime);
        this.setParamArrayObj(map, prefix + "TagValues.", this.TagValues);
        this.setParamSimple(map, prefix + "Type", this.Type);
        this.setParamSimple(map, prefix + "SourceType", this.SourceType);
        this.setParamArraySimple(map, prefix + "SecurityTypes.", this.SecurityTypes);
        this.setParamObj(map, prefix + "MaskPolicy.", this.MaskPolicy);

    }
}

