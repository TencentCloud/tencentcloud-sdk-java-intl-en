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

public class CreateTagInfo extends AbstractModel {

    /**
    * <p>Tag name (required, up to 255 characters).</p>
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * <p>Tag description (optional, up to 1,000 characters).</p>
    */
    @SerializedName("Description")
    @Expose
    private String Description;

    /**
    * <p>Management status (optional, default: 1, unmanaged).</p><p>Valid values:</p><ul><li>1: UNCONTROLLED: unmanaged</li><li>2: SYSTEM_CONTROLLED: system-defined and managed</li><li>3: CUSTOMER_CONTROLLED: user-defined and managed</li></ul>
    */
    @SerializedName("Control")
    @Expose
    private Long Control;

    /**
    * <p>List of tag values (optional). This parameter is optional when Type=4 (desensitization tag).</p>
    */
    @SerializedName("TagValues")
    @Expose
    private CreateTagValueInfo [] TagValues;

    /**
    * <p>Tag type.</p><p>Valid values:</p><ul><li>1: Governance tag</li><li>2: Custom tag</li><li>3: Attribute tag</li><li>4: Desensitization tag</li></ul>
    */
    @SerializedName("Type")
    @Expose
    private Long Type;

    /**
    * <p>Tag source type.</p><p>Valid values:</p><ul><li>1: System tag</li><li>2: Custom tag</li></ul>
    */
    @SerializedName("SourceType")
    @Expose
    private Long SourceType;

    /**
    * <p>List of security compliance types. This parameter is valid only for desensitization tags (Type=4).</p><p>Valid values: PII / GDPR / HIPAA / PCI-DSS / CCPA / PDPA.</p>
    */
    @SerializedName("SecurityTypes")
    @Expose
    private String [] SecurityTypes;

    /**
    * <p>ID of the associated desensitization policy. This parameter is valid only when Type=4 (desensitization tag), and can be empty. An empty string indicates that no policy is associated and only the tag is created.</p>
    */
    @SerializedName("PolicyId")
    @Expose
    private String PolicyId;

    /**
    * <p>Workspace ID of the associated caller. This parameter is valid only when PolicyId is not empty.</p>
    */
    @SerializedName("PolicyBindingWorkspaceId")
    @Expose
    private String PolicyBindingWorkspaceId;

    /**
     * Get <p>Tag name (required, up to 255 characters).</p> 
     * @return Name <p>Tag name (required, up to 255 characters).</p>
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Set <p>Tag name (required, up to 255 characters).</p>
     * @param Name <p>Tag name (required, up to 255 characters).</p>
     */
    public void setName(String Name) {
        this.Name = Name;
    }

    /**
     * Get <p>Tag description (optional, up to 1,000 characters).</p> 
     * @return Description <p>Tag description (optional, up to 1,000 characters).</p>
     */
    public String getDescription() {
        return this.Description;
    }

    /**
     * Set <p>Tag description (optional, up to 1,000 characters).</p>
     * @param Description <p>Tag description (optional, up to 1,000 characters).</p>
     */
    public void setDescription(String Description) {
        this.Description = Description;
    }

    /**
     * Get <p>Management status (optional, default: 1, unmanaged).</p><p>Valid values:</p><ul><li>1: UNCONTROLLED: unmanaged</li><li>2: SYSTEM_CONTROLLED: system-defined and managed</li><li>3: CUSTOMER_CONTROLLED: user-defined and managed</li></ul> 
     * @return Control <p>Management status (optional, default: 1, unmanaged).</p><p>Valid values:</p><ul><li>1: UNCONTROLLED: unmanaged</li><li>2: SYSTEM_CONTROLLED: system-defined and managed</li><li>3: CUSTOMER_CONTROLLED: user-defined and managed</li></ul>
     */
    public Long getControl() {
        return this.Control;
    }

    /**
     * Set <p>Management status (optional, default: 1, unmanaged).</p><p>Valid values:</p><ul><li>1: UNCONTROLLED: unmanaged</li><li>2: SYSTEM_CONTROLLED: system-defined and managed</li><li>3: CUSTOMER_CONTROLLED: user-defined and managed</li></ul>
     * @param Control <p>Management status (optional, default: 1, unmanaged).</p><p>Valid values:</p><ul><li>1: UNCONTROLLED: unmanaged</li><li>2: SYSTEM_CONTROLLED: system-defined and managed</li><li>3: CUSTOMER_CONTROLLED: user-defined and managed</li></ul>
     */
    public void setControl(Long Control) {
        this.Control = Control;
    }

    /**
     * Get <p>List of tag values (optional). This parameter is optional when Type=4 (desensitization tag).</p> 
     * @return TagValues <p>List of tag values (optional). This parameter is optional when Type=4 (desensitization tag).</p>
     */
    public CreateTagValueInfo [] getTagValues() {
        return this.TagValues;
    }

    /**
     * Set <p>List of tag values (optional). This parameter is optional when Type=4 (desensitization tag).</p>
     * @param TagValues <p>List of tag values (optional). This parameter is optional when Type=4 (desensitization tag).</p>
     */
    public void setTagValues(CreateTagValueInfo [] TagValues) {
        this.TagValues = TagValues;
    }

    /**
     * Get <p>Tag type.</p><p>Valid values:</p><ul><li>1: Governance tag</li><li>2: Custom tag</li><li>3: Attribute tag</li><li>4: Desensitization tag</li></ul> 
     * @return Type <p>Tag type.</p><p>Valid values:</p><ul><li>1: Governance tag</li><li>2: Custom tag</li><li>3: Attribute tag</li><li>4: Desensitization tag</li></ul>
     */
    public Long getType() {
        return this.Type;
    }

