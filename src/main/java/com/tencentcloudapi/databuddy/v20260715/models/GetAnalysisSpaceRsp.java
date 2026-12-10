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

public class GetAnalysisSpaceRsp extends AbstractModel {

    /**
    * <p>Unique identifier of the analysis space. It is returned after the analysis space is created by calling CreateAnalysisSpace. It can also be obtained from the list items returned by ListAnalysisSpaces or from the return value of GetAnalysisSpace.</p>
    */
    @SerializedName("AnalysisSpaceId")
    @Expose
    private String AnalysisSpaceId;

    /**
    * <p>Analysis space name.</p>
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * <p>Description of the analysis space (may be an empty string).</p>
    */
    @SerializedName("Description")
    @Expose
    private String Description;

    /**
    * <p>UIN of the creator.</p>
    */
    @SerializedName("CreateUserUin")
    @Expose
    private String CreateUserUin;

    /**
    * <p>Creation time, a millisecond Unix timestamp (for example, 1784616382163).</p>
    */
    @SerializedName("CreateTime")
    @Expose
    private String CreateTime;

    /**
    * <p>UIN of the user who last modified the analysis space.</p>
    */
    @SerializedName("UpdateUserUin")
    @Expose
    private String UpdateUserUin;

    /**
    * <p>Last modification time, a millisecond Unix timestamp (for example, 1784616382163).</p>
    */
    @SerializedName("ModifyTime")
    @Expose
    private String ModifyTime;

    /**
    * <p>List of sample questions (an empty array [] if there are no sample questions).</p>
    */
    @SerializedName("ExampleQuestions")
    @Expose
    private String [] ExampleQuestions;

    /**
    * <p>Permission information of the current user on the analysis space (for UI display only, not for authentication). If the permission service is abnormal, this value is null, and the frontend should fall back to the minimum permission.</p>
    */
    @SerializedName("PermissionInfo")
    @Expose
    private AnalysisSpacePermissionInfo PermissionInfo;

    /**
    * <p>ID of the bound private knowledge base (this field is always non-empty as long as the analysis space exists).</p>
    */
    @SerializedName("KbId")
    @Expose
    private String KbId;

    /**
    * <p>Analysis space type. Valid values: 1=standard space (default); 2=temporary analysis space (for temporary scenarios such as one-time DataBuddy sessions).</p>
    */
    @SerializedName("SpaceType")
    @Expose
    private Long SpaceType;

    /**
    * <p>Computing resource ID.</p>
    */
    @SerializedName("ComputeResourceId")
    @Expose
    private String ComputeResourceId;

    /**
    * <p>Type of the computing resource id (SPARK/DORIS).</p>
    */
    @SerializedName("ClusterType")
    @Expose
    private String ClusterType;

    /**
    * <p>URL of the homepage image on the embedded page (for the Wallace embedded UI optimization). An empty string indicates that it is not set. This value is read directly from the database and displayed in the brand image area in the middle of the embedded page homepage.</p>
    */
    @SerializedName("HomepageImage")
    @Expose
    private String HomepageImage;

    /**
    * <p>Welcome message on the embedded page homepage (for the Wallace embedded UI optimization). An empty string indicates that it is not set (not displayed on the homepage). This value is read directly from the database and displayed below the title at the top of the embedded page homepage. A maximum of 30 characters is recommended.</p>
    */
    @SerializedName("WelcomeMessage")
    @Expose
    private String WelcomeMessage;

    /**
    * <p>Whether to display sql (1-display, 0-do not display). Default value: 1.</p>
    */
    @SerializedName("ShowSql")
    @Expose
    private Long ShowSql;

    /**
    * <p>Owner name.</p>
    */
    @SerializedName("OwnerName")
    @Expose
    private String OwnerName;

    /**
    * <p>User avatar.</p>
    */
    @SerializedName("Avatar")
    @Expose
    private String Avatar;

    /**
     * Get <p>Unique identifier of the analysis space. It is returned after the analysis space is created by calling CreateAnalysisSpace. It can also be obtained from the list items returned by ListAnalysisSpaces or from the return value of GetAnalysisSpace.</p> 
     * @return AnalysisSpaceId <p>Unique identifier of the analysis space. It is returned after the analysis space is created by calling CreateAnalysisSpace. It can also be obtained from the list items returned by ListAnalysisSpaces or from the return value of GetAnalysisSpace.</p>
     */
    public String getAnalysisSpaceId() {
        return this.AnalysisSpaceId;
    }

