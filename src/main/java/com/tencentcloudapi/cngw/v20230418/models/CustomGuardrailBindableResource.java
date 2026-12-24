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

public class CustomGuardrailBindableResource extends AbstractModel {

    /**
    * <p>Business resource type.</p>
    */
    @SerializedName("ResourceType")
    @Expose
    private String ResourceType;

    /**
    * <p>Business resource ID.</p>
    */
    @SerializedName("ResourceId")
    @Expose
    private String ResourceId;

    /**
    * <p>Business resource name.</p>
    */
    @SerializedName("ResourceName")
    @Expose
    private String ResourceName;

    /**
    * <p>Business resource access path.</p>
    */
    @SerializedName("Path")
    @Expose
    private String Path;

    /**
    * <p>Data plane parsing protocol.</p>
    */
    @SerializedName("Protocol")
    @Expose
    private String Protocol;

    /**
    * <p>All Kong Route IDs corresponding to the business resource. This field is only used for association/troubleshooting. When creating Scope.Resources, still enter the business ResourceId.</p>
    */
    @SerializedName("RouteIds")
    @Expose
    private String [] RouteIds;

    /**
    * <p>Indicates whether any corresponding Route is occupied by other custom guardrail policies. When querying, pass PolicyId to exclude self-occupancy.</p>
    */
    @SerializedName("Occupied")
    @Expose
    private Boolean Occupied;

    /**
    * <p>Readable names and IDs of the occupying policies, in the format of policy name (policy ID), separated by commas. If the name is unavailable, the ID is used instead. Do not parse the policy primary key from this display field.</p>
    */
    @SerializedName("OccupiedBy")
    @Expose
    private String OccupiedBy;

    /**
    * <p>Indicates whether the resource can currently be resolved as a supported binding target. This field is independent of Occupied. When selecting, ensure both Supported=true and Occupied=false.</p>
    */
    @SerializedName("Supported")
    @Expose
    private Boolean Supported;

    /**
    * <p>Reason why binding is not supported.</p>
    */
    @SerializedName("UnsupportedReason")
    @Expose
    private String UnsupportedReason;

    /**
     * Get <p>Business resource type.</p> 
     * @return ResourceType <p>Business resource type.</p>
     */
    public String getResourceType() {
        return this.ResourceType;
    }

    /**
     * Set <p>Business resource type.</p>
     * @param ResourceType <p>Business resource type.</p>
     */
    public void setResourceType(String ResourceType) {
        this.ResourceType = ResourceType;
    }

    /**
     * Get <p>Business resource ID.</p> 
     * @return ResourceId <p>Business resource ID.</p>
     */
    public String getResourceId() {
        return this.ResourceId;
    }

    /**
     * Set <p>Business resource ID.</p>
     * @param ResourceId <p>Business resource ID.</p>
     */
    public void setResourceId(String ResourceId) {
        this.ResourceId = ResourceId;
    }

    /**
     * Get <p>Business resource name.</p> 
     * @return ResourceName <p>Business resource name.</p>
     */
    public String getResourceName() {
        return this.ResourceName;
    }

    /**
     * Set <p>Business resource name.</p>
     * @param ResourceName <p>Business resource name.</p>
     */
    public void setResourceName(String ResourceName) {
        this.ResourceName = ResourceName;
    }

    /**
     * Get <p>Business resource access path.</p> 
     * @return Path <p>Business resource access path.</p>
     */
    public String getPath() {
        return this.Path;
    }

    /**
     * Set <p>Business resource access path.</p>
     * @param Path <p>Business resource access path.</p>
     */
    public void setPath(String Path) {
        this.Path = Path;
    }

    /**
     * Get <p>Data plane parsing protocol.</p> 
     * @return Protocol <p>Data plane parsing protocol.</p>
     */
    public String getProtocol() {
        return this.Protocol;
    }

    /**
     * Set <p>Data plane parsing protocol.</p>
     * @param Protocol <p>Data plane parsing protocol.</p>
     */
    public void setProtocol(String Protocol) {
        this.Protocol = Protocol;
    }

    /**
     * Get <p>All Kong Route IDs corresponding to the business resource. This field is only used for association/troubleshooting. When creating Scope.Resources, still enter the business ResourceId.</p> 
     * @return RouteIds <p>All Kong Route IDs corresponding to the business resource. This field is only used for association/troubleshooting. When creating Scope.Resources, still enter the business ResourceId.</p>
     */
    public String [] getRouteIds() {
        return this.RouteIds;
    }

    /**
     * Set <p>All Kong Route IDs corresponding to the business resource. This field is only used for association/troubleshooting. When creating Scope.Resources, still enter the business ResourceId.</p>
     * @param RouteIds <p>All Kong Route IDs corresponding to the business resource. This field is only used for association/troubleshooting. When creating Scope.Resources, still enter the business ResourceId.</p>
     */
    public void setRouteIds(String [] RouteIds) {
        this.RouteIds = RouteIds;
    }

