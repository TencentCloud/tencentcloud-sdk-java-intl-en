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

public class CreateExperimentRequest extends AbstractModel {

    /**
    * <p>Workspace ID (required), which can be obtained through the ListWorkspaces API.</p>
    */
    @SerializedName("WorkspaceId")
    @Expose
    private String WorkspaceId;

    /**
    * <p>Experiment name (required), unique within the same workspace</p>
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * <p>Experiment type (required). Valid values: MACHINE_LEARNING (machine learning) / CLASSIFICATION (classification) / REGRESSION (regression) / FORECASTING (time series forecasting) / AGENT (agent). If any other value is passed, InvalidParameter.ExperimentTypeInvalid will be returned.</p>
    */
    @SerializedName("Type")
    @Expose
    private String Type;

    /**
    * <p>Experiment description (optional). Recommended length: no more than 1024 characters.</p>
    */
    @SerializedName("Description")
    @Expose
    private String Description;

    /**
    * <p>Folder node ID in the Studio directory tree, that is, the directory node where the experiment is located. It can be obtained through the ListFiles API.</p>
    */
    @SerializedName("StudioId")
    @Expose
    private String StudioId;

    /**
    * <p>List of experiment tags (optional). Both keys and values are strings.</p>
    */
    @SerializedName("Tags")
    @Expose
    private ExperimentTag [] Tags;

    /**
    * <p>AutoML configuration (optional, required only when Type is CLASSIFICATION/REGRESSION/FORECASTING), including evaluation metrics, search space, maximum runtime/trials/concurrency, etc.</p>
    */
    @SerializedName("AutoMlConf")
    @Expose
    private AutoMlConf AutoMlConf;

    /**
    * <p>Training data configuration (optional, required only for AutoML experiments), specifying the training data table (in the Catalog.Schema.Table format) and the target label column.</p>
    */
    @SerializedName("TrainingData")
    @Expose
    private TrainingData TrainingData;

    /**
    * <p>Compute resource group ID (optional), specifying the compute resources used for experiment running. It can be obtained through the ListComputeResourceOptions API.</p>
    */
    @SerializedName("ResourceGroupId")
    @Expose
    private String ResourceGroupId;

    /**
     * Get <p>Workspace ID (required), which can be obtained through the ListWorkspaces API.</p> 
     * @return WorkspaceId <p>Workspace ID (required), which can be obtained through the ListWorkspaces API.</p>
     */
    public String getWorkspaceId() {
        return this.WorkspaceId;
    }

    /**
     * Set <p>Workspace ID (required), which can be obtained through the ListWorkspaces API.</p>
     * @param WorkspaceId <p>Workspace ID (required), which can be obtained through the ListWorkspaces API.</p>
     */
    public void setWorkspaceId(String WorkspaceId) {
        this.WorkspaceId = WorkspaceId;
    }

    /**
     * Get <p>Experiment name (required), unique within the same workspace</p> 
     * @return Name <p>Experiment name (required), unique within the same workspace</p>
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Set <p>Experiment name (required), unique within the same workspace</p>
     * @param Name <p>Experiment name (required), unique within the same workspace</p>
     */
    public void setName(String Name) {
        this.Name = Name;
    }

    /**
     * Get <p>Experiment type (required). Valid values: MACHINE_LEARNING (machine learning) / CLASSIFICATION (classification) / REGRESSION (regression) / FORECASTING (time series forecasting) / AGENT (agent). If any other value is passed, InvalidParameter.ExperimentTypeInvalid will be returned.</p> 
     * @return Type <p>Experiment type (required). Valid values: MACHINE_LEARNING (machine learning) / CLASSIFICATION (classification) / REGRESSION (regression) / FORECASTING (time series forecasting) / AGENT (agent). If any other value is passed, InvalidParameter.ExperimentTypeInvalid will be returned.</p>
     */
    public String getType() {
        return this.Type;
    }

    /**
     * Set <p>Experiment type (required). Valid values: MACHINE_LEARNING (machine learning) / CLASSIFICATION (classification) / REGRESSION (regression) / FORECASTING (time series forecasting) / AGENT (agent). If any other value is passed, InvalidParameter.ExperimentTypeInvalid will be returned.</p>
     * @param Type <p>Experiment type (required). Valid values: MACHINE_LEARNING (machine learning) / CLASSIFICATION (classification) / REGRESSION (regression) / FORECASTING (time series forecasting) / AGENT (agent). If any other value is passed, InvalidParameter.ExperimentTypeInvalid will be returned.</p>
     */
    public void setType(String Type) {
        this.Type = Type;
    }

    /**
     * Get <p>Experiment description (optional). Recommended length: no more than 1024 characters.</p> 
     * @return Description <p>Experiment description (optional). Recommended length: no more than 1024 characters.</p>
     */
    public String getDescription() {
        return this.Description;
    }

    /**
     * Set <p>Experiment description (optional). Recommended length: no more than 1024 characters.</p>
     * @param Description <p>Experiment description (optional). Recommended length: no more than 1024 characters.</p>
     */
    public void setDescription(String Description) {
        this.Description = Description;
    }

    /**
     * Get <p>Folder node ID in the Studio directory tree, that is, the directory node where the experiment is located. It can be obtained through the ListFiles API.</p> 
     * @return StudioId <p>Folder node ID in the Studio directory tree, that is, the directory node where the experiment is located. It can be obtained through the ListFiles API.</p>
     */
    public String getStudioId() {
        return this.StudioId;
    }

