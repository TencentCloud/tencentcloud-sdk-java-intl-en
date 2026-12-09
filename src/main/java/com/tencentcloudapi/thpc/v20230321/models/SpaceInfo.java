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
package com.tencentcloudapi.thpc.v20230321.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class SpaceInfo extends AbstractModel {

    /**
    * <p>Workspace ID.</p>
    */
    @SerializedName("SpaceId")
    @Expose
    private String SpaceId;

    /**
    * <p>Workspace category.</p>
    */
    @SerializedName("SpaceClass")
    @Expose
    private String SpaceClass;

    /**
    * <p>Workspace type.</p>
    */
    @SerializedName("SpaceFamily")
    @Expose
    private String SpaceFamily;

    /**
    * <p>Workspace specifications.</p>
    */
    @SerializedName("SpaceType")
    @Expose
    private String SpaceType;

    /**
    * <p>Workspace name.</p>
    */
    @SerializedName("SpaceName")
    @Expose
    private String SpaceName;

    /**
    * <p>Workspace status. Valid values: <br><li>PENDING: Creating<br></li><li>LAUNCH_FAILED: Failed to create<br></li><li>ONLINE: Running<br></li><li>ARREARS: Isolated<br></li><li>TERMINATING: Terminating<br></li></p>
    */
    @SerializedName("SpaceState")
    @Expose
    private String SpaceState;

    /**
    * <p>Workspace billing mode.</p>
    */
    @SerializedName("SpaceChargeType")
    @Expose
    private String SpaceChargeType;

    /**
    * <p>ID of the resource corresponding to the workspace.</p>
    */
    @SerializedName("ResourceId")
    @Expose
    private String ResourceId;

    /**
    * <p>Auto-renewal flag.</p>
    */
    @SerializedName("RenewFlag")
    @Expose
    private String RenewFlag;

    /**
    * <p>List of jobs associated with the workspace.</p>
    */
    @SerializedName("Tags")
    @Expose
    private Tag [] Tags;

    /**
    * <p>Creation time.</p>
    */
    @SerializedName("CreatedTime")
    @Expose
    private String CreatedTime;

    /**
    * <p>Expiration time.</p>
    */
    @SerializedName("ExpiredTime")
    @Expose
    private String ExpiredTime;

    /**
    * <p>Location of the workspace.</p>
    */
    @SerializedName("Placement")
    @Expose
    private Placement Placement;

    /**
    * <p>Latest operation on the workspace.</p>
    */
    @SerializedName("LatestOperation")
    @Expose
    private String LatestOperation;

    /**
    * <p>Latest operation status of the workspace.</p>
    */
    @SerializedName("LatestOperationState")
    @Expose
    private String LatestOperationState;

    /**
    * <p>Private IP of the instance.</p>
    */
    @SerializedName("PrivateIpAddresses")
    @Expose
    private String [] PrivateIpAddresses;

    /**
     * Get <p>Workspace ID.</p> 
     * @return SpaceId <p>Workspace ID.</p>
     */
    public String getSpaceId() {
        return this.SpaceId;
    }

    /**
     * Set <p>Workspace ID.</p>
     * @param SpaceId <p>Workspace ID.</p>
     */
    public void setSpaceId(String SpaceId) {
        this.SpaceId = SpaceId;
    }

    /**
     * Get <p>Workspace category.</p> 
     * @return SpaceClass <p>Workspace category.</p>
     */
    public String getSpaceClass() {
        return this.SpaceClass;
    }

    /**
     * Set <p>Workspace category.</p>
     * @param SpaceClass <p>Workspace category.</p>
     */
    public void setSpaceClass(String SpaceClass) {
        this.SpaceClass = SpaceClass;
    }

    /**
     * Get <p>Workspace type.</p> 
     * @return SpaceFamily <p>Workspace type.</p>
     */
    public String getSpaceFamily() {
        return this.SpaceFamily;
    }

    /**
     * Set <p>Workspace type.</p>
     * @param SpaceFamily <p>Workspace type.</p>
     */
    public void setSpaceFamily(String SpaceFamily) {
        this.SpaceFamily = SpaceFamily;
    }

    /**
     * Get <p>Workspace specifications.</p> 
     * @return SpaceType <p>Workspace specifications.</p>
     */
    public String getSpaceType() {
        return this.SpaceType;
    }

    /**
     * Set <p>Workspace specifications.</p>
     * @param SpaceType <p>Workspace specifications.</p>
     */
    public void setSpaceType(String SpaceType) {
        this.SpaceType = SpaceType;
    }

    /**
     * Get <p>Workspace name.</p> 
     * @return SpaceName <p>Workspace name.</p>
     */
    public String getSpaceName() {
        return this.SpaceName;
    }

    /**
     * Set <p>Workspace name.</p>
     * @param SpaceName <p>Workspace name.</p>
     */
    public void setSpaceName(String SpaceName) {
        this.SpaceName = SpaceName;
    }

    /**
     * Get <p>Workspace status. Valid values: <br><li>PENDING: Creating<br></li><li>LAUNCH_FAILED: Failed to create<br></li><li>ONLINE: Running<br></li><li>ARREARS: Isolated<br></li><li>TERMINATING: Terminating<br></li></p> 
     * @return SpaceState <p>Workspace status. Valid values: <br><li>PENDING: Creating<br></li><li>LAUNCH_FAILED: Failed to create<br></li><li>ONLINE: Running<br></li><li>ARREARS: Isolated<br></li><li>TERMINATING: Terminating<br></li></p>
     */
    public String getSpaceState() {
        return this.SpaceState;
    }

    /**
     * Set <p>Workspace status. Valid values: <br><li>PENDING: Creating<br></li><li>LAUNCH_FAILED: Failed to create<br></li><li>ONLINE: Running<br></li><li>ARREARS: Isolated<br></li><li>TERMINATING: Terminating<br></li></p>
     * @param SpaceState <p>Workspace status. Valid values: <br><li>PENDING: Creating<br></li><li>LAUNCH_FAILED: Failed to create<br></li><li>ONLINE: Running<br></li><li>ARREARS: Isolated<br></li><li>TERMINATING: Terminating<br></li></p>
     */
    public void setSpaceState(String SpaceState) {
        this.SpaceState = SpaceState;
    }

    /**
     * Get <p>Workspace billing mode.</p> 
     * @return SpaceChargeType <p>Workspace billing mode.</p>
     */
    public String getSpaceChargeType() {
        return this.SpaceChargeType;
    }

    /**
     * Set <p>Workspace billing mode.</p>
     * @param SpaceChargeType <p>Workspace billing mode.</p>
     */
    public void setSpaceChargeType(String SpaceChargeType) {
        this.SpaceChargeType = SpaceChargeType;
    }

    /**
     * Get <p>ID of the resource corresponding to the workspace.</p> 
     * @return ResourceId <p>ID of the resource corresponding to the workspace.</p>
     */
    public String getResourceId() {
        return this.ResourceId;
    }

    /**
     * Set <p>ID of the resource corresponding to the workspace.</p>
     * @param ResourceId <p>ID of the resource corresponding to the workspace.</p>
     */
    public void setResourceId(String ResourceId) {
        this.ResourceId = ResourceId;
    }

    /**
     * Get <p>Auto-renewal flag.</p> 
     * @return RenewFlag <p>Auto-renewal flag.</p>
     */
    public String getRenewFlag() {
        return this.RenewFlag;
    }

    /**
     * Set <p>Auto-renewal flag.</p>
     * @param RenewFlag <p>Auto-renewal flag.</p>
     */
    public void setRenewFlag(String RenewFlag) {
        this.RenewFlag = RenewFlag;
    }

    /**
     * Get <p>List of jobs associated with the workspace.</p> 
     * @return Tags <p>List of jobs associated with the workspace.</p>
     */
    public Tag [] getTags() {
        return this.Tags;
    }

    /**
     * Set <p>List of jobs associated with the workspace.</p>
     * @param Tags <p>List of jobs associated with the workspace.</p>
     */
    public void setTags(Tag [] Tags) {
        this.Tags = Tags;
    }

    /**
     * Get <p>Creation time.</p> 
     * @return CreatedTime <p>Creation time.</p>
     */
    public String getCreatedTime() {
        return this.CreatedTime;
    }

    /**
     * Set <p>Creation time.</p>
     * @param CreatedTime <p>Creation time.</p>
     */
    public void setCreatedTime(String CreatedTime) {
        this.CreatedTime = CreatedTime;
    }

    /**
     * Get <p>Expiration time.</p> 
     * @return ExpiredTime <p>Expiration time.</p>
     */
    public String getExpiredTime() {
        return this.ExpiredTime;
    }

    /**
     * Set <p>Expiration time.</p>
     * @param ExpiredTime <p>Expiration time.</p>
     */
    public void setExpiredTime(String ExpiredTime) {
        this.ExpiredTime = ExpiredTime;
    }

    /**
     * Get <p>Location of the workspace.</p> 
     * @return Placement <p>Location of the workspace.</p>
     */
    public Placement getPlacement() {
        return this.Placement;
    }

    /**
     * Set <p>Location of the workspace.</p>
     * @param Placement <p>Location of the workspace.</p>
     */
    public void setPlacement(Placement Placement) {
        this.Placement = Placement;
    }

    /**
     * Get <p>Latest operation on the workspace.</p> 
     * @return LatestOperation <p>Latest operation on the workspace.</p>
     */
    public String getLatestOperation() {
        return this.LatestOperation;
    }

    /**
     * Set <p>Latest operation on the workspace.</p>
     * @param LatestOperation <p>Latest operation on the workspace.</p>
     */
    public void setLatestOperation(String LatestOperation) {
        this.LatestOperation = LatestOperation;
    }

    /**
     * Get <p>Latest operation status of the workspace.</p> 
     * @return LatestOperationState <p>Latest operation status of the workspace.</p>
     */
    public String getLatestOperationState() {
        return this.LatestOperationState;
    }

    /**
     * Set <p>Latest operation status of the workspace.</p>
     * @param LatestOperationState <p>Latest operation status of the workspace.</p>
     */
    public void setLatestOperationState(String LatestOperationState) {
        this.LatestOperationState = LatestOperationState;
    }

    /**
     * Get <p>Private IP of the instance.</p> 
     * @return PrivateIpAddresses <p>Private IP of the instance.</p>
     */
    public String [] getPrivateIpAddresses() {
        return this.PrivateIpAddresses;
    }

    /**
     * Set <p>Private IP of the instance.</p>
     * @param PrivateIpAddresses <p>Private IP of the instance.</p>
     */
    public void setPrivateIpAddresses(String [] PrivateIpAddresses) {
        this.PrivateIpAddresses = PrivateIpAddresses;
    }

    public SpaceInfo() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public SpaceInfo(SpaceInfo source) {
        if (source.SpaceId != null) {
            this.SpaceId = new String(source.SpaceId);
        }
        if (source.SpaceClass != null) {
            this.SpaceClass = new String(source.SpaceClass);
        }
        if (source.SpaceFamily != null) {
            this.SpaceFamily = new String(source.SpaceFamily);
        }
        if (source.SpaceType != null) {
            this.SpaceType = new String(source.SpaceType);
        }
        if (source.SpaceName != null) {
            this.SpaceName = new String(source.SpaceName);
        }
        if (source.SpaceState != null) {
            this.SpaceState = new String(source.SpaceState);
        }
        if (source.SpaceChargeType != null) {
            this.SpaceChargeType = new String(source.SpaceChargeType);
        }
        if (source.ResourceId != null) {
            this.ResourceId = new String(source.ResourceId);
        }
        if (source.RenewFlag != null) {
            this.RenewFlag = new String(source.RenewFlag);
        }
        if (source.Tags != null) {
            this.Tags = new Tag[source.Tags.length];
            for (int i = 0; i < source.Tags.length; i++) {
                this.Tags[i] = new Tag(source.Tags[i]);
            }
        }
        if (source.CreatedTime != null) {
            this.CreatedTime = new String(source.CreatedTime);
        }
        if (source.ExpiredTime != null) {
            this.ExpiredTime = new String(source.ExpiredTime);
        }
        if (source.Placement != null) {
            this.Placement = new Placement(source.Placement);
        }
        if (source.LatestOperation != null) {
            this.LatestOperation = new String(source.LatestOperation);
        }
        if (source.LatestOperationState != null) {
            this.LatestOperationState = new String(source.LatestOperationState);
        }
        if (source.PrivateIpAddresses != null) {
            this.PrivateIpAddresses = new String[source.PrivateIpAddresses.length];
            for (int i = 0; i < source.PrivateIpAddresses.length; i++) {
                this.PrivateIpAddresses[i] = new String(source.PrivateIpAddresses[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "SpaceId", this.SpaceId);
        this.setParamSimple(map, prefix + "SpaceClass", this.SpaceClass);
        this.setParamSimple(map, prefix + "SpaceFamily", this.SpaceFamily);
        this.setParamSimple(map, prefix + "SpaceType", this.SpaceType);
        this.setParamSimple(map, prefix + "SpaceName", this.SpaceName);
        this.setParamSimple(map, prefix + "SpaceState", this.SpaceState);
        this.setParamSimple(map, prefix + "SpaceChargeType", this.SpaceChargeType);
        this.setParamSimple(map, prefix + "ResourceId", this.ResourceId);
        this.setParamSimple(map, prefix + "RenewFlag", this.RenewFlag);
        this.setParamArrayObj(map, prefix + "Tags.", this.Tags);
        this.setParamSimple(map, prefix + "CreatedTime", this.CreatedTime);
        this.setParamSimple(map, prefix + "ExpiredTime", this.ExpiredTime);
        this.setParamObj(map, prefix + "Placement.", this.Placement);
        this.setParamSimple(map, prefix + "LatestOperation", this.LatestOperation);
        this.setParamSimple(map, prefix + "LatestOperationState", this.LatestOperationState);
        this.setParamArraySimple(map, prefix + "PrivateIpAddresses.", this.PrivateIpAddresses);

    }
}

