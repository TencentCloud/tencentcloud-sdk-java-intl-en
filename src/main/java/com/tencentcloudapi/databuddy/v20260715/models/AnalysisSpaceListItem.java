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

public class AnalysisSpaceListItem extends AbstractModel {

    /**
    * <p>Unique identifier of the analysis space. Returned after successful creation by CreateAnalysisSpace. It can also be obtained from the list items of ListAnalysisSpaces or the return value of GetAnalysisSpace.</p>
    */
    @SerializedName("AnalysisSpaceId")
    @Expose
    private String AnalysisSpaceId;

    /**
    * <p>Analysis space name</p>
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * <p>Analysis space description</p>
    */
    @SerializedName("Description")
    @Expose
    private String Description;

    /**
    * <p>Creator UIN</p>
    */
    @SerializedName("CreateUserUin")
    @Expose
    private String CreateUserUin;

    /**
    * <p>Creation time, Unix timestamp in milliseconds</p>
    */
    @SerializedName("CreateTime")
    @Expose
    private String CreateTime;

    /**
    * <p>Analysis space type. Valid values: 1=normal space (default), 2=temporary analysis space (for temporary scenarios such as one-time DataBuddy sessions)</p>
    */
    @SerializedName("SpaceType")
    @Expose
    private Long SpaceType;

    /**
    * <p>id of the compute resource bound to the analysis space</p>
    */
    @SerializedName("ComputeResourceId")
    @Expose
    private String ComputeResourceId;

    /**
    * <p>Type label of the compute resource bound to the analysis space</p>
    */
    @SerializedName("ClusterType")
    @Expose
    private String ClusterType;

    /**
    * <p>Owner name</p>
    */
    @SerializedName("OwnerName")
    @Expose
    private String OwnerName;

    /**
    * <p>User avatar</p>
    */
    @SerializedName("Avatar")
    @Expose
    private String Avatar;

    /**
    * <p>uin of the latest updater</p>
    */
    @SerializedName("UpdateUserUin")
    @Expose
    private String UpdateUserUin;

    /**
    * <p>Latest update time</p>
    */
    @SerializedName("ModifyTime")
    @Expose
    private String ModifyTime;

    /**
    * Health summary (2026-11), used for the health status label on the list page.
    */
    @SerializedName("Health")
    @Expose
    private AnalysisAgentHealth Health;

    /**
    * <p>Data asset preparation status: READY / PREPARING / FAILED. When the status is PREPARING, the frontend should disable entry points such as conversation.</p>
    */
    @SerializedName("PrepareStatus")
    @Expose
    private String PrepareStatus;

    /**
    * <p>Reason for the last preparation failure. This field has a value only when the status is FAILED.</p>
    */
    @SerializedName("PrepareError")
    @Expose
    private String PrepareError;

    /**
     * Get <p>Unique identifier of the analysis space. Returned after successful creation by CreateAnalysisSpace. It can also be obtained from the list items of ListAnalysisSpaces or the return value of GetAnalysisSpace.</p> 
     * @return AnalysisSpaceId <p>Unique identifier of the analysis space. Returned after successful creation by CreateAnalysisSpace. It can also be obtained from the list items of ListAnalysisSpaces or the return value of GetAnalysisSpace.</p>
     */
    public String getAnalysisSpaceId() {
        return this.AnalysisSpaceId;
    }

    /**
     * Set <p>Unique identifier of the analysis space. Returned after successful creation by CreateAnalysisSpace. It can also be obtained from the list items of ListAnalysisSpaces or the return value of GetAnalysisSpace.</p>
     * @param AnalysisSpaceId <p>Unique identifier of the analysis space. Returned after successful creation by CreateAnalysisSpace. It can also be obtained from the list items of ListAnalysisSpaces or the return value of GetAnalysisSpace.</p>
     */
    public void setAnalysisSpaceId(String AnalysisSpaceId) {
        this.AnalysisSpaceId = AnalysisSpaceId;
    }

    /**
     * Get <p>Analysis space name</p> 
     * @return Name <p>Analysis space name</p>
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Set <p>Analysis space name</p>
     * @param Name <p>Analysis space name</p>
     */
    public void setName(String Name) {
        this.Name = Name;
    }

    /**
     * Get <p>Analysis space description</p> 
     * @return Description <p>Analysis space description</p>
     */
    public String getDescription() {
        return this.Description;
    }

    /**
     * Set <p>Analysis space description</p>
     * @param Description <p>Analysis space description</p>
     */
    public void setDescription(String Description) {
        this.Description = Description;
    }

