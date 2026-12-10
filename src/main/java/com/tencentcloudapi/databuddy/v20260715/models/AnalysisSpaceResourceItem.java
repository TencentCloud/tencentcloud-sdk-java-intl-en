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

public class AnalysisSpaceResourceItem extends AbstractModel {

    /**
    * <p>Resource type enumeration: TABLE=data table; SEMANTIC_MODEL=metric model; ENTITY=ontology entity; LOGICAL_VIEW=logical view. Other values return InvalidParameter.InvalidParameter.</p>
    */
    @SerializedName("ResourceType")
    @Expose
    private String ResourceType;

    /**
    * <p>Stable unique identifier of the resource. For TABLE, it is the three-part full name in the format catalog.schema.table. For SEMANTIC_MODEL, it is the metric model ID string. For ENTITY, it is the entity name, for example, order_entity. For LOGICAL_VIEW, it is the int64 string form of the logical view ID.</p>
    */
    @SerializedName("ResourceId")
    @Expose
    private String ResourceId;

    /**
    * <p>Data source id for directly connected TABLE type data. This field is empty for non-directly connected TABLE.</p>
    */
    @SerializedName("ConnectionId")
    @Expose
    private String ConnectionId;

    /**
    * <p>Indicates whether the data is external (federated/directly connected) - Table-specific.</p>
    */
    @SerializedName("IsExternal")
    @Expose
    private Boolean IsExternal;

    /**
    * <p>Data catalog source. METALAKE (professional edition tclake) / CONNECTION (analysis edition Linked Catalog) / SETATS (Setats metadata).</p>
    */
    @SerializedName("CatalogSource")
    @Expose
    private String CatalogSource;

    /**
     * Get <p>Resource type enumeration: TABLE=data table; SEMANTIC_MODEL=metric model; ENTITY=ontology entity; LOGICAL_VIEW=logical view. Other values return InvalidParameter.InvalidParameter.</p> 
     * @return ResourceType <p>Resource type enumeration: TABLE=data table; SEMANTIC_MODEL=metric model; ENTITY=ontology entity; LOGICAL_VIEW=logical view. Other values return InvalidParameter.InvalidParameter.</p>
     */
    public String getResourceType() {
        return this.ResourceType;
    }

    /**
     * Set <p>Resource type enumeration: TABLE=data table; SEMANTIC_MODEL=metric model; ENTITY=ontology entity; LOGICAL_VIEW=logical view. Other values return InvalidParameter.InvalidParameter.</p>
     * @param ResourceType <p>Resource type enumeration: TABLE=data table; SEMANTIC_MODEL=metric model; ENTITY=ontology entity; LOGICAL_VIEW=logical view. Other values return InvalidParameter.InvalidParameter.</p>
     */
    public void setResourceType(String ResourceType) {
        this.ResourceType = ResourceType;
    }

    /**
     * Get <p>Stable unique identifier of the resource. For TABLE, it is the three-part full name in the format catalog.schema.table. For SEMANTIC_MODEL, it is the metric model ID string. For ENTITY, it is the entity name, for example, order_entity. For LOGICAL_VIEW, it is the int64 string form of the logical view ID.</p> 
     * @return ResourceId <p>Stable unique identifier of the resource. For TABLE, it is the three-part full name in the format catalog.schema.table. For SEMANTIC_MODEL, it is the metric model ID string. For ENTITY, it is the entity name, for example, order_entity. For LOGICAL_VIEW, it is the int64 string form of the logical view ID.</p>
     */
    public String getResourceId() {
        return this.ResourceId;
    }

    /**
     * Set <p>Stable unique identifier of the resource. For TABLE, it is the three-part full name in the format catalog.schema.table. For SEMANTIC_MODEL, it is the metric model ID string. For ENTITY, it is the entity name, for example, order_entity. For LOGICAL_VIEW, it is the int64 string form of the logical view ID.</p>
     * @param ResourceId <p>Stable unique identifier of the resource. For TABLE, it is the three-part full name in the format catalog.schema.table. For SEMANTIC_MODEL, it is the metric model ID string. For ENTITY, it is the entity name, for example, order_entity. For LOGICAL_VIEW, it is the int64 string form of the logical view ID.</p>
     */
    public void setResourceId(String ResourceId) {
        this.ResourceId = ResourceId;
    }

    /**
     * Get <p>Data source id for directly connected TABLE type data. This field is empty for non-directly connected TABLE.</p> 
     * @return ConnectionId <p>Data source id for directly connected TABLE type data. This field is empty for non-directly connected TABLE.</p>
     */
    public String getConnectionId() {
        return this.ConnectionId;
    }

    /**
     * Set <p>Data source id for directly connected TABLE type data. This field is empty for non-directly connected TABLE.</p>
     * @param ConnectionId <p>Data source id for directly connected TABLE type data. This field is empty for non-directly connected TABLE.</p>
     */
    public void setConnectionId(String ConnectionId) {
        this.ConnectionId = ConnectionId;
    }

    /**
     * Get <p>Indicates whether the data is external (federated/directly connected) - Table-specific.</p> 
     * @return IsExternal <p>Indicates whether the data is external (federated/directly connected) - Table-specific.</p>
     */
    public Boolean getIsExternal() {
        return this.IsExternal;
    }

    /**
     * Set <p>Indicates whether the data is external (federated/directly connected) - Table-specific.</p>
     * @param IsExternal <p>Indicates whether the data is external (federated/directly connected) - Table-specific.</p>
     */
    public void setIsExternal(Boolean IsExternal) {
        this.IsExternal = IsExternal;
    }

    /**
     * Get <p>Data catalog source. METALAKE (professional edition tclake) / CONNECTION (analysis edition Linked Catalog) / SETATS (Setats metadata).</p> 
     * @return CatalogSource <p>Data catalog source. METALAKE (professional edition tclake) / CONNECTION (analysis edition Linked Catalog) / SETATS (Setats metadata).</p>
     */
    public String getCatalogSource() {
        return this.CatalogSource;
    }

    /**
     * Set <p>Data catalog source. METALAKE (professional edition tclake) / CONNECTION (analysis edition Linked Catalog) / SETATS (Setats metadata).</p>
     * @param CatalogSource <p>Data catalog source. METALAKE (professional edition tclake) / CONNECTION (analysis edition Linked Catalog) / SETATS (Setats metadata).</p>
     */
    public void setCatalogSource(String CatalogSource) {
        this.CatalogSource = CatalogSource;
    }

    public AnalysisSpaceResourceItem() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AnalysisSpaceResourceItem(AnalysisSpaceResourceItem source) {
        if (source.ResourceType != null) {
            this.ResourceType = new String(source.ResourceType);
        }
        if (source.ResourceId != null) {
            this.ResourceId = new String(source.ResourceId);
        }
        if (source.ConnectionId != null) {
            this.ConnectionId = new String(source.ConnectionId);
        }
        if (source.IsExternal != null) {
            this.IsExternal = new Boolean(source.IsExternal);
        }
        if (source.CatalogSource != null) {
            this.CatalogSource = new String(source.CatalogSource);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ResourceType", this.ResourceType);
        this.setParamSimple(map, prefix + "ResourceId", this.ResourceId);
        this.setParamSimple(map, prefix + "ConnectionId", this.ConnectionId);
        this.setParamSimple(map, prefix + "IsExternal", this.IsExternal);
        this.setParamSimple(map, prefix + "CatalogSource", this.CatalogSource);

    }
}

