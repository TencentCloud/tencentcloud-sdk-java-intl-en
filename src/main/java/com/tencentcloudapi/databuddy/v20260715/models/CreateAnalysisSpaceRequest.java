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

public class CreateAnalysisSpaceRequest extends AbstractModel {

    /**
    * <p>Workspace ID, which can be obtained from the current DataBuddy workspace context.</p>
    */
    @SerializedName("WorkspaceId")
    @Expose
    private String WorkspaceId;

    /**
    * <p>Analysis space name (required; unique within the same workspace of the same enterprise; no more than 256 characters in length)</p>
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * <p>Analysis space description (optional)</p>
    */
    @SerializedName("Description")
    @Expose
    private String Description;

    /**
    * <p>List of resources to bind at creation, optional and no more than 30 entries. Supported types: TABLE=data table, SEMANTIC_MODEL=metric model, ENTITY=ontology entity, LOGICAL_VIEW=logical view; Pass ResourceType and ResourceId for each entry.</p>
    */
    @SerializedName("Resources")
    @Expose
    private AnalysisSpaceResourceItem [] Resources;

    /**
    * <p>List of sample questions (optional; up to 20 entries, each no more than 500 characters in length)</p>
    */
    @SerializedName("ExampleQuestions")
    @Expose
    private String [] ExampleQuestions;

    /**
    * <p>Analysis space type. Valid values: 1=normal space (default), 2=temporary analysis space (temporary scenarios such as one-time DataBuddy sessions)</p>
    */
    @SerializedName("SpaceType")
    @Expose
    private Long SpaceType;

    /**
    * <p>TC resource selection compute resource id (if empty, the backend fills in the default value)</p>
    */
    @SerializedName("ComputeResourceId")
    @Expose
    private String ComputeResourceId;

    /**
    * <p>Compute resource type tag</p>
    */
    @SerializedName("ClusterType")
    @Expose
    private String ClusterType;

    /**
    * <p>URL of the homepage image on the embedded page (optional; Wallace embedded UI optimization requirement). Display location: Brand image area in the middle of the embedded page homepage. The frontend uploads the image, obtains the URL, and then passes it to the backend. The backend only persists it and does not validate the image content. Empty string = no homepage image set.</p>
    */
    @SerializedName("HomepageImage")
    @Expose
    private String HomepageImage;

    /**
    * <p>Welcome message on the embedded page homepage (optional; Wallace embedded UI optimization requirement). Display location: Below the title at the top of the embedded page homepage. Recommended length: no more than 30 characters. Empty string = no welcome message displayed on the homepage.</p>
    */
    @SerializedName("WelcomeMessage")
    @Expose
    private String WelcomeMessage;

    /**
    * <p>User avatar (only accepts cos allowlist cos.wedata3.hos and random avatar CDN: cloudcache.tencent-cloud.com/qcloud/ui/static/We_Data/*.png)</p>
    */
    @SerializedName("Avatar")
    @Expose
    private String Avatar;

    /**
    * <p>Whether to prepare data assets in the background (optional, default: false): When true, the request only performs parameter validation, and the agent is set to PREPARING and returned immediately. Resource validation, writing, and knowledge base synchronization are completed in the background. The frontend polls PrepareStatus of GetAnalysisSpace. If not passed, synchronous behavior is maintained.</p>
    */
    @SerializedName("AsyncPrepare")
    @Expose
    private Boolean AsyncPrepare;

    /**
    * <p>Analysis report preference: TRACEABLE=analysis traceability, PRESENTATION=reporting and sharing. If not passed, the default rule of the current tenant is used.</p>
    */
    @SerializedName("ReportStyle")
    @Expose
    private String ReportStyle;

    /**
     * Get <p>Workspace ID, which can be obtained from the current DataBuddy workspace context.</p> 
     * @return WorkspaceId <p>Workspace ID, which can be obtained from the current DataBuddy workspace context.</p>
     */
    public String getWorkspaceId() {
        return this.WorkspaceId;
    }

    /**
     * Set <p>Workspace ID, which can be obtained from the current DataBuddy workspace context.</p>
     * @param WorkspaceId <p>Workspace ID, which can be obtained from the current DataBuddy workspace context.</p>
     */
    public void setWorkspaceId(String WorkspaceId) {
        this.WorkspaceId = WorkspaceId;
    }