    /**
     * Get <p>Creator UIN</p> 
     * @return CreateUserUin <p>Creator UIN</p>
     */
    public String getCreateUserUin() {
        return this.CreateUserUin;
    }

    /**
     * Set <p>Creator UIN</p>
     * @param CreateUserUin <p>Creator UIN</p>
     */
    public void setCreateUserUin(String CreateUserUin) {
        this.CreateUserUin = CreateUserUin;
    }

    /**
     * Get <p>Creation time, Unix timestamp in milliseconds</p> 
     * @return CreateTime <p>Creation time, Unix timestamp in milliseconds</p>
     */
    public String getCreateTime() {
        return this.CreateTime;
    }

    /**
     * Set <p>Creation time, Unix timestamp in milliseconds</p>
     * @param CreateTime <p>Creation time, Unix timestamp in milliseconds</p>
     */
    public void setCreateTime(String CreateTime) {
        this.CreateTime = CreateTime;
    }

    /**
     * Get <p>Analysis space type. Valid values: 1=normal space (default), 2=temporary analysis space (for temporary scenarios such as one-time DataBuddy sessions)</p> 
     * @return SpaceType <p>Analysis space type. Valid values: 1=normal space (default), 2=temporary analysis space (for temporary scenarios such as one-time DataBuddy sessions)</p>
     */
    public Long getSpaceType() {
        return this.SpaceType;
    }

    /**
     * Set <p>Analysis space type. Valid values: 1=normal space (default), 2=temporary analysis space (for temporary scenarios such as one-time DataBuddy sessions)</p>
     * @param SpaceType <p>Analysis space type. Valid values: 1=normal space (default), 2=temporary analysis space (for temporary scenarios such as one-time DataBuddy sessions)</p>
     */
    public void setSpaceType(Long SpaceType) {
        this.SpaceType = SpaceType;
    }

    /**
     * Get <p>id of the compute resource bound to the analysis space</p> 
     * @return ComputeResourceId <p>id of the compute resource bound to the analysis space</p>
     */
    public String getComputeResourceId() {
        return this.ComputeResourceId;
    }

    /**
     * Set <p>id of the compute resource bound to the analysis space</p>
     * @param ComputeResourceId <p>id of the compute resource bound to the analysis space</p>
     */
    public void setComputeResourceId(String ComputeResourceId) {
        this.ComputeResourceId = ComputeResourceId;
    }

    /**
     * Get <p>Type label of the compute resource bound to the analysis space</p> 
     * @return ClusterType <p>Type label of the compute resource bound to the analysis space</p>
     */
    public String getClusterType() {
        return this.ClusterType;
    }

    /**
     * Set <p>Type label of the compute resource bound to the analysis space</p>
     * @param ClusterType <p>Type label of the compute resource bound to the analysis space</p>
     */
    public void setClusterType(String ClusterType) {
        this.ClusterType = ClusterType;
    }

    /**
     * Get <p>Owner name</p> 
     * @return OwnerName <p>Owner name</p>
     */
    public String getOwnerName() {
        return this.OwnerName;
    }

    /**
     * Set <p>Owner name</p>
     * @param OwnerName <p>Owner name</p>
     */
    public void setOwnerName(String OwnerName) {
        this.OwnerName = OwnerName;
    }

    /**
     * Get <p>User avatar</p> 
     * @return Avatar <p>User avatar</p>
     */
    public String getAvatar() {
        return this.Avatar;
    }

    /**
     * Set <p>User avatar</p>
     * @param Avatar <p>User avatar</p>
     */
    public void setAvatar(String Avatar) {
        this.Avatar = Avatar;
    }

    /**
     * Get <p>uin of the latest updater</p> 
     * @return UpdateUserUin <p>uin of the latest updater</p>
     */
    public String getUpdateUserUin() {
        return this.UpdateUserUin;
    }

    /**
     * Set <p>uin of the latest updater</p>
     * @param UpdateUserUin <p>uin of the latest updater</p>
     */
    public void setUpdateUserUin(String UpdateUserUin) {
        this.UpdateUserUin = UpdateUserUin;
    }

    /**
     * Get <p>Latest update time</p> 
     * @return ModifyTime <p>Latest update time</p>
     */
    public String getModifyTime() {
        return this.ModifyTime;
    }

    /**
     * Set <p>Latest update time</p>
     * @param ModifyTime <p>Latest update time</p>
     */
    public void setModifyTime(String ModifyTime) {
        this.ModifyTime = ModifyTime;
    }

    /**
     * Get Health summary (2026-11), used for the health status label on the list page. 
     * @return Health Health summary (2026-11), used for the health status label on the list page.
     */
    public AnalysisAgentHealth getHealth() {
        return this.Health;
    }

