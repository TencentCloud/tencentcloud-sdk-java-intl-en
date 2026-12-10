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

public class UpdateAnalysisSpaceRequest extends AbstractModel {

    /**
    * <p>Unique identifier of the analysis space. You can obtain it from the return value of CreateAnalysisSpace, the list items of ListAnalysisSpaces, or the return value of GetAnalysisSpace.</p>
    */
    @SerializedName("AnalysisSpaceId")
    @Expose
    private String AnalysisSpaceId;

    /**
    * <p>Workspace ID. You can obtain it from the current DataBuddy workspace context.</p>
    */
    @SerializedName("WorkspaceId")
    @Expose
    private String WorkspaceId;

    /**
    * <p>List of sample questions (required, with full overwrite semantics). The caller must return the complete current list; Passing an empty array [] clears it. A maximum of 20 entries is allowed, and each entry cannot exceed 500 characters.</p>
    */
    @SerializedName("ExampleQuestions")
    @Expose
    private String [] ExampleQuestions;

    /**
    * <p>Analysis space name (optional; if passed, it will be updated; cannot exceed 256 characters)</p>
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * <p>Analysis space description (optional; if passed, it will be updated)</p>
    */
    @SerializedName("Description")
    @Expose
    private String Description;

    /**
    * <p>Analysis space compute resource id, which is discarded and not processed</p>
    */
    @SerializedName("ComputeResourceId")
    @Expose
    private String ComputeResourceId;

    /**
    * <p>Compute resource type label (SPARK/DORIS), which is discarded and not processed</p>
    */
    @SerializedName("ClusterType")
    @Expose
    private String ClusterType;

    /**
    * <p>URL of the embedded page home image (optional; Wallace embedded UI optimization requirement). proto3 optional PATCH tri-state: Not passed → no modification (keep the original value); Explicitly pass an empty string → clear the home image (return to the unuploaded state); Explicitly pass a non-empty value → update the home image URL.</p>
    */
    @SerializedName("HomepageImage")
    @Expose
    private String HomepageImage;

    /**
    * <p>Welcome message on the embedded page home (optional; Wallace embedded UI optimization requirement). proto3 optional PATCH tri-state (semantics are the same as HomepageImage); Recommended to be no more than 30 characters.</p>
    */
    @SerializedName("WelcomeMessage")
    @Expose
    private String WelcomeMessage;

    /**
    * <p>Whether to display sql (0: do not display, 1: display). Default value: 1</p>
    */
    @SerializedName("ShowSql")
    @Expose
    private Long ShowSql;

    /**
    * <p>User avatar (only accepts cos allowlist cos.wedata3.hos and random avatar CDN: cloudcache.tencent-cloud.com/qcloud/ui/static/We_Data/*.png)</p>
    */
    @SerializedName("Avatar")
    @Expose
    private String Avatar;

    /**
    * <p>Analysis report preference (optional): TRACEABLE=analysis traceability, PRESENTATION=reporting and sharing; If not passed, no modification is made.</p>
    */
    @SerializedName("ReportStyle")
    @Expose
    private String ReportStyle;

    /**
     * Get <p>Unique identifier of the analysis space. You can obtain it from the return value of CreateAnalysisSpace, the list items of ListAnalysisSpaces, or the return value of GetAnalysisSpace.</p> 
     * @return AnalysisSpaceId <p>Unique identifier of the analysis space. You can obtain it from the return value of CreateAnalysisSpace, the list items of ListAnalysisSpaces, or the return value of GetAnalysisSpace.</p>
     */
    public String getAnalysisSpaceId() {
        return this.AnalysisSpaceId;
    }

    /**
     * Set <p>Unique identifier of the analysis space. You can obtain it from the return value of CreateAnalysisSpace, the list items of ListAnalysisSpaces, or the return value of GetAnalysisSpace.</p>
     * @param AnalysisSpaceId <p>Unique identifier of the analysis space. You can obtain it from the return value of CreateAnalysisSpace, the list items of ListAnalysisSpaces, or the return value of GetAnalysisSpace.</p>
     */
    public void setAnalysisSpaceId(String AnalysisSpaceId) {
        this.AnalysisSpaceId = AnalysisSpaceId;
    }

    /**
     * Get <p>Workspace ID. You can obtain it from the current DataBuddy workspace context.</p> 
     * @return WorkspaceId <p>Workspace ID. You can obtain it from the current DataBuddy workspace context.</p>
     */
    public String getWorkspaceId() {
        return this.WorkspaceId;
    }

    /**
     * Set <p>Workspace ID. You can obtain it from the current DataBuddy workspace context.</p>
     * @param WorkspaceId <p>Workspace ID. You can obtain it from the current DataBuddy workspace context.</p>
     */
    public void setWorkspaceId(String WorkspaceId) {
        this.WorkspaceId = WorkspaceId;
    }