    /**
     * Set <p>Tag type.</p><p>Valid values:</p><ul><li>1: Governance tag</li><li>2: Custom tag</li><li>3: Attribute tag</li><li>4: Desensitization tag</li></ul>
     * @param Type <p>Tag type.</p><p>Valid values:</p><ul><li>1: Governance tag</li><li>2: Custom tag</li><li>3: Attribute tag</li><li>4: Desensitization tag</li></ul>
     */
    public void setType(Long Type) {
        this.Type = Type;
    }

    /**
     * Get <p>Tag source type.</p><p>Valid values:</p><ul><li>1: System tag</li><li>2: Custom tag</li></ul> 
     * @return SourceType <p>Tag source type.</p><p>Valid values:</p><ul><li>1: System tag</li><li>2: Custom tag</li></ul>
     */
    public Long getSourceType() {
        return this.SourceType;
    }

    /**
     * Set <p>Tag source type.</p><p>Valid values:</p><ul><li>1: System tag</li><li>2: Custom tag</li></ul>
     * @param SourceType <p>Tag source type.</p><p>Valid values:</p><ul><li>1: System tag</li><li>2: Custom tag</li></ul>
     */
    public void setSourceType(Long SourceType) {
        this.SourceType = SourceType;
    }

    /**
     * Get <p>List of security compliance types. This parameter is valid only for desensitization tags (Type=4).</p><p>Valid values: PII / GDPR / HIPAA / PCI-DSS / CCPA / PDPA.</p> 
     * @return SecurityTypes <p>List of security compliance types. This parameter is valid only for desensitization tags (Type=4).</p><p>Valid values: PII / GDPR / HIPAA / PCI-DSS / CCPA / PDPA.</p>
     */
    public String [] getSecurityTypes() {
        return this.SecurityTypes;
    }

    /**
     * Set <p>List of security compliance types. This parameter is valid only for desensitization tags (Type=4).</p><p>Valid values: PII / GDPR / HIPAA / PCI-DSS / CCPA / PDPA.</p>
     * @param SecurityTypes <p>List of security compliance types. This parameter is valid only for desensitization tags (Type=4).</p><p>Valid values: PII / GDPR / HIPAA / PCI-DSS / CCPA / PDPA.</p>
     */
    public void setSecurityTypes(String [] SecurityTypes) {
        this.SecurityTypes = SecurityTypes;
    }

    /**
     * Get <p>ID of the associated desensitization policy. This parameter is valid only when Type=4 (desensitization tag), and can be empty. An empty string indicates that no policy is associated and only the tag is created.</p> 
     * @return PolicyId <p>ID of the associated desensitization policy. This parameter is valid only when Type=4 (desensitization tag), and can be empty. An empty string indicates that no policy is associated and only the tag is created.</p>
     */
    public String getPolicyId() {
        return this.PolicyId;
    }

    /**
     * Set <p>ID of the associated desensitization policy. This parameter is valid only when Type=4 (desensitization tag), and can be empty. An empty string indicates that no policy is associated and only the tag is created.</p>
     * @param PolicyId <p>ID of the associated desensitization policy. This parameter is valid only when Type=4 (desensitization tag), and can be empty. An empty string indicates that no policy is associated and only the tag is created.</p>
     */
    public void setPolicyId(String PolicyId) {
        this.PolicyId = PolicyId;
    }

    /**
     * Get <p>Workspace ID of the associated caller. This parameter is valid only when PolicyId is not empty.</p> 
     * @return PolicyBindingWorkspaceId <p>Workspace ID of the associated caller. This parameter is valid only when PolicyId is not empty.</p>
     */
    public String getPolicyBindingWorkspaceId() {
        return this.PolicyBindingWorkspaceId;
    }

    /**
     * Set <p>Workspace ID of the associated caller. This parameter is valid only when PolicyId is not empty.</p>
     * @param PolicyBindingWorkspaceId <p>Workspace ID of the associated caller. This parameter is valid only when PolicyId is not empty.</p>
     */
    public void setPolicyBindingWorkspaceId(String PolicyBindingWorkspaceId) {
        this.PolicyBindingWorkspaceId = PolicyBindingWorkspaceId;
    }

    public CreateTagInfo() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CreateTagInfo(CreateTagInfo source) {
        if (source.Name != null) {
            this.Name = new String(source.Name);
        }
        if (source.Description != null) {
            this.Description = new String(source.Description);
        }
        if (source.Control != null) {
            this.Control = new Long(source.Control);
        }
        if (source.TagValues != null) {
            this.TagValues = new CreateTagValueInfo[source.TagValues.length];
            for (int i = 0; i < source.TagValues.length; i++) {
                this.TagValues[i] = new CreateTagValueInfo(source.TagValues[i]);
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
        if (source.PolicyId != null) {
            this.PolicyId = new String(source.PolicyId);
        }
        if (source.PolicyBindingWorkspaceId != null) {
            this.PolicyBindingWorkspaceId = new String(source.PolicyBindingWorkspaceId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamSimple(map, prefix + "Description", this.Description);
        this.setParamSimple(map, prefix + "Control", this.Control);
        this.setParamArrayObj(map, prefix + "TagValues.", this.TagValues);
        this.setParamSimple(map, prefix + "Type", this.Type);
        this.setParamSimple(map, prefix + "SourceType", this.SourceType);
        this.setParamArraySimple(map, prefix + "SecurityTypes.", this.SecurityTypes);
        this.setParamSimple(map, prefix + "PolicyId", this.PolicyId);
        this.setParamSimple(map, prefix + "PolicyBindingWorkspaceId", this.PolicyBindingWorkspaceId);

    }
}