    /**
     * Get <p>Analysis space name (required; unique within the same workspace of the same enterprise; no more than 256 characters in length)</p> 
     * @return Name <p>Analysis space name (required; unique within the same workspace of the same enterprise; no more than 256 characters in length)</p>
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Set <p>Analysis space name (required; unique within the same workspace of the same enterprise; no more than 256 characters in length)</p>
     * @param Name <p>Analysis space name (required; unique within the same workspace of the same enterprise; no more than 256 characters in length)</p>
     */
    public void setName(String Name) {
        this.Name = Name;
    }

    /**
     * Get <p>Analysis space description (optional)</p> 
     * @return Description <p>Analysis space description (optional)</p>
     */
    public String getDescription() {
        return this.Description;
    }

    /**
     * Set <p>Analysis space description (optional)</p>
     * @param Description <p>Analysis space description (optional)</p>
     */
    public void setDescription(String Description) {
        this.Description = Description;
    }

    /**
     * Get <p>List of resources to bind at creation, optional and no more than 30 entries. Supported types: TABLE=data table, SEMANTIC_MODEL=metric model, ENTITY=ontology entity, LOGICAL_VIEW=logical view; Pass ResourceType and ResourceId for each entry.</p> 
     * @return Resources <p>List of resources to bind at creation, optional and no more than 30 entries. Supported types: TABLE=data table, SEMANTIC_MODEL=metric model, ENTITY=ontology entity, LOGICAL_VIEW=logical view; Pass ResourceType and ResourceId for each entry.</p>
     */
    public AnalysisSpaceResourceItem [] getResources() {
        return this.Resources;
    }

    /**
     * Set <p>List of resources to bind at creation, optional and no more than 30 entries. Supported types: TABLE=data table, SEMANTIC_MODEL=metric model, ENTITY=ontology entity, LOGICAL_VIEW=logical view; Pass ResourceType and ResourceId for each entry.</p>
     * @param Resources <p>List of resources to bind at creation, optional and no more than 30 entries. Supported types: TABLE=data table, SEMANTIC_MODEL=metric model, ENTITY=ontology entity, LOGICAL_VIEW=logical view; Pass ResourceType and ResourceId for each entry.</p>
     */
    public void setResources(AnalysisSpaceResourceItem [] Resources) {
        this.Resources = Resources;
    }

    /**
     * Get <p>List of sample questions (optional; up to 20 entries, each no more than 500 characters in length)</p> 
     * @return ExampleQuestions <p>List of sample questions (optional; up to 20 entries, each no more than 500 characters in length)</p>
     */
    public String [] getExampleQuestions() {
        return this.ExampleQuestions;
    }

    /**
     * Set <p>List of sample questions (optional; up to 20 entries, each no more than 500 characters in length)</p>
     * @param ExampleQuestions <p>List of sample questions (optional; up to 20 entries, each no more than 500 characters in length)</p>
     */
    public void setExampleQuestions(String [] ExampleQuestions) {
        this.ExampleQuestions = ExampleQuestions;
    }

    /**
     * Get <p>Analysis space type. Valid values: 1=normal space (default), 2=temporary analysis space (temporary scenarios such as one-time DataBuddy sessions)</p> 
     * @return SpaceType <p>Analysis space type. Valid values: 1=normal space (default), 2=temporary analysis space (temporary scenarios such as one-time DataBuddy sessions)</p>
     */
    public Long getSpaceType() {
        return this.SpaceType;
    }

    /**
     * Set <p>Analysis space type. Valid values: 1=normal space (default), 2=temporary analysis space (temporary scenarios such as one-time DataBuddy sessions)</p>
     * @param SpaceType <p>Analysis space type. Valid values: 1=normal space (default), 2=temporary analysis space (temporary scenarios such as one-time DataBuddy sessions)</p>
     */
    public void setSpaceType(Long SpaceType) {
        this.SpaceType = SpaceType;
    }

    /**
     * Get <p>TC resource selection compute resource id (if empty, the backend fills in the default value)</p> 
     * @return ComputeResourceId <p>TC resource selection compute resource id (if empty, the backend fills in the default value)</p>
     */
    public String getComputeResourceId() {
        return this.ComputeResourceId;
    }

