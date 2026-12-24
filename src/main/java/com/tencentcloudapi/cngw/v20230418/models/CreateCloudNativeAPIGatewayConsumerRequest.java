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
package com.tencentcloudapi.cngw.v20230418.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class CreateCloudNativeAPIGatewayConsumerRequest extends AbstractModel {

    /**
    * <p>Gateway instance id.</p>
    */
    @SerializedName("GatewayId")
    @Expose
    private String GatewayId;

    /**
    * <p>Consumer name, up to 60 characters. It must be unique within the same gateway.</p>
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * <p>Priority.</p><p>Enumeration values:</p><ul><li>High: High priority</li><li>Medium: Medium priority</li><li>Low: Low priority</li></ul>
    */
    @SerializedName("Priority")
    @Expose
    private String Priority;

    /**
    * <p>Consumer description, up to 200 characters.</p>
    */
    @SerializedName("Description")
    @Expose
    private String Description;

    /**
    * <p>Call business source. Valid values: Legacy and CustomOrganization. If omitted or an empty string, Legacy is used. Legacy retains the original behavior. CustomOrganization is used for custom organization structures. This field does not replace authentication, does not change resource ownership, and does not override RequestSource. The source is stored in the request content of the operation record.</p>
    */
    @SerializedName("OperationSource")
    @Expose
    private String OperationSource;

    /**
    * <p>Only CustomOrganization uses Active or Disabled. The default value is Active. Legacy does not add status behavior.</p>
    */
    @SerializedName("Status")
    @Expose
    private String Status;

    /**
    * <p>Key association method. Select one of the three enumeration values. If not specified, the legacy logic is used (equivalent to None or Existing, depending on whether SecretKeyId is specified).</p><p>Valid values:</p><ul><li>Existing: Select an existing key</li><li>AutoGenerate: Automatically generate and associate a key</li><li>None: Do not associate a key for now</li></ul><p>Default value: None</p>
    */
    @SerializedName("SecretBindType")
    @Expose
    private String SecretBindType;

    /**
    * <p>Parameter body for automatically generating a key. Required only when SecretBindType=&quot;AutoGenerate&quot;. Do not include it in other branches, otherwise InvalidParameterValue.CreateError is returned.</p>
    */
    @SerializedName("AutoSecretKey")
    @Expose
    private AutoSecretKey AutoSecretKey;

    /**
     * Get <p>Gateway instance id.</p> 
     * @return GatewayId <p>Gateway instance id.</p>
     */
    public String getGatewayId() {
        return this.GatewayId;
    }

    /**
     * Set <p>Gateway instance id.</p>
     * @param GatewayId <p>Gateway instance id.</p>
     */
    public void setGatewayId(String GatewayId) {
        this.GatewayId = GatewayId;
    }

    /**
     * Get <p>Consumer name, up to 60 characters. It must be unique within the same gateway.</p> 
     * @return Name <p>Consumer name, up to 60 characters. It must be unique within the same gateway.</p>
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Set <p>Consumer name, up to 60 characters. It must be unique within the same gateway.</p>
     * @param Name <p>Consumer name, up to 60 characters. It must be unique within the same gateway.</p>
     */
    public void setName(String Name) {
        this.Name = Name;
    }

    /**
     * Get <p>Priority.</p><p>Enumeration values:</p><ul><li>High: High priority</li><li>Medium: Medium priority</li><li>Low: Low priority</li></ul> 
     * @return Priority <p>Priority.</p><p>Enumeration values:</p><ul><li>High: High priority</li><li>Medium: Medium priority</li><li>Low: Low priority</li></ul>
     */
    public String getPriority() {
        return this.Priority;
    }

    /**
     * Set <p>Priority.</p><p>Enumeration values:</p><ul><li>High: High priority</li><li>Medium: Medium priority</li><li>Low: Low priority</li></ul>
     * @param Priority <p>Priority.</p><p>Enumeration values:</p><ul><li>High: High priority</li><li>Medium: Medium priority</li><li>Low: Low priority</li></ul>
     */
    public void setPriority(String Priority) {
        this.Priority = Priority;
    }

    /**
     * Get <p>Consumer description, up to 200 characters.</p> 
     * @return Description <p>Consumer description, up to 200 characters.</p>
     */
    public String getDescription() {
        return this.Description;
    }

    /**
     * Set <p>Consumer description, up to 200 characters.</p>
     * @param Description <p>Consumer description, up to 200 characters.</p>
     */
    public void setDescription(String Description) {
        this.Description = Description;
    }

    /**
     * Get <p>Call business source. Valid values: Legacy and CustomOrganization. If omitted or an empty string, Legacy is used. Legacy retains the original behavior. CustomOrganization is used for custom organization structures. This field does not replace authentication, does not change resource ownership, and does not override RequestSource. The source is stored in the request content of the operation record.</p> 
     * @return OperationSource <p>Call business source. Valid values: Legacy and CustomOrganization. If omitted or an empty string, Legacy is used. Legacy retains the original behavior. CustomOrganization is used for custom organization structures. This field does not replace authentication, does not change resource ownership, and does not override RequestSource. The source is stored in the request content of the operation record.</p>
     */
    public String getOperationSource() {
        return this.OperationSource;
    }

    /**
     * Set <p>Call business source. Valid values: Legacy and CustomOrganization. If omitted or an empty string, Legacy is used. Legacy retains the original behavior. CustomOrganization is used for custom organization structures. This field does not replace authentication, does not change resource ownership, and does not override RequestSource. The source is stored in the request content of the operation record.</p>
     * @param OperationSource <p>Call business source. Valid values: Legacy and CustomOrganization. If omitted or an empty string, Legacy is used. Legacy retains the original behavior. CustomOrganization is used for custom organization structures. This field does not replace authentication, does not change resource ownership, and does not override RequestSource. The source is stored in the request content of the operation record.</p>
     */
    public void setOperationSource(String OperationSource) {
        this.OperationSource = OperationSource;
    }

    /**
     * Get <p>Only CustomOrganization uses Active or Disabled. The default value is Active. Legacy does not add status behavior.</p> 
     * @return Status <p>Only CustomOrganization uses Active or Disabled. The default value is Active. Legacy does not add status behavior.</p>
     */
    public String getStatus() {
        return this.Status;
    }

    /**
     * Set <p>Only CustomOrganization uses Active or Disabled. The default value is Active. Legacy does not add status behavior.</p>
     * @param Status <p>Only CustomOrganization uses Active or Disabled. The default value is Active. Legacy does not add status behavior.</p>
     */
    public void setStatus(String Status) {
        this.Status = Status;
    }

    /**
     * Get <p>Key association method. Select one of the three enumeration values. If not specified, the legacy logic is used (equivalent to None or Existing, depending on whether SecretKeyId is specified).</p><p>Valid values:</p><ul><li>Existing: Select an existing key</li><li>AutoGenerate: Automatically generate and associate a key</li><li>None: Do not associate a key for now</li></ul><p>Default value: None</p> 
     * @return SecretBindType <p>Key association method. Select one of the three enumeration values. If not specified, the legacy logic is used (equivalent to None or Existing, depending on whether SecretKeyId is specified).</p><p>Valid values:</p><ul><li>Existing: Select an existing key</li><li>AutoGenerate: Automatically generate and associate a key</li><li>None: Do not associate a key for now</li></ul><p>Default value: None</p>
     */
    public String getSecretBindType() {
        return this.SecretBindType;
    }

    /**
     * Set <p>Key association method. Select one of the three enumeration values. If not specified, the legacy logic is used (equivalent to None or Existing, depending on whether SecretKeyId is specified).</p><p>Valid values:</p><ul><li>Existing: Select an existing key</li><li>AutoGenerate: Automatically generate and associate a key</li><li>None: Do not associate a key for now</li></ul><p>Default value: None</p>
     * @param SecretBindType <p>Key association method. Select one of the three enumeration values. If not specified, the legacy logic is used (equivalent to None or Existing, depending on whether SecretKeyId is specified).</p><p>Valid values:</p><ul><li>Existing: Select an existing key</li><li>AutoGenerate: Automatically generate and associate a key</li><li>None: Do not associate a key for now</li></ul><p>Default value: None</p>
     */
    public void setSecretBindType(String SecretBindType) {
        this.SecretBindType = SecretBindType;
    }

    /**
     * Get <p>Parameter body for automatically generating a key. Required only when SecretBindType=&quot;AutoGenerate&quot;. Do not include it in other branches, otherwise InvalidParameterValue.CreateError is returned.</p> 
     * @return AutoSecretKey <p>Parameter body for automatically generating a key. Required only when SecretBindType=&quot;AutoGenerate&quot;. Do not include it in other branches, otherwise InvalidParameterValue.CreateError is returned.</p>
     */
    public AutoSecretKey getAutoSecretKey() {
        return this.AutoSecretKey;
    }

    /**
     * Set <p>Parameter body for automatically generating a key. Required only when SecretBindType=&quot;AutoGenerate&quot;. Do not include it in other branches, otherwise InvalidParameterValue.CreateError is returned.</p>
     * @param AutoSecretKey <p>Parameter body for automatically generating a key. Required only when SecretBindType=&quot;AutoGenerate&quot;. Do not include it in other branches, otherwise InvalidParameterValue.CreateError is returned.</p>
     */
    public void setAutoSecretKey(AutoSecretKey AutoSecretKey) {
        this.AutoSecretKey = AutoSecretKey;
    }

    public CreateCloudNativeAPIGatewayConsumerRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CreateCloudNativeAPIGatewayConsumerRequest(CreateCloudNativeAPIGatewayConsumerRequest source) {
        if (source.GatewayId != null) {
            this.GatewayId = new String(source.GatewayId);
        }
        if (source.Name != null) {
            this.Name = new String(source.Name);
        }
        if (source.Priority != null) {
            this.Priority = new String(source.Priority);
        }
        if (source.Description != null) {
            this.Description = new String(source.Description);
        }
        if (source.OperationSource != null) {
            this.OperationSource = new String(source.OperationSource);
        }
        if (source.Status != null) {
            this.Status = new String(source.Status);
        }
        if (source.SecretBindType != null) {
            this.SecretBindType = new String(source.SecretBindType);
        }
        if (source.AutoSecretKey != null) {
            this.AutoSecretKey = new AutoSecretKey(source.AutoSecretKey);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "GatewayId", this.GatewayId);
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamSimple(map, prefix + "Priority", this.Priority);
        this.setParamSimple(map, prefix + "Description", this.Description);
        this.setParamSimple(map, prefix + "OperationSource", this.OperationSource);
        this.setParamSimple(map, prefix + "Status", this.Status);
        this.setParamSimple(map, prefix + "SecretBindType", this.SecretBindType);
        this.setParamObj(map, prefix + "AutoSecretKey.", this.AutoSecretKey);

    }
}