    /**
     * Set <p>Unique identifier of the analysis space. It is returned after the analysis space is created by calling CreateAnalysisSpace. It can also be obtained from the list items returned by ListAnalysisSpaces or from the return value of GetAnalysisSpace.</p>
     * @param AnalysisSpaceId <p>Unique identifier of the analysis space. It is returned after the analysis space is created by calling CreateAnalysisSpace. It can also be obtained from the list items returned by ListAnalysisSpaces or from the return value of GetAnalysisSpace.</p>
     */
    public void setAnalysisSpaceId(String AnalysisSpaceId) {
        this.AnalysisSpaceId = AnalysisSpaceId;
    }

    /**
     * Get <p>Analysis space name.</p> 
     * @return Name <p>Analysis space name.</p>
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Set <p>Analysis space name.</p>
     * @param Name <p>Analysis space name.</p>
     */
    public void setName(String Name) {
        this.Name = Name;
    }

    /**
     * Get <p>Description of the analysis space (may be an empty string).</p> 
     * @return Description <p>Description of the analysis space (may be an empty string).</p>
     */
    public String getDescription() {
        return this.Description;
    }

    /**
     * Set <p>Description of the analysis space (may be an empty string).</p>
     * @param Description <p>Description of the analysis space (may be an empty string).</p>
     */
    public void setDescription(String Description) {
        this.Description = Description;
    }

    /**
     * Get <p>UIN of the creator.</p> 
     * @return CreateUserUin <p>UIN of the creator.</p>
     */
    public String getCreateUserUin() {
        return this.CreateUserUin;
    }

    /**
     * Set <p>UIN of the creator.</p>
     * @param CreateUserUin <p>UIN of the creator.</p>
     */
    public void setCreateUserUin(String CreateUserUin) {
        this.CreateUserUin = CreateUserUin;
    }

    /**
     * Get <p>Creation time, a millisecond Unix timestamp (for example, 1784616382163).</p> 
     * @return CreateTime <p>Creation time, a millisecond Unix timestamp (for example, 1784616382163).</p>
     */
    public String getCreateTime() {
        return this.CreateTime;
    }

    /**
     * Set <p>Creation time, a millisecond Unix timestamp (for example, 1784616382163).</p>
     * @param CreateTime <p>Creation time, a millisecond Unix timestamp (for example, 1784616382163).</p>
     */
    public void setCreateTime(String CreateTime) {
        this.CreateTime = CreateTime;
    }

    /**
     * Get <p>UIN of the user who last modified the analysis space.</p> 
     * @return UpdateUserUin <p>UIN of the user who last modified the analysis space.</p>
     */
    public String getUpdateUserUin() {
        return this.UpdateUserUin;
    }

    /**
     * Set <p>UIN of the user who last modified the analysis space.</p>
     * @param UpdateUserUin <p>UIN of the user who last modified the analysis space.</p>
     */
    public void setUpdateUserUin(String UpdateUserUin) {
        this.UpdateUserUin = UpdateUserUin;
    }

    /**
     * Get <p>Last modification time, a millisecond Unix timestamp (for example, 1784616382163).</p> 
     * @return ModifyTime <p>Last modification time, a millisecond Unix timestamp (for example, 1784616382163).</p>
     */
    public String getModifyTime() {
        return this.ModifyTime;
    }

    /**
     * Set <p>Last modification time, a millisecond Unix timestamp (for example, 1784616382163).</p>
     * @param ModifyTime <p>Last modification time, a millisecond Unix timestamp (for example, 1784616382163).</p>
     */
    public void setModifyTime(String ModifyTime) {
        this.ModifyTime = ModifyTime;
    }

    /**
     * Get <p>List of sample questions (an empty array [] if there are no sample questions).</p> 
     * @return ExampleQuestions <p>List of sample questions (an empty array [] if there are no sample questions).</p>
     */
    public String [] getExampleQuestions() {
        return this.ExampleQuestions;
    }

    /**
     * Set <p>List of sample questions (an empty array [] if there are no sample questions).</p>
     * @param ExampleQuestions <p>List of sample questions (an empty array [] if there are no sample questions).</p>
     */
    public void setExampleQuestions(String [] ExampleQuestions) {
        this.ExampleQuestions = ExampleQuestions;
    }

    /**
     * Get <p>Permission information of the current user on the analysis space (for UI display only, not for authentication). If the permission service is abnormal, this value is null, and the frontend should fall back to the minimum permission.</p> 
     * @return PermissionInfo <p>Permission information of the current user on the analysis space (for UI display only, not for authentication). If the permission service is abnormal, this value is null, and the frontend should fall back to the minimum permission.</p>
     */
    public AnalysisSpacePermissionInfo getPermissionInfo() {
        return this.PermissionInfo;
    }