    /**
     * Set Health summary (2026-11), used for the health status label on the list page.
     * @param Health Health summary (2026-11), used for the health status label on the list page.
     */
    public void setHealth(AnalysisAgentHealth Health) {
        this.Health = Health;
    }

    /**
     * Get <p>Data asset preparation status: READY / PREPARING / FAILED. When the status is PREPARING, the frontend should disable entry points such as conversation.</p> 
     * @return PrepareStatus <p>Data asset preparation status: READY / PREPARING / FAILED. When the status is PREPARING, the frontend should disable entry points such as conversation.</p>
     */
    public String getPrepareStatus() {
        return this.PrepareStatus;
    }

    /**
     * Set <p>Data asset preparation status: READY / PREPARING / FAILED. When the status is PREPARING, the frontend should disable entry points such as conversation.</p>
     * @param PrepareStatus <p>Data asset preparation status: READY / PREPARING / FAILED. When the status is PREPARING, the frontend should disable entry points such as conversation.</p>
     */
    public void setPrepareStatus(String PrepareStatus) {
        this.PrepareStatus = PrepareStatus;
    }

    /**
     * Get <p>Reason for the last preparation failure. This field has a value only when the status is FAILED.</p> 
     * @return PrepareError <p>Reason for the last preparation failure. This field has a value only when the status is FAILED.</p>
     */
    public String getPrepareError() {
        return this.PrepareError;
    }

    /**
     * Set <p>Reason for the last preparation failure. This field has a value only when the status is FAILED.</p>
     * @param PrepareError <p>Reason for the last preparation failure. This field has a value only when the status is FAILED.</p>
     */
    public void setPrepareError(String PrepareError) {
        this.PrepareError = PrepareError;
    }

    public AnalysisSpaceListItem() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AnalysisSpaceListItem(AnalysisSpaceListItem source) {
        if (source.AnalysisSpaceId != null) {
            this.AnalysisSpaceId = new String(source.AnalysisSpaceId);
        }
        if (source.Name != null) {
            this.Name = new String(source.Name);
        }
        if (source.Description != null) {
            this.Description = new String(source.Description);
        }
        if (source.CreateUserUin != null) {
            this.CreateUserUin = new String(source.CreateUserUin);
        }
        if (source.CreateTime != null) {
            this.CreateTime = new String(source.CreateTime);
        }
        if (source.SpaceType != null) {
            this.SpaceType = new Long(source.SpaceType);
        }
        if (source.ComputeResourceId != null) {
            this.ComputeResourceId = new String(source.ComputeResourceId);
        }
        if (source.ClusterType != null) {
            this.ClusterType = new String(source.ClusterType);
        }
        if (source.OwnerName != null) {
            this.OwnerName = new String(source.OwnerName);
        }
        if (source.Avatar != null) {
            this.Avatar = new String(source.Avatar);
        }
        if (source.UpdateUserUin != null) {
            this.UpdateUserUin = new String(source.UpdateUserUin);
        }
        if (source.ModifyTime != null) {
            this.ModifyTime = new String(source.ModifyTime);
        }
        if (source.Health != null) {
            this.Health = new AnalysisAgentHealth(source.Health);
        }
        if (source.PrepareStatus != null) {
            this.PrepareStatus = new String(source.PrepareStatus);
        }
        if (source.PrepareError != null) {
            this.PrepareError = new String(source.PrepareError);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "AnalysisSpaceId", this.AnalysisSpaceId);
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamSimple(map, prefix + "Description", this.Description);
        this.setParamSimple(map, prefix + "CreateUserUin", this.CreateUserUin);
        this.setParamSimple(map, prefix + "CreateTime", this.CreateTime);
        this.setParamSimple(map, prefix + "SpaceType", this.SpaceType);
        this.setParamSimple(map, prefix + "ComputeResourceId", this.ComputeResourceId);
        this.setParamSimple(map, prefix + "ClusterType", this.ClusterType);
        this.setParamSimple(map, prefix + "OwnerName", this.OwnerName);
        this.setParamSimple(map, prefix + "Avatar", this.Avatar);
        this.setParamSimple(map, prefix + "UpdateUserUin", this.UpdateUserUin);
        this.setParamSimple(map, prefix + "ModifyTime", this.ModifyTime);
        this.setParamObj(map, prefix + "Health.", this.Health);
        this.setParamSimple(map, prefix + "PrepareStatus", this.PrepareStatus);
        this.setParamSimple(map, prefix + "PrepareError", this.PrepareError);

    }
}