    /**
     * Set <p>TC resource selection compute resource id (if empty, the backend fills in the default value)</p>
     * @param ComputeResourceId <p>TC resource selection compute resource id (if empty, the backend fills in the default value)</p>
     */
    public void setComputeResourceId(String ComputeResourceId) {
        this.ComputeResourceId = ComputeResourceId;
    }

    /**
     * Get <p>Compute resource type tag</p> 
     * @return ClusterType <p>Compute resource type tag</p>
     */
    public String getClusterType() {
        return this.ClusterType;
    }

    /**
     * Set <p>Compute resource type tag</p>
     * @param ClusterType <p>Compute resource type tag</p>
     */
    public void setClusterType(String ClusterType) {
        this.ClusterType = ClusterType;
    }

    /**
     * Get <p>URL of the homepage image on the embedded page (optional; Wallace embedded UI optimization requirement). Display location: Brand image area in the middle of the embedded page homepage. The frontend uploads the image, obtains the URL, and then passes it to the backend. The backend only persists it and does not validate the image content. Empty string = no homepage image set.</p> 
     * @return HomepageImage <p>URL of the homepage image on the embedded page (optional; Wallace embedded UI optimization requirement). Display location: Brand image area in the middle of the embedded page homepage. The frontend uploads the image, obtains the URL, and then passes it to the backend. The backend only persists it and does not validate the image content. Empty string = no homepage image set.</p>
     */
    public String getHomepageImage() {
        return this.HomepageImage;
    }

    /**
     * Set <p>URL of the homepage image on the embedded page (optional; Wallace embedded UI optimization requirement). Display location: Brand image area in the middle of the embedded page homepage. The frontend uploads the image, obtains the URL, and then passes it to the backend. The backend only persists it and does not validate the image content. Empty string = no homepage image set.</p>
     * @param HomepageImage <p>URL of the homepage image on the embedded page (optional; Wallace embedded UI optimization requirement). Display location: Brand image area in the middle of the embedded page homepage. The frontend uploads the image, obtains the URL, and then passes it to the backend. The backend only persists it and does not validate the image content. Empty string = no homepage image set.</p>
     */
    public void setHomepageImage(String HomepageImage) {
        this.HomepageImage = HomepageImage;
    }

    /**
     * Get <p>Welcome message on the embedded page homepage (optional; Wallace embedded UI optimization requirement). Display location: Below the title at the top of the embedded page homepage. Recommended length: no more than 30 characters. Empty string = no welcome message displayed on the homepage.</p> 
     * @return WelcomeMessage <p>Welcome message on the embedded page homepage (optional; Wallace embedded UI optimization requirement). Display location: Below the title at the top of the embedded page homepage. Recommended length: no more than 30 characters. Empty string = no welcome message displayed on the homepage.</p>
     */
    public String getWelcomeMessage() {
        return this.WelcomeMessage;
    }