    /**
     * Get <p>List of sample questions (required, with full overwrite semantics). The caller must return the complete current list; Passing an empty array [] clears it. A maximum of 20 entries is allowed, and each entry cannot exceed 500 characters.</p> 
     * @return ExampleQuestions <p>List of sample questions (required, with full overwrite semantics). The caller must return the complete current list; Passing an empty array [] clears it. A maximum of 20 entries is allowed, and each entry cannot exceed 500 characters.</p>
     */
    public String [] getExampleQuestions() {
        return this.ExampleQuestions;
    }

    /**
     * Set <p>List of sample questions (required, with full overwrite semantics). The caller must return the complete current list; Passing an empty array [] clears it. A maximum of 20 entries is allowed, and each entry cannot exceed 500 characters.</p>
     * @param ExampleQuestions <p>List of sample questions (required, with full overwrite semantics). The caller must return the complete current list; Passing an empty array [] clears it. A maximum of 20 entries is allowed, and each entry cannot exceed 500 characters.</p>
     */
    public void setExampleQuestions(String [] ExampleQuestions) {
        this.ExampleQuestions = ExampleQuestions;
    }

    /**
     * Get <p>Analysis space name (optional; if passed, it will be updated; cannot exceed 256 characters)</p> 
     * @return Name <p>Analysis space name (optional; if passed, it will be updated; cannot exceed 256 characters)</p>
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Set <p>Analysis space name (optional; if passed, it will be updated; cannot exceed 256 characters)</p>
     * @param Name <p>Analysis space name (optional; if passed, it will be updated; cannot exceed 256 characters)</p>
     */
    public void setName(String Name) {
        this.Name = Name;
    }

    /**
     * Get <p>Analysis space description (optional; if passed, it will be updated)</p> 
     * @return Description <p>Analysis space description (optional; if passed, it will be updated)</p>
     */
    public String getDescription() {
        return this.Description;
    }

    /**
     * Set <p>Analysis space description (optional; if passed, it will be updated)</p>
     * @param Description <p>Analysis space description (optional; if passed, it will be updated)</p>
     */
    public void setDescription(String Description) {
        this.Description = Description;
    }

    /**
     * Get <p>Analysis space compute resource id, which is discarded and not processed</p> 
     * @return ComputeResourceId <p>Analysis space compute resource id, which is discarded and not processed</p>
     */
    public String getComputeResourceId() {
        return this.ComputeResourceId;
    }

    /**
     * Set <p>Analysis space compute resource id, which is discarded and not processed</p>
     * @param ComputeResourceId <p>Analysis space compute resource id, which is discarded and not processed</p>
     */
    public void setComputeResourceId(String ComputeResourceId) {
        this.ComputeResourceId = ComputeResourceId;
    }

    /**
     * Get <p>Compute resource type label (SPARK/DORIS), which is discarded and not processed</p> 
     * @return ClusterType <p>Compute resource type label (SPARK/DORIS), which is discarded and not processed</p>
     */
    public String getClusterType() {
        return this.ClusterType;
    }

    /**
     * Set <p>Compute resource type label (SPARK/DORIS), which is discarded and not processed</p>
     * @param ClusterType <p>Compute resource type label (SPARK/DORIS), which is discarded and not processed</p>
     */
    public void setClusterType(String ClusterType) {
        this.ClusterType = ClusterType;
    }

    /**
     * Get <p>URL of the embedded page home image (optional; Wallace embedded UI optimization requirement). proto3 optional PATCH tri-state: Not passed → no modification (keep the original value); Explicitly pass an empty string → clear the home image (return to the unuploaded state); Explicitly pass a non-empty value → update the home image URL.</p> 
     * @return HomepageImage <p>URL of the embedded page home image (optional; Wallace embedded UI optimization requirement). proto3 optional PATCH tri-state: Not passed → no modification (keep the original value); Explicitly pass an empty string → clear the home image (return to the unuploaded state); Explicitly pass a non-empty value → update the home image URL.</p>
     */
    public String getHomepageImage() {
        return this.HomepageImage;
    }

    /**
     * Set <p>URL of the embedded page home image (optional; Wallace embedded UI optimization requirement). proto3 optional PATCH tri-state: Not passed → no modification (keep the original value); Explicitly pass an empty string → clear the home image (return to the unuploaded state); Explicitly pass a non-empty value → update the home image URL.</p>
     * @param HomepageImage <p>URL of the embedded page home image (optional; Wallace embedded UI optimization requirement). proto3 optional PATCH tri-state: Not passed → no modification (keep the original value); Explicitly pass an empty string → clear the home image (return to the unuploaded state); Explicitly pass a non-empty value → update the home image URL.</p>
     */
    public void setHomepageImage(String HomepageImage) {
        this.HomepageImage = HomepageImage;
    }

    /**
     * Get <p>Welcome message on the embedded page home (optional; Wallace embedded UI optimization requirement). proto3 optional PATCH tri-state (semantics are the same as HomepageImage); Recommended to be no more than 30 characters.</p> 
     * @return WelcomeMessage <p>Welcome message on the embedded page home (optional; Wallace embedded UI optimization requirement). proto3 optional PATCH tri-state (semantics are the same as HomepageImage); Recommended to be no more than 30 characters.</p>
     */
    public String getWelcomeMessage() {
        return this.WelcomeMessage;
    }

