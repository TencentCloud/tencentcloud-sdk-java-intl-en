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

public class FieldTagInfo extends AbstractModel {

    /**
    * Field name (required); In the label clearing scenario (LabelId=-1), it is the name of the field to be cleared.
    */
    @SerializedName("FieldName")
    @Expose
    private String FieldName;

    /**
    * <p>Tag ID</p><p>Special value: -1 indicates "clear tag", which only takes effect in the BatchAttachAssetTag API: The server will clear all existing field tags under this FieldName. When -1 is used, FieldName is required, and other fields can be left empty.</p>
    */
    @SerializedName("LabelId")
    @Expose
    private String LabelId;

    /**
    * Tag name (optional)
    */
    @SerializedName("LabelName")
    @Expose
    private String LabelName;

    /**
    * <p>Tag type</p><p>Valid values:</p><ul><li>1: GOVERNANCE_LABEL: Governance tag</li><li>2: CUSTOM_LABEL: Custom tag</li><li>3: PROPERTY_LABEL: Property tag</li><li>4: DESENSITIZATION_LABEL: Desensitization tag</li></ul><p>Field tagging rule: LabelValue is required for non-desensitization tags (1/2/3); LabelValue can be empty for desensitization tags (4).</p>
    */
    @SerializedName("LabelType")
    @Expose
    private Long LabelType;

    /**
    * Field type (optional), such as string, int, bigint, etc.
    */
    @SerializedName("FieldType")
    @Expose
    private String FieldType;

    /**
    * Tag value ID (optional); Recommended for non-desensitization tags (LabelType!=4); Can be 0 for property tags (LabelType=3); Can be left empty for desensitization tags (LabelType=4) and the clear tag scenario (LabelId=-1).
    */
    @SerializedName("LabelValueId")
    @Expose
    private String LabelValueId;

    /**
    * Tag value; Required for non-desensitization tags (LabelType!=4), for example, governance/custom/property tags all need to carry business semantic values; Can be empty for desensitization tags (LabelType=4) and the clear tag scenario (LabelId=-1).
    */
    @SerializedName("LabelValue")
    @Expose
    private String LabelValue;

    /**
     * Get Field name (required); In the label clearing scenario (LabelId=-1), it is the name of the field to be cleared. 
     * @return FieldName Field name (required); In the label clearing scenario (LabelId=-1), it is the name of the field to be cleared.
     */
    public String getFieldName() {
        return this.FieldName;
    }

    /**
     * Set Field name (required); In the label clearing scenario (LabelId=-1), it is the name of the field to be cleared.
     * @param FieldName Field name (required); In the label clearing scenario (LabelId=-1), it is the name of the field to be cleared.
     */
    public void setFieldName(String FieldName) {
        this.FieldName = FieldName;
    }

    /**
     * Get <p>Tag ID</p><p>Special value: -1 indicates "clear tag", which only takes effect in the BatchAttachAssetTag API: The server will clear all existing field tags under this FieldName. When -1 is used, FieldName is required, and other fields can be left empty.</p> 
     * @return LabelId <p>Tag ID</p><p>Special value: -1 indicates "clear tag", which only takes effect in the BatchAttachAssetTag API: The server will clear all existing field tags under this FieldName. When -1 is used, FieldName is required, and other fields can be left empty.</p>
     */
    public String getLabelId() {
        return this.LabelId;
    }

    /**
     * Set <p>Tag ID</p><p>Special value: -1 indicates "clear tag", which only takes effect in the BatchAttachAssetTag API: The server will clear all existing field tags under this FieldName. When -1 is used, FieldName is required, and other fields can be left empty.</p>
     * @param LabelId <p>Tag ID</p><p>Special value: -1 indicates "clear tag", which only takes effect in the BatchAttachAssetTag API: The server will clear all existing field tags under this FieldName. When -1 is used, FieldName is required, and other fields can be left empty.</p>
     */
    public void setLabelId(String LabelId) {
        this.LabelId = LabelId;
    }

    /**
     * Get Tag name (optional) 
     * @return LabelName Tag name (optional)
     */
    public String getLabelName() {
        return this.LabelName;
    }

    /**
     * Set Tag name (optional)
     * @param LabelName Tag name (optional)
     */
    public void setLabelName(String LabelName) {
        this.LabelName = LabelName;
    }

    /**
     * Get <p>Tag type</p><p>Valid values:</p><ul><li>1: GOVERNANCE_LABEL: Governance tag</li><li>2: CUSTOM_LABEL: Custom tag</li><li>3: PROPERTY_LABEL: Property tag</li><li>4: DESENSITIZATION_LABEL: Desensitization tag</li></ul><p>Field tagging rule: LabelValue is required for non-desensitization tags (1/2/3); LabelValue can be empty for desensitization tags (4).</p> 
     * @return LabelType <p>Tag type</p><p>Valid values:</p><ul><li>1: GOVERNANCE_LABEL: Governance tag</li><li>2: CUSTOM_LABEL: Custom tag</li><li>3: PROPERTY_LABEL: Property tag</li><li>4: DESENSITIZATION_LABEL: Desensitization tag</li></ul><p>Field tagging rule: LabelValue is required for non-desensitization tags (1/2/3); LabelValue can be empty for desensitization tags (4).</p>
     */
    public Long getLabelType() {
        return this.LabelType;
    }

