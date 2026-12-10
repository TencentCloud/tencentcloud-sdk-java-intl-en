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

public class TagInfo extends AbstractModel {

    /**
    * Tag ID (required as an input parameter).
    */
    @SerializedName("LabelId")
    @Expose
    private String LabelId;

    /**
    * Tag name (required as an input parameter).
    */
    @SerializedName("LabelName")
    @Expose
    private String LabelName;

    /**
    * <p>Tag type (required as an input parameter).</p><p>Valid values:</p><ul><li>1: GOVERNANCE_LABEL: Governance label (manually created on the tag management page)</li><li>2: CUSTOM_LABEL: Custom label (automatically created during tagging)</li><li>3: PROPERTY_LABEL: Property label (Key-Value pair)</li><li>4: DESENSITIZATION_LABEL: Desensitization label (bound to a desensitization policy)</li></ul>
    */
    @SerializedName("Type")
    @Expose
    private Long Type;

    /**
    * Tag value ID (optional). It can be 0 for property labels. It is optional when LabelType=4 (desensitization label).
    */
    @SerializedName("LabelValueId")
    @Expose
    private String LabelValueId;

    /**
    * Tag value (optional). It is optional when LabelType=4 (desensitization label).
    */
    @SerializedName("LabelValue")
    @Expose
    private String LabelValue;

    /**
    * [Output parameter only. Do not specify it as an input parameter.] Indicates whether the tag has been physically deleted (true = deleted).
    */
    @SerializedName("IsDeleted")
    @Expose
    private Boolean IsDeleted;

    /**
    * [Input parameter only. Not returned as an output parameter.] Indicates whether to automatically create a custom label (optional, default: false). true: If LabelName is not empty and the label does not exist, a custom label with LabelType=2 (CUSTOM_LABEL) is automatically created. false: Only existing labels are used for tagging, and an error is reported if the label does not exist.
    */
    @SerializedName("CreateCustomLabel")
    @Expose
    private Boolean CreateCustomLabel;

    /**
     * Get Tag ID (required as an input parameter). 
     * @return LabelId Tag ID (required as an input parameter).
     */
    public String getLabelId() {
        return this.LabelId;
    }

    /**
     * Set Tag ID (required as an input parameter).
     * @param LabelId Tag ID (required as an input parameter).
     */
    public void setLabelId(String LabelId) {
        this.LabelId = LabelId;
    }

    /**
     * Get Tag name (required as an input parameter). 
     * @return LabelName Tag name (required as an input parameter).
     */
    public String getLabelName() {
        return this.LabelName;
    }

    /**
     * Set Tag name (required as an input parameter).
     * @param LabelName Tag name (required as an input parameter).
     */
    public void setLabelName(String LabelName) {
        this.LabelName = LabelName;
    }

    /**
     * Get <p>Tag type (required as an input parameter).</p><p>Valid values:</p><ul><li>1: GOVERNANCE_LABEL: Governance label (manually created on the tag management page)</li><li>2: CUSTOM_LABEL: Custom label (automatically created during tagging)</li><li>3: PROPERTY_LABEL: Property label (Key-Value pair)</li><li>4: DESENSITIZATION_LABEL: Desensitization label (bound to a desensitization policy)</li></ul> 
     * @return Type <p>Tag type (required as an input parameter).</p><p>Valid values:</p><ul><li>1: GOVERNANCE_LABEL: Governance label (manually created on the tag management page)</li><li>2: CUSTOM_LABEL: Custom label (automatically created during tagging)</li><li>3: PROPERTY_LABEL: Property label (Key-Value pair)</li><li>4: DESENSITIZATION_LABEL: Desensitization label (bound to a desensitization policy)</li></ul>
     */
    public Long getType() {
        return this.Type;
    }

    /**
     * Set <p>Tag type (required as an input parameter).</p><p>Valid values:</p><ul><li>1: GOVERNANCE_LABEL: Governance label (manually created on the tag management page)</li><li>2: CUSTOM_LABEL: Custom label (automatically created during tagging)</li><li>3: PROPERTY_LABEL: Property label (Key-Value pair)</li><li>4: DESENSITIZATION_LABEL: Desensitization label (bound to a desensitization policy)</li></ul>
     * @param Type <p>Tag type (required as an input parameter).</p><p>Valid values:</p><ul><li>1: GOVERNANCE_LABEL: Governance label (manually created on the tag management page)</li><li>2: CUSTOM_LABEL: Custom label (automatically created during tagging)</li><li>3: PROPERTY_LABEL: Property label (Key-Value pair)</li><li>4: DESENSITIZATION_LABEL: Desensitization label (bound to a desensitization policy)</li></ul>
     */
    public void setType(Long Type) {
        this.Type = Type;
    }