    /**
     * Get <p>Indicates whether any corresponding Route is occupied by other custom guardrail policies. When querying, pass PolicyId to exclude self-occupancy.</p> 
     * @return Occupied <p>Indicates whether any corresponding Route is occupied by other custom guardrail policies. When querying, pass PolicyId to exclude self-occupancy.</p>
     */
    public Boolean getOccupied() {
        return this.Occupied;
    }

    /**
     * Set <p>Indicates whether any corresponding Route is occupied by other custom guardrail policies. When querying, pass PolicyId to exclude self-occupancy.</p>
     * @param Occupied <p>Indicates whether any corresponding Route is occupied by other custom guardrail policies. When querying, pass PolicyId to exclude self-occupancy.</p>
     */
    public void setOccupied(Boolean Occupied) {
        this.Occupied = Occupied;
    }

    /**
     * Get <p>Readable names and IDs of the occupying policies, in the format of policy name (policy ID), separated by commas. If the name is unavailable, the ID is used instead. Do not parse the policy primary key from this display field.</p> 
     * @return OccupiedBy <p>Readable names and IDs of the occupying policies, in the format of policy name (policy ID), separated by commas. If the name is unavailable, the ID is used instead. Do not parse the policy primary key from this display field.</p>
     */
    public String getOccupiedBy() {
        return this.OccupiedBy;
    }

    /**
     * Set <p>Readable names and IDs of the occupying policies, in the format of policy name (policy ID), separated by commas. If the name is unavailable, the ID is used instead. Do not parse the policy primary key from this display field.</p>
     * @param OccupiedBy <p>Readable names and IDs of the occupying policies, in the format of policy name (policy ID), separated by commas. If the name is unavailable, the ID is used instead. Do not parse the policy primary key from this display field.</p>
     */
    public void setOccupiedBy(String OccupiedBy) {
        this.OccupiedBy = OccupiedBy;
    }

    /**
     * Get <p>Indicates whether the resource can currently be resolved as a supported binding target. This field is independent of Occupied. When selecting, ensure both Supported=true and Occupied=false.</p> 
     * @return Supported <p>Indicates whether the resource can currently be resolved as a supported binding target. This field is independent of Occupied. When selecting, ensure both Supported=true and Occupied=false.</p>
     */
    public Boolean getSupported() {
        return this.Supported;
    }

    /**
     * Set <p>Indicates whether the resource can currently be resolved as a supported binding target. This field is independent of Occupied. When selecting, ensure both Supported=true and Occupied=false.</p>
     * @param Supported <p>Indicates whether the resource can currently be resolved as a supported binding target. This field is independent of Occupied. When selecting, ensure both Supported=true and Occupied=false.</p>
     */
    public void setSupported(Boolean Supported) {
        this.Supported = Supported;
    }

    /**
     * Get <p>Reason why binding is not supported.</p> 
     * @return UnsupportedReason <p>Reason why binding is not supported.</p>
     */
    public String getUnsupportedReason() {
        return this.UnsupportedReason;
    }

    /**
     * Set <p>Reason why binding is not supported.</p>
     * @param UnsupportedReason <p>Reason why binding is not supported.</p>
     */
    public void setUnsupportedReason(String UnsupportedReason) {
        this.UnsupportedReason = UnsupportedReason;
    }

    public CustomGuardrailBindableResource() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CustomGuardrailBindableResource(CustomGuardrailBindableResource source) {
        if (source.ResourceType != null) {
            this.ResourceType = new String(source.ResourceType);
        }
        if (source.ResourceId != null) {
            this.ResourceId = new String(source.ResourceId);
        }
        if (source.ResourceName != null) {
            this.ResourceName = new String(source.ResourceName);
        }
        if (source.Path != null) {
            this.Path = new String(source.Path);
        }
        if (source.Protocol != null) {
            this.Protocol = new String(source.Protocol);
        }
        if (source.RouteIds != null) {
            this.RouteIds = new String[source.RouteIds.length];
            for (int i = 0; i < source.RouteIds.length; i++) {
                this.RouteIds[i] = new String(source.RouteIds[i]);
            }
        }
        if (source.Occupied != null) {
            this.Occupied = new Boolean(source.Occupied);
        }
        if (source.OccupiedBy != null) {
            this.OccupiedBy = new String(source.OccupiedBy);
        }
        if (source.Supported != null) {
            this.Supported = new Boolean(source.Supported);
        }
        if (source.UnsupportedReason != null) {
            this.UnsupportedReason = new String(source.UnsupportedReason);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ResourceType", this.ResourceType);
        this.setParamSimple(map, prefix + "ResourceId", this.ResourceId);
        this.setParamSimple(map, prefix + "ResourceName", this.ResourceName);
        this.setParamSimple(map, prefix + "Path", this.Path);
        this.setParamSimple(map, prefix + "Protocol", this.Protocol);
        this.setParamArraySimple(map, prefix + "RouteIds.", this.RouteIds);
        this.setParamSimple(map, prefix + "Occupied", this.Occupied);
        this.setParamSimple(map, prefix + "OccupiedBy", this.OccupiedBy);
        this.setParamSimple(map, prefix + "Supported", this.Supported);
        this.setParamSimple(map, prefix + "UnsupportedReason", this.UnsupportedReason);

    }
}