    /**
     * Set <p>Permission information of the current user on the analysis space (for UI display only, not for authentication). If the permission service is abnormal, this value is null, and the frontend should fall back to the minimum permission.</p>
     * @param PermissionInfo <p>Permission information of the current user on the analysis space (for UI display only, not for authentication). If the permission service is abnormal, this value is null, and the frontend should fall back to the minimum permission.</p>
     */
    public void setPermissionInfo(AnalysisSpacePermissionInfo PermissionInfo) {
        this.PermissionInfo = PermissionInfo;
    }

    /**
     * Get <p>ID of the bound private knowledge base (this field is always non-empty as long as the analysis space exists).</p> 
     * @return KbId <p>ID of the bound private knowledge base (this field is always non-empty as long as the analysis space exists).</p>
     */
    public String getKbId() {
        return this.KbId;
    }

    /**
     * Set <p>ID of the bound private knowledge base (this field is always non-empty as long as the analysis space exists).</p>
     * @param KbId <p>ID of the bound private knowledge base (this field is always non-empty as long as the analysis space exists).</p>
     */
    public void setKbId(String KbId) {
        this.KbId = KbId;
    }

    /**
     * Get <p>Analysis space type. Valid values: 1=standard space (default); 2=temporary analysis space (for temporary scenarios such as one-time DataBuddy sessions).</p> 
     * @return SpaceType <p>Analysis space type. Valid values: 1=standard space (default); 2=temporary analysis space (for temporary scenarios such as one-time DataBuddy sessions).</p>
     */
    public Long getSpaceType() {
        return this.SpaceType;
    }

    /**
     * Set <p>Analysis space type. Valid values: 1=standard space (default); 2=temporary analysis space (for temporary scenarios such as one-time DataBuddy sessions).</p>
     * @param SpaceType <p>Analysis space type. Valid values: 1=standard space (default); 2=temporary analysis space (for temporary scenarios such as one-time DataBuddy sessions).</p>
     */
    public void setSpaceType(Long SpaceType) {
        this.SpaceType = SpaceType;
    }

    /**
     * Get <p>Computing resource ID.</p> 
     * @return ComputeResourceId <p>Computing resource ID.</p>
     */
    public String getComputeResourceId() {
        return this.ComputeResourceId;
    }

    /**
     * Set <p>Computing resource ID.</p>
     * @param ComputeResourceId <p>Computing resource ID.</p>
     */
    public void setComputeResourceId(String ComputeResourceId) {
        this.ComputeResourceId = ComputeResourceId;
    }

    /**
     * Get <p>Type of the computing resource id (SPARK/DORIS).</p> 
     * @return ClusterType <p>Type of the computing resource id (SPARK/DORIS).</p>
     */
    public String getClusterType() {
        return this.ClusterType;
    }

    /**
     * Set <p>Type of the computing resource id (SPARK/DORIS).</p>
     * @param ClusterType <p>Type of the computing resource id (SPARK/DORIS).</p>
     */
    public void setClusterType(String ClusterType) {
        this.ClusterType = ClusterType;
    }

    /**
     * Get <p>URL of the homepage image on the embedded page (for the Wallace embedded UI optimization). An empty string indicates that it is not set. This value is read directly from the database and displayed in the brand image area in the middle of the embedded page homepage.</p> 
     * @return HomepageImage <p>URL of the homepage image on the embedded page (for the Wallace embedded UI optimization). An empty string indicates that it is not set. This value is read directly from the database and displayed in the brand image area in the middle of the embedded page homepage.</p>
     */
    public String getHomepageImage() {
        return this.HomepageImage;
    }

    /**
     * Set <p>URL of the homepage image on the embedded page (for the Wallace embedded UI optimization). An empty string indicates that it is not set. This value is read directly from the database and displayed in the brand image area in the middle of the embedded page homepage.</p>
     * @param HomepageImage <p>URL of the homepage image on the embedded page (for the Wallace embedded UI optimization). An empty string indicates that it is not set. This value is read directly from the database and displayed in the brand image area in the middle of the embedded page homepage.</p>
     */
    public void setHomepageImage(String HomepageImage) {
        this.HomepageImage = HomepageImage;
    }

    /**
     * Get <p>Welcome message on the embedded page homepage (for the Wallace embedded UI optimization). An empty string indicates that it is not set (not displayed on the homepage). This value is read directly from the database and displayed below the title at the top of the embedded page homepage. A maximum of 30 characters is recommended.</p> 
     * @return WelcomeMessage <p>Welcome message on the embedded page homepage (for the Wallace embedded UI optimization). An empty string indicates that it is not set (not displayed on the homepage). This value is read directly from the database and displayed below the title at the top of the embedded page homepage. A maximum of 30 characters is recommended.</p>
     */
    public String getWelcomeMessage() {
        return this.WelcomeMessage;
    }

