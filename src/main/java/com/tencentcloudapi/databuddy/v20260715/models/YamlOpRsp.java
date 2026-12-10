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

public class YamlOpRsp extends AbstractModel {

    /**
    * <p>Success.</p>
    */
    @SerializedName("Success")
    @Expose
    private Boolean Success;

    /**
    * <p>Message.</p>
    */
    @SerializedName("Message")
    @Expose
    private String Message;

    /**
    * <p>Summary.</p>
    */
    @SerializedName("Summary")
    @Expose
    private YamlSummary Summary;

    /**
    * <p>Model.</p>
    */
    @SerializedName("Model")
    @Expose
    private YamlDetail Model;

    /**
    * <p>Dimension.</p>
    */
    @SerializedName("Dimensions")
    @Expose
    private YamlDetail [] Dimensions;

    /**
    * <p>Metric.</p>
    */
    @SerializedName("Metrics")
    @Expose
    private YamlDetail [] Metrics;

    /**
    * <p>List of model operation results (populated when the YAML uses the "models" array syntax; empty when the YAML uses the singular "model" syntax, in which case read "Model"). "model" and "models" are mutually exclusive within the same YAML; multiple "models" can carry "metrics" (associated via "model_ref") / "dimensions" (decoupled from the model).</p>
    */
    @SerializedName("Models")
    @Expose
    private YamlDetail [] Models;

    /**
    * <p>List of entity operation results (populated when the YAML uses the "entities" array syntax; empty when the YAML uses the singular "entity" syntax). "entity" and "entities" are mutually exclusive within the same YAML and will not appear at the same time.</p>
    */
    @SerializedName("Entities")
    @Expose
    private YamlDetail [] Entities;

    /**
    * <p>Async task ID (returned when Async=true; 0 for synchronous operations).</p>
    */
    @SerializedName("TaskId")
    @Expose
    private String TaskId;

    /**
    * <p>Task status: PENDING/RUNNING/SUCCESS/FAILED.</p>
    */
    @SerializedName("TaskStatus")
    @Expose
    private String TaskStatus;

    /**
    * <p>Error summary (non-empty only when the status is FAILED).</p>
    */
    @SerializedName("ErrorMessage")
    @Expose
    private String ErrorMessage;

    /**
    * <p>Details of objects skipped during Force cascading removal due to reasons such as lack of permissions (design §3.6). The overall status remains Success, but these objects are not removed and are listed here item by item (with readable reasons). This field is populated in both synchronous and equivalent asynchronous responses within budget.</p>
    */
    @SerializedName("SkippedOfflineItems")
    @Expose
    private SemanticSkippedOfflineItem [] SkippedOfflineItems;

    /**
     * Get <p>Success.</p> 
     * @return Success <p>Success.</p>
     */
    public Boolean getSuccess() {
        return this.Success;
    }

    /**
     * Set <p>Success.</p>
     * @param Success <p>Success.</p>
     */
    public void setSuccess(Boolean Success) {
        this.Success = Success;
    }

    /**
     * Get <p>Message.</p> 
     * @return Message <p>Message.</p>
     */
    public String getMessage() {
        return this.Message;
    }

    /**
     * Set <p>Message.</p>
     * @param Message <p>Message.</p>
     */
    public void setMessage(String Message) {
        this.Message = Message;
    }

    /**
     * Get <p>Summary.</p> 
     * @return Summary <p>Summary.</p>
     */
    public YamlSummary getSummary() {
        return this.Summary;
    }

    /**
     * Set <p>Summary.</p>
     * @param Summary <p>Summary.</p>
     */
    public void setSummary(YamlSummary Summary) {
        this.Summary = Summary;
    }

    /**
     * Get <p>Model.</p> 
     * @return Model <p>Model.</p>
     */
    public YamlDetail getModel() {
        return this.Model;
    }

    /**
     * Set <p>Model.</p>
     * @param Model <p>Model.</p>
     */
    public void setModel(YamlDetail Model) {
        this.Model = Model;
    }

    /**
     * Get <p>Dimension.</p> 
     * @return Dimensions <p>Dimension.</p>
     */
    public YamlDetail [] getDimensions() {
        return this.Dimensions;
    }

    /**
     * Set <p>Dimension.</p>
     * @param Dimensions <p>Dimension.</p>
     */
    public void setDimensions(YamlDetail [] Dimensions) {
        this.Dimensions = Dimensions;
    }

    /**
     * Get <p>Metric.</p> 
     * @return Metrics <p>Metric.</p>
     */
    public YamlDetail [] getMetrics() {
        return this.Metrics;
    }