    /**
     * Set <p>Welcome message on the embedded page home (optional; Wallace embedded UI optimization requirement). proto3 optional PATCH tri-state (semantics are the same as HomepageImage); Recommended to be no more than 30 characters.</p>
     * @param WelcomeMessage <p>Welcome message on the embedded page home (optional; Wallace embedded UI optimization requirement). proto3 optional PATCH tri-state (semantics are the same as HomepageImage); Recommended to be no more than 30 characters.</p>
     */
    public void setWelcomeMessage(String WelcomeMessage) {
        this.WelcomeMessage = WelcomeMessage;
    }

    /**
     * Get <p>Whether to display sql (0: do not display, 1: display). Default value: 1</p> 
     * @return ShowSql <p>Whether to display sql (0: do not display, 1: display). Default value: 1</p>
     */
    public Long getShowSql() {
        return this.ShowSql;
    }

    /**
     * Set <p>Whether to display sql (0: do not display, 1: display). Default value: 1</p>
     * @param ShowSql <p>Whether to display sql (0: do not display, 1: display). Default value: 1</p>
     */
    public void setShowSql(Long ShowSql) {
        this.ShowSql = ShowSql;
    }

    /**
     * Get <p>User avatar (only accepts cos allowlist cos.wedata3.hos and random avatar CDN: cloudcache.tencent-cloud.com/qcloud/ui/static/We_Data/*.png)</p> 
     * @return Avatar <p>User avatar (only accepts cos allowlist cos.wedata3.hos and random avatar CDN: cloudcache.tencent-cloud.com/qcloud/ui/static/We_Data/*.png)</p>
     */
    public String getAvatar() {
        return this.Avatar;
    }

    /**
     * Set <p>User avatar (only accepts cos allowlist cos.wedata3.hos and random avatar CDN: cloudcache.tencent-cloud.com/qcloud/ui/static/We_Data/*.png)</p>
     * @param Avatar <p>User avatar (only accepts cos allowlist cos.wedata3.hos and random avatar CDN: cloudcache.tencent-cloud.com/qcloud/ui/static/We_Data/*.png)</p>
     */
    public void setAvatar(String Avatar) {
        this.Avatar = Avatar;
    }

    /**
     * Get <p>Analysis report preference (optional): TRACEABLE=analysis traceability, PRESENTATION=reporting and sharing; If not passed, no modification is made.</p> 
     * @return ReportStyle <p>Analysis report preference (optional): TRACEABLE=analysis traceability, PRESENTATION=reporting and sharing; If not passed, no modification is made.</p>
     */
    public String getReportStyle() {
        return this.ReportStyle;
    }

    /**
     * Set <p>Analysis report preference (optional): TRACEABLE=analysis traceability, PRESENTATION=reporting and sharing; If not passed, no modification is made.</p>
     * @param ReportStyle <p>Analysis report preference (optional): TRACEABLE=analysis traceability, PRESENTATION=reporting and sharing; If not passed, no modification is made.</p>
     */
    public void setReportStyle(String ReportStyle) {
        this.ReportStyle = ReportStyle;
    }

    public UpdateAnalysisSpaceRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public UpdateAnalysisSpaceRequest(UpdateAnalysisSpaceRequest source) {
        if (source.AnalysisSpaceId != null) {
            this.AnalysisSpaceId = new String(source.AnalysisSpaceId);
        }
        if (source.WorkspaceId != null) {
            this.WorkspaceId = new String(source.WorkspaceId);
        }
        if (source.ExampleQuestions != null) {
            this.ExampleQuestions = new String[source.ExampleQuestions.length];
            for (int i = 0; i < source.ExampleQuestions.length; i++) {
                this.ExampleQuestions[i] = new String(source.ExampleQuestions[i]);
            }
        }
        if (source.Name != null) {
            this.Name = new String(source.Name);
        }
        if (source.Description != null) {
            this.Description = new String(source.Description);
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
        if (source.Avatar != null) {
            this.Avatar = new String(source.Avatar);
        }
        if (source.ReportStyle != null) {
            this.ReportStyle = new String(source.ReportStyle);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "AnalysisSpaceId", this.AnalysisSpaceId);
        this.setParamSimple(map, prefix + "WorkspaceId", this.WorkspaceId);
        this.setParamArraySimple(map, prefix + "ExampleQuestions.", this.ExampleQuestions);
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamSimple(map, prefix + "Description", this.Description);
        this.setParamSimple(map, prefix + "ComputeResourceId", this.ComputeResourceId);
        this.setParamSimple(map, prefix + "ClusterType", this.ClusterType);
        this.setParamSimple(map, prefix + "HomepageImage", this.HomepageImage);
        this.setParamSimple(map, prefix + "WelcomeMessage", this.WelcomeMessage);
        this.setParamSimple(map, prefix + "ShowSql", this.ShowSql);
        this.setParamSimple(map, prefix + "Avatar", this.Avatar);
        this.setParamSimple(map, prefix + "ReportStyle", this.ReportStyle);

    }
}

