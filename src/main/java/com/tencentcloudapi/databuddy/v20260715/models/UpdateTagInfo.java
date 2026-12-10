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

public class UpdateTagInfo extends AbstractModel {

    /**
    * Tag ID (required). Source: Items[].TagId returned by ListTags or TagIds[] returned by CreateTags.
    */
    @SerializedName("TagId")
    @Expose
    private Long TagId;

    /**
    * Tag name (optional; Cannot be modified for system tags with SourceType=1).
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * Tag description (optional).
    */
    @SerializedName("Description")
    @Expose
    private String Description;

    /**
    * Management status (optional; If not passed, the original value remains unchanged). Valid values: 1-UNCONTROLLED, 2-SYSTEM_CONTROLLED, 3-CUSTOMER_CONTROLLED.
    */
    @SerializedName("Control")
    @Expose
    private Long Control;

    /**
    * List of tag values (optional; Cannot be modified for system tags with SourceType=1). Source of TagValues[].TagValueId: Items[].TagValues[].TagValueId returned by ListTags (0 indicates a new addition).
    */
    @SerializedName("TagValues")
    @Expose
    private UpdateTagValueInfo [] TagValues;

    /**
    * Security specification change (only valid for Type=4 desensitization tags). If not passed, the original value remains unchanged. If SecurityTypes.Values=[] (empty array) is passed, it is explicitly cleared. If a non-empty value is passed, it is overwritten. Valid values: PII/GDPR/HIPAA/PCI-DSS/CCPA/PDPA.
    */
    @SerializedName("SecurityTypes")
    @Expose
    private UpdateSecurityTypes SecurityTypes;

    /**
    * Desensitization policy association change (only valid for Type=4 desensitization tags). If not passed, the original association remains unchanged. If PolicyId is non-empty, it is associated or replaced. If PolicyId is an empty string, it is unbound. ⚠️ A desensitization tag can be associated with only 1 desensitization policy at a time.
    */
    @SerializedName("Policy")
    @Expose
    private UpdatePolicyAttaching Policy;

    /**
     * Get Tag ID (required). Source: Items[].TagId returned by ListTags or TagIds[] returned by CreateTags. 
     * @return TagId Tag ID (required). Source: Items[].TagId returned by ListTags or TagIds[] returned by CreateTags.
     */
    public Long getTagId() {
        return this.TagId;
    }

    /**
     * Set Tag ID (required). Source: Items[].TagId returned by ListTags or TagIds[] returned by CreateTags.
     * @param TagId Tag ID (required). Source: Items[].TagId returned by ListTags or TagIds[] returned by CreateTags.
     */
    public void setTagId(Long TagId) {
        this.TagId = TagId;
    }

    /**
     * Get Tag name (optional; Cannot be modified for system tags with SourceType=1). 
     * @return Name Tag name (optional; Cannot be modified for system tags with SourceType=1).
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Set Tag name (optional; Cannot be modified for system tags with SourceType=1).
     * @param Name Tag name (optional; Cannot be modified for system tags with SourceType=1).
     */
    public void setName(String Name) {
        this.Name = Name;
    }

    /**
     * Get Tag description (optional). 
     * @return Description Tag description (optional).
     */
    public String getDescription() {
        return this.Description;
    }

    /**
     * Set Tag description (optional).
     * @param Description Tag description (optional).
     */
    public void setDescription(String Description) {
        this.Description = Description;
    }

    /**
     * Get Management status (optional; If not passed, the original value remains unchanged). Valid values: 1-UNCONTROLLED, 2-SYSTEM_CONTROLLED, 3-CUSTOMER_CONTROLLED. 
     * @return Control Management status (optional; If not passed, the original value remains unchanged). Valid values: 1-UNCONTROLLED, 2-SYSTEM_CONTROLLED, 3-CUSTOMER_CONTROLLED.
     */
    public Long getControl() {
        return this.Control;
    }

    /**
     * Set Management status (optional; If not passed, the original value remains unchanged). Valid values: 1-UNCONTROLLED, 2-SYSTEM_CONTROLLED, 3-CUSTOMER_CONTROLLED.
     * @param Control Management status (optional; If not passed, the original value remains unchanged). Valid values: 1-UNCONTROLLED, 2-SYSTEM_CONTROLLED, 3-CUSTOMER_CONTROLLED.
     */
    public void setControl(Long Control) {
        this.Control = Control;
    }

    /**
     * Get List of tag values (optional; Cannot be modified for system tags with SourceType=1). Source of TagValues[].TagValueId: Items[].TagValues[].TagValueId returned by ListTags (0 indicates a new addition). 
     * @return TagValues List of tag values (optional; Cannot be modified for system tags with SourceType=1). Source of TagValues[].TagValueId: Items[].TagValues[].TagValueId returned by ListTags (0 indicates a new addition).
     */
    public UpdateTagValueInfo [] getTagValues() {
        return this.TagValues;
    }