    /**
     * Set <p>Metric.</p>
     * @param Metrics <p>Metric.</p>
     */
    public void setMetrics(YamlDetail [] Metrics) {
        this.Metrics = Metrics;
    }

    /**
     * Get <p>List of model operation results (populated when the YAML uses the "models" array syntax; empty when the YAML uses the singular "model" syntax, in which case read "Model"). "model" and "models" are mutually exclusive within the same YAML; multiple "models" can carry "metrics" (associated via "model_ref") / "dimensions" (decoupled from the model).</p> 
     * @return Models <p>List of model operation results (populated when the YAML uses the "models" array syntax; empty when the YAML uses the singular "model" syntax, in which case read "Model"). "model" and "models" are mutually exclusive within the same YAML; multiple "models" can carry "metrics" (associated via "model_ref") / "dimensions" (decoupled from the model).</p>
     */
    public YamlDetail [] getModels() {
        return this.Models;
    }

    /**
     * Set <p>List of model operation results (populated when the YAML uses the "models" array syntax; empty when the YAML uses the singular "model" syntax, in which case read "Model"). "model" and "models" are mutually exclusive within the same YAML; multiple "models" can carry "metrics" (associated via "model_ref") / "dimensions" (decoupled from the model).</p>
     * @param Models <p>List of model operation results (populated when the YAML uses the "models" array syntax; empty when the YAML uses the singular "model" syntax, in which case read "Model"). "model" and "models" are mutually exclusive within the same YAML; multiple "models" can carry "metrics" (associated via "model_ref") / "dimensions" (decoupled from the model).</p>
     */
    public void setModels(YamlDetail [] Models) {
        this.Models = Models;
    }

    /**
     * Get <p>List of entity operation results (populated when the YAML uses the "entities" array syntax; empty when the YAML uses the singular "entity" syntax). "entity" and "entities" are mutually exclusive within the same YAML and will not appear at the same time.</p> 
     * @return Entities <p>List of entity operation results (populated when the YAML uses the "entities" array syntax; empty when the YAML uses the singular "entity" syntax). "entity" and "entities" are mutually exclusive within the same YAML and will not appear at the same time.</p>
     */
    public YamlDetail [] getEntities() {
        return this.Entities;
    }

    /**
     * Set <p>List of entity operation results (populated when the YAML uses the "entities" array syntax; empty when the YAML uses the singular "entity" syntax). "entity" and "entities" are mutually exclusive within the same YAML and will not appear at the same time.</p>
     * @param Entities <p>List of entity operation results (populated when the YAML uses the "entities" array syntax; empty when the YAML uses the singular "entity" syntax). "entity" and "entities" are mutually exclusive within the same YAML and will not appear at the same time.</p>
     */
    public void setEntities(YamlDetail [] Entities) {
        this.Entities = Entities;
    }

    /**
     * Get <p>Async task ID (returned when Async=true; 0 for synchronous operations).</p> 
     * @return TaskId <p>Async task ID (returned when Async=true; 0 for synchronous operations).</p>
     */
    public String getTaskId() {
        return this.TaskId;
    }

    /**
     * Set <p>Async task ID (returned when Async=true; 0 for synchronous operations).</p>
     * @param TaskId <p>Async task ID (returned when Async=true; 0 for synchronous operations).</p>
     */
    public void setTaskId(String TaskId) {
        this.TaskId = TaskId;
    }

    /**
     * Get <p>Task status: PENDING/RUNNING/SUCCESS/FAILED.</p> 
     * @return TaskStatus <p>Task status: PENDING/RUNNING/SUCCESS/FAILED.</p>
     */
    public String getTaskStatus() {
        return this.TaskStatus;
    }

    /**
     * Set <p>Task status: PENDING/RUNNING/SUCCESS/FAILED.</p>
     * @param TaskStatus <p>Task status: PENDING/RUNNING/SUCCESS/FAILED.</p>
     */
    public void setTaskStatus(String TaskStatus) {
        this.TaskStatus = TaskStatus;
    }

    /**
     * Get <p>Error summary (non-empty only when the status is FAILED).</p> 
     * @return ErrorMessage <p>Error summary (non-empty only when the status is FAILED).</p>
     */
    public String getErrorMessage() {
        return this.ErrorMessage;
    }

    /**
     * Set <p>Error summary (non-empty only when the status is FAILED).</p>
     * @param ErrorMessage <p>Error summary (non-empty only when the status is FAILED).</p>
     */
    public void setErrorMessage(String ErrorMessage) {
        this.ErrorMessage = ErrorMessage;
    }