    /**
     * Set <p>Folder node ID in the Studio directory tree, that is, the directory node where the experiment is located. It can be obtained through the ListFiles API.</p>
     * @param StudioId <p>Folder node ID in the Studio directory tree, that is, the directory node where the experiment is located. It can be obtained through the ListFiles API.</p>
     */
    public void setStudioId(String StudioId) {
        this.StudioId = StudioId;
    }

    /**
     * Get <p>List of experiment tags (optional). Both keys and values are strings.</p> 
     * @return Tags <p>List of experiment tags (optional). Both keys and values are strings.</p>
     */
    public ExperimentTag [] getTags() {
        return this.Tags;
    }

    /**
     * Set <p>List of experiment tags (optional). Both keys and values are strings.</p>
     * @param Tags <p>List of experiment tags (optional). Both keys and values are strings.</p>
     */
    public void setTags(ExperimentTag [] Tags) {
        this.Tags = Tags;
    }

    /**
     * Get <p>AutoML configuration (optional, required only when Type is CLASSIFICATION/REGRESSION/FORECASTING), including evaluation metrics, search space, maximum runtime/trials/concurrency, etc.</p> 
     * @return AutoMlConf <p>AutoML configuration (optional, required only when Type is CLASSIFICATION/REGRESSION/FORECASTING), including evaluation metrics, search space, maximum runtime/trials/concurrency, etc.</p>
     */
    public AutoMlConf getAutoMlConf() {
        return this.AutoMlConf;
    }

    /**
     * Set <p>AutoML configuration (optional, required only when Type is CLASSIFICATION/REGRESSION/FORECASTING), including evaluation metrics, search space, maximum runtime/trials/concurrency, etc.</p>
     * @param AutoMlConf <p>AutoML configuration (optional, required only when Type is CLASSIFICATION/REGRESSION/FORECASTING), including evaluation metrics, search space, maximum runtime/trials/concurrency, etc.</p>
     */
    public void setAutoMlConf(AutoMlConf AutoMlConf) {
        this.AutoMlConf = AutoMlConf;
    }

    /**
     * Get <p>Training data configuration (optional, required only for AutoML experiments), specifying the training data table (in the Catalog.Schema.Table format) and the target label column.</p> 
     * @return TrainingData <p>Training data configuration (optional, required only for AutoML experiments), specifying the training data table (in the Catalog.Schema.Table format) and the target label column.</p>
     */
    public TrainingData getTrainingData() {
        return this.TrainingData;
    }

    /**
     * Set <p>Training data configuration (optional, required only for AutoML experiments), specifying the training data table (in the Catalog.Schema.Table format) and the target label column.</p>
     * @param TrainingData <p>Training data configuration (optional, required only for AutoML experiments), specifying the training data table (in the Catalog.Schema.Table format) and the target label column.</p>
     */
    public void setTrainingData(TrainingData TrainingData) {
        this.TrainingData = TrainingData;
    }

    /**
     * Get <p>Compute resource group ID (optional), specifying the compute resources used for experiment running. It can be obtained through the ListComputeResourceOptions API.</p> 
     * @return ResourceGroupId <p>Compute resource group ID (optional), specifying the compute resources used for experiment running. It can be obtained through the ListComputeResourceOptions API.</p>
     */
    public String getResourceGroupId() {
        return this.ResourceGroupId;
    }

    /**
     * Set <p>Compute resource group ID (optional), specifying the compute resources used for experiment running. It can be obtained through the ListComputeResourceOptions API.</p>
     * @param ResourceGroupId <p>Compute resource group ID (optional), specifying the compute resources used for experiment running. It can be obtained through the ListComputeResourceOptions API.</p>
     */
    public void setResourceGroupId(String ResourceGroupId) {
        this.ResourceGroupId = ResourceGroupId;
    }

    public CreateExperimentRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CreateExperimentRequest(CreateExperimentRequest source) {
        if (source.WorkspaceId != null) {
            this.WorkspaceId = new String(source.WorkspaceId);
        }
        if (source.Name != null) {
            this.Name = new String(source.Name);
        }
        if (source.Type != null) {
            this.Type = new String(source.Type);
        }
        if (source.Description != null) {
            this.Description = new String(source.Description);
        }
        if (source.StudioId != null) {
            this.StudioId = new String(source.StudioId);
        }
        if (source.Tags != null) {
            this.Tags = new ExperimentTag[source.Tags.length];
            for (int i = 0; i < source.Tags.length; i++) {
                this.Tags[i] = new ExperimentTag(source.Tags[i]);
            }
        }
        if (source.AutoMlConf != null) {
            this.AutoMlConf = new AutoMlConf(source.AutoMlConf);
        }
        if (source.TrainingData != null) {
            this.TrainingData = new TrainingData(source.TrainingData);
        }
        if (source.ResourceGroupId != null) {
            this.ResourceGroupId = new String(source.ResourceGroupId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "WorkspaceId", this.WorkspaceId);
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamSimple(map, prefix + "Type", this.Type);
        this.setParamSimple(map, prefix + "Description", this.Description);
        this.setParamSimple(map, prefix + "StudioId", this.StudioId);
        this.setParamArrayObj(map, prefix + "Tags.", this.Tags);
        this.setParamObj(map, prefix + "AutoMlConf.", this.AutoMlConf);
        this.setParamObj(map, prefix + "TrainingData.", this.TrainingData);
        this.setParamSimple(map, prefix + "ResourceGroupId", this.ResourceGroupId);

    }
}