    /**
     * Set List of tag values (optional; Cannot be modified for system tags with SourceType=1). Source of TagValues[].TagValueId: Items[].TagValues[].TagValueId returned by ListTags (0 indicates a new addition).
     * @param TagValues List of tag values (optional; Cannot be modified for system tags with SourceType=1). Source of TagValues[].TagValueId: Items[].TagValues[].TagValueId returned by ListTags (0 indicates a new addition).
     */
    public void setTagValues(UpdateTagValueInfo [] TagValues) {
        this.TagValues = TagValues;
    }

    /**
     * Get Security specification change (only valid for Type=4 desensitization tags). If not passed, the original value remains unchanged. If SecurityTypes.Values=[] (empty array) is passed, it is explicitly cleared. If a non-empty value is passed, it is overwritten. Valid values: PII/GDPR/HIPAA/PCI-DSS/CCPA/PDPA. 
     * @return SecurityTypes Security specification change (only valid for Type=4 desensitization tags). If not passed, the original value remains unchanged. If SecurityTypes.Values=[] (empty array) is passed, it is explicitly cleared. If a non-empty value is passed, it is overwritten. Valid values: PII/GDPR/HIPAA/PCI-DSS/CCPA/PDPA.
     */
    public UpdateSecurityTypes getSecurityTypes() {
        return this.SecurityTypes;
    }

    /**
     * Set Security specification change (only valid for Type=4 desensitization tags). If not passed, the original value remains unchanged. If SecurityTypes.Values=[] (empty array) is passed, it is explicitly cleared. If a non-empty value is passed, it is overwritten. Valid values: PII/GDPR/HIPAA/PCI-DSS/CCPA/PDPA.
     * @param SecurityTypes Security specification change (only valid for Type=4 desensitization tags). If not passed, the original value remains unchanged. If SecurityTypes.Values=[] (empty array) is passed, it is explicitly cleared. If a non-empty value is passed, it is overwritten. Valid values: PII/GDPR/HIPAA/PCI-DSS/CCPA/PDPA.
     */
    public void setSecurityTypes(UpdateSecurityTypes SecurityTypes) {
        this.SecurityTypes = SecurityTypes;
    }

    /**
     * Get Desensitization policy association change (only valid for Type=4 desensitization tags). If not passed, the original association remains unchanged. If PolicyId is non-empty, it is associated or replaced. If PolicyId is an empty string, it is unbound. ⚠️ A desensitization tag can be associated with only 1 desensitization policy at a time. 
     * @return Policy Desensitization policy association change (only valid for Type=4 desensitization tags). If not passed, the original association remains unchanged. If PolicyId is non-empty, it is associated or replaced. If PolicyId is an empty string, it is unbound. ⚠️ A desensitization tag can be associated with only 1 desensitization policy at a time.
     */
    public UpdatePolicyAttaching getPolicy() {
        return this.Policy;
    }

    /**
     * Set Desensitization policy association change (only valid for Type=4 desensitization tags). If not passed, the original association remains unchanged. If PolicyId is non-empty, it is associated or replaced. If PolicyId is an empty string, it is unbound. ⚠️ A desensitization tag can be associated with only 1 desensitization policy at a time.
     * @param Policy Desensitization policy association change (only valid for Type=4 desensitization tags). If not passed, the original association remains unchanged. If PolicyId is non-empty, it is associated or replaced. If PolicyId is an empty string, it is unbound. ⚠️ A desensitization tag can be associated with only 1 desensitization policy at a time.
     */
    public void setPolicy(UpdatePolicyAttaching Policy) {
        this.Policy = Policy;
    }

    public UpdateTagInfo() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public UpdateTagInfo(UpdateTagInfo source) {
        if (source.TagId != null) {
            this.TagId = new Long(source.TagId);
        }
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
            this.TagValues = new UpdateTagValueInfo[source.TagValues.length];
            for (int i = 0; i < source.TagValues.length; i++) {
                this.TagValues[i] = new UpdateTagValueInfo(source.TagValues[i]);
            }
        }
        if (source.SecurityTypes != null) {
            this.SecurityTypes = new UpdateSecurityTypes(source.SecurityTypes);
        }
        if (source.Policy != null) {
            this.Policy = new UpdatePolicyAttaching(source.Policy);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "TagId", this.TagId);
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamSimple(map, prefix + "Description", this.Description);
        this.setParamSimple(map, prefix + "Control", this.Control);
        this.setParamArrayObj(map, prefix + "TagValues.", this.TagValues);
        this.setParamObj(map, prefix + "SecurityTypes.", this.SecurityTypes);
        this.setParamObj(map, prefix + "Policy.", this.Policy);

    }
}

