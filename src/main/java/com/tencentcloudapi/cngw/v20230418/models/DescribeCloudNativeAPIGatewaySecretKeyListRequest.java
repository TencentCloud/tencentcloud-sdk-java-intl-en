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

public class DescribeCloudNativeAPIGatewaySecretKeyListRequest extends AbstractModel {

    /**
    * <p>Instance ID.</p>
    */
    @SerializedName("GatewayId")
    @Expose
    private String GatewayId;

    /**
    * <p>Number of items per page. Value range: [1, 100]. Default value: 10.</p>
    */
    @SerializedName("Limit")
    @Expose
    private Long Limit;

    /**
    * <p>Start position, starting from 0.</p>
    */
    @SerializedName("Offset")
    @Expose
    private Long Offset;

    /**
    * <p>Filter conditions. Supports Status, GenerateType, SecretType, CredentialGenerateType, CreationSource, and ExpirationStatus. ExpirationStatus values: Permanent, Valid, ExpiringSoon, and Expired. Values cannot be empty. NotApplicable is not accepted. Only supported when ResourceType=Consumer or omitted. Different fields are combined with AND, and multiple values for the same field are combined with OR.</p>
    */
    @SerializedName("Filters")
    @Expose
    private Filter [] Filters;

    /**
    * <p>Fuzzy match by secret key name.</p>
    */
    @SerializedName("Keyword")
    @Expose
    private String Keyword;

    /**
    * <p>ID of the corresponding resource (consumer ID or model service ID).</p>
    */
    @SerializedName("ResourceId")
    @Expose
    private String ResourceId;

    /**
    * <p>Resource type to which the key belongs. Required when UseToBind=true.</p><p>Enumeration values:</p><ul><li>Consumer: Consumer</li><li>ModelService: Model service</li></ul>
    */
    @SerializedName("ResourceType")
    @Expose
    private String ResourceType;

    /**
    * <p>Indicates whether the key is used for binding scenarios. If true, returns keys that can be bound to the specified resource.</p>
    */
    @SerializedName("UseToBind")
    @Expose
    private Boolean UseToBind;

    /**
    * <p>Optional Boolean. Default value: false. Only when true is passed and the returned record has ResourceType=Consumer, CredentialGenerateType, CreationSource, and BatchId are additionally returned. If omitted or false, these three fields are not returned, and the original fields and response structure remain unchanged. This parameter only controls the displayed fields and does not control whether Filters take effect.</p>
    */
    @SerializedName("IncludeCreationInfo")
    @Expose
    private Boolean IncludeCreationInfo;

    /**
     * Get <p>Instance ID.</p> 
     * @return GatewayId <p>Instance ID.</p>
     */
    public String getGatewayId() {
        return this.GatewayId;
    }

    /**
     * Set <p>Instance ID.</p>
     * @param GatewayId <p>Instance ID.</p>
     */
    public void setGatewayId(String GatewayId) {
        this.GatewayId = GatewayId;
    }

    /**
     * Get <p>Number of items per page. Value range: [1, 100]. Default value: 10.</p> 
     * @return Limit <p>Number of items per page. Value range: [1, 100]. Default value: 10.</p>
     */
    public Long getLimit() {
        return this.Limit;
    }

    /**
     * Set <p>Number of items per page. Value range: [1, 100]. Default value: 10.</p>
     * @param Limit <p>Number of items per page. Value range: [1, 100]. Default value: 10.</p>
     */
    public void setLimit(Long Limit) {
        this.Limit = Limit;
    }

    /**
     * Get <p>Start position, starting from 0.</p> 
     * @return Offset <p>Start position, starting from 0.</p>
     */
    public Long getOffset() {
        return this.Offset;
    }

    /**
     * Set <p>Start position, starting from 0.</p>
     * @param Offset <p>Start position, starting from 0.</p>
     */
    public void setOffset(Long Offset) {
        this.Offset = Offset;
    }