    /**
     * Set <p>Welcome message on the embedded page homepage (optional; Wallace embedded UI optimization requirement). Display location: Below the title at the top of the embedded page homepage. Recommended length: no more than 30 characters. Empty string = no welcome message displayed on the homepage.</p>
     * @param WelcomeMessage <p>Welcome message on the embedded page homepage (optional; Wallace embedded UI optimization requirement). Display location: Below the title at the top of the embedded page homepage. Recommended length: no more than 30 characters. Empty string = no welcome message displayed on the homepage.</p>
     */
    public void setWelcomeMessage(String WelcomeMessage) {
        this.WelcomeMessage = WelcomeMessage;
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
     * Get <p>Whether to prepare data assets in the background (optional, default: false): When true, the request only performs parameter validation, and the agent is set to PREPARING and returned immediately. Resource validation, writing, and knowledge base synchronization are completed in the background. The frontend polls PrepareStatus of GetAnalysisSpace. If not passed, synchronous behavior is maintained.</p> 
     * @return AsyncPrepare <p>Whether to prepare data assets in the background (optional, default: false): When true, the request only performs parameter validation, and the agent is set to PREPARING and returned immediately. Resource validation, writing, and knowledge base synchronization are completed in the background. The frontend polls PrepareStatus of GetAnalysisSpace. If not passed, synchronous behavior is maintained.</p>
     */
    public Boolean getAsyncPrepare() {
        return this.AsyncPrepare;
    }

    /**
     * Set <p>Whether to prepare data assets in the background (optional, default: false): When true, the request only performs parameter validation, and the agent is set to PREPARING and returned immediately. Resource validation, writing, and knowledge base synchronization are completed in the background. The frontend polls PrepareStatus of GetAnalysisSpace. If not passed, synchronous behavior is maintained.</p>
     * @param AsyncPrepare <p>Whether to prepare data assets in the background (optional, default: false): When true, the request only performs parameter validation, and the agent is set to PREPARING and returned immediately. Resource validation, writing, and knowledge base synchronization are completed in the background. The frontend polls PrepareStatus of GetAnalysisSpace. If not passed, synchronous behavior is maintained.</p>
     */
    public void setAsyncPrepare(Boolean AsyncPrepare) {
        this.AsyncPrepare = AsyncPrepare;
    }

    /**
     * Get <p>Analysis report preference: TRACEABLE=analysis traceability, PRESENTATION=reporting and sharing. If not passed, the default rule of the current tenant is used.</p> 
     * @return ReportStyle <p>Analysis report preference: TRACEABLE=analysis traceability, PRESENTATION=reporting and sharing. If not passed, the default rule of the current tenant is used.</p>
     */
    public String getReportStyle() {
        return this.ReportStyle;
    }

    /**
     * Set <p>Analysis report preference: TRACEABLE=analysis traceability, PRESENTATION=reporting and sharing. If not passed, the default rule of the current tenant is used.</p>
     * @param ReportStyle <p>Analysis report preference: TRACEABLE=analysis traceability, PRESENTATION=reporting and sharing. If not passed, the default rule of the current tenant is used.</p>
     */
    public void setReportStyle(String ReportStyle) {
        this.ReportStyle = ReportStyle;
    }

    public CreateAnalysisSpaceRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CreateAnalysisSpaceRequest(CreateAnalysisSpaceRequest source) {
        if (source.WorkspaceId != null) {
            this.WorkspaceId = new String(source.WorkspaceId);
        }
        if (source.Name != null) {
            this.Name = new String(source.Name);
        }
        if (source.Description != null) {
            this.Description = new String(source.Description);
        }
        if (source.Resources != null) {
            this.Resources = new AnalysisSpaceResourceItem[source.Resources.length];
            for (int i = 0; i < source.Resources.length; i++) {
                this.Resources[i] = new AnalysisSpaceResourceItem(source.Resources[i]);
            }
        }
        if (source.ExampleQuestions != null) {
            this.ExampleQuestions = new String[source.ExampleQuestions.length];
            for (int i = 0; i < source.ExampleQuestions.length; i++) {
                this.ExampleQuestions[i] = new String(source.ExampleQuestions[i]);
            }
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
        if (source.Avatar != null) {
            this.Avatar = new String(source.Avatar);
        }
        if (source.AsyncPrepare != null) {
            this.AsyncPrepare = new Boolean(source.AsyncPrepare);
        }
        if (source.ReportStyle != null) {
            this.ReportStyle = new String(source.ReportStyle);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "WorkspaceId", this.WorkspaceId);
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamSimple(map, prefix + "Description", this.Description);
        this.setParamArrayObj(map, prefix + "Resources.", this.Resources);
        this.setParamArraySimple(map, prefix + "ExampleQuestions.", this.ExampleQuestions);
        this.setParamSimple(map, prefix + "SpaceType", this.SpaceType);
        this.setParamSimple(map, prefix + "ComputeResourceId", this.ComputeResourceId);
        this.setParamSimple(map, prefix + "ClusterType", this.ClusterType);
        this.setParamSimple(map, prefix + "HomepageImage", this.HomepageImage);
        this.setParamSimple(map, prefix + "WelcomeMessage", this.WelcomeMessage);
        this.setParamSimple(map, prefix + "Avatar", this.Avatar);
        this.setParamSimple(map, prefix + "AsyncPrepare", this.AsyncPrepare);
        this.setParamSimple(map, prefix + "ReportStyle", this.ReportStyle);

    }
}