    /**
     * Get <p>Details of objects skipped during Force cascading removal due to reasons such as lack of permissions (design §3.6). The overall status remains Success, but these objects are not removed and are listed here item by item (with readable reasons). This field is populated in both synchronous and equivalent asynchronous responses within budget.</p> 
     * @return SkippedOfflineItems <p>Details of objects skipped during Force cascading removal due to reasons such as lack of permissions (design §3.6). The overall status remains Success, but these objects are not removed and are listed here item by item (with readable reasons). This field is populated in both synchronous and equivalent asynchronous responses within budget.</p>
     */
    public SemanticSkippedOfflineItem [] getSkippedOfflineItems() {
        return this.SkippedOfflineItems;
    }

    /**
     * Set <p>Details of objects skipped during Force cascading removal due to reasons such as lack of permissions (design §3.6). The overall status remains Success, but these objects are not removed and are listed here item by item (with readable reasons). This field is populated in both synchronous and equivalent asynchronous responses within budget.</p>
     * @param SkippedOfflineItems <p>Details of objects skipped during Force cascading removal due to reasons such as lack of permissions (design §3.6). The overall status remains Success, but these objects are not removed and are listed here item by item (with readable reasons). This field is populated in both synchronous and equivalent asynchronous responses within budget.</p>
     */
    public void setSkippedOfflineItems(SemanticSkippedOfflineItem [] SkippedOfflineItems) {
        this.SkippedOfflineItems = SkippedOfflineItems;
    }

    public YamlOpRsp() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public YamlOpRsp(YamlOpRsp source) {
        if (source.Success != null) {
            this.Success = new Boolean(source.Success);
        }
        if (source.Message != null) {
            this.Message = new String(source.Message);
        }
        if (source.Summary != null) {
            this.Summary = new YamlSummary(source.Summary);
        }
        if (source.Model != null) {
            this.Model = new YamlDetail(source.Model);
        }
        if (source.Dimensions != null) {
            this.Dimensions = new YamlDetail[source.Dimensions.length];
            for (int i = 0; i < source.Dimensions.length; i++) {
                this.Dimensions[i] = new YamlDetail(source.Dimensions[i]);
            }
        }
        if (source.Metrics != null) {
            this.Metrics = new YamlDetail[source.Metrics.length];
            for (int i = 0; i < source.Metrics.length; i++) {
                this.Metrics[i] = new YamlDetail(source.Metrics[i]);
            }
        }
        if (source.Models != null) {
            this.Models = new YamlDetail[source.Models.length];
            for (int i = 0; i < source.Models.length; i++) {
                this.Models[i] = new YamlDetail(source.Models[i]);
            }
        }
        if (source.Entities != null) {
            this.Entities = new YamlDetail[source.Entities.length];
            for (int i = 0; i < source.Entities.length; i++) {
                this.Entities[i] = new YamlDetail(source.Entities[i]);
            }
        }
        if (source.TaskId != null) {
            this.TaskId = new String(source.TaskId);
        }
        if (source.TaskStatus != null) {
            this.TaskStatus = new String(source.TaskStatus);
        }
        if (source.ErrorMessage != null) {
            this.ErrorMessage = new String(source.ErrorMessage);
        }
        if (source.SkippedOfflineItems != null) {
            this.SkippedOfflineItems = new SemanticSkippedOfflineItem[source.SkippedOfflineItems.length];
            for (int i = 0; i < source.SkippedOfflineItems.length; i++) {
                this.SkippedOfflineItems[i] = new SemanticSkippedOfflineItem(source.SkippedOfflineItems[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Success", this.Success);
        this.setParamSimple(map, prefix + "Message", this.Message);
        this.setParamObj(map, prefix + "Summary.", this.Summary);
        this.setParamObj(map, prefix + "Model.", this.Model);
        this.setParamArrayObj(map, prefix + "Dimensions.", this.Dimensions);
        this.setParamArrayObj(map, prefix + "Metrics.", this.Metrics);
        this.setParamArrayObj(map, prefix + "Models.", this.Models);
        this.setParamArrayObj(map, prefix + "Entities.", this.Entities);
        this.setParamSimple(map, prefix + "TaskId", this.TaskId);
        this.setParamSimple(map, prefix + "TaskStatus", this.TaskStatus);
        this.setParamSimple(map, prefix + "ErrorMessage", this.ErrorMessage);
        this.setParamArrayObj(map, prefix + "SkippedOfflineItems.", this.SkippedOfflineItems);

    }
}