    /**
     * Get <p>Filter conditions. Supports Status, GenerateType, SecretType, CredentialGenerateType, CreationSource, and ExpirationStatus. ExpirationStatus values: Permanent, Valid, ExpiringSoon, and Expired. Values cannot be empty. NotApplicable is not accepted. Only supported when ResourceType=Consumer or omitted. Different fields are combined with AND, and multiple values for the same field are combined with OR.</p> 
     * @return Filters <p>Filter conditions. Supports Status, GenerateType, SecretType, CredentialGenerateType, CreationSource, and ExpirationStatus. ExpirationStatus values: Permanent, Valid, ExpiringSoon, and Expired. Values cannot be empty. NotApplicable is not accepted. Only supported when ResourceType=Consumer or omitted. Different fields are combined with AND, and multiple values for the same field are combined with OR.</p>
     */
    public Filter [] getFilters() {
        return this.Filters;
    }

    /**
     * Set <p>Filter conditions. Supports Status, GenerateType, SecretType, CredentialGenerateType, CreationSource, and ExpirationStatus. ExpirationStatus values: Permanent, Valid, ExpiringSoon, and Expired. Values cannot be empty. NotApplicable is not accepted. Only supported when ResourceType=Consumer or omitted. Different fields are combined with AND, and multiple values for the same field are combined with OR.</p>
     * @param Filters <p>Filter conditions. Supports Status, GenerateType, SecretType, CredentialGenerateType, CreationSource, and ExpirationStatus. ExpirationStatus values: Permanent, Valid, ExpiringSoon, and Expired. Values cannot be empty. NotApplicable is not accepted. Only supported when ResourceType=Consumer or omitted. Different fields are combined with AND, and multiple values for the same field are combined with OR.</p>
     */
    public void setFilters(Filter [] Filters) {
        this.Filters = Filters;
    }

    /**
     * Get <p>Fuzzy match by secret key name.</p> 
     * @return Keyword <p>Fuzzy match by secret key name.</p>
     */
    public String getKeyword() {
        return this.Keyword;
    }

    /**
     * Set <p>Fuzzy match by secret key name.</p>
     * @param Keyword <p>Fuzzy match by secret key name.</p>
     */
    public void setKeyword(String Keyword) {
        this.Keyword = Keyword;
    }

    /**
     * Get <p>ID of the corresponding resource (consumer ID or model service ID).</p> 
     * @return ResourceId <p>ID of the corresponding resource (consumer ID or model service ID).</p>
     */
    public String getResourceId() {
        return this.ResourceId;
    }

    /**
     * Set <p>ID of the corresponding resource (consumer ID or model service ID).</p>
     * @param ResourceId <p>ID of the corresponding resource (consumer ID or model service ID).</p>
     */
    public void setResourceId(String ResourceId) {
        this.ResourceId = ResourceId;
    }

    /**
     * Get <p>Resource type to which the key belongs. Required when UseToBind=true.</p><p>Enumeration values:</p><ul><li>Consumer: Consumer</li><li>ModelService: Model service</li></ul> 
     * @return ResourceType <p>Resource type to which the key belongs. Required when UseToBind=true.</p><p>Enumeration values:</p><ul><li>Consumer: Consumer</li><li>ModelService: Model service</li></ul>
     */
    public String getResourceType() {
        return this.ResourceType;
    }

    /**
     * Set <p>Resource type to which the key belongs. Required when UseToBind=true.</p><p>Enumeration values:</p><ul><li>Consumer: Consumer</li><li>ModelService: Model service</li></ul>
     * @param ResourceType <p>Resource type to which the key belongs. Required when UseToBind=true.</p><p>Enumeration values:</p><ul><li>Consumer: Consumer</li><li>ModelService: Model service</li></ul>
     */
    public void setResourceType(String ResourceType) {
        this.ResourceType = ResourceType;
    }

    /**
     * Get <p>Indicates whether the key is used for binding scenarios. If true, returns keys that can be bound to the specified resource.</p> 
     * @return UseToBind <p>Indicates whether the key is used for binding scenarios. If true, returns keys that can be bound to the specified resource.</p>
     */
    public Boolean getUseToBind() {
        return this.UseToBind;
    }