    /**
     * Get Tag value ID (optional). It can be 0 for property labels. It is optional when LabelType=4 (desensitization label). 
     * @return LabelValueId Tag value ID (optional). It can be 0 for property labels. It is optional when LabelType=4 (desensitization label).
     */
    public String getLabelValueId() {
        return this.LabelValueId;
    }

    /**
     * Set Tag value ID (optional). It can be 0 for property labels. It is optional when LabelType=4 (desensitization label).
     * @param LabelValueId Tag value ID (optional). It can be 0 for property labels. It is optional when LabelType=4 (desensitization label).
     */
    public void setLabelValueId(String LabelValueId) {
        this.LabelValueId = LabelValueId;
    }

    /**
     * Get Tag value (optional). It is optional when LabelType=4 (desensitization label). 
     * @return LabelValue Tag value (optional). It is optional when LabelType=4 (desensitization label).
     */
    public String getLabelValue() {
        return this.LabelValue;
    }

    /**
     * Set Tag value (optional). It is optional when LabelType=4 (desensitization label).
     * @param LabelValue Tag value (optional). It is optional when LabelType=4 (desensitization label).
     */
    public void setLabelValue(String LabelValue) {
        this.LabelValue = LabelValue;
    }

    /**
     * Get [Output parameter only. Do not specify it as an input parameter.] Indicates whether the tag has been physically deleted (true = deleted). 
     * @return IsDeleted [Output parameter only. Do not specify it as an input parameter.] Indicates whether the tag has been physically deleted (true = deleted).
     */
    public Boolean getIsDeleted() {
        return this.IsDeleted;
    }

    /**
     * Set [Output parameter only. Do not specify it as an input parameter.] Indicates whether the tag has been physically deleted (true = deleted).
     * @param IsDeleted [Output parameter only. Do not specify it as an input parameter.] Indicates whether the tag has been physically deleted (true = deleted).
     */
    public void setIsDeleted(Boolean IsDeleted) {
        this.IsDeleted = IsDeleted;
    }

    /**
     * Get [Input parameter only. Not returned as an output parameter.] Indicates whether to automatically create a custom label (optional, default: false). true: If LabelName is not empty and the label does not exist, a custom label with LabelType=2 (CUSTOM_LABEL) is automatically created. false: Only existing labels are used for tagging, and an error is reported if the label does not exist. 
     * @return CreateCustomLabel [Input parameter only. Not returned as an output parameter.] Indicates whether to automatically create a custom label (optional, default: false). true: If LabelName is not empty and the label does not exist, a custom label with LabelType=2 (CUSTOM_LABEL) is automatically created. false: Only existing labels are used for tagging, and an error is reported if the label does not exist.
     */
    public Boolean getCreateCustomLabel() {
        return this.CreateCustomLabel;
    }

    /**
     * Set [Input parameter only. Not returned as an output parameter.] Indicates whether to automatically create a custom label (optional, default: false). true: If LabelName is not empty and the label does not exist, a custom label with LabelType=2 (CUSTOM_LABEL) is automatically created. false: Only existing labels are used for tagging, and an error is reported if the label does not exist.
     * @param CreateCustomLabel [Input parameter only. Not returned as an output parameter.] Indicates whether to automatically create a custom label (optional, default: false). true: If LabelName is not empty and the label does not exist, a custom label with LabelType=2 (CUSTOM_LABEL) is automatically created. false: Only existing labels are used for tagging, and an error is reported if the label does not exist.
     */
    public void setCreateCustomLabel(Boolean CreateCustomLabel) {
        this.CreateCustomLabel = CreateCustomLabel;
    }

    public TagInfo() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public TagInfo(TagInfo source) {
        if (source.LabelId != null) {
            this.LabelId = new String(source.LabelId);
        }
        if (source.LabelName != null) {
            this.LabelName = new String(source.LabelName);
        }
        if (source.Type != null) {
            this.Type = new Long(source.Type);
        }
        if (source.LabelValueId != null) {
            this.LabelValueId = new String(source.LabelValueId);
        }
        if (source.LabelValue != null) {
            this.LabelValue = new String(source.LabelValue);
        }
        if (source.IsDeleted != null) {
            this.IsDeleted = new Boolean(source.IsDeleted);
        }
        if (source.CreateCustomLabel != null) {
            this.CreateCustomLabel = new Boolean(source.CreateCustomLabel);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "LabelId", this.LabelId);
        this.setParamSimple(map, prefix + "LabelName", this.LabelName);
        this.setParamSimple(map, prefix + "Type", this.Type);
        this.setParamSimple(map, prefix + "LabelValueId", this.LabelValueId);
        this.setParamSimple(map, prefix + "LabelValue", this.LabelValue);
        this.setParamSimple(map, prefix + "IsDeleted", this.IsDeleted);
        this.setParamSimple(map, prefix + "CreateCustomLabel", this.CreateCustomLabel);

    }
}