    /**
     * Set <p>Tag type</p><p>Valid values:</p><ul><li>1: GOVERNANCE_LABEL: Governance tag</li><li>2: CUSTOM_LABEL: Custom tag</li><li>3: PROPERTY_LABEL: Property tag</li><li>4: DESENSITIZATION_LABEL: Desensitization tag</li></ul><p>Field tagging rule: LabelValue is required for non-desensitization tags (1/2/3); LabelValue can be empty for desensitization tags (4).</p>
     * @param LabelType <p>Tag type</p><p>Valid values:</p><ul><li>1: GOVERNANCE_LABEL: Governance tag</li><li>2: CUSTOM_LABEL: Custom tag</li><li>3: PROPERTY_LABEL: Property tag</li><li>4: DESENSITIZATION_LABEL: Desensitization tag</li></ul><p>Field tagging rule: LabelValue is required for non-desensitization tags (1/2/3); LabelValue can be empty for desensitization tags (4).</p>
     */
    public void setLabelType(Long LabelType) {
        this.LabelType = LabelType;
    }

    /**
     * Get Field type (optional), such as string, int, bigint, etc. 
     * @return FieldType Field type (optional), such as string, int, bigint, etc.
     */
    public String getFieldType() {
        return this.FieldType;
    }

    /**
     * Set Field type (optional), such as string, int, bigint, etc.
     * @param FieldType Field type (optional), such as string, int, bigint, etc.
     */
    public void setFieldType(String FieldType) {
        this.FieldType = FieldType;
    }

    /**
     * Get Tag value ID (optional); Recommended for non-desensitization tags (LabelType!=4); Can be 0 for property tags (LabelType=3); Can be left empty for desensitization tags (LabelType=4) and the clear tag scenario (LabelId=-1). 
     * @return LabelValueId Tag value ID (optional); Recommended for non-desensitization tags (LabelType!=4); Can be 0 for property tags (LabelType=3); Can be left empty for desensitization tags (LabelType=4) and the clear tag scenario (LabelId=-1).
     */
    public String getLabelValueId() {
        return this.LabelValueId;
    }

    /**
     * Set Tag value ID (optional); Recommended for non-desensitization tags (LabelType!=4); Can be 0 for property tags (LabelType=3); Can be left empty for desensitization tags (LabelType=4) and the clear tag scenario (LabelId=-1).
     * @param LabelValueId Tag value ID (optional); Recommended for non-desensitization tags (LabelType!=4); Can be 0 for property tags (LabelType=3); Can be left empty for desensitization tags (LabelType=4) and the clear tag scenario (LabelId=-1).
     */
    public void setLabelValueId(String LabelValueId) {
        this.LabelValueId = LabelValueId;
    }

    /**
     * Get Tag value; Required for non-desensitization tags (LabelType!=4), for example, governance/custom/property tags all need to carry business semantic values; Can be empty for desensitization tags (LabelType=4) and the clear tag scenario (LabelId=-1). 
     * @return LabelValue Tag value; Required for non-desensitization tags (LabelType!=4), for example, governance/custom/property tags all need to carry business semantic values; Can be empty for desensitization tags (LabelType=4) and the clear tag scenario (LabelId=-1).
     */
    public String getLabelValue() {
        return this.LabelValue;
    }

    /**
     * Set Tag value; Required for non-desensitization tags (LabelType!=4), for example, governance/custom/property tags all need to carry business semantic values; Can be empty for desensitization tags (LabelType=4) and the clear tag scenario (LabelId=-1).
     * @param LabelValue Tag value; Required for non-desensitization tags (LabelType!=4), for example, governance/custom/property tags all need to carry business semantic values; Can be empty for desensitization tags (LabelType=4) and the clear tag scenario (LabelId=-1).
     */
    public void setLabelValue(String LabelValue) {
        this.LabelValue = LabelValue;
    }

    public FieldTagInfo() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public FieldTagInfo(FieldTagInfo source) {
        if (source.FieldName != null) {
            this.FieldName = new String(source.FieldName);
        }
        if (source.LabelId != null) {
            this.LabelId = new String(source.LabelId);
        }
        if (source.LabelName != null) {
            this.LabelName = new String(source.LabelName);
        }
        if (source.LabelType != null) {
            this.LabelType = new Long(source.LabelType);
        }
        if (source.FieldType != null) {
            this.FieldType = new String(source.FieldType);
        }
        if (source.LabelValueId != null) {
            this.LabelValueId = new String(source.LabelValueId);
        }
        if (source.LabelValue != null) {
            this.LabelValue = new String(source.LabelValue);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "FieldName", this.FieldName);
        this.setParamSimple(map, prefix + "LabelId", this.LabelId);
        this.setParamSimple(map, prefix + "LabelName", this.LabelName);
        this.setParamSimple(map, prefix + "LabelType", this.LabelType);
        this.setParamSimple(map, prefix + "FieldType", this.FieldType);
        this.setParamSimple(map, prefix + "LabelValueId", this.LabelValueId);
        this.setParamSimple(map, prefix + "LabelValue", this.LabelValue);

    }
}