    /**
     * Set <p>Welcome message on the embedded page homepage (for the Wallace embedded UI optimization). An empty string indicates that it is not set (not displayed on the homepage). This value is read directly from the database and displayed below the title at the top of the embedded page homepage. A maximum of 30 characters is recommended.</p>
     * @param WelcomeMessage <p>Welcome message on the embedded page homepage (for the Wallace embedded UI optimization). An empty string indicates that it is not set (not displayed on the homepage). This value is read directly from the database and displayed below the title at the top of the embedded page homepage. A maximum of 30 characters is recommended.</p>
     */
    public void setWelcomeMessage(String WelcomeMessage) {
        this.WelcomeMessage = WelcomeMessage;
    }

    /**
     * Get <p>Whether to display sql (1-display, 0-do not display). Default value: 1.</p> 
     * @return ShowSql <p>Whether to display sql (1-display, 0-do not display). Default value: 1.</p>
     */
    public Long getShowSql() {
        return this.ShowSql;
    }

    /**
     * Set <p>Whether to display sql (1-display, 0-do not display). Default value: 1.</p>
     * @param ShowSql <p>Whether to display sql (1-display, 0-do not display). Default value: 1.</p>
     */
    public void setShowSql(Long ShowSql) {
        this.ShowSql = ShowSql;
    }

    /**
     * Get <p>Owner name.</p> 
     * @return OwnerName <p>Owner name.</p>
     */
    public String getOwnerName() {
        return this.OwnerName;
    }

    /**
     * Set <p>Owner name.</p>
     * @param OwnerName <p>Owner name.</p>
     */
    public void setOwnerName(String OwnerName) {
        this.OwnerName = OwnerName;
    }

    /**
     * Get <p>User avatar.</p> 
     * @return Avatar <p>User avatar.</p>
     */
    public String getAvatar() {
        return this.Avatar;
    }

    /**
     * Set <p>User avatar.</p>
     * @param Avatar <p>User avatar.</p>
     */
    public void setAvatar(String Avatar) {
        this.Avatar = Avatar;
    }

    public GetAnalysisSpaceRsp() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public GetAnalysisSpaceRsp(GetAnalysisSpaceRsp source) {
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
        if (source.UpdateUserUin != null) {
            this.UpdateUserUin = new String(source.UpdateUserUin);
        }
        if (source.ModifyTime != null) {
            this.ModifyTime = new String(source.ModifyTime);
        }
        if (source.ExampleQuestions != null) {
            this.ExampleQuestions = new String[source.ExampleQuestions.length];
            for (int i = 0; i < source.ExampleQuestions.length; i++) {
                this.ExampleQuestions[i] = new String(source.ExampleQuestions[i]);
            }
        }
        if (source.PermissionInfo != null) {
            this.PermissionInfo = new AnalysisSpacePermissionInfo(source.PermissionInfo);
        }
        if (source.KbId != null) {
            this.KbId = new String(source.KbId);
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
        if (source.HomepageImage != null) {
            this.HomepageImage = new String(source.HomepageImage);
        }
        if (source.WelcomeMessage != null) {
            this.WelcomeMessage = new String(source.WelcomeMessage);
        }
        if (source.ShowSql != null) {
            this.ShowSql = new Long(source.ShowSql);
        }
        if (source.OwnerName != null) {
            this.OwnerName = new String(source.OwnerName);
        }
        if (source.Avatar != null) {
            this.Avatar = new String(source.Avatar);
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
        this.setParamSimple(map, prefix + "UpdateUserUin", this.UpdateUserUin);
        this.setParamSimple(map, prefix + "ModifyTime", this.ModifyTime);
        this.setParamArraySimple(map, prefix + "ExampleQuestions.", this.ExampleQuestions);
        this.setParamObj(map, prefix + "PermissionInfo.", this.PermissionInfo);
        this.setParamSimple(map, prefix + "KbId", this.KbId);
        this.setParamSimple(map, prefix + "SpaceType", this.SpaceType);
        this.setParamSimple(map, prefix + "ComputeResourceId", this.ComputeResourceId);
        this.setParamSimple(map, prefix + "ClusterType", this.ClusterType);
        this.setParamSimple(map, prefix + "HomepageImage", this.HomepageImage);
        this.setParamSimple(map, prefix + "WelcomeMessage", this.WelcomeMessage);
        this.setParamSimple(map, prefix + "ShowSql", this.ShowSql);
        this.setParamSimple(map, prefix + "OwnerName", this.OwnerName);
        this.setParamSimple(map, prefix + "Avatar", this.Avatar);

    }
}