    /**
     * Set <p>Indicates whether the key is used for binding scenarios. If true, returns keys that can be bound to the specified resource.</p>
     * @param UseToBind <p>Indicates whether the key is used for binding scenarios. If true, returns keys that can be bound to the specified resource.</p>
     */
    public void setUseToBind(Boolean UseToBind) {
        this.UseToBind = UseToBind;
    }

    /**
     * Get <p>Optional Boolean. Default value: false. Only when true is passed and the returned record has ResourceType=Consumer, CredentialGenerateType, CreationSource, and BatchId are additionally returned. If omitted or false, these three fields are not returned, and the original fields and response structure remain unchanged. This parameter only controls the displayed fields and does not control whether Filters take effect.</p> 
     * @return IncludeCreationInfo <p>Optional Boolean. Default value: false. Only when true is passed and the returned record has ResourceType=Consumer, CredentialGenerateType, CreationSource, and BatchId are additionally returned. If omitted or false, these three fields are not returned, and the original fields and response structure remain unchanged. This parameter only controls the displayed fields and does not control whether Filters take effect.</p>
     */
    public Boolean getIncludeCreationInfo() {
        return this.IncludeCreationInfo;
    }

    /**
     * Set <p>Optional Boolean. Default value: false. Only when true is passed and the returned record has ResourceType=Consumer, CredentialGenerateType, CreationSource, and BatchId are additionally returned. If omitted or false, these three fields are not returned, and the original fields and response structure remain unchanged. This parameter only controls the displayed fields and does not control whether Filters take effect.</p>
     * @param IncludeCreationInfo <p>Optional Boolean. Default value: false. Only when true is passed and the returned record has ResourceType=Consumer, CredentialGenerateType, CreationSource, and BatchId are additionally returned. If omitted or false, these three fields are not returned, and the original fields and response structure remain unchanged. This parameter only controls the displayed fields and does not control whether Filters take effect.</p>
     */
    public void setIncludeCreationInfo(Boolean IncludeCreationInfo) {
        this.IncludeCreationInfo = IncludeCreationInfo;
    }

    public DescribeCloudNativeAPIGatewaySecretKeyListRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeCloudNativeAPIGatewaySecretKeyListRequest(DescribeCloudNativeAPIGatewaySecretKeyListRequest source) {
        if (source.GatewayId != null) {
            this.GatewayId = new String(source.GatewayId);
        }
        if (source.Limit != null) {
            this.Limit = new Long(source.Limit);
        }
        if (source.Offset != null) {
            this.Offset = new Long(source.Offset);
        }
        if (source.Filters != null) {
            this.Filters = new Filter[source.Filters.length];
            for (int i = 0; i < source.Filters.length; i++) {
                this.Filters[i] = new Filter(source.Filters[i]);
            }
        }
        if (source.Keyword != null) {
            this.Keyword = new String(source.Keyword);
        }
        if (source.ResourceId != null) {
            this.ResourceId = new String(source.ResourceId);
        }
        if (source.ResourceType != null) {
            this.ResourceType = new String(source.ResourceType);
        }
        if (source.UseToBind != null) {
            this.UseToBind = new Boolean(source.UseToBind);
        }
        if (source.IncludeCreationInfo != null) {
            this.IncludeCreationInfo = new Boolean(source.IncludeCreationInfo);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "GatewayId", this.GatewayId);
        this.setParamSimple(map, prefix + "Limit", this.Limit);
        this.setParamSimple(map, prefix + "Offset", this.Offset);
        this.setParamArrayObj(map, prefix + "Filters.", this.Filters);
        this.setParamSimple(map, prefix + "Keyword", this.Keyword);
        this.setParamSimple(map, prefix + "ResourceId", this.ResourceId);
        this.setParamSimple(map, prefix + "ResourceType", this.ResourceType);
        this.setParamSimple(map, prefix + "UseToBind", this.UseToBind);
        this.setParamSimple(map, prefix + "IncludeCreationInfo", this.IncludeCreationInfo);

    }
}

